Linked List: Train Route System

## Overview

This project demonstrates how a **Linked List data structure** can be used to represent a **train route system**. In a train network, stations are connected sequentially, and sometimes new stations must be inserted between existing stops.

Linked lists are well suited for this scenario because they allow efficient insertion and removal of elements without shifting other elements, which would be required in an array.

In this lab, a linked list is used to store the sequence of train stations along a route.

---

# How Train Routes Work

A train route consists of stations connected in order.

Example route:

Station A → Station B → Station C → Station D

If a new station is added between two existing stations, the route changes.

Example after insertion:

Station A → Station B → Station X → Station C → Station D

In a linked list, each station points to the next station, making insertion and removal operations easier.

---

# Data Structure Used

## Linked List

A **linked list** is a linear data structure made of nodes where each node stores:

* Data
* A reference to the next node in the list

Unlike arrays, linked lists do not store elements in contiguous memory locations. Instead, nodes are connected through pointers.

### Advantages of Linked Lists

* Efficient insertion and deletion
* Dynamic size (can grow or shrink)
* No shifting of elements required

### Disadvantages

* Sequential access (must traverse the list)
* Slightly higher memory usage due to pointer storage

---

# Program Structure

The program is divided into two main classes.

---

## 1. Station Class

The `Station` class represents a single node in the linked list.

Each station contains:

* `name` → the station name
* `next` → reference to the next station in the route

This structure allows stations to be linked together to form the full route.

---

## 2. TrainRoute Class

The `TrainRoute` class manages the linked list of stations.

It contains a reference to the **head node**, which represents the first station in the route.

Responsibilities of this class include:

* Adding new stations
* Inserting stations at specific positions
* Removing stations from the route
* Searching for stations
* Printing the entire route
* Calculating the number of stations

---

# Implemented Methods

## addStation(String name)

Adds a new station to the **end of the route**.

Example:

Before:
Station A → Station B → Station C

After adding Station D:
Station A → Station B → Station C → Station D

---

## insertStation(String name, int position)

Inserts a station at a **specific position** in the route.

Example:

Before:
Station A → Station B → Station C

Insert Station X at position 3:

After:
Station A → Station B → Station X → Station C

---

## removeStation(String name)

Removes a station from the route based on its name.

Example:

Before:
Station A → Station B → Station C

Remove Station B:

After:
Station A → Station C

---

## printRoute()

Displays the full train route from the first station to the last station.

Example output:

Route: Station A → Station B → Station C

---

## findStation(String name)

Searches the route to determine whether a specific station exists.

Returns:

* `true` if the station is found
* `false` if the station does not exist

---

## getRouteLength()

Returns the total number of stations in the route.

Example:

Station A → Station B → Station C

Route length: 3

---

# Example Program Execution

Example operations:

addStation("Station A")
addStation("Station B")
addStation("Station C")

printRoute()

insertStation("Station X", 3)

printRoute()

removeStation("Station B")

printRoute()

Output:

Route: Station A → Station B → Station C
Route: Station A → Station B → Station X → Station C
Route: Station A → Station X → Station C

---

# Edge Cases Handled

The program accounts for several potential issues:

* Attempting to insert at an invalid position
* Attempting to remove a station that does not exist
* Handling an empty route
* Searching in an empty list

These checks ensure the program behaves correctly in all situations.

---

# Time Complexity (Big O)

| Operation      | Time Complexity |
| -------------- | --------------- |
| addStation     | O(n)            |
| insertStation  | O(n)            |
| removeStation  | O(n)            |
| printRoute     | O(n)            |
| findStation    | O(n)            |
| getRouteLength | O(n)            |

Explanation:

Linked lists require traversing nodes sequentially to reach a specific element, which results in linear time complexity for most operations.

---

# Key Learning Objectives

This lab helps students understand:

* The structure and behavior of linked lists
* How nodes connect to form a chain of elements
* Efficient insertion and deletion operations
* Traversing a linked list
* Handling edge cases in linked list operations

---

# Conclusion

This project demonstrates how linked lists can model real-world systems such as train routes. By implementing a train route using a linked list, students learn how dynamic data structures can efficiently handle insertion, deletion, and traversal operations while maintaining the order of elements.
