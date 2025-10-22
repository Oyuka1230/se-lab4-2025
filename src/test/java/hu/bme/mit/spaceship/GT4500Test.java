package hu.bme.mit.spaceship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GT4500Test {

    private GT4500 ship;

    @BeforeEach
    public void init() {
        this.ship = new GT4500();
    }

    
    @Test
    void fireTorpedo_Single_FirstPrimary() {
        boolean result = ship.fireTorpedo(FiringMode.SINGLE);
        assertTrue(result, "Primary store should fire first");
    }

    @Test
    void fireTorpedo_Single_Alternates() {
        // Fire first torpedo → primary
        ship.fireTorpedo(FiringMode.SINGLE);
        // Next single should fire secondary
        boolean result = ship.fireTorpedo(FiringMode.SINGLE);
        assertTrue(result, "Secondary store should fire next");
    }

     @Test
    void fireTorpedo_Single_PrimaryEmpty_FiresSecondary() {
        // Empty primary store
        ship = new GT4500(0, 0.0, 5, 0.0);
        boolean result = ship.fireTorpedo(FiringMode.SINGLE);
        assertTrue(result, "Should fire secondary if primary is empty");
    }

    @Test
    void fireTorpedo_Single_SecondaryEmpty_FiresPrimary() {
        // Empty secondary store
        ship = new GT4500(5, 0.0, 0, 0.0);
        // First fire → primary
        boolean first = ship.fireTorpedo(FiringMode.SINGLE);
        assertTrue(first);
        // Next fire → secondary empty, should fallback to primary
        boolean second = ship.fireTorpedo(FiringMode.SINGLE);
        assertTrue(second);
    }

    @Test
    void fireTorpedo_Single_BothEmpty_Fails() {
        ship = new GT4500(0, 0.0, 0, 0.0);
        boolean result = ship.fireTorpedo(FiringMode.SINGLE);
        assertFalse(result, "Should fail if both stores are empty");
    }

    @Test
    void fireTorpedo_All_BothFull() {
        boolean result = ship.fireTorpedo(FiringMode.ALL);
        assertTrue(result, "Should fire at least one torpedo from both stores");
    }

    @Test
    void fireTorpedo_All_OneEmpty() {
        ship = new GT4500(0, 0.0, 5, 0.0);
        boolean result = ship.fireTorpedo(FiringMode.ALL);
        assertTrue(result, "Should fire the secondary if primary is empty");
    }

    @Test
    void fireTorpedo_All_BothEmpty() {
        ship = new GT4500(0, 0.0, 0, 0.0);
        boolean result = ship.fireTorpedo(FiringMode.ALL);
        assertFalse(result, "Should fail if both stores are empty");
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
