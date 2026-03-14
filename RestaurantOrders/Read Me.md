# Queue: Restaurant Order System

## Overview

This project demonstrates how a **Queue data structure** can be used to simulate a **restaurant order system**. In most restaurants, orders are prepared in the same order they are received to ensure fairness and efficiency.

The queue structure follows the **FIFO (First In, First Out)** principle, meaning the first order placed will be the first order prepared.

This lab implements a queue using a **linked list**, where each node stores a restaurant order.

---

# How Restaurant Orders Work

When customers place orders, they are added to a line. The kitchen always prepares the order that has been waiting the longest.

Example orders:

Order1: Burger
Order2: Pizza
Order3: Salad

Queue representation:

Front → Burger → Pizza → Salad ← Rear

Order preparation process:

Preparing: Burger
Preparing: Pizza
Preparing: Salad

Each prepared order is **removed from the front of the queue**.

---

# Data Structure Used

## Queue

A **queue** is a linear data structure where elements are added at one end and removed from the other.

Queues follow the **FIFO rule (First In, First Out)**.

Common queue operations:

| Operation | Description                                   |
| --------- | --------------------------------------------- |
| enqueue() | Adds an element to the back of the queue      |
| dequeue() | Removes the element at the front              |
| peek()    | Returns the front element without removing it |
| isEmpty() | Checks if the queue has no elements           |

In this lab, the queue stores **restaurant orders**.

---

# Program Structure

The program is divided into several classes.

---

## 1. Node Class

The `Node` class represents an individual element in the linked list used for the queue.

Each node contains:

* `data` → stores the order (for example: Burger or Pizza)
* `next` → reference to the next node in the queue

This structure allows the queue to dynamically grow as new orders are added.

---

## 2. Queue Class

The `Queue` class implements the queue data structure.

It manages two pointers:

* **front** → the first order waiting to be prepared
* **rear** → the most recently added order

Responsibilities of this class:

* Add new orders to the queue
* Remove orders when they are prepared
* Allow viewing the next order without removing it
* Detect when the queue is empty

Important methods:

### enqueue(String value)

Adds a new order to the **rear (back)** of the queue.

Example:
Adding a new customer order.

---

### dequeue()

Removes the order at the **front** of the queue.

This simulates the kitchen **preparing the next order**.

---

### peek()

Returns the next order waiting to be prepared without removing it.

---

### isEmpty()

Checks whether the queue currently has any orders.

---

### display()

Displays all pending orders in the queue.

---

# RestaurantOrders Class

The `RestaurantOrders` class represents the **restaurant ordering system**.

It uses the queue to manage orders.

Main responsibilities:

* Accept new customer orders
* Send orders to the kitchen
* Show which order will be prepared next
* Display all pending orders

Main methods:

### addOrder(String order)

Adds a new order to the queue and confirms it was received.

Example output:
New order: Burger

---

### prepareOrder()

Removes the order at the front of the queue and simulates the kitchen preparing it.

Example output:
Preparing: Burger

If no orders exist, the system prints:
No orders to prepare

---

### showNextOrder()

Displays the next order waiting in the queue without removing it.

Example:
Next order: Pizza

---

### showAllOrders()

Displays every pending order currently waiting to be prepared.

---

# Example Execution

Input actions:

addOrder("Burger")
addOrder("Pizza")
addOrder("Salad")

prepareOrder()
prepareOrder()
prepareOrder()
prepareOrder()

Output:

New order: Burger
New order: Pizza
New order: Salad
Preparing: Burger
Preparing: Pizza
Preparing: Salad
No orders to prepare

---

# Edge Cases Handled

The system checks for potential issues such as:

1. Preparing an order when **no orders exist**
2. Viewing the next order when the **queue is empty**
3. Displaying orders when **no orders are pending**

Handling these cases prevents errors and improves reliability.

---

# Time Complexity (Big O)

| Operation | Time Complexity |
| --------- | --------------- |
| enqueue   | O(1)            |
| dequeue   | O(1)            |
| peek      | O(1)            |
| isEmpty   | O(1)            |
| display   | O(n)            |

Explanation:

* Adding or removing orders only requires updating **front or rear pointers**, which takes constant time.
* Displaying all orders requires traversing the entire queue.

---

# Key Learning Objectives

This lab helps students understand:

* How queues work in real-world applications
* Implementing a queue using a linked list
* Managing data using FIFO ordering
* Handling edge cases in queue operations
* Understanding time complexity for queue operations

---

# Conclusion

This project demonstrates how the **queue data structure** models real-world systems such as restaurant order management. By implementing the queue manually using a linked list, students gain a deeper understanding of how data structures organize and process information efficiently.
