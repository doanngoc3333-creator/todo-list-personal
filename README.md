# Todo List Manager (Java Swing)

## Overview
A simple desktop todo application built with Java Swing.
Supports priority, due date, done status, and trash bin.

## Features (Basic Rules)
- Add a task with: content, priority (HIGH/MEDIUM/LOW), due date (YYYY-MM-DD)
- Mark task as done
- Delete task (move to Bin)
- Restore from Bin / Delete forever
- Load tasks from `task.txt` at startup

## How to Use
1. Enter task content
2. Select priority
3. Enter due date (YYYY-MM-DD)
4. Click **ADD**
5. Click **V** to mark done
6. Click **X** to move to Bin
7. Click **BIN** to view trash, **RESTORE** to restore

## How to Run
- JDK: 17 (or your version)
- Open project in IntelliJ IDEA
- Run: `Implement.Todolist_run`

## Data Format (`task.txt`)
Each line:
`done|priority|date|todo`
