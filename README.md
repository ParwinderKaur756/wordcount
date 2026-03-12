# Word Count (`wc`) Tool

A custom, from-scratch implementation of the classic Unix `wc` (word count) command-line utility, written in Java. 

## Features

This tool supports the standard `wc` flags, which can be passed individually or combined:
*   `-c` : Count bytes
*   `-l` : Count lines
*   `-w` : Count words
*   `-m` : Count characters (Correctly handles multi-byte UTF-8 characters like emojis and non-Latin scripts)

It accurately processes both file inputs and standard input (via pipes).

## How to Build and Run

You can compile and run this tool directly from the terminal without any external build tools (like Maven or Gradle).

### 1. Compile the project
From the root directory, compile all `.java` files into an `out/` directory:
```bash
find src/main/java -name "*.java" | xargs javac -d out
```

### 2. Run the tool
Run the compiled `app.Main` class, passing your desired flags and file path.

**Example: Counting lines, words, and bytes for a file**
```bash
java -cp out app.Main -clw src/main/java/app/Main.java
```

**Example: Counting characters from Standard Input**
```bash
echo "hello 世界😊" | java -cp out app.Main -m
```
