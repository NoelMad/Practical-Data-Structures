# Stack: Browser Back Button

## Overview

This project demonstrates how a **Stack data structure** can be used to simulate a **web browser's Back button**. Modern browsers store the history of visited pages so that when the user presses the **Back** button, the browser returns to the previously visited page.

In this lab, we implement a stack using a **linked list** and use it to manage browser history.

The program allows users to:

* Visit new pages
* Go back to the previous page
* View the current page
* Handle edge cases when history is empty or limited

---

# How Browser History Works

When browsing the web, every page visited is stored in order. A **Stack** is ideal for this behavior because it follows the **LIFO principle (Last In, First Out)**.

Example browsing session:

google.com → youtube.com → wikipedia.org → github.com

Stack representation:

TOP
github.com
wikipedia.org
youtube.com
google.com

If the user presses **Back**, the most recently visited page is removed.

Back → github.com removed
Back → wikipedia.org removed

The browser then displays the page below it.

---

# Data Structures Used

## Stack

A **stack** is a linear data structure where elements are inserted and removed from only one end called the **top**.

Common stack operations:

| Operation | Description                                 |
| --------- | ------------------------------------------- |
| push()    | Adds an element to the top of the stack     |
| pop()     | Removes the top element                     |
| peek()    | Returns the top element without removing it |
| isEmpty() | Checks if the stack is empty                |
| size()    | Returns number of elements                  |

In this lab, the stack stores **URLs visited by the user**.

---

# Program Structure

The project is divided into several classes.

## 1. Node Class

The `Node` class represents an element in the linked list used to implement the stack.

Each node contains:

* `data` → stores the URL
* `next` → reference to the next node in the stack

This structure allows the stack to dynamically grow and shrink.

---

## 2. Stack Class

The `Stack` class implements the stack behavior using the linked list nodes.

Responsibilities of this class:

* Manage the top element of the stack
* Add new pages to the stack
* Remove pages when the user presses back
* Track the number of stored pages

Important methods:

### push(String value)

Adds a new page to the top of the stack.

Example:
Visiting a new website pushes it onto the stack.

### pop()

Removes the top page from the stack.

This happens when the user presses the **Back** button.

### peek()

Returns the current page without removing it.

### isEmpty()

Checks if there are no pages stored.

### size()

Returns the number of pages currently in history.

---

## 3. BrowserHistory Class

This class simulates the behavior of a browser.

It uses the stack to store visited pages.

Main methods:

### visit(String url)

Adds a new page to the browser history.

Example output:
Visited: google.com

### back()

Removes the current page and returns to the previous page.

Edge cases handled:

* No history available
* Only one page exists

Example output:
Back to: youtube.com

### showCurrentPage()

Displays the page currently being viewed without removing it from the stack.

Example:
Current page: google.com

---

# Example Execution

Input:

visit("google.com")
visit("youtube.com")
visit("github.com")

back()
back()

Output:

Visited: google.com
Visited: youtube.com
Visited: github.com
Back to: youtube.com
Back to: google.com

---

# Edge Cases Handled

The program includes checks for situations such as:

1. Attempting to go back when there is **no browsing history**
2. Attempting to go back when **only one page exists**
3. Attempting to view the current page when **no pages were visited**

These checks prevent runtime errors and improve program stability.

---

# Time Complexity (Big O)

| Operation | Time Complexity |
| --------- | --------------- |
| push      | O(1)            |
| pop       | O(1)            |
| peek      | O(1)            |
| visit     | O(1)            |
| back      | O(1)            |

All operations are **constant time** because they only interact with the **top of the stack** and do not require traversing the entire structure.

---

# Key Learning Objectives

This lab helps students understand:

* How stacks work in real-world applications
* Implementing stacks using linked lists
* Managing dynamic data structures
* Handling edge cases in program logic
* Apply
