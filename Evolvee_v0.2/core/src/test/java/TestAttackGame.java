import java.lang.reflect.Method;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import io.github.some_example_name.Modules.MiniGames.AttackGame;
import io.github.some_example_name.Modules.MiniGames.MiniGame;

public class TestAttackGame {

    @Test
    // controlla che il nome della classe sia corretto (può essere utile ma non in un progetto così piccolo...)
    // fonte sintassi: getSimpleName -> https://docs.oracle.com/javase/8/docs/api/java/lang/
    public void attackGameClassNameIsCorrect() {
        String expected = "AttackGame";
        String actual = AttackGame.class.getSimpleName();
        
        assertEquals(expected, actual);
    }

    @Test
    // controlla che AttackGame estenda MiniGame (poco utile in questo caso)
    // fonte sintassi: getSuperclass -> https://docs.oracle.com/javase/8/docs/api/java/lang/
    public void attackGameExtendsMiniGame() {
        Class<?> expected = MiniGame.class;
        Class<?> actual = AttackGame.class.getSuperclass();

        assertEquals(expected, actual);
    }

    @Test
    // controlla che sia presente il metodo reset (non molto elegante, ma un test semplice e funzionante) (consigliato da ChatGPT)
    // fonte sintassi: getDeclaredMethods -> https://docs.oracle.com/javase/8/docs/api/java/lang/
    public void attackGameHasResetMethod() {
        boolean expected = true;
        // falso finché non trovo il metodo reset
        boolean actual = false;

        for (Method method : AttackGame.class.getDeclaredMethods()) {
            //se il nome del metodo è reset, allora 1. actual diventa vero 2. esco dal ciclo per renderlo più efficiente
            if ("reset".equals(method.getName())) {
                actual = true;
                break;
            }
        }

        assertEquals(expected, actual);
    }
}
