# Luke User Guide

<!-- Update the title above to match the actual product name -->

Luke.java is a command-line task manager chatbot designed to help users organise and track todos (tasks), deadlines, and events efficiently. 

It supports persistent storage, keyword searching, and date/time management using simple text commands.

Luke supports:
- Todos
- Deadlines
- Events
- Keyword search
- Date & time parsing
- Persistent storage

No GUI required — fast keyboard workflow.
---

---

## Quick Start

1. Ensure Java 17 is installed.
2. Download `Luke.jar`.
3. Open terminal in the jar folder.
4. Run: `java -jar ip.jar`

Luke.java will create/save your tasks in: `data/luke_list.txt` (relative to where you run the jar).

## Starting Interface

You should see ascii art format of the name "LUKE", and following responses.

```
________________________________________________________
| |       | |  | |  | | / /   ______
| |       | |  | |  | |/ /    | |____
| |       | |  | |  |   /     |  ____|
| |       | |  | |  |  <      | |____
| |       | |  | |  |   \     | |____
| |____   | |__| |  | |\ \    | |____
|______|   \____/   |_| \_\   |______|
________________________________________________________
Hello! I'm Luke
What can I do for you?
________________________________________________________``

```
## Features

### 1) Add a todo

Adds a todo task.

**Command:** `todo DESCRIPTION`

Example:
- `todo read book`

**Sample Output:**

    ________________________________________________________
     Got it. I've added this task: 
       [T][ ] read book
     Now you have 1 tasks in the list
    ________________________________________________________

---

### 2) Add a deadline (with date & time)

Adds a deadline task with a required `/by`.

**Command:** `deadline DESCRIPTION /by yyyy-MM-dd HHmm`

Example:
- `deadline return book /by 2026-02-28 1800`

Luke displays deadlines in a friendly format, e.g.:
- `(by: Feb 28 2026, 18:00)`

**Sample Output:**

```
    ____________________________________________________
     Got it. I've added this task: 
       [D][ ] return book (by: Feb 28 2026, 18:00)
     Now you have 13 tasks in the list
    ____________________________________________________
```

---

### 3) Add an event (with start/end date & time)

Adds an event task with required `/from` and `/to`.

**Command:** `event DESCRIPTION /from yyyy-MM-dd HHmm /to yyyy-MM-dd HHmm`

Example:
- `event project meeting /from 2026-02-25 1000 /to 2026-02-25 1200`

Luke displays events like:
- `(from: Feb 25 2026, 10:00 to: Feb 25 2026, 12:00)`

**Sample Output:** 

```
 ________________________________________________________
     Got it. I've added this task: 
       [E][ ] project meeting (from: Feb 25 2026, 10:00 to: Feb 25 2026, 12:00)
     Now you have 3 tasks in the list
 ________________________________________________________
```


---

### 4) List tasks

Shows all tasks in your list.

**Command:** `list`

Sample Output:

    ________________________________________________________
     Here are the tasks in your list:
     1. [T][ ] read book
     2. [D][ ] return book (by: Feb 28 2026, 18:00)
     3. [E][ ] project meeting (from: Feb 25 2026, 10:00 to: Feb 25 2026, 12:00)
    ________________________________________________________


---

### 5) Mark a task as done

Marks the task at the given index.

**Command:** `mark INDEX`

Example:
- `mark 2`

**Sample Output:**

    ________________________________________________________
     Nice! I've marked this task as done:
       [D][X] return book (by: Feb 28 2026, 18:00)
    ________________________________________________________

---

### 6) Unmark a task

Marks the task as not done.

**Command:** `unmark INDEX`

Example:
- `unmark 2`

**Sample Output:**

    ________________________________________________________
     OK! I've marked this task as not done yet:
       [D][ ] return book (by: Feb 28 2026, 18:00)
    ________________________________________________________


---

### 7) Delete a task

Deletes the task at the given index.

**Command:** `delete INDEX`

Example:
- `delete 3`

**Sample Output:**

    ________________________________________________________
     Noted. I've removed this task:
       [E][ ] project meeting (from: Feb 25 2026, 10:00 to: Feb 25 2026, 12:00)
     Now you have 2 tasks in the list
    ________________________________________________________





---

### 8) Find tasks by keyword

Shows tasks whose description contains the keyword.

**Command:** `find KEYWORD`

Example:
- `find book`

**Sample Output:**

    ________________________________________________________
     Here are the matching tasks in your list:
     1.[T][ ] read book
     2.[D][ ] return book (by: Feb 28 2026, 18:00)
    ________________________________________________________


---

### 9) Exit Luke

Exits the program.

**Command:** `bye`

**Sample Output:**

    ________________________________________________________
     Bye. Hope to see you again soon!
    ________________________________________________________


---

## Data file

Luke saves tasks in:
- `data/luke_list.txt`

Notes:
- If the file/folder doesn’t exist, Luke will create it.
- If you run the jar in a different folder, Luke will create a new `data/` folder there (this is expected).

---

## Error Handling

Luke provides helpful messages when commands are entered incorrectly.  
This helps users recover quickly from common mistakes.

### Missing Arguments


**Example 1:** Some commands require additional parameters

`deadline submit report`

Expected behaviour:

    ________________________________________________________
      OOPS!!! Please use the format: deadline <description> /by <time>.
    ________________________________________________________

**Example 2:** delete/mark/unmark the invalid number

`delete 100`

Expected behaviour:

    ________________________________________________________
      OOPS!!! Task number is invalid here. Please check again
    ________________________________________________________

**Example 3:** Wrong Date and Time Format

`deadline homework /by tomorrow`

Expected behaviour: 

    ________________________________________________________
      OOPS!!! Invalid date/time.
       Use: yyyy-MM-dd HHmm (e.g., 2019-10-15 1800)
    ________________________________________________________

**Example 4:** Invalid Command (CASE-SENSITIVE)

`LIST`

Expected behaviour: 

    ________________________________________________________
      OOPS!!! I'm sorry, but I don't know what that means :-(
    ________________________________________________________

___
## Command summary

- `todo DESCRIPTION`
- `deadline DESCRIPTION /by yyyy-MM-dd HHmm`
- `event DESCRIPTION /from yyyy-MM-dd HHmm /to yyyy-MM-dd HHmm`
- `list`
- `mark INDEX`
- `unmark INDEX`
- `delete INDEX`
- `find KEYWORD`
- `bye`


