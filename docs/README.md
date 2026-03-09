# Ski User Guide

Ski is a command-line application used to manage tasks for users.
Users can add and delete tasks to a list, and mark and unmark tasks as done. 
Users are able to add 3 types of tasks:
- todos, 
- deadlines, and
- events.

Other features are showing the task list and finding tasks by searching keywords.

Ensure that Java 17 or above is installed in the computer.

## On Startup

If a directory named 'data' containing a .txt file named 'list' and a directory named
'temp' are not found in the same directory that the jar file of this application is running
in, users are given the option to either manually create the missing requirements, or allow
the program to create them. These directories and file are required by the application 
to store and save users' task lists.

If choosing to manually create them, users need to restart the application after the missing
directories and file are created.

The application also creates a .txt file named 'temp' in the 'temp' directory during every 
start up to use for reading and writing purposes of the users' task lists, and deletes it 
in every termination of the program. Users do not have to manually create or delete this temp.txt
file in the 'temp' directory.

## Features

Parameters enclosed in square brackets e.g. `[parameter]` are to be provided by users.

### Adding todos

Adds a task of type todo to the task list. Users need to indicate a description of
the todo.

Format: `todo [task desscription]`

Example: `todo Do task 1`

```
-----------------------------------------------------------------------
'Do task 1' has been added.
-----------------------------------------------------------------------
```

### Adding deadlines

Adds a task of type deadline to the task list. Users need to indicate a description of the 
deadline and the time entry.

Format: `deadline [task description] /by [time]`

Example: `deadline Do task 2 /by today noon`

```
-----------------------------------------------------------------------
'Do task 2' has been added.
-----------------------------------------------------------------------
```

### Adding events

Adds a task of type event to the task list. Users need to indicate a description of the 
event and the start and end time entries.

Format: `event [task description] /from [start time] /to [end time]`

Example: `event Event 1 /from today morning /to tomorrow morning`

```
-----------------------------------------------------------------------
'Event 1' has been added.
-----------------------------------------------------------------------
```

### Showing the list

Shows the current task list together with the visual marking or unmarking of
tasks to the user.

Format: `list`

```
-----------------------------------------------------------------------
Here is the list of things:
1. [T][ ] Do task 1
2. [D][ ] Do task 2 (by: today noon)
3. [E][ ] Event 1 (from: today marning, to: tomorrow morning)
-----------------------------------------------------------------------
```

### Marking tasks as done

Users to indicate a task list number. Marks the task done in the list corresponding
to the number given. 

Format: `mark [list number]`

Example: `mark 1`

```
-----------------------------------------------------------------------
'1. Do task 1' has been marked done.
-----------------------------------------------------------------------
```
Users can use the `list` request to view the visual marking of the task.

`list`
```
-----------------------------------------------------------------------
Here is the list of things:
1. [T][/] Do task 1
2. [D][ ] Do task 2 (by: today noon)
3. [E][ ] Event 1 (from: today marning, to: tomorrow morning)
-----------------------------------------------------------------------
```

### Unmarking tasks

Users to indicate a task list number. Marks the task done in the list corresponding
to the number given.

Format: `unmark [list number]`

Example: `unmark 1`
```
-----------------------------------------------------------------------
'1. Do task 1' has been unmarked.
-----------------------------------------------------------------------
```
Users can use the `list` request to view the visual unmarking of the task.

`list`
```
-----------------------------------------------------------------------
Here is the list of things:
1. [T][ ] Do task 1
2. [D][ ] Do task 2 (by: today noon)
3. [E][ ] Event 1 (from: today marning, to: tomorrow morning)
-----------------------------------------------------------------------
```

### Finding tasks by searching keywords

Searches the current task list for any task whose description contains the keywords
given by the user. User can enter one or more keywords.

Format: `find [kerword(s)]`

Example 1 (One keyword): `find task`

```
-----------------------------------------------------------------------
Here are the tasks that matched:
1. [T][ ] Do task 1
2. [D][ ] Do task 2 (by: today noon)
-----------------------------------------------------------------------

```

Example 2 (More than one keyword): `find task 2`

```
-----------------------------------------------------------------------
Here are the tasks that matched:
1. [D][ ] Do task 2 (by: today noon)
-----------------------------------------------------------------------
```

### Deleting tasks

Users to indicate a task list number. Deletes the task from the list corresponding
to the number given.

Format: `delete [list number]`

Example: `delete 3`

```
-----------------------------------------------------------------------
'3. Event 1' has been removed from the list.
-----------------------------------------------------------------------
```
Users can use the `list` request to view the edited task list.

`list`
```
-----------------------------------------------------------------------
Here is the list of things:
1. [T][ ] Do task 1
2. [D][ ] Do task 2 (by: today noon)
-----------------------------------------------------------------------
```

### Exiting the program

Saves current task list into list.txt file and terminates program.

Format: `bye`

```
-----------------------------------------------------------------------
Deleting ./temp/temp.txt...
./temp/temp.txt deleted.
-----------------------------------------------------------------------

-----------------------------------------------------------------------
Goodbye, have a nice day.
-----------------------------------------------------------------------
```

### Saving data

Any changes made to the task list through the user requests are automatically saved in 
the hard disk.

## Summary of features

| Feature                       | Format, Examples                                                                                                                           |
|-------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------|
| Adding todo                   | Format: `todo [task description]`<br/>Example: `todo Do task 1`                                                                            |
| Adding deadline               | Format: `deadline [task description] /by [time]`<br/>Example: `deadline Do task 2 /by today noon`                                          |
| Adding event                  | Format: `event [task description] /from [start time] /to [end time]`<br/>Example: `event Event 1 /from today morning /to tomorrow morning` |
| Showing task list             | Format: `list`                                                                                                                             |
| Marking task                  | Format: `mark [list number]`<br/>Example: `mark 1`                                                                                         |
| Unmarking task                | Format: `unmark [list number]`<br/>Example: `unmark 1`                                                                                     |
| Finding task using keyword(s) | Format: `find [keyword(s)]`<br/>Example: `find task`                                                                                       |
| Deleting task                 | Format: `delete [list number]`<br/>Example: `delete 3`                                                                                     |
| Exiting program               | Format: `bye`                                                                                                                              |
