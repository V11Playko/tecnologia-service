package com.bootcamp.tecnologia.usecase.auth;

import com.bootcamp.tecnologia.model.auth.gateways.PasswordEncoderGateway;
import com.bootcamp.tecnologia.model.auth.gateways.TokenGateway;
import com.bootcamp.tecnologia.model.exception.CredencialesInvalidasException;
import com.bootcamp.tecnologia.model.exception.EmailInvalidoException;
import com.bootcamp.tecnologia.model.exception.EmailYaExisteException;
import com.bootcamp.tecnologia.model.exception.NombreUsuarioObligatorioException;
import com.bootcamp.tecnologia.model.exception.PasswordInvalidaException;
import com.bootcamp.tecnologia.model.usuario.Rol;
import com.bootcamp.tecnologia.model.usuario.Usuario;
import com.bootcamp.tecnologia.model.usuario.gateways.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthUseCaseTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoderGateway passwordEncoder;

    @Mock
    private TokenGateway tokenGateway;

    @InjectMocks
    private AuthUseCase authUseCase;

    @Captor
    private ArgumentCaptor<Usuario> usuarioCaptor;

    private Usuario nuevo(String nombre, String email, String password) {
        return Usuario.builder().nombre(nombre).email(email).password(password).build();
    }

    @Test
    void registrar_deberiaGuardarUnaPersonaConPasswordCodificadaYEmailNormalizado() {
        when(usuarioRepository.existsByEmail("ana@correo.com")).thenReturn(Mono.just(false));
        when(passwordEncoder.encode("Clave12345")).thenReturn("hash");
        when(usuarioRepository.save(any())).thenReturn(Mono.just(new Usuario()));

        StepVerifier.create(authUseCase.registrar(nuevo("  Ana ", " ANA@correo.com ", "Clave12345")))
                .verifyComplete();

        verify(usuarioRepository).save(usuarioCaptor.capture());
        assertEquals("Ana", usuarioCaptor.getValue().getNombre());
        assertEquals("ana@correo.com", usuarioCaptor.getValue().getEmail());
        assertEquals("hash", usuarioCaptor.getValue().getPassword());
        assertEquals(Rol.PERSONA, usuarioCaptor.getValue().getRol());
    }

    @Test
    void registrar_deberiaFallar_cuandoElEmailYaExiste() {
        when(usuarioRepository.existsByEmail("ana@correo.com")).thenReturn(Mono.just(true));

        StepVerifier.create(authUseCase.registrar(nuevo("Ana", "ana@correo.com", "Clave12345")))
                .expectError(EmailYaExisteException.class)
                .verify();

        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void registrar_deberiaFallar_conDatosInvalidos() {
        StepVerifier.create(authUseCase.registrar(nuevo(" ", "ana@correo.com", "Clave12345")))
                .expectError(NombreUsuarioObligatorioException.class).verify();
        StepVerifier.create(authUseCase.registrar(nuevo("Ana", "no-es-email", "Clave12345")))
                .expectError(EmailInvalidoException.class).verify();
        StepVerifier.create(authUseCase.registrar(nuevo("Ana", null, "Clave12345")))
                .expectError(EmailInvalidoException.class).verify();
        StepVerifier.create(authUseCase.registrar(nuevo("Ana", "ana@correo.com", "corta")))
                .expectError(PasswordInvalidaException.class).verify();

        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void login_deberiaDevolverElToken_cuandoLasCredencialesSonCorrectas() {
        Usuario guardado = Usuario.builder().id(1L).email("ana@correo.com").password("hash").rol(Rol.PERSONA).build();
        when(usuarioRepository.findByEmail("ana@correo.com")).thenReturn(Mono.just(guardado));
        when(passwordEncoder.matches("Clave12345", "hash")).thenReturn(true);
        when(tokenGateway.generar(guardado)).thenReturn("token");

        StepVerifier.create(authUseCase.login("ANA@correo.com", "Clave12345"))
                .expectNext("token")
                .verifyComplete();
    }

    @Test
    void login_deberiaFallar_cuandoLaPasswordNoCoincide() {
        Usuario guardado = Usuario.builder().id(1L).email("ana@correo.com").password("hash").rol(Rol.PERSONA).build();
        when(usuarioRepository.findByEmail("ana@correo.com")).thenReturn(Mono.just(guardado));
        when(passwordEncoder.matches("otra", "hash")).thenReturn(false);

        StepVerifier.create(authUseCase.login("ana@correo.com", "otra"))
                .expectError(CredencialesInvalidasException.class)
                .verify();

        verify(tokenGateway, never()).generar(any());
    }

    @Test
    void login_deberiaFallar_cuandoElUsuarioNoExiste() {
        when(usuarioRepository.findByEmail("nadie@correo.com")).thenReturn(Mono.empty());

        StepVerifier.create(authUseCase.login("nadie@correo.com", "Clave12345"))
                .expectError(CredencialesInvalidasException.class)
                .verify();
    }

    @Test
    void crearAdminSiNoExiste_deberiaCrearloConRolAdmin_cuandoNoExiste() {
        when(usuarioRepository.existsByEmail("admin@correo.com")).thenReturn(Mono.just(false));
        when(passwordEncoder.encode("Admin12345")).thenReturn("hash");
        when(usuarioRepository.save(any())).thenReturn(Mono.just(new Usuario()));

        StepVerifier.create(authUseCase.crearAdminSiNoExiste("Admin", "admin@correo.com", "Admin12345"))
                .verifyComplete();

        verify(usuarioRepository).save(usuarioCaptor.capture());
        assertEquals(Rol.ADMIN, usuarioCaptor.getValue().getRol());
    }

    @Test
    void crearAdminSiNoExiste_noDeberiaHacerNada_cuandoYaExiste() {
        when(usuarioRepository.existsByEmail("admin@correo.com")).thenReturn(Mono.just(true));

        StepVerifier.create(authUseCase.crearAdminSiNoExiste("Admin", "admin@correo.com", "Admin12345"))
                .verifyComplete();

        verify(usuarioRepository, never()).save(any());
    }
}
