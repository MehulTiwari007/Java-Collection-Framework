# Vector

This section covers the `Vector` collection and its commonly used operations.

## Examples

### 1. VectorBasic

Creates a `Vector` and adds elements using `add()`.

### 2. VectorConstructors

Demonstrates different constructors:

* Default constructor
* Initial capacity constructor
* Initial capacity with capacity increment
* Collection constructor

### 3. VectorAddGet

Demonstrates:

* `add()`
* `add(index, element)`
* `get()`

### 4. VectorUpdateRemove

Demonstrates:

* `set()`
* `remove(index)`
* `remove(object)`

### 5. VectorMethods

Demonstrates:

* `size()`
* `isEmpty()`
* `contains()`
* `clear()`

### 6. VectorIteration

Demonstrates different ways to iterate through a `Vector`:

* `for` loop
* enhanced `for` loop
* `Iterator`

### 7. VectorCapacity

Demonstrates the difference between:

* `size()`
* `capacity()`

It also shows how the internal capacity can grow when additional elements are added.

### 8. VectorEnumeration

Demonstrates the older `Enumeration` API:

* `hasMoreElements()`
* `nextElement()`

`Enumeration` is historically associated with legacy collection classes such as `Vector`.

### 9. VectorObjectExample

Shows how custom Java objects can be stored in a `Vector`.

### 10. VectorVsArrayList

Provides a basic comparison between `Vector` and `ArrayList`.

## Key Concepts

* `Vector` is a resizable array implementation.
* Elements maintain insertion order.
* Duplicate elements are allowed.
* `null` elements are allowed.
* Elements can be accessed using indexes.
* `Vector` provides fast index-based access.
* `Vector` methods are synchronized by default.
* `Vector` is considered a legacy collection.

## Size and Capacity

`size()` returns the number of elements currently stored.

```java
vector.size();
```

`capacity()` returns the amount of storage currently available internally.

```java
vector.capacity();
```

For example:

```text
Size     → actual number of elements
Capacity → available internal storage
```

## Vector vs ArrayList

| Feature                   | Vector      | ArrayList |
| ------------------------- | ----------- | --------- |
| Resizable                 | Yes         | Yes       |
| Maintains insertion order | Yes         | Yes       |
| Allows duplicates         | Yes         | Yes       |
| Index access              | Yes         | Yes       |
| Synchronized              | Yes         | No        |
| Legacy collection         | Yes         | No        |
| Common modern choice      | Less common | Yes       |

`ArrayList` is generally preferred for modern applications when built-in synchronization is not required.

## Queue and Stack Behavior

`Vector` itself is a `List` implementation. It should not be confused with the `Queue` or `Deque` interfaces.

For stack behavior, Java provides `Stack`, although `Deque`/`ArrayDeque` is generally preferred for new code.

## Java Version

All examples in this section are compatible with **Java 8**.
