# Java Collection Framework

A structured Java repository containing practical examples of the **Java Collection Framework**, core collection concepts, commonly used methods, internal behavior, comparisons, and real-world DSA applications.

All examples in this repository are written with **Java 8 compatibility** in mind.

## 📚 Topics Covered

### Arrays & Foundation

* Object Arrays
* Array basics
* Array limitations
* Why Collections are needed
* Collection Framework overview

### List

* ArrayList
* LinkedList
* Vector
* Stack
* List operations
* Iterator
* ListIterator
* Size and capacity
* Generics
* Custom objects
* Comparable and Comparator usage

### Set

* HashSet
* LinkedHashSet
* TreeSet
* SortedSet
* NavigableSet
* Duplicate handling
* Ordering
* `equals()`
* `hashCode()`
* Comparable
* Comparator

### Queue

* Queue
* LinkedList as Queue
* PriorityQueue
* BlockingQueue
* Deque
* ArrayDeque
* FIFO and LIFO behavior
* Producer-Consumer concept
* Min Heap
* Max Heap

### Map

* Map basics
* HashMap
* LinkedHashMap
* TreeMap
* SortedMap
* NavigableMap
* Hashtable
* Key-value operations
* `keySet()`
* `values()`
* `entrySet()`
* Map ordering
* Navigation methods

## 🗂️ Repository Structure

```text
JAVA-COLLECTION-FRAMEWORK/
│
├── src/
│   │
│   ├── 01-Object-Array/
│   │
│   ├── 02-ArrayList/
│   │
│   ├── 03-LinkedList/
│   │
│   ├── 04-Vector/
│   │
│   ├── 05-Stack/
│   │
│   ├── 06-HashSet/
│   │
│   ├── 07-LinkedHashSet/
│   │
│   ├── 08-TreeSet/
│   │
│   ├── 09-Queue/
│   │
│   ├── 10-Map/
│   │   ├── 01-Map-Basics/
│   │   └── ...
│   │
│   ├── -11-HashMap/
│   ├── -12-LinkedHashMap/
│   ├── -13-TreeMap/
│   ├── -14-SortedMap-NavigableMap/
│   └── -15-Hashtable/
│
├── README.md
└── .gitignore
```

## 🔑 Important Concepts

This repository focuses not only on API methods but also on understanding how the collections behave.

### List

```text
ArrayList
→ Fast index-based access
→ Resizable array

LinkedList
→ Linked nodes
→ Efficient operations at the ends

Vector
→ Legacy synchronized List

Stack
→ LIFO behavior
→ Legacy stack implementation
```

### Set

```text
HashSet
→ Unique elements
→ No guaranteed order

LinkedHashSet
→ Unique elements
→ Insertion order

TreeSet
→ Unique elements
→ Sorted order
```

### Queue

```text
Queue
→ FIFO

PriorityQueue
→ Priority-based removal

BlockingQueue
→ Queue + blocking behavior

Deque
→ Operations from both ends

ArrayDeque
→ Efficient Deque implementation
```

### Map

```text
HashMap
→ Key-value storage
→ Hash-based lookup

LinkedHashMap
→ Key-value storage
→ Predictable insertion/access order

TreeMap
→ Key-value storage
→ Sorted keys

Hashtable
→ Legacy synchronized Map
```

## ⚙️ Collection Hierarchy

A simplified view:

```text
Iterable
   |
Collection
   |
   +--- List
   |      +--- ArrayList
   |      +--- LinkedList
   |      +--- Vector
   |      +--- Stack
   |
   +--- Set
   |      +--- HashSet
   |      +--- LinkedHashSet
   |      +--- SortedSet
   |             +--- NavigableSet
   |                    +--- TreeSet
   |
   +--- Queue
          +--- PriorityQueue
          +--- Deque
                 +--- ArrayDeque
                 +--- LinkedList


Map
 |
 +--- HashMap
 +--- LinkedHashMap
 +--- SortedMap
 |      +--- NavigableMap
 |             +--- TreeMap
 |
 +--- Hashtable
```

## 🧠 Important Java Concepts

The repository also explores concepts that are important when working with collections:

* Generics
* Autoboxing and Unboxing
* `equals()`
* `hashCode()`
* Comparable
* Comparator
* Iterator
* ListIterator
* Collection views
* Ordering
* Duplicate handling
* Null handling
* Capacity
* Load factor
* Hashing
* Hash collisions
* Rehashing
* Fail-fast behavior
* Thread-safe collections

## 🔍 Common Methods

### List

```java
add()
get()
set()
remove()
contains()
size()
isEmpty()
clear()
addAll()
removeAll()
retainAll()
```

### Set

```java
add()
remove()
contains()
size()
isEmpty()
clear()
addAll()
containsAll()
removeAll()
retainAll()
```

### Map

```java
put()
get()
remove()
containsKey()
containsValue()
size()
isEmpty()
clear()
keySet()
values()
entrySet()
```

### Queue

```java
offer()
poll()
peek()
element()
```

### Deque

```java
addFirst()
addLast()
removeFirst()
removeLast()
peekFirst()
peekLast()
```

## ⏱️ Typical Complexity

| Collection    | Access / Lookup |         Insert |            Remove |
| ------------- | --------------: | -------------: | ----------------: |
| ArrayList     |   O(1) by index | O(1) amortized |              O(n) |
| LinkedList    |   O(n) by index |   O(1) at ends |      O(1) at ends |
| HashSet       |    O(1) average |   O(1) average |      O(1) average |
| LinkedHashSet |    O(1) average |   O(1) average |      O(1) average |
| TreeSet       |        O(log n) |       O(log n) |          O(log n) |
| HashMap       |    O(1) average |   O(1) average |      O(1) average |
| LinkedHashMap |    O(1) average |   O(1) average |      O(1) average |
| TreeMap       |        O(log n) |       O(log n) |          O(log n) |
| PriorityQueue |   O(1) `peek()` |       O(log n) | O(log n) `poll()` |

These are typical complexity expectations and may vary depending on the operation and implementation details.

## 💻 Java Version

This repository is built for:

```text
Java 8
```

The examples intentionally avoid Java APIs introduced after Java 8.

## 🛠️ Tools

* Java 8
* IntelliJ IDEA
* Git
* GitHub

## 🎯 Purpose

This repository is maintained as a practical Java reference and coding practice repository.

The focus is on:

* Understanding collection behavior
* Practicing commonly used methods
* Comparing implementations
* Understanding performance
* Learning internal concepts
* Applying collections to DSA problems
* Improving Java programming fundamentals

## 📈 Progress

The repository is organized section by section, with each collection implemented through small, focused Java programs.

Each section contains its own examples and README describing the concepts covered.

## 👨‍💻 Author

**Mehul Tiwari**

B.Tech Computer Science
Java | Data Structures & Algorithms | SQL | Spring Boot | Backend Development

GitHub:
https://github.com/MehulTiwari007

## ⭐ Repository Goal

Build a strong and practical understanding of the Java Collection Framework and use that knowledge effectively in **DSA, interviews, and Java backend development**.
