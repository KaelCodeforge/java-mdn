---
title: toCollection()
compat: java.util.stream.Collectors#toCollection
---

# toCollection()

```java
public static Collector<T, ?, C> toCollection(java.util.function.Supplier<C> collectionFactory)
```

## 描述

`Collectors` 的 **`toCollection`** 返回一个把输入元素按遇到顺序累积到新集合的收集器，集合由 `collectionFactory` 创建。与 `toList` 不同，它允许指定最终的集合类型，例如 `TreeSet::new`、`ArrayDeque::new` 或 `LinkedList::new`。

元素按遇到顺序依次加入集合；因此 `ArrayList::new` / `ArrayDeque::new` / `LinkedList::new` 保留顺序，`TreeSet::new` 则按自然顺序排列并去重。每次收集会调用一次 `collectionFactory` 创建新容器。

## 参数

<dl class="api-list">
<dt><code>collectionFactory</code></dt>
<dd>生成新的空 <code>Collection</code> 的工厂函数（<code>Supplier</code>），决定结果的集合类型。</dd>
</dl>

## 返回值

返回 `Collector<T, ?, C>`，其中 `C extends Collection<T>` 由 `collectionFactory` 决定，收集结果就是该工厂创建并装入全部元素的集合实例。

## 示例

**收集为 TreeSet**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#toCollection-treeset -->
```java
Set<String> sorted = Stream.of("banana", "apple", "cherry", "apple")
        .collect(Collectors.toCollection(TreeSet::new));
System.out.println("TreeSet 排序去重 = " + sorted);
// => TreeSet 排序去重 = [apple, banana, cherry]
System.out.println("结果类型是 TreeSet = " + (sorted instanceof TreeSet));
// => 结果类型是 TreeSet = true
```
<!-- /doctest -->

**收集为 ArrayDeque**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#toCollection-arraydeque -->
```java
Deque<String> deque = Stream.of("b", "a", "b")
        .collect(Collectors.toCollection(ArrayDeque::new));
System.out.println("ArrayDeque 保留顺序与重复 = " + deque);
// => ArrayDeque 保留顺序与重复 = [b, a, b]
System.out.println("结果类型是 ArrayDeque = " + (deque instanceof ArrayDeque));
// => 结果类型是 ArrayDeque = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#toCollection}}

## 参见

- {{Jref java.util.stream.Collectors#toList}}：默认收集为列表
- {{Jref java.util.stream.Collectors#toConcurrentMap}}：收集为并发映射
- {{Jref java.util.stream.Collectors#collectingAndThen}}：收集后再做收尾变换
- [`Collectors`](../index.md)：这个类型的全部成员
