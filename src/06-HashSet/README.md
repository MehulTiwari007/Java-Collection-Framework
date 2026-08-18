# HashSet

This section covers the `HashSet` collection and the concepts behind unique element storage and hash-based lookup.

## Examples

### 1. HashSetBasic

Creates a `HashSet` and adds elements using `add()`.

### 2. HashSetConstructors

Demonstrates:

* Default constructor
* Initial capacity
* Initial capacity with load factor
* Collection constructor

### 3. HashSetAddRemove

Demonstrates:

* `add()`
* `remove()`

### 4. HashSetMethods

Demonstrates:

* `size()`
* `isEmpty()`
* `contains()`
* `clear()`

### 5. HashSetDuplicates

Shows how `HashSet` prevents duplicate elements.

### 6. HashSetIteration

Demonstrates:

* enhanced `for` loop
* `Iterator`

`HashSet` does not provide index-based access.

### 7. HashSetCollectionMethods

Demonstrates:

* `addAll()`
* `containsAll()`
* `removeAll()`
* `retainAll()`

These methods can be used for common set operations such as combining, comparing, and keeping common elements.

### 8. HashSetNull

Demonstrates that a `HashSet` can contain one `null` element.

### 9. HashSetObjectExample

Shows how custom objects can be stored in a `HashSet`.

It also demonstrates why `equals()` and `hashCode()` are important when storing custom objects in hash-based collections.

### 10. HashSetOrdering

Demonstrates that `HashSet` does not guarantee iteration order.

## Key Concepts

* `HashSet` stores unique elements.
* Duplicate elements are ignored.
* Insertion order is not guaranteed.
* Elements are not accessed using indexes.
* `HashSet` allows one `null` element.
* It is based on hashing for efficient lookup.
* `contains()` and `remove()` are commonly used for lookup and deletion.
* Custom objects should implement `equals()` and `hashCode()` consistently.

## Common Operations

```java
set.add(element);
set.remove(element);
set.contains(element);
set.size();
set.isEmpty();
set.clear();
```

## Collection Operations

```java
set.addAll(otherSet);
set.containsAll(otherSet);
set.removeAll(otherSet);
set.retainAll(otherSet);
```

These operations are useful for working with multiple sets.

## Duplicate Handling

For example:

```java
HashSet<String> names = new HashSet<>();

names.add("Java");
names.add("Java");
```

Only one `"Java"` is stored.

## Ordering

`HashSet` does not guarantee insertion order or sorted order.

When ordering is required, other Set implementations are more suitable:

* `LinkedHashSet` → maintains insertion order
* `TreeSet` → maintains sorted order

These will be covered separately.

## Custom Objects

When objects are stored in a `HashSet`, `equals()` and `hashCode()` determine whether two objects are considered equal.

The general rule is:

> Objects that are equal according to `equals()` should return the same `hashCode()`.

## Typical Performance

| Operation    | Typical Complexity |
| ------------ | -----------------: |
| `add()`      |       O(1) average |
| `remove()`   |       O(1) average |
| `contains()` |       O(1) average |
| `size()`     |               O(1) |

These are average-case expectations. Hash collisions can affect performance.

## Java Version

All examples in this section are compatible with **Java 8**.
