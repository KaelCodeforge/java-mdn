---
title: trimToSize()
compat: java.lang.StringBuffer#trimToSize
---

# trimToSize()

```java
public void trimToSize()
```

## 描述

`StringBuffer` 的 **`trimToSize`** 尝试缩减内部存储：当缓冲区容量大于当前字符数时，把内部数组收缩到刚好容纳现有内容，以减少占用的内存。

调用后仍然可以正常追加内容，容量不足时会自动扩容。本方法只影响内部容量，不改变字符序列本身的内容与长度。规范只保证它会「尝试」缩减存储，容量具体如何变化以实现为准；调用后不建议依赖 `capacity()` 的精确数值。

## 返回值

没有返回值。

## 示例

**把容量收缩到当前长度**

<!-- doctest java/lang/StringBuffer/StringBufferJob043.java#trimToSize-basic -->
```java
StringBuffer trimmed = new StringBuffer(100);
trimmed.append("hello");
int capBefore = trimmed.capacity();
System.out.println("length -> " + trimmed.length() + "，capacity 起点 -> " + capBefore);
// => length -> 5，capacity 起点 -> 100
trimmed.trimToSize();
int capAfter = trimmed.capacity();
System.out.println("trimToSize 后 capacity -> " + capAfter);
// => trimToSize 后 capacity -> 5
System.out.println("capacity 缩减到 length -> " + (capAfter == trimmed.length()));
// => capacity 缩减到 length -> true
System.out.println("内容不变 -> " + trimmed);
// => 内容不变 -> hello
trimmed.trimToSize();
System.out.println("再次 trimToSize 后 capacity -> " + trimmed.capacity());
// => 再次 trimToSize 后 capacity -> 5
trimmed.append(" world");
System.out.println("修剪后仍可继续追加 -> " + trimmed);
// => 修剪后仍可继续追加 -> hello world
```
<!-- /doctest -->

**空缓冲区也能收缩**

<!-- doctest java/lang/StringBuffer/StringBufferJob043.java#trimToSize-empty -->
```java
StringBuffer empty = new StringBuffer(32);
System.out.println("空缓冲区初始 capacity -> " + empty.capacity());
// => 空缓冲区初始 capacity -> 32
empty.trimToSize();
System.out.println("trimToSize 后 capacity -> " + empty.capacity() + "，length -> " + empty.length());
// => trimToSize 后 capacity -> 0，length -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#trimToSize}}

## 参见

- {{Jref java.lang.StringBuffer#capacity}} —— 查看当前容量
- {{Jref java.lang.StringBuffer#ensureCapacity}} —— 反向操作，提前保证至少能容纳多少字符
- {{Jref java.lang.StringBuffer#length}} —— 当前字符数
- [`StringBuffer`](../index.md) —— 这个类型的全部成员
