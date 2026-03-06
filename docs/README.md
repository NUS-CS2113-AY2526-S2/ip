# Heisenberg User Guide

![Heisenberg](./images/walterwhite.png)

> "I am the one who knocks... and tracks your tasks."

Heisenberg is a no-nonsense, *Breaking Bad*-themed task manager that runs in your terminal. You say the word, it tracks the work. *Say my name.*

![Heisenberg Chat](./images/heisenbergchat.png)

---

## Table of Contents

**Getting Started**
* [Installation](#installation)

**Task Management**
* [Adding a Todo](#adding-a-todo)
* [Adding a Deadline](#adding-a-deadline)
* [Adding an Event](#adding-an-event)
* [Listing All Tasks](#listing-all-tasks)
* [Finding Tasks](#finding-tasks)

**Task Modifying**
* [Marking a Task as Done](#marking-a-task-as-done)
* [Marking a Task as Not Done](#marking-a-task-as-not-done)
* [Deleting a Task](#deleting-a-task)

**General**
* [Exiting](#exiting)
* [Command Cheat Sheet](#command-cheat-sheet)
* [Troubleshooting](#troubleshooting)
* [Data Storage](#data-storage)

---

## Installation

Prerequisites: You need **Java 17** or higher installed on your machine.

1. Download the latest `Heisenberg.jar` file from the [releases](https://github.com/N-SANJAI/ip/releases).
2. Open your terminal.
3. Navigate to the folder where you downloaded the file.
4. Run the following command:
   `java -jar Heisenberg.jar`

*Now, let's cook.*

---

# Task Management

## Adding a Todo

Adds a simple task with no date attached.

Format: `todo DESCRIPTION` \
Example: `todo borrow book`

Output:
```
This is 99.1% pure productivity. I've added:
  [T][ ] borrow book
Now you have 1 tasks in the list.
```

---

## Adding a Deadline

Adds a task that needs to be done by a certain date.
Dates in `YYYY-MM-DD` format (e.g. `2026-03-15`) will be displayed in a friendlier format.
Any other format (e.g. `Sunday`) will be stored and shown as-is.

Format: `deadline DESCRIPTION /by DATE` \
Example: `deadline submit report /by 2026-03-15`

Output:
```
We have work to do. Added to the batch:
  [D][ ] submit report (by: Mar 15 2026)
Now you have 2 tasks in the list.
```

---

## Adding an Event

Adds a task that takes place over a time range.
Dates in `yyyy-MM-dd` format will be displayed in a friendlier format.

Format: `event DESCRIPTION /from START /to END` \
Example: `event conference /from 2026-03-10 /to 2026-03-12`

Output:
```
This is 99.1% pure productivity. I've added:
  [E][ ] conference (from: Mar 10 2026 to: Mar 12 2026)
Now you have 3 tasks in the list.
```

---

## Listing All Tasks

Displays everything currently in your task list.

Format: `list` \
Example: `list`


Output:
```
Jesse here is our to-do list:
1.[T][ ] borrow book
2.[D][ ] submit report (by: Mar 15 2026)
3.[E][ ] conference (from: Mar 10 2026 to: Mar 12 2026)
```
---

## Finding Tasks

Searches for tasks whose description contains the keyword. Case-insensitive.

Format: `find KEYWORD` \
Example: `find book`

Output:
```
Jesse, here are the matching tasks:
1.[T][ ] borrow book
2.[D][ ] return book (by: Sunday)
```

---

# Task Modifying

## Marking a Task as Done

Marks the task at the given number as completed.

Format: `mark INDEX` \
Example: `mark 1`

Output:
```
Tight, Tight, Tight! Task completed:
  [T][X] borrow book
```

---

## Marking a Task as Not Done

Marks the task at the given number as not completed.

Format: `unmark INDEX` \
Example: `unmark 1`

Output:
```
You're slipping, Jesse. I've marked this task as not done yet:
  [T][ ] borrow book
```

---

## Deleting a Task

Permanently removes the task at the given number from the list.

Format: `delete INDEX` \
Example: `delete 1`

Output:
```
Jesse, I've removed this task:
  [T][ ] borrow book
Now you have 2 tasks in the list.
```

---

# General

## Exiting

Exits the chatbot. Your tasks are already saved — no need to do anything extra.

Format: `bye` 

Output:
```
You don't need a regular chatbot. You need a *criminal* chatbot.
S'all good, man! See you in court.
```

---

## Command Cheat Sheet

| Command | Format | Example |
| :--- | :--- | :--- |
| **todo** | `todo DESCRIPTION` | `todo buy RV` |
| **deadline** | `deadline DESCRIPTION /by DATE` | `deadline deliver product /by 2026-03-15` |
| **event** | `event DESCRIPTION /from START /to END` | `event cook /from Friday /to Sunday` |
| **list** | `list` | `list` |
| **mark** | `mark INDEX` | `mark 2` |
| **unmark** | `unmark INDEX` | `unmark 2` |
| **find** | `find KEYWORD` | `find RV` |
| **delete** | `delete INDEX` | `delete 1` |
| **bye** | `bye` | `bye` |

---

## Troubleshooting

If you mess up a command, Heisenberg won't hesitate to tell you to apply yourself.

* **Missing Descriptions:** If you type `todo` without a description, you'll hear about it:
  `Error: The description of a todo cannot be empty, Jesse!`
* **Invalid Dates/Times:** Forgetting your `/by` or `/from` flags will be rejected.
* **Invalid Task Numbers:** Trying to mark or delete a task that doesn't exist?
  `Error: That task doesn't exist. Apply yourself!`

Remember: *He is the danger.* Always double-check your syntax.

---

## Data Storage

You don't need to manually save your work. Heisenberg automatically secures your batch.
All your tasks are safely written to the hard drive after every command.

* **Storage Location:** Your tasks are saved in a local text file at `data/heisenberg.txt`.
* **Portability:** Want to move your tasks to another computer? Just grab the `data` folder and take it with you. No one will ever know.

---

