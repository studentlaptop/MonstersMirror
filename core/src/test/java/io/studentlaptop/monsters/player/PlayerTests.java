package io.studentlaptop.monsters.player;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTests {
    @Test
    public void TrainerAndSecretID() {
        Player player = new Player("test");

        assertAll(() ->
            assertNotNull((Integer) player.getTrainerID()), () ->
            assertNotNull((Integer) player.getSecretID())
        );
    }
}
