
---

# Speed User Guide

Speed is a command-line task management chatbot designed to help you track todos, deadlines, and events efficiently.

Speed runs in the terminal and responds instantly to simple text commands.

---

# Setting Up in IntelliJ

**Prerequisites:**

* JDK 17
* Latest version of IntelliJ IDEA

1. Open IntelliJ.
   (If a project is already open, click `File` → `Close Project` first.)

2. Click **Open**.

3. Select the project directory and click **OK**.

4. If prompted, accept the default settings.

5. Configure the project to use **JDK 17**:

   * Go to `File` → `Project Structure` → `Project`
   * Set **Project SDK** to JDK 17
   * Set **Project language level** to `SDK default`

6. Locate:

   ```
   src/main/java/speed/Speed.java
   ```

7. Right-click it and select **Run Speed.main()**.

If everything is set up correctly, you should see:

```
____________________________________________________________
YO! I'M SPEED!
███████╗██████╗ ███████╗███████╗██████╗
██╔════╝██╔══██╗██╔════╝██╔════╝██╔══██╗
███████╗██████╔╝█████╗  █████╗  ██║  ██║
╚════██║██╔═══╝ ██╔══╝  ██╔══╝  ██║  ██║
███████║██║     ███████╗███████╗██████╔╝
╚══════╝╚═╝     ╚══════╝╚══════╝╚═════╝

WHAT CAN I DO FOR YOU BROOOO??
Type <help> to view the list of available commands.
____________________________________________________________
```

**Warning:**
Keep the `src/main/java` folder structure unchanged, as tools such as Gradle expect this default layout.

---

# Features

## Viewing Available Commands

**Command:**

```
help
```

Displays a list of all supported commands.

---

## Listing All Tasks

**Command:**

```
list
```

Displays all tasks currently stored.

Tasks are numbered starting from **1**.

---

## Adding a Todo Task

**Format:**

```
todo <description>
```

**Example:**

```
todo read chapter 3
```

If the description is empty, Speed will show:

```
Hold up! You forgot to give a description of the todo!!
```

---

## Adding a Deadline Task

**Format:**

```
deadline <description> /by <when>
```

**Example:**

```
deadline submit report /by 2026-03-05
```

Important:

* The separator must be exactly `/by` (with spaces before and after).

If the format is incorrect:

```
Follow this format bro!
Format: deadline <description> /by <when>
```

---

## Adding an Event Task

**Format:**

```
event <description> /from <start time> /to <end time>
```

**Example:**

```
event project meeting /from 2pm /to 4pm
```

Important:

* The separators must be exactly `/from` and `/to` (with spaces).

If the format is incorrect:

```
Follow this format bro!
Format: event <description> /from <start time> /to <end time>
```

---

## Marking a Task as Done

**Format:**

```
mark <task number>
```

**Example:**

```
mark 1
```

Possible errors:

If no task number is given:

```
Please give me the task number as well bro.
```

If the input is not a number:

```
That's not a task number bro. -_-
```

If the number is out of range:

```
Invalid task number man. Type <list> to find the correct task number!
```

---

## Unmarking a Task

**Format:**

```
unmark <task number>
```

**Example:**

```
unmark 1
```

(Error messages are the same as for `mark`.)

---

## Deleting a Task

**Format:**

```
delete <task number>
```

**Example:**

```
delete 2
```

(Error messages are the same as for `mark`.)

---

## Finding Tasks by Keyword

**Format:**

```
find <keyword>
```

**Example:**

```
find report
```

If the keyword is missing:

```
Give me a keyword of what you want me to find bro!
```

---

## Exiting Speed

**Command:**

```
bye
```

Speed will exit with:

```
PEACE OUT BROTHER! GREEN APPLE!!!
```

---

# Notes

* Task numbers start from **1**.
* Command keywords are case-sensitive.
* For `deadline` and `event`, spacing around `/by`, `/from`, and `/to` must match the specified format exactly.

---
