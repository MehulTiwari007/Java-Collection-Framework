# LinkedHashSet

This section covers `LinkedHashSet` and its main difference from `HashSet`: maintaining insertion order while preventing duplicates.

## Examples

### 1. LinkedHashSetBasic

Creates a `LinkedHashSet` and adds elements using `add()`.

### 2. LinkedHashSetOrder

Demonstrates that elements are iterated in the order in which they were inserted.

### 3. LinkedHashSetDuplicates

Shows that duplicate elements are ignored while insertion order is preserved.

### 4. LinkedHashSetMethods

Demonstrates commonly used methods:

* `add()`
* `contains()`
* `size()`
* `remove()`
* `clear()`
* `isEmpty()`

### 5. HashSetVsLinkedHashSet

Compares the basic behavior of `HashSet` and `LinkedHashSet`.

## Key Concepts

* `LinkedHashSet` stores unique elements.
* Duplicate elements are ignored.
* Elements maintain insertion order during iteration.
* It is hash-based like `HashSet`.
* It does not provide index-based access.
* It can store one `null` element.
* It generally requires more memory than `HashSet` because it maintains links to preserve order.

## LinkedHashSet vs HashSet

| Feature              | HashSet        | LinkedHashSet |
| -------------------- | -------------- | ------------- |
| Duplicates           | Not allowed    | Not allowed   |
| Insertion order      | Not guaranteed | Preserved     |
| Hash-based           | Yes            | Yes           |
| Average `add()`      | O(1)           | O(1)          |
| Average `contains()` | O(1)           | O(1)          |
| Average `remove()`   | O(1)           | O(1)          |

The main reason to choose `LinkedHashSet` over `HashSet` is when you need **uniqueness and predictable insertion-order iteration**.

## Common Use Cases

`LinkedHashSet` is useful when you need to:

* Remove duplicates while keeping the original order
* Maintain a predictable iteration order
* Store unique values without using indexes

### Example

```java
LinkedHashSet<String> names = new LinkedHashSet<>();

names.add("Java");
names.add("Spring");
names.add("Java");
names.add("SQL");
```

The resulting set contains:

```text
[Java, Spring, SQL]
```

The duplicate `"Java"` is ignored and the insertion order is maintained.

## Java Version

All examples in this section are compatible with **Java 8**.
