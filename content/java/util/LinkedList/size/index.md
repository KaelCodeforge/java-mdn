---
title: size()
compat: java.util.LinkedList#size
---

# size()

```java
public int size()
```

## 描述

返回列表中元素的个数。

`LinkedList` 内部维护了一个元素计数，`size()` 直接返回这个计数值，不需要遍历链表，时间是常数级。空列表的 `size()` 为 `0`；`add` / `remove` / `clear` 都会同步更新它。

## 返回值

返回当前列表中元素的个数，是非负的 `int`；空列表返回 `0`。

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#size-basic -->
```java
LinkedList<String> tracked = new LinkedList<>();
System.out.println("空列表 size() = " + tracked.size());
// => 空列表 size() = 0
tracked.add("a");
tracked.add("b");
tracked.add("c");
System.out.println("添加 3 个后 size() = " + tracked.size());
// => 添加 3 个后 size() = 3
tracked.remove("b");
System.out.println("移除 1 个后 size() = " + tracked.size());
// => 移除 1 个后 size() = 2
tracked.clear();
System.out.println("clear() 后 size() = " + tracked.size());
// => clear() 后 size() = 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#size}}

## 参见

- {{Jref java.util.LinkedList#clear}}：清空列表，大小归零
- {{Jref java.util.LinkedList#add-T}}：添加元素会改变大小
- {{Jref java.util.LinkedList#remove}}：删除元素会改变大小
- [`LinkedList`](../index.md) —— 这个类型的全部成员
