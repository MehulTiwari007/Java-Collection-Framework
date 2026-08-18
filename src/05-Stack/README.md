# Stack

This section covers Java's `Stack` class and common stack operations.

## Examples

### 1. StackBasic

Creates a `Stack` and adds elements using `push()`.

### 2. StackConstructors

Demonstrates creating a Stack and copying elements into another Stack.

### 3. StackPushPop

Demonstrates:

* `push()`
* `pop()`

### 4. StackPeek

Demonstrates:

* `peek()`

`peek()` returns the top element without removing it.

### 5. StackSearch

Demonstrates:

* `search()`

The position is counted from the top of the stack.

### 6. StackEmpty

Demonstrates:

* `empty()`

### 7. StackIteration

Demonstrates:

* enhanced `for` loop
* `Iterator`

### 8. StackObjectExample

Shows how custom Java objects can be stored in a Stack.

### 9. StackVsArrayDeque

Provides a basic comparison between `Stack` and `ArrayDeque`.

### 10. StackPracticalExample

Uses a Stack to reverse a string.

## Key Concepts

Stack follows the **LIFO** principle:

```text
Last In → First Out
```

For example:

```text
push(10)
push(20)
push(30)

pop() → 30
```

The most recently added element is removed first.

## Common Operations

```java
stack.push(element);
stack.pop();
stack.peek();
stack.empty();
stack.search(element);
```

## Stack and Vector

`Stack` extends `Vector`, so it inherits many of the behaviors and methods of `Vector`.

## Stack vs ArrayDeque

`Stack` is a legacy collection class.

For new stack-based implementations, `ArrayDeque` is generally preferred when synchronization is not required.

## DSA Usage

Stacks are commonly used for:

* String reversal
* Parentheses matching
* Expression evaluation
* Undo operations
* Backtracking
* Monotonic stack problems

## Java Version

All examples in this section are compatible with **Java 8**.
