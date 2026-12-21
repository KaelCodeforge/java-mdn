---
title: ArrayDeque(...)
compat: java.util.ArrayDeque#constructors
---

# ArrayDeque(...)

```java
public ArrayDeque()
public ArrayDeque(java.util.Collection<? extends E> collection)
public ArrayDeque(int initialCapacity)
```

## 描述

`ArrayDeque` 提供三个构造器：无参构造器创建初始容量足以容纳 16 个元素的空双端队列；指定容量构造器按给定数量的下界分配初始数组；集合构造器把另一个集合的元素按迭代顺序复制进新队列。

三个构造器创建的都是空队列或只含传入元素的新队列，初始容量只是底层环形数组的起点；队列没有容量上限，元素多到装不下时会自动扩容，所以构造时给的容量并不是限制。

使用集合构造器时顺序很重要：集合迭代器**第一个返回的元素成为队头**（front），后续元素依次排在后面，与集合的迭代顺序一致。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要放进双端队列的集合，元素按该集合迭代器返回的顺序复制，第一个返回的元素成为队头；不能为 <code>null</code>。</dd>
<dt><code>initialCapacity</code></dt>
<dd>初始容量的下界，对应 javadoc 中的 <code>numElements</code>：只保证初始数组至少能放下这么多元素，不是上限，也不是 <code>size()</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 集合构造器的 `collection` 为 `null` | `NullPointerException` |

## 示例

**无参构造器：初始容量可容纳 16 个元素**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#constructors-default -->
```java
{
ArrayDeque<String> empty = new ArrayDeque<>();
System.out.println("isEmpty -> " + empty.isEmpty());
// => isEmpty -> true
System.out.println("size    -> " + empty.size());
// => size    -> 0
empty.add("x");
System.out.println("添加后 -> " + empty);
// => 添加后 -> [x]

}
```
<!-- /doctest -->

**指定初始容量：只是下界，写满后会自动扩容**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#constructors-capacity -->
```java
{
ArrayDeque<Integer> sized = new ArrayDeque<>(100);
System.out.println("初始容量 100 的 size -> " + sized.size());
// => 初始容量 100 的 size -> 0
System.out.println("isEmpty -> " + sized.isEmpty());
// => isEmpty -> true
ArrayDeque<Integer> small = new ArrayDeque<>(1);
for (int i = 0; i < 5; i++) {
    small.add(i);
}
System.out.println("小容量自动扩容后 -> " + small);
// => 小容量自动扩容后 -> [0, 1, 2, 3, 4]

}
```
<!-- /doctest -->

**集合构造器：保持迭代顺序，首元素成为队头**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#constructors-collection -->
```java
{
List<String> source = Arrays.asList("a", "b", "c");
ArrayDeque<String> copy = new ArrayDeque<>(source);
System.out.println("内容 -> " + copy);
// => 内容 -> [a, b, c]
System.out.println("第一个 -> " + copy.getFirst() + "，最后一个 -> " + copy.getLast());
// => 第一个 -> a，最后一个 -> c
try {
    new ArrayDeque<String>((java.util.Collection<String>) null);
} catch (NullPointerException ex) {
    System.out.println("collection 为 null -> " + ex.getClass().getName());
// => collection 为 null -> java.lang.NullPointerException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#ArrayDeque, java.util.ArrayDeque#ArrayDeque-Collection, java.util.ArrayDeque#ArrayDeque-int}}

## 参见

- {{Jref java.util.ArrayDeque#addLast}}：向队尾追加元素
- {{Jref java.util.ArrayDeque#addFirst}}：向队头插入元素
- [`ArrayDeque`](../index.md)：这个类型的全部成员
