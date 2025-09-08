import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class HorseTest {
    private final String name = "Pegasus";
    private final double speed = 2.5;
    private final double distance = 6.0;
    private Horse horse = new Horse(name, speed, distance);

    @Test
    public void should_ThrowIllegalArgumentException_When_NameParameterIsNullInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Horse(null, speed, distance));
    }

    @Test
    public void should_ThrowExceptionWithMessage_When_NameParameterIsNullInConstructor() {
        String expectedMessage = "Name cannot be null.";

        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(null, speed, distance));
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "      "})
    public void should_ThrowIllegalArgumentException_When_NameParameterIsEmptyOrWhitespaceInConstructor(String name) {
        assertThrows(IllegalArgumentException.class, () -> new Horse(name, speed, distance));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "      "})
    public void should_ThrowExceptionWithMessage_When_NameParameterIsEmptyOrWhitespaceInConstructor(String name) {
        String expectedMessage = "Name cannot be blank.";

        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, speed, distance));
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void should_ThrowIllegalArgumentException_When_SpeedParameterIsNegativeInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Horse(name, -speed, distance));
    }

    @Test
    public void should_ThrowExceptionWithMessage_When_SpeedParameterIsNegativeInConstructor() {
        String expectedMessage = "Speed cannot be negative.";

        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, -speed, distance));
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void should_ThrowIllegalArgumentException_When_DistanceParameterIsNegativeInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Horse(name, speed, -distance));
    }

    @Test
    public void should_ThrowExceptionWithMessage_When_DistanceParameterIsNegativeInConstructor() {
        String expectedMessage = "Distance cannot be negative.";

        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, speed, -distance));
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void should_ReturnCorrectName_When_CallGetNameMethod() {
        String currentName = horse.getName();

        assertEquals(name, currentName);
    }

    @Test
    public void should_ReturnCorrectSpeed_When_CallGetSpeedMethods() {
        double currentSpeed = horse.getSpeed();

        assertEquals(speed, currentSpeed);
    }

    @Test
    public void should_ReturnCorrectDistance_When_CallGetDistanceMethod() {
        double currentDistance = horse.getDistance();

        assertEquals(distance, currentDistance);
    }

    @Test
    public void should_ReturnZeroValueForDistanceParameter_When_ObjectCreatedByConstructorWithNameAndSpeedParameter() {
        double expectedDistance = 0;
        Horse horse = new Horse(name, speed);

        double currentDistance = horse.getDistance();

        assertEquals(expectedDistance, currentDistance);
    }

    @Test
    public void should_CallGetRandomDoubleMethodWithParameters02And09_When_MoveMethodCalled() {
        try (MockedStatic<Horse> mocked = Mockito.mockStatic(Horse.class)) {

            Horse horse = new Horse(name, speed, distance);
            horse.move();

            mocked.verify(() -> Horse.getRandomDouble(0.2, 0.9));
        }
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9})
    public void should_AssignValueToDistanceParameterByFormula_When_MoveMethodCalled(double randomValue) {
        double min = 0.2;
        double max = 0.9;
        Horse horse = new Horse(name, speed, distance);

        double expectedDistance = distance + speed * randomValue;

        try (MockedStatic<Horse> mocked = Mockito.mockStatic(Horse.class)) {
            mocked.when(() -> Horse.getRandomDouble(min, max)).thenReturn(randomValue);
            horse.move();
        }

        double actualDistance = horse.getDistance();
        assertEquals(expectedDistance, actualDistance);
    }

}
