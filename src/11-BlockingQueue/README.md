# BlockingQueue

This section covers `BlockingQueue` and its use in producer-consumer style processing.

## Examples

### 1. BlockingQueueBasic

Creates a `BlockingQueue` using `LinkedBlockingQueue` and demonstrates:

* `put()`
* `take()`

### 2. ArrayBlockingQueueExample

Demonstrates `ArrayBlockingQueue` with a fixed capacity.

### 3. BlockingQueuePutTake

Shows how:

* `put()` adds an element and waits when the queue is full.
* `take()` removes an element and waits when the queue is empty.

### 4. BlockingQueueOfferPoll

Demonstrates:

* `offer()`
* `poll()`

Unlike `put()` and `take()`, these methods do not wait indefinitely.

### 5. ProducerConsumerExample

Demonstrates a simple producer-consumer pattern using:

* `Thread`
* `BlockingQueue`
* `put()`
* `take()`

## Key Concepts

`BlockingQueue` is part of:

```java id="j53v2p"
java.util.concurrent
```

It extends the normal queue idea by providing operations that can **block and wait** when the queue cannot currently complete the requested operation.

## `put()` vs `offer()`

```text id="kjdnqv"
put()
→ waits if the queue is full

offer()
→ returns false if the queue is full
```

## `take()` vs `poll()`

```text id="qvkgic"
take()
→ waits if the queue is empty

poll()
→ returns null if the queue is empty
```

## Example

```java id="0g3r9l"
BlockingQueue<Integer> queue =
        new LinkedBlockingQueue<>(2);
```

The queue can hold a limited number of elements when a bounded implementation is used.

## Common Implementations

### ArrayBlockingQueue

* Bounded queue
* Fixed capacity
* Useful when a known maximum queue size is required

### LinkedBlockingQueue

* Linked-node based queue
* Can be bounded or effectively unbounded depending on the constructor
* Commonly used in producer-consumer scenarios

### PriorityBlockingQueue

* Thread-safe priority queue
* Elements are processed according to priority rather than normal FIFO order

Other implementations such as `DelayQueue` can be used for specialized scheduling scenarios.

## Producer-Consumer Pattern

A common design is:

```text id="lx88rq"
Producer
    ↓
BlockingQueue
    ↓
Consumer
```

The producer adds work to the queue while the consumer removes and processes it.

The queue helps coordinate situations where the producer and consumer operate at different speeds.

## Important Difference

| Feature              | Queue            | BlockingQueue             |
| -------------------- | ---------------- | ------------------------- |
| FIFO-style behavior  | Yes              | Depends on implementation |
| Blocking operations  | No               | Yes                       |
| `offer()` / `poll()` | Yes              | Yes                       |
| `put()` / `take()`   | No               | Yes                       |
| Thread-oriented use  | Not specifically | Yes                       |

## Java Version

All examples in this section are compatible with **Java 8**.
