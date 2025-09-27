/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication18;

/**
 *
 * @author deemm
 */
// Prototype interface representing game levels
interface GameLevel extends Cloneable {
    void customize();
    GameLevel clone();
}

// Concrete class representing terrain
class Terrain implements GameLevel {
    private final String terrainType;
    private final int terrainDifficulty;

    public Terrain(String terrainType, int terrainDifficulty) {
        this.terrainType = terrainType;
        this.terrainDifficulty = terrainDifficulty;
    }

    @Override
    public void customize() {
        System.out.println("Customizing terrain: " + terrainType);
        System.out.println("Setting terrain difficulty: " + terrainDifficulty);
        // Additional customization logic for terrain
    }

    @Override
    public GameLevel clone() {
        return new Terrain(terrainType, terrainDifficulty);
    }
}

// Concrete class representing obstacles
class Obstacles implements GameLevel {
    private final String obstacleType;
    private final int obstacleCount;

    public Obstacles(String obstacleType, int obstacleCount) {
        this.obstacleType = obstacleType;
        this.obstacleCount = obstacleCount;
    }

    @Override
    public void customize() {
        System.out.println("Customizing obstacles: " + obstacleType);
        System.out.println("Setting obstacle count: " + obstacleCount);
        // Additional customization logic for obstacles
    }

    @Override
    public GameLevel clone() {
        return new Obstacles(obstacleType, obstacleCount);
    }
}

// Concrete class representing enemy placements
class EnemyPlacements implements GameLevel {
    private final String enemyType;
    private final int enemyCount;

    public EnemyPlacements(String enemyType, int enemyCount) {
        this.enemyType = enemyType;
        this.enemyCount = enemyCount;
    }

    @Override
    public void customize() {
        System.out.println("Customizing enemy placements: " + enemyType);
        System.out.println("Setting enemy count: " + enemyCount);
        // Additional customization logic for enemy placements
    }

    @Override
    public GameLevel clone() {
        return new EnemyPlacements(enemyType, enemyCount);
    }
}

// Client class for game level customization
public class LevelDesignTool {
    public static void main(String[] args) {
        // Create base objects for terrain, obstacles, and enemy placements
        GameLevel baseTerrain = new Terrain("Grassy Plains", 1);
        GameLevel baseObstacles = new Obstacles("Trees", 5);
        GameLevel baseEnemyPlacements = new EnemyPlacements("Goblins", 3);

        // Clone and customize game levels
        GameLevel level1Terrain = baseTerrain.clone();
        level1Terrain.customize();

        GameLevel level1Obstacles = baseObstacles.clone();
        level1Obstacles.customize();

        GameLevel level1EnemyPlacements = baseEnemyPlacements.clone();
        level1EnemyPlacements.customize();

        GameLevel level2Terrain = baseTerrain.clone();
        level2Terrain.customize();

        GameLevel level2Obstacles = baseObstacles.clone();
        level2Obstacles.customize();

        GameLevel level2EnemyPlacements = baseEnemyPlacements.clone();
        level2EnemyPlacements.customize();
    }
}
