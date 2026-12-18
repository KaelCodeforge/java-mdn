---
title: clear()
compat: java.util.AbstractQueue#clear
---

# clear()

```java
public void clear()
```

## 描述

移除此队列中的所有元素。调用返回后队列为空。

`AbstractQueue` 的实现反复调用 {{Jref java.util.Queue#poll}}，直到它返回 `null` 为止。因此它依赖「`poll` 返回 `null` 表示队列已空」这一约定，子类队列必须不允许 `null` 元素。对已经是空的队列调用 `clear` 不会做任何事，也不会抛异常。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/AbstractQueue/AbstractQueueBasics.java#clear -->
```java
BoundedQueue<String> full = new BoundedQueue<String>(3);
full.addAll(Arrays.asList("a", "b", "c"));
System.out.println("清空前: " + full + "，size=" + full.size());
// => 清空前: [a, b, c]，size=3
full.clear();
System.out.println("清空后: " + full + "，isEmpty=" + full.isEmpty() + "，peek=" + full.peek());
// => 清空后: []，isEmpty=true，peek=null
full.clear();
System.out.println("对空队列再次 clear 不抛异常: isEmpty=" + full.isEmpty());
// => 对空队列再次 clear 不抛异常: isEmpty=true
```
<!-- /doctest -->

清空前队列有 3 个元素、`size()` 为 3；`clear()` 之后队列变成 `[]`，`isEmpty()` 为 `true`，`peek()` 返回 `null`。对已经清空的队列再次调用 `clear()` 也安全返回。

## 版本兼容性

{{Compat java.util.AbstractQueue#clear}}

## 参见

- {{Jref java.util.Queue#poll}} —— `clear` 反复调用的底层方法
- {{Jref java.util.AbstractQueue#remove}} —— 单次取出并移除队头
- {{Jref java.util.AbstractQueue#addAll}} —— 批量入队
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员
