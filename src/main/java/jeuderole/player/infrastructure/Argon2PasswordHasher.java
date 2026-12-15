package jeuderole.player.infrastructure;

import com.password4j.Argon2Function;
import com.password4j.Password;
import com.password4j.types.Argon2;
import jeuderole.player.domain.PasswordHash;
import jeuderole.player.domain.PasswordHasher;


public class Argon2PasswordHasher implements PasswordHasher {

    private static final int MEMORY_KIB = 19_456;
    private static final int ITERATIONS = 2;
    private static final int PARALLELISM = 1;
    private static final int OUTPUT_LENGTH = 32;

    private static final Argon2Function ARGON2 =
            Argon2Function.getInstance(MEMORY_KIB, ITERATIONS, PARALLELISM, OUTPUT_LENGTH, Argon2.ID);

    @Override
    public PasswordHash hash(jeurole.player.domain.Password password) {
        String hashed = Password.hash(password.value()).addRandomSalt().with(ARGON2).getResult();
        return new PasswordHash(hashed);
    }

    @Override
    public boolean matches(String plainPassword, PasswordHash hash) {
        return Password.check(plainPassword, hash.value())
                .with(Argon2Function.getInstanceFromHash(hash.value()));
    }
}
