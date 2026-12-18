---
title: size()
compat: java.util.Deque#size
---

# size()

```java
public abstract int size()
```

## 描述

`Deque` 的 **`size`** 返回这个双端队列当前包含的元素个数，没有元素时返回 `0`。

从两端插入或删除元素都会相应地增加或减少 `size`；重复元素按各自占一个名额计数。要判断队列是否为空，用 `isEmpty()` 或 `size() == 0` 都可以。

## 返回值

返回 `int`：队列中当前元素的个数，空队列返回 `0`，不会返回负数。它返回的是元素个数，不是容量；也不表示某个元素在队列里的位置。

## 示例

**插入、删除与清空后的元素个数**

<!-- doctest java/util/Deque/DequeJob042.java#size-basic -->
```java
{
Deque<String> deque = new ArrayDeque<>();
System.out.println("空队列 size -> " + deque.size() + "，isEmpty -> " + deque.isEmpty());
// => 空队列 size -> 0，isEmpty -> true
deque.addLast("a");
deque.addLast("b");
deque.addFirst("c");
System.out.println("加入三个后 size -> " + deque.size() + "，内容 " + deque);
// => 加入三个后 size -> 3，内容 [c, a, b]
deque.pollFirst();
System.out.println("pollFirst 后 size -> " + deque.size() + "，内容 " + deque);
// => pollFirst 后 size -> 2，内容 [a, b]
deque.clear();
System.out.println("clear 后 size -> " + deque.size());
// => clear 后 size -> 0

}
```
<!-- /doctest -->

**重复元素各算一个**

<!-- doctest java/util/Deque/DequeJob042.java#size-duplicates -->
```java
{
Deque<String> deque = new LinkedList<>(Arrays.asList("a", "a", "a"));
System.out.println("三个相同元素 size -> " + deque.size());
// => 三个相同元素 size -> 3
boolean removed = deque.removeFirstOccurrence("a");
System.out.println("removeFirstOccurrence(a) -> " + removed + "，size -> " + deque.size());
// => removeFirstOccurrence(a) -> true，size -> 2
System.out.println("元素内容 -> " + deque);
// => 元素内容 -> [a, a]

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#size}}

## 参见

- {{Jref java.util.Deque#removeFirstOccurrence}}：按值删除元素后 `size` 会减一
- {{Jref java.util.Deque#removeLast}}：删除一个元素后 `size` 会减一
- [`Deque`](../index.md)：这个类型的全部成员
