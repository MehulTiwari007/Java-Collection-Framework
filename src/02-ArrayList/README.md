# ArrayList

This section covers the `ArrayList` implementation in Java and its commonly used operations.

## Examples

### 1. ArrayListBasic

Creates an `ArrayList` and adds elements using `add()`.

### 2. ArrayListConstructors

Demonstrates the different `ArrayList` constructors:

* Default constructor
* Initial capacity constructor
* Collection constructor

### 3. ArrayListAddGet

Demonstrates:

* `add()`
* `add(index, element)`
* `get()`

### 4. ArrayListUpdateRemove

Demonstrates:

* `set()`
* `remove(index)`
* `contains()`

### 5. ArrayListBasicMethods

Demonstrates:

* `size()`
* `isEmpty()`
* `remove(object)`
* `clear()`

### 6. ArrayListCollectionMethods

Demonstrates:

* `addAll()`
* `containsAll()`
* `removeAll()`
* `retainAll()`

### 7. ArrayListIteration

Demonstrates different ways to iterate through an `ArrayList`:

* `for` loop
* enhanced `for` loop
* `Iterator`

### 8. ListIteratorExample

Demonstrates forward and backward traversal using `ListIterator`.

### 9. ListIteratorModification

Demonstrates modifying a list through:

* `set()`
* `add()`
* `remove()`

### 10. ArrayListSize

Demonstrates the difference between `size` and initial capacity.

### 11. ArrayListPerformance

Demonstrates common operations and their typical time complexity.

| Operation             | Typical Complexity |
| --------------------- | ------------------ |
| `get(index)`          | O(1)               |
| `set(index, element)` | O(1)               |
| `add(element)`        | O(1) amortized     |
| `add(index, element)` | O(n)               |
| `remove(index)`       | O(n)               |
| `contains(element)`   | O(n)               |
| `size()`              | O(1)               |

### 12. ArrayListObjectExample

Shows how custom Java objects can be stored in an `ArrayList`.

### 13. ArrayListObjectSearch

Demonstrates searching and removing custom objects and shows why object equality matters.

### 14. ArrayListObjectSearch2

Demonstrates the use of `equals()` and `hashCode()` with custom objects.

### 15. ArrayListGenericExample

Demonstrates generics and type safety using `ArrayList<Integer>`.

## Key Concepts

* `ArrayList` is a resizable array implementation of the `List` interface.
* Elements are stored in insertion order.
* Duplicate elements are allowed.
* Elements can be accessed using an index.
* `ArrayList` allows `null` elements.
* Indexing starts from `0`.
* The `size()` represents the number of stored elements.
* Initial capacity and size are different concepts.
* `ArrayList` provides fast random access through indexes.
* Inserting or removing elements from the middle can require elements to be shifted.

## Generics

Examples in this section use generics such as:

```java
ArrayList<String> names = new ArrayList<>();
ArrayList<Integer> numbers = new ArrayList<>();
ArrayList<Student> students = new ArrayList<>();
```

Generics provide compile-time type safety and reduce the need for manual casting.

## Object Equality

When working with custom objects, `equals()` determines logical equality.

For hash-based collections such as `HashSet` and `HashMap`, `equals()` and `hashCode()` must be implemented consistently.

## Java Version

All examples in this repository are written to be compatible with **Java 8**.
