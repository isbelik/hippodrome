import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HippodromeTest {

    @Test
    public void should_ThrowIllegalArgumentException_When_ListParameterIsNullInConstructor() {
        List<Horse> horses = null;
        assertThrows(IllegalArgumentException.class, () -> new Hippodrome(horses));
    }

    @Test
    public void should_ThrowExceptionWithMessage_When_ListParameterIsNullInConstructor() {
        List<Horse> horses = null;
        String expectedMessage = "Horses cannot be null.";

        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Hippodrome(horses));
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void should_ThrowIllegalArgumentException_When_ListParameterIsEmptyInConstructor() {
        List<Horse> horses = new ArrayList<>();
        assertThrows(IllegalArgumentException.class, () -> new Hippodrome(horses));
    }

    @Test
    public void should_ThrowExceptionWithMessage_When_ListParameterIsEmptyInConstructor() {
        List<Horse> horses = new ArrayList<>();
        String expectedMessage = "Horses cannot be empty.";

        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Hippodrome(horses));
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void should_ReturnListOfHorsesInSameOrder_When_GetHorsesMethodCalled() {
        List<Horse> horses = new ArrayList<>();
        int expectedListSize = 30;

        for (int i = 0; i < 30; i++) {
            horses.add(new Horse("HorseName " + i, i, i));
        }

        Hippodrome hippodrome = new Hippodrome(horses);
        int actualListSize = hippodrome.getHorses().size();

        for (int i = 0; i < 30; i++) {
            String currentHorseName = "HorseName " + i;
            String actualHorseName = hippodrome.getHorses().get(i).getName();

            assertEquals(currentHorseName, actualHorseName);
        }

        assertEquals(expectedListSize, actualListSize);
    }

    @Test
    public void should_CallMoveMethodForEveryHorse_When_MoveMethodCalledInHippodrome() {
        List<Horse> horses = new ArrayList<>();

        for (int i = 0; i < 50; i++) {
            horses.add(Mockito.mock(Horse.class));
        }

        Hippodrome hippodrome = new Hippodrome(horses);
        hippodrome.move();

        for (Horse hors : horses) {
            Mockito.verify(hors, Mockito.times(1)).move();
        }
    }

    @Test
    public void should_ReturnHorseWithMaxDistanceValue_When_GetWinnerMethodCalledInHippodrome() {
        Hippodrome hippodrome = new Hippodrome(List.of(
           new Horse("Horse5", 2, 5),
           new Horse("Horse10", 2, 10),
           new Horse("Horse15", 2, 15)
        ));

        assertEquals("Horse15", hippodrome.getWinner().getName());
    }

}
