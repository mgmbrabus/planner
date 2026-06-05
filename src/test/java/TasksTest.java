import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TasksTest {

    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение Нетобанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }
    @Test
    public void shouldMatchSimpleTask() {
        SimpleTask task = new SimpleTask(1, "Позвонить родителям");

        Assertions.assertTrue(task.matches("родителям"));
    }
    @Test
    public void shouldMatchEpic() {
        Epic epic = new Epic(
                2,
                new String[]{"Молоко", "Яйца", "Хлеб"}
        );

        Assertions.assertTrue(epic.matches("Хлеб"));
    }
    @Test
    public void shouldMatchMeeting() {
        Meeting meeting = new Meeting(
                3,
                "Выкатка версии",
                "Нетобанк",
                "Завтра"
        );

        Assertions.assertTrue(meeting.matches("Нетобанк"));
    }
    @Test
    public void shouldSearchTasks() {
        Todos todos = new Todos();

        SimpleTask simpleTask = new SimpleTask(
                1,
                "Позвонить родителям"
        );

        Epic epic = new Epic(
                2,
                new String[]{"Молоко", "Хлеб"}
        );

        Meeting meeting = new Meeting(
                3,
                "Выкатка версии",
                "Нетобанк",
                "Завтра"
        );

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {epic};

        Task[] actual = todos.search("Хлеб");

        Assertions.assertArrayEquals(expected, actual);
    }
    @Test
    public void shouldFindSeveralTasks() {
        Todos todos = new Todos();

        SimpleTask simpleTask = new SimpleTask(
                1,
                "Купить Хлеб"
        );

        Epic epic = new Epic(
                2,
                new String[]{"Молоко", "Хлеб"}
        );

        Meeting meeting = new Meeting(
                3,
                "Выкатка версии",
                "Нетобанк",
                "Завтра"
        );

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic};
        Task[] actual = todos.search("Хлеб");

        Assertions.assertArrayEquals(expected, actual);
    }
    @Test
    public void shouldFindNoTasks() {
        Todos todos = new Todos();

        SimpleTask simpleTask = new SimpleTask(
                1,
                "Позвонить родителям"
        );

        Epic epic = new Epic(
                2,
                new String[]{"Молоко", "Яйца"}
        );

        Meeting meeting = new Meeting(
                3,
                "Выкатка версии",
                "Нетобанк",
                "Завтра"
        );

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {};
        Task[] actual = todos.search("Автомобиль");

        Assertions.assertArrayEquals(expected, actual);
    }
}