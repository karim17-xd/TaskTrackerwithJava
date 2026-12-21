# TaskTracker — Simple Java Task Manager

This project is inspired by the [Task Tracker](https://roadmap.sh/projects/task-tracker) project from roadmap.sh. It is a command-line based task manager written in pure Java that:

- Stores tasks in a `tasks.json` file in the current directory
- Uses no external libraries or frameworks (native Java File I/O and custom JSON serialization/parsing)
- Automatically creates `tasks.json` if it does not exist
- Tracks creation and last-updated timestamps for every task

## Features

- Add a new task
- Update task description
- Mark a task as `in-progress` or `done`
- Delete a task by ID
- List tasks by status:
  - All tasks
  - `todo`
  - `in-progress`
  - `done`

## Compile & Run

You only need `javac` and `java` installed. No external dependencies required.

### Compile All Classes

From the project root directory:

```bash
javac -d target/classes src/main/java/com/mycompany/tasktracker/*.java
Run the App
Bash
java -cp target/classes com.mycompany.tasktracker.TaskTracker <command> [arguments...]
(Optional) You can create an alias to run it shorter:

Bash
alias task-cli='java -cp target/classes com.mycompany.tasktracker.TaskTracker'
Command Reference
Add Task
Bash
java -cp target/classes com.mycompany.tasktracker.TaskTracker add "Buy groceries"
Update Task Description
Bash
java -cp target/classes com.mycompany.tasktracker.TaskTracker update 1 "Buy groceries and cook dinner"
Mark Task as In-Progress
Bash
java -cp target/classes com.mycompany.tasktracker.TaskTracker mark-in-progress 1
Mark Task as Done
Bash
java -cp target/classes com.mycompany.tasktracker.TaskTracker mark-done 1
Delete Task
Bash
java -cp target/classes com.mycompany.tasktracker.TaskTracker delete 1
List Tasks
All Tasks (default):

Bash
java -cp target/classes com.mycompany.tasktracker.TaskTracker list
Only To-do Tasks:

Bash
java -cp target/classes com.mycompany.tasktracker.TaskTracker list todo
Only In-progress Tasks:

Bash
java -cp target/classes com.mycompany.tasktracker.TaskTracker list in-progress
Only Done Tasks:

Bash
java -cp target/classes com.mycompany.tasktracker.TaskTracker list done
Project URL
https://roadmap.sh/projects/task-tracker
