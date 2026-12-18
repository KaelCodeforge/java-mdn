---
title: size()
compat: java.util.ArrayDeque#size
---

# size()

```java
public int size()
```

## 描述

`ArrayDeque` 的 **`size()`** 返回 deque 中当前的元素个数。

## 返回值

返回 `int`，即 deque 中的元素数量。空 deque 返回 `0`；只要没有增删元素，结果就是稳定的，不会返回负数。

## 示例

**随增删变化**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#size-basic -->
```java
ArrayDeque<Integer> sized = new ArrayDeque<>();
System.out.println("空 deque 的 size() -> " + sized.size());
// => 空 deque 的 size() -> 0
sized.addLast(1);
sized.addLast(2);
sized.push(0);
System.out.println("加入 3 个元素后 size() -> " + sized.size());
// => 加入 3 个元素后 size() -> 3
sized.removeFirst();
sized.pollLast();
System.out.println("移除 2 个元素后 size() -> " + sized.size());
// => 移除 2 个元素后 size() -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#size}}

## 参见

- {{Jref java.util.ArrayDeque#isEmpty}}：判断是否为空
- {{Jref java.util.ArrayDeque#toArray}}：把全部元素导出为数组
- [`ArrayDeque`](../index.md)：这个类型的全部成员
