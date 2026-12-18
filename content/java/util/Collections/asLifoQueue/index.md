---
title: asLifoQueue()
compat: java.util.Collections#asLifoQueue
---

# asLifoQueue()

`Collections.asLifoQueue` 把一个 `Deque`（双端队列）包装成**后进先出（LIFO）的 `Queue` 视图**：队列的 `add` 映射到双端队列的 `push`，`remove` 映射到 `pop`，其余方法也一一对应。当某个 API 只接受 `Queue`，而你需要的是栈式后进先出顺序时用它。

```java
public static Queue<T> asLifoQueue(java.util.Deque<T> deque)
```

## 参数

<dl class="api-list">
<dt><code>deque</code></dt>
<dd>作为底层存储的双端队列，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `Queue<T>`：一个基于 `deque` 的 LIFO 队列视图（不是复制，修改互不影响除非通过同一底层）。对返回队列的每次方法调用都会恰好转换成对底层 `deque` 的一次调用，只有一个例外：`Queue.addAll` 会被实现为对底层 `deque` 调用一串 `addFirst`，所以后加入的元素会排在最前面。

## 示例

<!-- doctest java/util/Collections/CollectionsMembers011.java#asLifoQueue-basic -->
```java
Deque<String> deque = new ArrayDeque<String>();
Queue<String> queue = Collections.asLifoQueue(deque);
queue.add("first");
queue.add("second");
queue.add("third");
System.out.println("deque 内部顺序 -> " + deque);
// => deque 内部顺序 -> [third, second, first]
System.out.println("poll -> " + queue.poll());
// => poll -> third
System.out.println("poll -> " + queue.poll());
// => poll -> second
System.out.println("剩余 deque -> " + deque);
// => 剩余 deque -> [first]
System.out.println("queue.addAll -> " + queue.addAll(Arrays.asList("a", "b")));
// => queue.addAll -> true
System.out.println("addAll 后 deque -> " + deque);
// => addAll 后 deque -> [b, a, first]
System.out.println("再 poll -> " + queue.poll());
// => 再 poll -> b

// ---------- binarySearch ----------
```
<!-- /doctest -->

可以看到 `add` 把元素压到双端队列的头部，`poll` 从头部取出，顺序是后进先出；`addAll` 逐个 `addFirst` 后，最后传入的 `"b"` 排在了最前面。

## 版本兼容性

{{Compat java.util.Collections#asLifoQueue}}

## 参见

- {{Jref java.util.Deque#push}}
- {{Jref java.util.Collections#addAll}}
- [`Deque`](../Deque/index.md) / [`Queue`](../Queue/index.md)
- [`Collections`](../index.md)
