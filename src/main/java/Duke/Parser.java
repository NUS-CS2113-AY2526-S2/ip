package Duke;

/**
 * Parses user input strings and converts them into Task objects.
 *
 * This class contains helper methods that interpret user commands
 * and create the appropriate task types such as Todo, Deadline, or Event.
 */
public class Parser {

    /**
     * Parses a todo command and creates a Todo task.
     *
     * @param input full user command containing the todo description
     * @return a Todo task with the given description
     */

    public static Task parseTodo(String input) {
        return new Todo(input.substring(5).trim());
    }

    /**
     * Parses a deadline command and creates a Deadline task.
     *
     * @param input full user command containing description and deadline
     * @return a Deadline task
     * @throws DuDuException if the command does not contain a /by field
     */

    public static Task parseDeadline(String input) {
        String[] parts = input.substring(9).split(" /by ");
        if (parts.length < 2) {
            throw new DuDuException("Deadline must include /by.");
        }
        return new Deadline(parts[0], parts[1]);
    }

    /**
     * Parses an event command and creates an Event task.
     *
     * @param input full user command containing description, start time, and end time
     * @return an Event task
     * @throws DuDuException if the command does not contain /from and /to fields
     */
    public static Task parseEvent(String input){
        String[] parts = input.substring(6).split(" /from | /to ");
        if (parts.length < 3) {
            throw new DuDuException("Event must include /from and /to.");
        }
        return new Event(parts[0], parts[1], parts[2]);
    }

}