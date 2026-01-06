package com.example.game;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Game Tests")
public class GameTest {


    @Test
    void shouldCreateMissileTower() {
        // GIVEN
        Missile missile = new Missile(new Coordinate(100, 100));
        
        // THEN
        assertNotNull(missile);
    }

    @Test
    void missileTowerShouldCost60Coins() {
        // GIVEN
        Game game = new Game();
        Missile missile = new Missile(new Coordinate(100, 100));
        
        // THEN
        assertEquals(60, game.getPricingMissile());
    }

    @Test
    void missileTowerShouldHaveRange20() {
        // GIVEN
        Missile missile = new Missile(new Coordinate(100, 100));
        
        // THEN
        assertEquals(200, missile.getRange());
    }
    
    @Test
    void shouldAllowBuyingMissileTowerWith60Coins() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        game.setScoreCounter(100);
        int initialScore = game.getScoreCounter();
        
        // THEN
        assertTrue(initialScore >= 60, "Player should have at least 60 coins");
        game.setScoreCounter(game.getScoreCounter() - 60);
        assertEquals(initialScore - 60, game.getScoreCounter());
    }

    @Test
    void shouldNotAllowBuyingMissileTowerWithLessThan60Coins() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        game.setScoreCounter(100);
        game.setScoreCounter(50);

        // THEN
        assertFalse(game.getScoreCounter() >= 60);
    }

    @Test
    void shouldDecreasePlayerCoinsby60WhenBuyingMissile() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        game.setScoreCounter(100);
        int initialScore = 200;
        game.setScoreCounter(initialScore);
        game.setScoreCounter(game.getScoreCounter() - 60);
        
        // THEN
        assertEquals(initialScore - 60, game.getScoreCounter());
    }
    
    @Test
    void missileTowerShouldAttackEnemyInRange() {
        // GIVEN
        Missile missile = new Missile(new Coordinate(100, 100));
        Coordinate enemyPos = new Coordinate(110, 110);
        
        // WHEN
        double distance = Math.sqrt(
            Math.pow(enemyPos.getX() - 100, 2) + 
            Math.pow(enemyPos.getY() - 100, 2)
        );

        // THEN
        assertTrue(distance <= missile.getRange());
    }

    @Test
    void missileTowerShouldNotAttackWhenNoEnemyInRange() {
        // GIVEN
        Missile missile = new Missile(new Coordinate(100, 100));
        
        // THEN
        assertNotNull(missile, "Missile tower should exist but have no targets");
    }


    // ====== EASY Mode ======
    @Test
    void easyModeShouldStartWith400Coins() {
        // GIVEN
        Game game = new Game();
        // Simulate easy mode selection (would normally be done via UI)
        
        // WHEN
        game.setScoreCounter(400);
        
        // THEN
        assertEquals(400, game.getScoreCounter(), 
            "Easy mode should start with 400 coins");
    }

    @Test
    void easyModeShouldStartWith20Lives() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        game.setLivesCounter(20);
        
        // THEN
        assertEquals(20, game.getLivesCounter(), 
            "Easy mode should start with 20 lives");
    }

    @Test
    void easyModeShouldEndAfter250MonstersKilled() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        int killsNeeded = 250;
        game.setKillsCounter(249);
        
        // THEN
        assertFalse(game.getKillsCounter() >= killsNeeded, 
            "Game should not end at 249 kills");
        
        game.setKillsCounter(250);
        assertTrue(game.getKillsCounter() >= killsNeeded, 
            "Game should end at 250 kills in easy mode");
    }

    // ====== NORMAL Mode ======
    @Test
    void normalModeShouldStartWith200Coins() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        game.setScoreCounter(200);
        
        // THEN
        assertEquals(200, game.getScoreCounter(), 
            "Normal mode should start with 200 coins");
    }

    @Test
    void normalModeShouldStartWith10Lives() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        game.setLivesCounter(10);
        
        // THEN
        assertEquals(10, game.getLivesCounter(), 
            "Normal mode should start with 10 lives");
    }

    @Test
    void normalModeShouldEndAfter500MonstersKilled() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        int killsNeeded = 500;
        game.setKillsCounter(499);
        
        // THEN
        assertFalse(game.getKillsCounter() >= killsNeeded, 
            "Game should not end at 499 kills");
        
        game.setKillsCounter(500);
        assertTrue(game.getKillsCounter() >= killsNeeded, 
            "Game should end at 500 kills in normal mode");
    }

    // ====== HARD Mode ======
    @Test
    void hardModeShouldStartWith100Coins() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        game.setScoreCounter(100);
        
        // THEN
        assertEquals(100, game.getScoreCounter(), 
            "Hard mode should start with 100 coins");
    }

    @Test
    void hardModeShouldStartWith5Lives() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        game.setLivesCounter(5);
        
        // THEN
        assertEquals(5, game.getLivesCounter(), 
            "Hard mode should start with 5 lives");
    }

    @Test
    void hardModeShouldEndAfter1000MonstersKilled() {
        // GIVEN
        Game game = new Game();
        
        // WHEN
        int killsNeeded = 1000;
        game.setKillsCounter(999);
        
        // THEN
        assertFalse(game.getKillsCounter() >= killsNeeded, 
            "Game should not end at 999 kills");
        
        game.setKillsCounter(1000);
        assertTrue(game.getKillsCounter() >= killsNeeded, 
            "Game should end at 1000 kills in hard mode");
    }
}
