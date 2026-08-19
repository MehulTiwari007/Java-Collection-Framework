# TreeMap

This section covers `TreeMap`, sorted key-value storage, navigation methods, and custom key ordering.

## Examples

### 1. TreeMapBasic

Creates a `TreeMap` and stores key-value pairs.

### 2. TreeMapSortedKeys

Demonstrates that keys are maintained in natural sorted order.

### 3. TreeMapMethods

Demonstrates common Map operations:

* `put()`
* `get()`
* `containsKey()`
* `containsValue()`
* `size()`
* `remove()`

### 4. TreeMapFirstLast

Demonstrates:

* `firstKey()`
* `lastKey()`
* `firstEntry()`
* `lastEntry()`

### 5. TreeMapNavigation

Demonstrates navigation operations:

* `lowerKey()`
* `floorKey()`
* `ceilingKey()`
* `higherKey()`
* `lowerEntry()`
* `higherEntry()`

### 6. TreeMapDescending

Demonstrates descending key order using:

```java
treeMap.descendingMap();
```

### 7. TreeMapCustomComparator

Demonstrates custom ordering using a `Comparator`.

### 8. HashMapVsTreeMap

Compares basic behavior and performance characteristics of `HashMap` and `TreeMap`.

## Key Concepts

`TreeMap` stores key-value pairs while maintaining its keys in sorted order.

Example:

```java
TreeMap<Integer, String> map = new TreeMap<>();

map.put(30, "C");
map.put(10, "A");
map.put(20, "B");
```

The map is maintained in key order:

```text
{10=A, 20=B, 30=C}
```

## Internal Working

`TreeMap` is based on a balanced tree structure. In the standard Java implementation, it uses a **Red-Black Tree**.

Conceptually:

```text
TreeMap
   ↓
Red-Black Tree
   ↓
Sorted keys
```

This allows tree navigation and keeps the tree balanced.

## Comparable and Comparator

Keys use their natural ordering when no comparator is supplied.

For custom ordering, a `Comparator` can be provided:

```java
TreeMap<Integer, String> map =
        new TreeMap<>(Comparator.reverseOrder());
```

The comparator determines how keys are ordered.

## Navigation

`TreeMap` implements `NavigableMap`, which provides useful navigation methods:

```java
lowerKey()
floorKey()
ceilingKey()
higherKey()
lowerEntry()
higherEntry()
```

These methods are useful when finding keys immediately before, at, or after a given key.

## Descending Order

A reverse view can be obtained using:

```java
map.descendingMap();
```

This does not create a separately sorted copy of the map; it provides a reverse-order view.

## TreeMap vs HashMap

| Feature            | HashMap        | TreeMap  |
| ------------------ | -------------- | -------- |
| Key-value storage  | Yes            | Yes      |
| Duplicate keys     | No             | No       |
| Ordering           | Not guaranteed | Sorted   |
| Average `get()`    | O(1)           | O(log n) |
| Average `put()`    | O(1)           | O(log n) |
| Average `remove()` | O(1)           | O(log n) |
| First/last key     | No             | Yes      |
| Navigation methods | No             | Yes      |

## Null Handling

`TreeMap` does not permit a `null` key when using natural ordering.

Values can be `null`.

## Typical Complexity

| Operation          | Complexity |
| ------------------ | ---------: |
| `put()`            |   O(log n) |
| `get()`            |   O(log n) |
| `remove()`         |   O(log n) |
| `containsKey()`    |   O(log n) |
| `firstKey()`       |   O(log n) |
| `lastKey()`        |   O(log n) |
| Navigation methods |   O(log n) |

## When to Use

`TreeMap` is useful when:

* Keys need to remain sorted.
* Range or navigation operations are required.
* First/last keys are important.
* Ordered traversal is required.

## Java Version

All examples in this section are compatible with **Java 8**.
