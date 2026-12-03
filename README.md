# Java-Download-Manager

A Java multithreading project that simulates downloading multiple files simultaneously using the Thread class, start(), run(), and Thread.sleep().

## Project Overview

This project demonstrates how Java multithreading works by simulating three file downloads at the same time.

Each file runs in its own thread, allowing multiple download tasks to execute concurrently.

## Files Used

- Photo.jpg
- Video.mp4
- Document.pdf

## Java Concepts Used

- Thread Class
- Multithreading
- run() Method
- start() Method
- Thread.sleep()
- Constructors
- try-catch Exception Handling

## How It Works

1. Create three Download objects.
2. Each object represents a separate download task.
3. Call start() to start each thread.
4. Each thread displays download progress from 20% to 100%.
5. Display a completion message when the download finishes.

## Sample Output

```text
Photo.jpg Downloading: 20%
Video.mp4 Downloading: 20%
Document.pdf Downloading: 20%

Photo.jpg Downloading: 40%
Video.mp4 Downloading: 40%
Document.pdf Downloading: 40%

Photo.jpg Download Complete!
Video.mp4 Download Complete!
Document.pdf Download Complete!
```

*Note: The actual output order may vary because threads execute independently.*

## Purpose

This project was created for Java programming practice to understand the fundamentals of multithreading.

## Author

Java Programming Practice
