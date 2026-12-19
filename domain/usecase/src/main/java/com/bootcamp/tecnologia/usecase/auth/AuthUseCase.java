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
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.regex.Pattern;

@RequiredArgsConstructor
public class AuthUseCase {

    private static final int PASSWORD_MINIMO = 8;
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoderGateway passwordEncoder;
    private final TokenGateway tokenGateway;

    public Mono<Void> registrar(Usuario usuario) {
        return Mono.fromCallable(() -> validar(usuario))
                .flatMap(valido -> crear(valido, Rol.PERSONA));
    }

    public Mono<String> login(String email, String password) {
        String emailNormalizado = normalizar(email);
        return usuarioRepository.findByEmail(emailNormalizado)
                .filter(usuario -> password != null && passwordEncoder.matches(password, usuario.getPassword()))
                .switchIfEmpty(Mono.error(new CredencialesInvalidasException()))
                .map(tokenGateway::generar);
    }

    public Mono<Void> crearAdminSiNoExiste(String nombre, String email, String password) {
        return Mono.fromCallable(() -> validar(new Usuario(null, nombre, email, password, Rol.ADMIN)))
                .flatMap(admin -> usuarioRepository.existsByEmail(admin.getEmail())
                        .flatMap(existe -> Boolean.TRUE.equals(existe) ? Mono.empty() : crear(admin, Rol.ADMIN)));
    }

    private Mono<Void> crear(Usuario usuario, Rol rol) {
        return usuarioRepository.existsByEmail(usuario.getEmail())
                .flatMap(existe -> Boolean.TRUE.equals(existe)
                        ? Mono.<Void>error(new EmailYaExisteException())
                        : usuarioRepository.save(Usuario.builder()
                                .nombre(usuario.getNombre())
                                .email(usuario.getEmail())
                                .password(passwordEncoder.encode(usuario.getPassword()))
                                .rol(rol)
                                .build()).then());
    }

    private Usuario validar(Usuario usuario) {
        String nombre = usuario.getNombre() == null ? "" : usuario.getNombre().trim();
        String email = normalizar(usuario.getEmail());
        String password = usuario.getPassword() == null ? "" : usuario.getPassword();

        if (nombre.isEmpty()) {
            throw new NombreUsuarioObligatorioException();
        }
        if (!EMAIL.matcher(email).matches()) {
            throw new EmailInvalidoException();
        }
        if (password.length() < PASSWORD_MINIMO) {
            throw new PasswordInvalidaException();
        }
        return Usuario.builder().nombre(nombre).email(email).password(password).rol(usuario.getRol()).build();
    }

    private String normalizar(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }
}
