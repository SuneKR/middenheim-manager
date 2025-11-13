package dk.kochroennow.middenheim_manager.config;

import dk.kochroennow.middenheim_manager.dao.UserDAO;
import dk.kochroennow.middenheim_manager.dao.enums.UserRole;
import dk.kochroennow.middenheim_manager.dao.model.User;
import dk.kochroennow.middenheim_manager.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userService.count() == 0) {
            createDefaultUsers();
        }
    }

    private void createDefaultUsers() {
        User gm = new User();
        gm.setUsername("Sune");
        gm.setPassword(passwordEncoder.encode("Test1234"));
        gm.setEmail("sune@kochroennow.dk");
        gm.setDisplayName("Sune");
        gm.setEnabled(true);
        gm.addRole(UserRole.GAME_MASTER);
        userService.save(gm);
        log.info("Oprettet standard Game Master bruger: Sune");

        User testPlayer = new User();
        testPlayer.setUsername("testSpiller");
        testPlayer.setPassword(passwordEncoder.encode("Test1234"));
        testPlayer.setEmail("mail@kochroennow.dk");
        testPlayer.setDisplayName("tester");
        testPlayer.setEnabled(true);
        testPlayer.addRole(UserRole.PLAYER);
        userService.save(testPlayer);
        log.info("Oprettet standard spiller bruger: testSpiller");

        log.warn("ADVARSEL: Standardbrugere med standardkodeord i brug. Skift før de rammer produktion.");
    }
}
