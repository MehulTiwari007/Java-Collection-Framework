# TreeSet

This section covers `TreeSet`, sorted sets, navigation methods, and ordering using `Comparable` and `Comparator`.

## Examples

### 1. TreeSetBasic

Creates a `TreeSet` and demonstrates that elements are maintained in sorted order.

### 2. TreeSetSortedOrder

Shows natural ordering with `String` elements.

### 3. TreeSetMethods

Demonstrates commonly used methods:

* `add()`
* `contains()`
* `size()`
* `remove()`
* `clear()`
* `isEmpty()`

### 4. TreeSetFirstLast

Demonstrates navigation methods:

* `first()`
* `last()`
* `lower()`
* `higher()`
* `floor()`
* `ceiling()`

### 5. TreeSetVsHashSet

Compares `TreeSet` with `HashSet`.

### 6. TreeSetInternalWorking

Demonstrates the sorted behavior of `TreeSet` and introduces its tree-based internal structure.

### 7. TreeSetComparable

Demonstrates custom sorting using `Comparable` and `compareTo()`.

### 8. TreeSetComparator

Demonstrates custom sorting using `Comparator` and `compare()`.

### 9. TreeSetLambdaComparator

Demonstrates Java 8 lambda syntax for providing a `Comparator`.

### 10. TreeSetDescending

Demonstrates descending order using:

```java id="k1quro"
Comparator.reverseOrder()
```

## Key Concepts

* `TreeSet` stores unique elements.
* Duplicate elements are not allowed.
* Elements are maintained in sorted order.
* `TreeSet` does not provide index-based access.
* The default ordering is natural ordering.
* Custom ordering can be provided using a `Comparator`.
* `TreeSet` supports navigation operations such as `lower()`, `higher()`, `floor()`, and `ceiling()`.

## Internal Working

In the standard Java implementation, `TreeSet` is backed by a `TreeMap`.

Conceptually:

```text id="k5n4sh"
TreeSet
   ↓
TreeMap
   ↓
Red-Black Tree
```

The tree remains balanced while elements are added and removed.

This gives typical logarithmic complexity for major operations.

## Comparable

`Comparable` defines the natural ordering of a class.

Example:

```java id="8f0yuj"
class Student implements Comparable<Student> {

    @Override
    public int compareTo(Student other) {
        return this.age - other.age;
    }
}
```

The comparison result determines the order of elements.

## Comparator

`Comparator` allows a sorting rule to be supplied separately from the class.

Example:

```java id="k8e63y"
Comparator<Student> comparator =
        (s1, s2) -> s1.name.compareTo(s2.name);
```

This makes it possible to have different ordering rules without changing the original class.

## Java 8 Lambda

Java 8 makes simple comparators shorter:

```java id="8s9j8n"
TreeSet<Student> students =
        new TreeSet<>((s1, s2) -> s1.age - s2.age);
```

## Ordering

### Natural ascending order

```java id="v4myx2"
TreeSet<Integer> numbers = new TreeSet<>();
```

Result:

```text id="q6v6y5"
[10, 20, 30, 40, 50]
```

### Descending order

```java id="k7u5sy"
TreeSet<Integer> numbers =
        new TreeSet<>(Comparator.reverseOrder());
```

Result:

```text id="07h0k3"
[50, 40, 30, 20, 10]
```

## TreeSet vs HashSet

| Feature              | HashSet        | TreeSet    |
| -------------------- | -------------- | ---------- |
| Duplicates           | No             | No         |
| Ordering             | Not guaranteed | Sorted     |
| Index access         | No             | No         |
| Average `contains()` | O(1)           | O(log n)   |
| `first()` / `last()` | No             | Yes        |
| Navigation methods   | No             | Yes        |
| Ordering mechanism   | Hashing        | Comparison |

## Typical Complexity

| Operation    | Complexity |
| ------------ | ---------: |
| `add()`      |   O(log n) |
| `remove()`   |   O(log n) |
| `contains()` |   O(log n) |
| `first()`    |   O(log n) |
| `last()`     |   O(log n) |
| `lower()`    |   O(log n) |
| `higher()`   |   O(log n) |
| `floor()`    |   O(log n) |
| `ceiling()`  |   O(log n) |

## Important Note

For objects stored in a `TreeSet`, the comparison result is used to determine ordering and uniqueness.

If the comparison returns `0`, the `TreeSet` treats the elements as equivalent for set purposes.

Therefore, the comparison logic should be designed carefully.

## Java Version

All examples in this section are compatible with **Java 8**.
