package Duke;

public class Parser {

    public static Task parseTodo(String input) {
        return new Todo(input.substring(5).trim());
    }

    public static Task parseDeadline(String input) {
        String[] parts = input.substring(9).split(" /by ");
        if (parts.length < 2) {
            throw new DuDuException("Deadline must include /by.");
        }
        return new Deadline(parts[0], parts[1]);
    }

    public static Task parseEvent(String input){
        String[] parts = input.substring(6).split(" /from | /to ");
        if (parts.length < 3) {
            throw new DuDuException("Event must include /from and /to.");
        }
        return new Event(parts[0], parts[1], parts[2]);
    }

}