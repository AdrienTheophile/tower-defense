package com.example.game;

import java.util.List;

public class Missile extends Tower {

    private int interactDistance = GameConstants.MISSILE_RANGE;

    /**
     * Constructor
     */
    public Missile(Coordinate pos)
    {
        ImageLoader loader = ImageLoader.getLoader();
        this.tower = loader.getImage("missile.png");
        this.position = pos;
        this.anchorX = -60;
		this.anchorY = -60;
    }
    
    /**
     * Get the range of this missile tower.
     * @return the interaction distance
     */
    public int getRange() {
        return interactDistance;
    }

    void interact(Game game, double deltaTime) {
        // tracks time that effect has existed
		timeSinceLastFire += deltaTime;
		
		// if time less than 1 seconds, don't interact
		if(timeSinceLastFire < 1)
			return;
		
		List<Enemy> enemies = game.enemies; // new list of enemies
		
		// Gives position of an enemy in enemy list
		for(Enemy e: enemies)
		{	
			
			// holds position of enemy
			Coordinate enemyPos = e.getPosition().getCoordinate();

			// Compute distance of enemy to tower
			double dx, dy, dist;	// change in x, y, and total distance
			
			// calculates change in x and y position 
			dx = enemyPos.x - position.x; // x position of enemy - tower
			dy = enemyPos.y - position.y; // y position of enemy - tower
		
			// use Pythagorean theorem to calculate distance
			dist = Math.sqrt((dx*dx) + (dy*dy));
			
			// holds position of effect
			Coordinate pos = new Coordinate(position.x, position.y);	
			
			// if enemy is in range, fire salt
			if(dist < interactDistance) {	
                MissileExplosion mExplosion = new MissileExplosion(pos, enemyPos);
                game.effects.add(mExplosion);
                timeSinceLastFire = 0;
                return;
			}	
		} 
	}	
    
}
