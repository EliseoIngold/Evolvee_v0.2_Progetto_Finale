import java.lang.reflect.Method;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import io.github.some_example_name.Modules.MiniGames.AttackGame;
import io.github.some_example_name.Modules.MiniGames.MiniGame;

public class TestAttackGame {

    @Test
    public void attackGameClassNameIsCorrect() {
        String expected = "AttackGame";
        String actual = AttackGame.class.getSimpleName();
        assertEquals(expected, actual);
    }

    @Test
    public void attackGameExtendsMiniGame() {
        Class<?> expected = MiniGame.class;
        Class<?> actual = AttackGame.class.getSuperclass();
        assertEquals(expected, actual);
    }

    @Test
    public void attackGameHasResetMethod() {
        boolean expected = true;
        boolean actual = false;

        for (Method method : AttackGame.class.getDeclaredMethods()) {
            if ("reset".equals(method.getName())) {
                actual = true;
                break;
            }
        }

        assertEquals(expected, actual);
    }
}
