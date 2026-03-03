
---

# Speed User Guide

Speed is a command-line task management chatbot designed to help you keep track of your **todos**, **deadlines**, and **events** efficiently.

Speed runs in the terminal and responds to simple text commands.

---

# Quick Start

1. Ensure you have **JDK 17** installed.
2. Open the project in IntelliJ.
3. Run `Speed.main()` located in:

   ```
   src/main/java/speed/Speed.java
   ```
4. You should see the Speed welcome screen.

  ![img.png](img.png)

---

# Features

## Viewing Available Commands

**Command:**

```
help
```

Displays all supported commands and their formats.

Expected Output:

---

```
____________________________________________________________
Available commands:
1.list
2.todo <description>
3.deadline Format: deadline <description> /by <when>
4.event Format: event <description> /from <start time> /to <end time>
5.mark <Task number>
6.unmark <Task number>
7.delete <Task number>
8.find <keyword>
9.bye
____________________________________________________________

```

## Listing Tasks

**Command:**

```
list
```

Displays all tasks currently stored.

Tasks are numbered starting from **1**.

Example:

```
____________________________________________________________
Here are the tasks in your list bro:  
1.[D] [ ] return book (by: Friday)
2.[T] [X] Go to the gym
3.[E] [ ] career fair (from: Tuesday to: Friday)
____________________________________________________________
```

Legend:

* `[T]` = Todo
* `[D]` = Deadline
* `[E]` = Event
* `[X]` = Completed
* `[ ]` = Not completed

---

## Adding a Todo

**Format:**

```
todo <description>
```

Example:

```
todo read chapter 3
```

Expected Output:

```
____________________________________________________________
Gotcha, I've added this task:
[T] [ ] read chapter 3
Now you have 1 tasks in the list.
____________________________________________________________
```

If the description is missing:

```
____________________________________________________________
Hold up! You forgot to give a description of the todo!!
____________________________________________________________
```

---

## Adding a Deadline

**Format:**

```
deadline <description> /by <when>
```

Example:

```
deadline submit report /by 2026-03-05
```

Expected Output:

```
____________________________________________________________
Gotcha, I've added this task:
[D] [ ] submit report (by: 2026-03-05)
Now you have 2 tasks in the list.
____________________________________________________________
```

Important:

* The separator must be exactly `/by` (with spaces).

If the format is incorrect:

```
____________________________________________________________
Follow this format bro!
Format: deadline <description> /by <when>
____________________________________________________________
```

---

## Adding an Event

**Format:**

```
event <description> /from <start time> /to <end time>
```

Example:

```
event project meeting /from 2pm /to 4pm
```

Expected Output:

```
____________________________________________________________
Gotcha, I've added this task:
[E] [ ] project meeting (from: 2pm to: 4pm)
Now you have 3 tasks in the list.
____________________________________________________________
```

Important:

* The separators must be exactly `/from` and `/to` (with spaces).

If the format is incorrect:

```
____________________________________________________________
Follow this format bro!
Format: event <description> /from <start time> /to <end time>
____________________________________________________________
```

---

## Marking a Task

**Format:**

```
mark <task number>
```

Example:

```
mark 1
```

Expected Output:

```
____________________________________________________________
HELL YEAH! ANOTHER TASK DONE:
[D] [X] submit report (by: 2026-03-05)
____________________________________________________________
```

Possible errors:

If task number is missing:

```
____________________________________________________________
Please give me the task number as well bro.
____________________________________________________________
```

If not a number:

```
____________________________________________________________
That's not a task number bro. -_-
____________________________________________________________
```

If out of range:

```
____________________________________________________________
Invalid task number man. Type <list> to find the correct task number!
____________________________________________________________
```

---

## Unmarking a Task

**Format:**

```
unmark <task number>
```

Example:

```
unmark 1
```

Expected Output:

```
____________________________________________________________
Ok, still waiting on this one bro:
[D] [ ] submit report (by: 2026-03-05)
____________________________________________________________
```

---

## Deleting a Task

**Format:**

```
delete <task number>
```

Example:

```
delete 2
```

Expected Output:

```
____________________________________________________________
Gotchu bro! Deleting this task:
[T] [X] read chapter 3
Now you have 2 tasks in the list.
____________________________________________________________
```

---

## Finding Tasks

**Format:**

```
find <keyword>
```

Example:

```
find report
```

Expected Output:

```
____________________________________________________________
Here are the matching tasks in your list:
1.[D] [ ] submit report (by: 2026-03-05)
2.[T] [ ] read report summary
____________________________________________________________
```

If no matches found:

```
____________________________________________________________
No matches found!
____________________________________________________________
```

If keyword is missing:

```
____________________________________________________________
Give me a keyword of what you want me to find bro!
____________________________________________________________
```

---

## Exiting Speed

**Command:**

```
bye
```

Expected Output:

```
____________________________________________________________
PEACE OUT BROTHER! GREEN APPLE!!!
____________________________________________________________
```

---

# Notes

* Task numbers start from **1**.
* Commands are case-sensitive.
* Spacing around `/by`, `/from`, and `/to` must match the format exactly.
* Tasks are saved automatically.

---