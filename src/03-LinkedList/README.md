# LinkedList

This section covers Java's `LinkedList` implementation and its use as a `List`, `Queue`, and `Deque`.

## Examples

### 1. LinkedListBasic

Creates a `LinkedList` and adds elements using `add()`.

### 2. LinkedListConstructors

Demonstrates:

* Default constructor
* Collection constructor

### 3. LinkedListAddFirstLast

Demonstrates:

* `addFirst()`
* `addLast()`

### 4. LinkedListGetFirstLast

Demonstrates:

* `getFirst()`
* `getLast()`

### 5. LinkedListRemoveFirstLast

Demonstrates:

* `removeFirst()`
* `removeLast()`

### 6. LinkedListIndexOperations

Demonstrates:

* `add(index, element)`
* `remove(index)`

### 7. LinkedListQueue

Demonstrates queue operations:

* `offer()`
* `peek()`
* `poll()`

### 8. LinkedListStack

Demonstrates stack operations:

* `push()`
* `peek()`
* `pop()`

### 9. LinkedListIteration

Demonstrates:

* `for` loop
* enhanced `for` loop
* `Iterator`

### 10. LinkedListListIterator

Demonstrates forward and backward traversal using `ListIterator`.

### 11. LinkedListQueueDeque

Demonstrates how `LinkedList` can be used as a `Deque` with:

* `addFirst()`
* `addLast()`
* `removeFirst()`
* `removeLast()`

### 12. LinkedListObjectExample

Shows how custom Java objects can be stored in a `LinkedList`.

### 13. ArrayListVsLinkedList

Demonstrates basic differences between `ArrayList` and `LinkedList`.

## Key Concepts

* `LinkedList` implements the `List` and `Deque` interfaces.
* Elements maintain insertion order.
* Duplicate elements are allowed.
* `null` elements are allowed.
* Elements can be accessed using indexes.
* `LinkedList` is based on linked nodes.
* Accessing an element by index is generally slower than `ArrayList`.
* Operations at the beginning or end can be efficient.

## Queue Usage

A `LinkedList` can be used as a queue:

```java
queue.offer(element);
queue.peek();
queue.poll();
```

## Deque Usage

A `LinkedList` can add and remove elements from both ends:

```java
list.addFirst(element);
list.addLast(element);
list.removeFirst();
list.removeLast();
```

## Stack Usage

A `LinkedList` can also provide stack-style operations:

```java
stack.push(element);
stack.peek();
stack.pop();
```

For new stack implementations, `ArrayDeque` is generally preferred, but `LinkedList` supports these operations.

## Performance

| Operation             |      ArrayList | LinkedList |
| --------------------- | -------------: | ---------: |
| `get(index)`          |           O(1) |       O(n) |
| `set(index, element)` |           O(1) |       O(n) |
| `add(element)`        | O(1) amortized |       O(1) |
| `addFirst()`          |           O(n) |       O(1) |
| `addLast()`           | O(1) amortized |       O(1) |
| `removeFirst()`       |           O(n) |       O(1) |
| `removeLast()`        |           O(1) |       O(1) |
| `contains()`          |           O(n) |       O(n) |

## ArrayList vs LinkedList

### ArrayList

Best suited for:

* Frequent index-based access
* Reading elements by position
* General-purpose list operations

### LinkedList

Useful when:

* Frequent operations are performed at the beginning or end
* Queue or deque behavior is required
* Linked-list behavior is specifically needed

## Java Version

All examples in this section are compatible with **Java 8**.
