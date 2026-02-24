package seedu.luke.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import seedu.luke.exception.LukeException;
import seedu.luke.parser.DateTimeUtil;
import seedu.luke.task.Deadline;
import seedu.luke.task.Event;
import seedu.luke.task.Task;
import seedu.luke.task.TaskList;
import seedu.luke.task.Todo;

public class Storage {
    private final Path filePath;

    public Storage(Path filePath) {
        this.filePath = filePath;
    }

    public ArrayList<Task> load() {
        ArrayList<Task> tasks = new ArrayList<>();

        if (!Files.exists(filePath)) {
            return tasks;
        }

        try {
            List<String> lines = Files.readAllLines(filePath);
            for (String line : lines) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(" \\| ");

                String type = parts[0].trim();
                boolean done = parts[1].trim().equals("1");

                Task task = null;

                switch (type) {
                case "T":
                    if (parts.length == 3) {
                        task = new Todo(parts[2]);
                    }
                    break;
                case "D":
                    if (parts.length == 4) {
                        String desc = parts[2].trim();
                        String byString = parts[3].trim(); // e.g. "2019-10-15 1800"

                        try {
                            LocalDateTime by = DateTimeUtil.parseDeadlineDateTime(byString);
                            task = new Deadline(desc, by);
                        } catch (LukeException e) {
                            task = null;
                        }
                    }
                    break;
                case "E":
                    if (parts.length == 5) {
                        String desc = parts[2].trim();
                        String fromString = parts[3].trim();
                        String toString = parts[4].trim(); 

                        try {
                            LocalDateTime from = DateTimeUtil.parseDeadlineDateTime(fromString);
                            LocalDateTime to = DateTimeUtil.parseDeadlineDateTime(toString);

                            if (to.isBefore(from)) {
                                task = null;
                            } else {
                                task = new Event(desc, from, to);
                            }
                        } catch (LukeException e) {
                            task = null;
                        }
                    }
                    break;
                default:
                    break;
                }

                if (task == null) {
                    continue;
                }

                if (done) {
                    task.markDone();
                }

                tasks.add(task);
            }
        } catch (IOException e) {
            return new ArrayList<>();
        }

        return tasks;
    }

    public String encode(Task t) {
        String done = t.isDone() ? "1" : "0";

        if (t instanceof Todo) {
            return "T | " + done + " | " + t.getDescription();
        } else if (t instanceof Deadline d) {
            return "D | " + done + " | " + d.getDescription() + " | " + d.getByForStorage();
        } else {
            Event e = (Event) t;
            return "E | " + done + " | " + e.getDescription() + " | " + e.getFromForStorage() + " | "
                    + e.getToForStorage();
        }
    }

    public void save(TaskList tasks) throws IOException {
        Files.createDirectories(filePath.getParent());

        ArrayList<String> lines = new ArrayList<>();
        for (Task t : tasks.asList()) {
            lines.add(encode(t));
        }

        Files.write(filePath, lines);
    }
}