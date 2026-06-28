import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class AfficheManagerTest {

    @Test
    @DisplayName ("Создание менеджера с лимитом по умолчанию")
    public void testDefaultConstructor() {
        AfficheManager manager = new AfficheManager();
        assertEquals(5, manager.getLimit());
        assertEquals(0, manager.findAll().length);
    }

    @Test
    @DisplayName ("Создание менеджера с кастомным лимитом")
    public void testCustomLimitConstructor() {
        AfficheManager manager = new AfficheManager(3);
        assertEquals(3, manager.getLimit());
    }

    @Test
    @DisplayName ("Добавление одного фильма")
    public void testAddOneMovie() {
        AfficheManager manager = new AfficheManager();
        Movie movie = new Movie("Бладшот");
        manager.add(movie);

        Movie[] result = manager.findAll();
        assertEquals(1, result.length);
        assertEquals("Бладшот", result[0].getTitle());
    }

    @Test
    @DisplayName ("Добавление нескольких фильмов")
    public void testAddMultipleMovies() {
        AfficheManager manager = new AfficheManager();
        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));
        manager.add(new Movie("Отель Белград"));

        Movie[] result = manager.findAll();
        assertEquals(3, result.length);
        assertEquals("Бладшот", result[0].getTitle());
        assertEquals("Вперёд", result[1].getTitle());
        assertEquals("Отель Белград", result[2].getTitle());
    }

    @Test
    @DisplayName ("findLast с количеством фильмов меньше лимита")
    public void testFindLastLessThanLimit() {
        AfficheManager manager = new AfficheManager();
        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));

        Movie[] result = manager.findLast();
        assertEquals(2, result.length);
        assertEquals("Вперёд", result[0].getTitle());
        assertEquals("Бладшот", result[1].getTitle());
    }

    @Test
    @DisplayName ("findLast с количеством фильмов равным лимиту")
    public void testFindLastEqualToLimit() {
        AfficheManager manager = new AfficheManager(3);
        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));
        manager.add(new Movie("Отель Белград"));

        Movie[] result = manager.findLast();
        assertEquals(3, result.length);
        assertEquals("Отель Белград", result[0].getTitle());
        assertEquals("Вперёд", result[1].getTitle());
        assertEquals("Бладшот", result[2].getTitle());
    }

    @Test
    @DisplayName ("findLast с количеством фильмов больше лимита")
    public void testFindLastMoreThanLimit() {
        AfficheManager manager = new AfficheManager(3);
        manager.add(new Movie("Бладшот"));
        manager.add(new Movie("Вперёд"));
        manager.add(new Movie("Отель Белград"));
        manager.add(new Movie("Джентльмены"));
        manager.add(new Movie("Человек-невидимка"));

        Movie[] result = manager.findLast();
        assertEquals(3, result.length);
        assertEquals("Человек-невидимка", result[0].getTitle());
        assertEquals("Джентльмены", result[1].getTitle());
        assertEquals("Отель Белград", result[2].getTitle());
    }

    @Test
    @DisplayName ("findLast с пустым менеджером")
    public void testFindLastEmptyManager() {
        AfficheManager manager = new AfficheManager();
        Movie[] result = manager.findLast();
        assertEquals(0, result.length);
    }
}
