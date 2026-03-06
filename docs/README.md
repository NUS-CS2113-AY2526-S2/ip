# Mexicola User Guide

Mexicola is a **command-line chatbot** that helps you manage your tasks quickly and efficiently. It supports todos, deadlines, and events — all saved automatically so nothing is lost between sessions.

---

## Quick Start

1. Ensure you have **Java 17** or above installed.
2. Download the latest `mexicola.jar` from the [releases page](https://github.com/KrishnaBajaj1506/ip/releases).
3. Open a terminal in the folder containing the jar and run:
   ```
   java -jar mexicola.jar
   ```
4. Type a command and press **Enter**. Try `list` to start.

---

## Features

### Add a Todo — `todo`

Adds a task with no date attached.

**Format:** `todo DESCRIPTION`

**Example:**
```
todo read book
```
```
____________________________________________________________
 Got it. I've added this task:
   [T][ ] read book
 Now you have 1 tasks in the list.
____________________________________________________________
```

---

### Add a Deadline — `deadline`

Adds a task that must be done by a specific date and time.

**Format:** `deadline DESCRIPTION /by yyyy-MM-dd HHmm`

> Date must be in `yyyy-MM-dd HHmm` format (24-hour time).

**Example:**
```
deadline return book /by 2019-12-02 1800
```
```
____________________________________________________________
 Got it. I've added this task:
   [D][ ] return book (by: Dec 02 2019, 6:00PM)
 Now you have 2 tasks in the list.
____________________________________________________________
```

---

### Add an Event — `event`

Adds a task that takes place over a time range.

**Format:** `event DESCRIPTION /from START /to END`

**Example:**
```
event team meeting /from Mon 2pm /to Mon 4pm
```
```
____________________________________________________________
 Got it. I've added this task:
   [E][ ] team meeting (from: Mon 2pm to: Mon 4pm)
 Now you have 3 tasks in the list.
____________________________________________________________
```

---

### List All Tasks — `list`

Displays all tasks currently in your list.

**Format:** `list`

**Example:**
```
____________________________________________________________
 Here are the tasks in your list:
 1.[T][ ] read book
 2.[D][ ] return book (by: Dec 02 2019, 6:00PM)
 3.[E][ ] team meeting (from: Mon 2pm to: Mon 4pm)
____________________________________________________________
```

---

### Mark a Task as Done — `mark`

Marks the task at the given index as completed.

**Format:** `mark INDEX`

**Example:** `mark 1`
```
____________________________________________________________
 Nice! I've marked this task as done:
   [T][X] read book
____________________________________________________________
```

---

### Unmark a Task — `unmark`

Marks the task at the given index as not done.

**Format:** `unmark INDEX`

**Example:** `unmark 1`
```
____________________________________________________________
 OK, I've marked this task as not done yet:
   [T][ ] read book
____________________________________________________________
```

---

### Find Tasks — `find`

Searches for tasks whose descriptions contain the given keyword (case-insensitive).

**Format:** `find KEYWORD`

**Example:** `find book`
```
____________________________________________________________
 Here are the matching tasks in your list:
 1.[T][ ] read book
 2.[D][ ] return book (by: Dec 02 2019, 6:00PM)
____________________________________________________________
```

---

### Delete a Task — `delete`

Removes the task at the given index from the list.

**Format:** `delete INDEX`

**Example:** `delete 2`
```
____________________________________________________________
 Noted. I've removed this task:
   [D][ ] return book (by: Dec 02 2019, 6:00PM)
 Now you have 2 tasks in the list.
____________________________________________________________
```

---

### Exit — `bye`

Exits the chatbot. All tasks are saved automatically.

**Format:** `bye`

---

## Task Types at a Glance

| Symbol | Type | Description |
|---|---|---|
| `[T]` | Todo | A task with no date |
| `[D]` | Deadline | A task due by a specific date/time |
| `[E]` | Event | A task with a start and end time |
| `[X]` | Done | Shown in status position when task is complete |
| `[ ]` | Not done | Shown in status position when task is incomplete |

---

## Data Storage

Tasks are saved automatically to `./data/mexicola.txt` after every command. The file is created automatically — you do not need to create it yourself. Do **not** edit the file manually as it may cause data loss.

---

## Command Summary

| Command | Format |
|---|---|
| Todo | `todo DESCRIPTION` |
| Deadline | `deadline DESCRIPTION /by yyyy-MM-dd HHmm` |
| Event | `event DESCRIPTION /from START /to END` |
| List | `list` |
| Mark | `mark INDEX` |
| Unmark | `unmark INDEX` |
| Find | `find KEYWORD` |
| Delete | `delete INDEX` |
| Exit | `bye` |