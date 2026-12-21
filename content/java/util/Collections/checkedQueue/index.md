---
title: checkedQueue()
compat: java.util.Collections#checkedQueue
---

# checkedQueue()

```java
public static Queue<E> checkedQueue(java.util.Queue<E> queue, Class<E> type)
```

## 描述

`Collections.checkedQueue` 返回指定队列的**动态类型安全视图**：往队列里插入错误类型的元素（如 `offer`、`add`）会立刻抛 `ClassCastException`。它保留了 `Queue` 接口，适合 `ArrayDeque`、`PriorityQueue` 等实现。返回的是指定队列的动态类型安全**视图**（不是副本，也不等于原对象）：通过视图插入类型不符的元素会立刻抛 `ClassCastException`。只要生成视图时底层队列里没有类型错误的元素，并且之后都通过视图访问，就能保证底层队列不会混入错误类型的元素。视图与底层共享数据，通过底层做的修改在视图里同样可见。视图不把 `hashCode` / `equals` 委托给底层集合，而是使用 `Object` 的默认实现（为了保持 Set/List 的契约）。底层可序列化时视图也可序列化；`null` 被视为任意引用类型的合法值，底层允许插 `null` 时视图也允许。

## 参数

<dl class="api-list">
<dt><code>queue</code></dt>
<dd>要包成类型安全视图的队列，不能为 <code>null</code>。</dd>
<dt><code>type</code></dt>
<dd>视图允许存放的元素类型，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `Queue<E>`：指定队列的动态类型安全视图。写入错误类型抛 `ClassCastException`；视图与底层队列共享数据。

## 示例

**正确入队出队**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedQueue-basic -->
```java
Queue<String> dequeQueue = new ArrayDeque<String>();
Queue<String> checkedQueue = Collections.checkedQueue(dequeQueue, String.class);
checkedQueue.offer("a");
checkedQueue.offer("b");
System.out.println("peek -> " + checkedQueue.peek() + "，poll -> " + checkedQueue.poll());
// => peek -> a，poll -> a
System.out.println("剩余 -> " + checkedQueue);
// => 剩余 -> [b]
```
<!-- /doctest -->

**插入错误类型**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedQueue-wrong-type -->
```java
Queue<String> backingQueue = new ArrayDeque<String>(Arrays.asList("b"));
Queue rawQueue = (Queue) Collections.checkedQueue(backingQueue, String.class);
try {
    rawQueue.offer(Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("插入错误类型 -> " + e.getClass().getSimpleName());
// => 插入错误类型 -> ClassCastException
}
System.out.println("checkedQueue 仍为 -> " + rawQueue);
// => checkedQueue 仍为 -> [b]

// ---------- checkedSet ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#checkedQueue}}

## 参见

- {{Jref java.util.Collections#checkedCollection}}：类型安全视图的通用说明
- [`Queue`](../../Queue/)

- [`Collections`](../index.md)
