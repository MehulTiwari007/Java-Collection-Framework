# HashMap

This section covers `HashMap`, its commonly used operations, and the basic concepts behind hash-based key-value storage.

## Examples

### 1. HashMapBasic

Creates a `HashMap` and stores key-value pairs using `put()`.

### 2. HashMapPutGet

Demonstrates:

* `put()`
* `get()`
* Updating an existing value

### 3. HashMapMethods

Demonstrates:

* `size()`
* `containsKey()`
* `containsValue()`
* `remove()`
* `clear()`
* `isEmpty()`

### 4. HashMapIteration

Demonstrates iterating through key-value pairs using `entrySet()`.

### 5. HashMapKeySet

Demonstrates:

```java
map.keySet()
```

which provides a view of the keys.

### 6. HashMapValues

Demonstrates:

```java
map.values()
```

which provides a view of the values.

### 7. HashMapEntrySet

Demonstrates:

```java
map.entrySet()
```

and:

```java
entry.getKey();
entry.getValue();
```

### 8. HashMapNull

Demonstrates that `HashMap` can store:

* One `null` key
* Multiple `null` values

### 9. HashMapDuplicates

Demonstrates how duplicate keys behave.

When an existing key is inserted again, its previous value is replaced.

### 10. HashMapInternalWorking

Introduces the basic internal lookup process involving:

* `hashCode()`
* Hash calculation
* Bucket selection
* `equals()`
* Value retrieval

## Key Concepts

`HashMap` stores data in the form:

```text
Key → Value
```

Example:

```text
101 → Mehul
102 → Rahul
103 → Aman
```

### Keys

* Keys must be unique.
* A key can have only one value at a time.
* Inserting the same key again replaces its previous value.

### Values

* Duplicate values are allowed.
* Multiple keys can have the same value.

## Common Operations

```java
map.put(key, value);
map.get(key);
map.remove(key);
map.containsKey(key);
map.containsValue(value);
map.size();
map.isEmpty();
map.clear();
```

## Views Provided by HashMap

### `keySet()`

Returns a view containing the keys:

```java
for (Integer key : map.keySet()) {
    System.out.println(key);
}
```

### `values()`

Returns a view containing the values:

```java
for (String value : map.values()) {
    System.out.println(value);
}
```

### `entrySet()`

Returns key-value entries:

```java
for (Map.Entry<Integer, String> entry : map.entrySet()) {
    System.out.println(entry.getKey());
    System.out.println(entry.getValue());
}
```

When both key and value are required, `entrySet()` is generally the most convenient choice.

## Null Handling

`HashMap` allows:

```text
One null key
Multiple null values
```

Example:

```java
map.put(null, "Unknown");
map.put(101, null);
```

## Internal Working

A simplified view of insertion is:

```text
put(key, value)
      ↓
hashCode()
      ↓
hash calculation
      ↓
bucket selection
      ↓
store entry
```

For lookup:

```text
get(key)
   ↓
hashCode()
   ↓
bucket selection
   ↓
compare keys
   ↓
return value
```

The key comparison uses `equals()` when required.

In Java 8, heavily collided buckets can be converted to tree-based structures under the implementation's required conditions.

## `equals()` and `hashCode()`

Hash-based collections depend on a consistent relationship between these methods.

The important rule is:

> If two keys are equal according to `equals()`, they must return the same `hashCode()`.

This becomes especially important when custom objects are used as keys.

## Ordering

`HashMap` does not guarantee insertion order.

Do not rely on the order produced when iterating through a `HashMap`.

When insertion order is required, use:

```text
LinkedHashMap
```

When sorted keys are required, use:

```text
TreeMap
```

These will be covered in later sections.

## Typical Complexity

| Operation         | Average Complexity |
| ----------------- | -----------------: |
| `put()`           |               O(1) |
| `get()`           |               O(1) |
| `remove()`        |               O(1) |
| `containsKey()`   |               O(1) |
| `containsValue()` |               O(n) |

These are typical average-case expectations. Hash collisions can affect performance.

## Java Version

All examples in this section are compatible with **Java 8**.
