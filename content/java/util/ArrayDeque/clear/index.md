---
title: clear()
compat: java.util.ArrayDeque#clear
---

# clear()

```java
public void clear()
```

## 描述

`ArrayDeque` 的 **`clear`** 移除双端队列中的所有元素，调用返回后队列为空（`isEmpty()` 为 `true`、`size()` 为 0）。

实现上会把内部数组的槽位逐个置空，便于垃圾回收，并把头尾下标复位；清空后的队列可以继续正常使用。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#clear-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
System.out.println("clear 前 -> " + deque + "，size=" + deque.size());
// => clear 前 -> [a, b, c]，size=3
deque.clear();
System.out.println("clear 后 -> " + deque + "，size=" + deque.size() + "，isEmpty=" + deque.isEmpty());
// => clear 后 -> []，size=0，isEmpty=true

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#clear}}

## 参见

- {{Jref java.util.ArrayDeque#isEmpty}}：判断队列是否为空
- {{Jref java.util.ArrayDeque#poll}}：逐个移除并返回元素
- {{Jref java.util.ArrayDeque#size}}：队列中的元素个数
- [`ArrayDeque`](../index.md)：这个类型的全部成员
