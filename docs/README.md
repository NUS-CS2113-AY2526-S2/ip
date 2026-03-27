# 🌿 Atlas User Guide

![alt text](image.png)

Atlas is a simple command-line task management chatbot designed to help you organize todos, deadlines, and events efficiently using the command-line interface.

---

## 🚀 Quick Start

1. Ensure you have Java 17 installed.
2. Download the latest `atlas.jar` from my Github release page.
3. Navigate to it and run the jar from terminal: `java -jar "atlas.jar"`.
4. Input commands.


## Features

---

## Adding Tasks

### Todo

Adds a simple task.

**Format:**

`todo <description>`


**Example:**`todo do homework`

```
Todo Added: [T][ ] homework
You now have 4 tasks.

```


---

### Deadline

Adds a task with a deadline.

**Format:**

`deadline <description> /by <time>`


**Example:**`deadline rank up in Dota 2 /by Friday`

```
Deadline Added: [D][ ] rank up in Dota 2 (by: Friday)
You now have 5 tasks.
```


---

### Event

Adds a task with start and end times.

**Format:**

`event <description> /from <start> /to <end>`

**Example:**`event team meeting /from 2pm /to 4pm`

```
Event Added: [E][ ] team meeting (from: 2pm to: 4pm)
You now have 2 tasks.
```


---

## Viewing Tasks

Displays all tasks.

**Format:**

`list`


**Example:** `list`

```
Here are your tasks:
1. [E][ ] lesson (from: 1400 to: 1600)
2. [T][ ] science homework
3. [T][ ] eat homework
4. [T][ ] homework
5. [D][ ] rank up in Dota 2 (by: Friday)
6. [E][ ] team meeting (from: 2pm to: 4pm)
```
---

## Deleting Tasks

Deletes a task using its index.

**Format:**

`delete <index>`


**Example:** `delete 3`

```
Noted I've removed this task: [T][ ] eat homework
You now have 5 tasks.
```


---

## Marking Tasks

Marks a task as completed.

**Format:**

`mark <index>`


**Example:** `mark 2`

```
[T][x] homework has been marked!
```
---

## Unmarking Tasks

Unmarks a task:

**Format:**

`unmark <index>`

**Example:** `unmark 2`
```
homework has been unmarked!
One less flower in your garden...
```

---

## Finding Tasks

Searches for matching tasks.

**Format:**

`find <keyword>`


**Example:**`find homework`

```
2. [T][ ] homework
```


---

## Help

Gives the list of commands in the interface itself.

**Format:**

`help`

**Example:**`help`
```
====================================
🌿 Atlas Help Guide 🌿
====================================
todo <desc>: adds a simple activity into the list.
deadline <desc> /by <time>: adds an activity with a deadline.
.
.
.
```

---

## Exiting

**Format:**

`bye`

**Example:**`bye`

```
Sad to see you leave. Goodbye!
```


---
## Command Summary

| Command   | Format | Description | Example |
|-----------|--------|-------------|---------|
| **todo** | `todo <description>` | Adds a simple task | `todo do homework` |
| **deadline** | `deadline <description> /by <time>` | Adds a task with a deadline | `deadline rank up in Dota 2 /by Friday` |
| **event** | `event <description> /from <start> /to <end>` | Adds a task with start and end time | `event team meeting /from 2pm /to 4pm` |
| **list** | `list` | Displays all tasks | `list` |
| **delete** | `delete <index>` | Deletes a task by index | `delete 3` |
| **mark** | `mark <index>` | Marks a task as completed | `mark 2` |
| **unmark** | `unmark <index>` | Marks a task as incomplete | `unmark 2` |
| **find** | `find <keyword>` | Searches tasks by keyword | `find homework` |
| **help** | `help` | Displays help guide | `help` |
| **bye** | `bye` | Exits the program | `bye` |
---

## Notes

• Index numbers start from **1**  
• Commands are case-sensitive  
• Incorrect formats may produce errors  
