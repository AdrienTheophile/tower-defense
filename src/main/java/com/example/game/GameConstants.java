package com.example.game;

/**
 * Constants used throughout the game.
 * Centralizes all magic numbers for easier maintenance.
 */
public class GameConstants {
    
    // Tower Pricing
    public static final int MISSILE_COST = 60;
    
    // Tower Range
    public static final int MISSILE_RANGE = 200;
    
    // Difficulty Settings - Easy Mode
    public static final int EASY_STARTING_COINS = 400;
    public static final int EASY_STARTING_LIVES = 20;
    public static final int EASY_KILLS_TO_WIN = 250;
    
    // Difficulty Settings - Normal Mode
    public static final int NORMAL_STARTING_COINS = 200;
    public static final int NORMAL_STARTING_LIVES = 10;
    public static final int NORMAL_KILLS_TO_WIN = 500;
    
    // Difficulty Settings - Hard Mode
    public static final int HARD_STARTING_COINS = 100;
    public static final int HARD_STARTING_LIVES = 5;
    public static final int HARD_KILLS_TO_WIN = 1000;
    
    // Prevent instantiation
    private GameConstants() {
        throw new AssertionError("Cannot instantiate constants class");
    }
}
