# Hashtable

This section covers Java's legacy `Hashtable` implementation and its differences from `HashMap`.

## Examples

### 1. HashtableBasic

Creates a `Hashtable` and stores key-value pairs using `put()`.

### 2. HashtableMethods

Demonstrates commonly used operations:

* `put()`
* `get()`
* `containsKey()`
* `containsValue()`
* `size()`
* `remove()`

### 3. HashtableDuplicateKeys

Shows that keys are unique and adding an existing key replaces its previous value.

### 4. HashtableNull

Demonstrates that `Hashtable` does not allow:

* `null` keys
* `null` values

### 5. HashtableIteration

Demonstrates iterating through key-value pairs using `entrySet()`.

### 6. HashMapVsHashtable

Compares the main characteristics of `HashMap` and `Hashtable`.

## Key Concepts

`Hashtable` is a legacy hash-based implementation of `Map`.

It stores data as:

```text
Key → Value
```

Example:

```text
101 → Mehul
102 → Rahul
103 → Aman
```

## Null Handling

Unlike `HashMap`, `Hashtable` does not allow `null` keys or `null` values.

These operations throw `NullPointerException`:

```java
table.put(null, "Mehul");
table.put(101, null);
```

## Synchronization

`Hashtable` methods are synchronized by default.

This is one of the main historical differences from `HashMap`.

However, `Hashtable` is considered a legacy collection and is generally not the first choice for new Java applications.

For modern concurrent applications, classes from:

```text
java.util.concurrent
```

are generally more appropriate.

## Hashtable vs HashMap

| Feature              | HashMap     | Hashtable   |
| -------------------- | ----------- | ----------- |
| Hash-based           | Yes         | Yes         |
| Duplicate keys       | No          | No          |
| `null` key           | One allowed | Not allowed |
| `null` values        | Allowed     | Not allowed |
| Synchronized methods | No          | Yes         |
| Legacy               | No          | Yes         |
| Modern usage         | Common      | Less common |

## Ordering

Neither `HashMap` nor `Hashtable` should be relied upon for sorted or insertion-order iteration.

Use:

```text
LinkedHashMap → insertion order
TreeMap       → sorted keys
```

when ordering is required.

## Java Version

All examples in this section are compatible with **Java 8**.
