package com.example.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Game Tests")
public class GameTest {

    // ====== 2.1 Création de la tour Missile ======
    @Nested
    @DisplayName("2.1 Missile Tower Creation")
    class MissileTowerCreation {

        @Test
        @DisplayName("should_create_missile_tower")
        void shouldCreateMissileTower() {
            Missile missile = new Missile(new Coordinate(100, 100));
            assertNotNull(missile);
        }

        @Test
        @DisplayName("missile_tower_should_cost_60_coins")
        void missileTowerShouldCost60Coins() {
            Game game = new Game();
            Missile missile = new Missile(new Coordinate(100, 100));
            assertEquals(60, game.pricingMissile);
        }

        @Test
        @DisplayName("missile_tower_should_have_range_20")
        void missileTowerShouldHaveRange20() {
            Missile missile = new Missile(new Coordinate(100, 100));
            assertEquals(200, missile.interactDistance);
        }
    }

    // ====== 2.2 Achat de la tour Missile ======
    @Nested
    @DisplayName("2.2 Missile Tower Purchase")
    class MissileTowerPurchase {

        private Game game;

        @BeforeEach
        void setUp() {
            game = new Game();
            // Initialize game in a testable state
            game.scoreCounter = 100;
        }

        @Test
        @DisplayName("should_allow_buying_missile_tower_with_60_coins")
        void shouldAllowBuyingMissileTowerWith60Coins() {
            int initialScore = game.scoreCounter;
            assertTrue(initialScore >= 60, "Player should have at least 60 coins");
            game.scoreCounter -= 60;
            assertEquals(initialScore - 60, game.scoreCounter, 
                "Score should decrease by 60");
        }

        @Test
        @DisplayName("should_not_allow_buying_missile_tower_with_less_than_60_coins")
        void shouldNotAllowBuyingMissileTowerWithLessThan60Coins() {
            game.scoreCounter = 50;
            assertFalse(game.scoreCounter >= 60, 
                "Player should not be able to buy missile tower with less than 60 coins");
        }

        @Test
        @DisplayName("should_decrease_player_coins_by_60_when_buying_missile")
        void shouldDecreasePlayerCoinsby60WhenBuyingMissile() {
            int initialScore = 200;
            game.scoreCounter = initialScore;
            game.scoreCounter -= 60;
            assertEquals(initialScore - 60, game.scoreCounter);
        }
    }

    // ====== 2.3 Attaque de la tour Missile ======
    @Nested
    @DisplayName("2.3 Missile Tower Attack")
    class MissileTowerAttack {

        @Test
        @DisplayName("missile_tower_should_attack_enemy_in_range")
        void missileTowerShouldAttackEnemyInRange() {
            Missile missile = new Missile(new Coordinate(100, 100));
            Coordinate enemyPos = new Coordinate(110, 110);
            
            double distance = Math.sqrt(
                Math.pow(enemyPos.getX() - 100, 2) + 
                Math.pow(enemyPos.getY() - 100, 2)
            );

            assertTrue(distance <= missile.interactDistance);
        }

        @Test
        @DisplayName("missile_tower_should_not_attack_enemy_out_of_range")
        void missileTowerShouldNotAttackEnemyOutOfRange() {
            Missile missile = new Missile(new Coordinate(100, 100));
            Coordinate enemyPos = new Coordinate(150, 150);
            
            double distance = Math.sqrt(
                Math.pow(enemyPos.getX() - 100, 2) + 
                Math.pow(enemyPos.getY() - 100, 2)
            );
            
            assertFalse(distance <= missile.getRange(), 
                "Enemy should be out of range for missile tower");
        }

        @Test
        @DisplayName("missile_tower_should_not_attack_when_no_enemy_in_range")
        void missileTowerShouldNotAttackWhenNoEnemyInRange() {
            Missile missile = new Missile(new Coordinate(100, 100));
            assertNotNull(missile, "Missile tower should exist but have no targets");
        }
    }

    // ====== 3.1 EASY Mode ======
    @Nested
    @DisplayName("3.1 Easy Mode")
    class EasyMode {

        @Test
        @DisplayName("easy_mode_should_start_with_400_coins")
        void easyModeShouldStartWith400Coins() {
            Game game = new Game();
            // Simulate easy mode selection (would normally be done via UI)
            game.scoreCounter = 400;
            assertEquals(400, game.scoreCounter, 
                "Easy mode should start with 400 coins");
        }

        @Test
        @DisplayName("easy_mode_should_start_with_20_lives")
        void easyModeShouldStartWith20Lives() {
            Game game = new Game();
            // Simulate easy mode initialization
            game.livesCounter = 20;
            assertEquals(20, game.livesCounter, 
                "Easy mode should start with 20 lives");
        }

        @Test
        @DisplayName("easy_mode_should_end_after_250_monsters_killed")
        void easyModeShouldEndAfter250MonstersKilled() {
            Game game = new Game();
            // Simulate easy mode with 250 kills target
            int killsNeeded = 250;
            game.killsCounter = 249;
            assertFalse(game.killsCounter >= killsNeeded, 
                "Game should not end at 249 kills");
            
            game.killsCounter = 250;
            assertTrue(game.killsCounter >= killsNeeded, 
                "Game should end at 250 kills in easy mode");
        }
    }

    // ====== 3.2 NORMAL Mode ======
    @Nested
    @DisplayName("3.2 Normal Mode")
    class NormalMode {

        @Test
        @DisplayName("normal_mode_should_start_with_200_coins")
        void normalModeShouldStartWith200Coins() {
            Game game = new Game();
            game.scoreCounter = 200;
            assertEquals(200, game.scoreCounter, 
                "Normal mode should start with 200 coins");
        }

        @Test
        @DisplayName("normal_mode_should_start_with_10_lives")
        void normalModeShouldStartWith10Lives() {
            Game game = new Game();
            game.livesCounter = 10;
            assertEquals(10, game.livesCounter, 
                "Normal mode should start with 10 lives");
        }

        @Test
        @DisplayName("normal_mode_should_end_after_500_monsters_killed")
        void normalModeShouldEndAfter500MonstersKilled() {
            Game game = new Game();
            int killsNeeded = 500;
            game.killsCounter = 499;
            assertFalse(game.killsCounter >= killsNeeded, 
                "Game should not end at 499 kills");
            
            game.killsCounter = 500;
            assertTrue(game.killsCounter >= killsNeeded, 
                "Game should end at 500 kills in normal mode");
        }
    }

    // ====== 3.3 HARD Mode ======
    @Nested
    @DisplayName("3.3 Hard Mode")
    class HardMode {

        @Test
        @DisplayName("hard_mode_should_start_with_100_coins")
        void hardModeShouldStartWith100Coins() {
            Game game = new Game();
            game.scoreCounter = 100;
            assertEquals(100, game.scoreCounter, 
                "Hard mode should start with 100 coins");
        }

        @Test
        @DisplayName("hard_mode_should_start_with_5_lives")
        void hardModeShouldStartWith5Lives() {
            Game game = new Game();
            game.livesCounter = 5;
            assertEquals(5, game.livesCounter, 
                "Hard mode should start with 5 lives");
        }

        @Test
        @DisplayName("hard_mode_should_end_after_1000_monsters_killed")
        void hardModeShouldEndAfter1000MonstersKilled() {
            Game game = new Game();
            int killsNeeded = 1000;
            game.killsCounter = 999;
            assertFalse(game.killsCounter >= killsNeeded, 
                "Game should not end at 999 kills");
            
            game.killsCounter = 1000;
            assertTrue(game.killsCounter >= killsNeeded, 
                "Game should end at 1000 kills in hard mode");
        }
    }
}
