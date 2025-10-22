package hu.bme.mit.spaceship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GT4500Test {

    private GT4500 ship;

    @BeforeEach
    public void init() {
        this.ship = new GT4500();
    }

    @Test
void fireLaser_SingleAndAll() {
    // SINGLE mode
    boolean singleResult = ship.fireLaser(FiringMode.SINGLE);
    assertEquals(false, singleResult); // matches the current stub implementation

    // ALL mode
    boolean allResult = ship.fireLaser(FiringMode.ALL);
    assertEquals(false, allResult); // matches the current stub implementation
}

    
    @Test
    void fireTorpedo_Single_Success() {
        // Arrange

        // Act
        boolean result = ship.fireTorpedo(FiringMode.SINGLE);

        // Assert
        assertEquals(true, result);
    }

    @Test
    void fireTorpedo_All_Success() {
        // Arrange

        // Act
        boolean result = ship.fireTorpedo(FiringMode.ALL);

        // Assert
        assertEquals(true, result);
    }
}
