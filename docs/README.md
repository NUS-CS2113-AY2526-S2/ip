# DuDu User Guide

## Overview

DuDu is a command-line chatbot that helps users manage tasks. It allows users to keep track of todos, deadlines, and events from the terminal. Users interact with DuDu by typing commands, and the chatbot responds with the relevant information.

DuDu stores tasks in a local file so that tasks remain available even after restarting the program.

---

## Getting Started

1. Run the program.
2. DuDu will display a welcome message.
3. Enter commands to manage your tasks.

Example:

```
Hello! I'm Duke.DuDu
What can I do for you?
```

Commands are typed directly into the console.

---

## Features

### Adding a Todo

Adds a simple task without a date.

**Format**

```
todo DESCRIPTION
```

**Example**

```
todo read book
```

**Expected output**

```
Got it. I've added this task:
  [T][ ] read book
Now you have 1 tasks in the list.
```

---

### Adding a Deadline

Adds a task that must be completed before a specified time.

**Format**

```
deadline DESCRIPTION /by DATE
```

**Example**

```
deadline return book /by Sunday
```

**Expected output**

```
Got it. I've added this task:
  [D][ ] return book (by: Sunday)
Now you have 2 tasks in the list.
```

---

### Adding an Event

Adds a task that occurs during a specific time period.

**Format**

```
event DESCRIPTION /from START /to END
```

**Example**

```
event project meeting /from Monday /to Tuesday
```

**Expected output**

```
Got it. I've added this task:
  [E][ ] project meeting (from: Monday to: Tuesday)
Now you have 3 tasks in the list.
```

---

### Listing Tasks

Displays all tasks currently stored.

**Format**

```
list
```

**Example output**

```
Here are the tasks in your list:
1.[T][ ] read book
2.[D][ ] return book (by: Sunday)
3.[E][ ] project meeting (from: Monday to: Tuesday)
```

---

### Marking a Task as Done

Marks a task as completed.

**Format**

```
mark INDEX
```

**Example**

```
mark 1
```

**Expected output**

```
Nice! I've marked this task as done:
  [T][X] read book
```

---

### Unmarking a Task

Marks a task as not done.

**Format**

```
unmark INDEX
```

**Example**

```
unmark 1
```

**Expected output**

```
OK, I've marked this task as not done yet:
  [T][ ] read book
```

---

### Deleting a Task

Removes a task from the list.

**Format**

```
delete INDEX
```

**Example**

```
delete 2
```

**Expected output**

```
Noted. I've removed this task:
  [D][ ] return book (by: Sunday)
Now you have 2 tasks in the list.
```

---

### Finding Tasks

Searches for tasks containing a specific keyword.

**Format**

```
find KEYWORD
```

**Example**

```
find book
```

**Expected output**

```
Here are the matching tasks in your list:
1.[T][ ] read book
2.[D][ ] return book (by: Sunday)
```

If no tasks match the keyword:

```
No matching tasks found.
```

---

### Exiting the Program

Closes the chatbot.

**Format**

```
bye
```

**Expected output**

```
Bye. Hope to see you again soon!
```

---

## Command Summary

| Command | Description |
|--------|-------------|
| `todo DESCRIPTION` | Adds a todo task |
| `deadline DESCRIPTION /by DATE` | Adds a deadline task |
| `event DESCRIPTION /from START /to END` | Adds an event task |
| `list` | Shows all tasks |
| `mark INDEX` | Marks a task as done |
| `unmark INDEX` | Marks a task as not done |
| `delete INDEX` | Deletes a task |
| `find KEYWORD` | Searches for tasks |
| `bye` | Exits the program |

---

## Notes

- Task numbering starts from **1**.
- Commands should follow the formats shown above.
- Tasks are saved automatically after any change.

---

## Data Storage

Tasks are saved in a file located at:

```
data/duke.txt
```

The file is created automatically if it does not exist.