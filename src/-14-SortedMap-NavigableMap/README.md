# SortedMap and NavigableMap

This section covers the `SortedMap` and `NavigableMap` interfaces and their relationship with `TreeMap`.

## Examples

### 1. SortedMapBasic

Demonstrates using `TreeMap` through the `SortedMap` interface.

### 2. SortedMapMethods

Demonstrates:

* `firstKey()`
* `lastKey()`
* `headMap()`
* `tailMap()`
* `subMap()`

### 3. NavigableMapBasic

Demonstrates using `TreeMap` through the `NavigableMap` interface.

### 4. NavigableMapNavigation

Demonstrates:

* `lowerKey()`
* `floorKey()`
* `ceilingKey()`
* `higherKey()`
* `lowerEntry()`
* `higherEntry()`

### 5. NavigableMapDescending

Demonstrates:

* `descendingMap()`
* `descendingKeySet()`

### 6. SortedMapVsNavigableMap

Compares the capabilities of the two interfaces.

## Interface Hierarchy

```text
Map
 ↓
SortedMap
 ↓
NavigableMap
 ↓
TreeMap
```

`TreeMap` implements `NavigableMap`, which extends `SortedMap`.

## SortedMap

`SortedMap` maintains its keys according to their natural ordering or according to a `Comparator` supplied when the map is created.

Important methods include:

```java
firstKey();
lastKey();
headMap();
tailMap();
subMap();
```

## NavigableMap

`NavigableMap` extends `SortedMap` and provides additional navigation operations.

For a map containing:

```text
10 20 30 40 50
```

the navigation methods work as follows:

```text
lower(30)    → 20
floor(30)    → 30
ceiling(35)  → 40
higher(30)   → 40
```

### Meaning

```text
lower   → strictly less than
floor   → less than or equal to
ceiling → greater than or equal to
higher  → strictly greater than
```

## Descending Views

`NavigableMap` provides:

```java
map.descendingMap();
map.descendingKeySet();
```

These provide reverse-order views of the map.

## Range Views

`SortedMap` provides useful range views:

```java
map.headMap(key);
map.tailMap(key);
map.subMap(fromKey, toKey);
```

These are useful when working with a range of sorted keys.

## SortedMap vs NavigableMap

| Feature          | SortedMap | NavigableMap |
| ---------------- | --------- | ------------ |
| Sorted keys      | Yes       | Yes          |
| `firstKey()`     | Yes       | Yes          |
| `lastKey()`      | Yes       | Yes          |
| `headMap()`      | Yes       | Yes          |
| `tailMap()`      | Yes       | Yes          |
| `subMap()`       | Yes       | Yes          |
| `lowerKey()`     | No        | Yes          |
| `floorKey()`     | No        | Yes          |
| `ceilingKey()`   | No        | Yes          |
| `higherKey()`    | No        | Yes          |
| Descending views | No        | Yes          |

## Relationship With TreeMap

A common implementation is:

```java
SortedMap<Integer, String> map = new TreeMap<>();
```

or:

```java
NavigableMap<Integer, String> map = new TreeMap<>();
```

Programming against the interface makes the code less dependent on the concrete implementation.

## Java Version

All examples in this section are compatible with **Java 8**.
