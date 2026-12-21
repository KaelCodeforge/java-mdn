---
title: capacity()
compat: java.lang.StringBuffer#capacity
---

# capacity()

```java
public int capacity()
```

## 描述

`StringBuffer` 的 **`capacity`** 返回当前容量：在触发重新分配内部数组之前，还能容纳多少字符的存储空间。

容量总是大于等于 `length()`。新建的无参缓冲容量是 16；用字符串初始化时容量是 `16` 加字符串长度。内部数组溢出时会自动扩容，新容量取「`minimumCapacity` 与旧容量两倍加 2 中的较大者」。

## 返回值

返回 `int`：当前内部字符数组的长度，即不需要扩容就能容纳的字符数（按 UTF-16 代码单元计）。它不等同于 `length()`：字符可能只占用了容量的一部分。

## 示例

**初始容量与内容长度的区别**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#capacity-basic -->
```java
{
StringBuffer sb = new StringBuffer();
System.out.println("初始 length -> " + sb.length() + "，capacity -> " + sb.capacity());
// => 初始 length -> 0，capacity -> 16
sb.append("hello");
System.out.println("append 后 length -> " + sb.length() + "，capacity -> " + sb.capacity());
// => append 后 length -> 5，capacity -> 16
StringBuffer fromString = new StringBuffer("hello");
System.out.println("new StringBuffer(\"hello\") capacity -> " + fromString.capacity());
// => new StringBuffer("hello") capacity -> 21

}
```
<!-- /doctest -->

**容量用完后的自动扩容**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#capacity-growth -->
```java
{
StringBuffer sb = new StringBuffer();
sb.append("0123456789");
System.out.println("长度 10 -> capacity " + sb.capacity());
// => 长度 10 -> capacity 16
sb.append("0123456789");
System.out.println("长度 20 -> capacity " + sb.capacity());
// => 长度 20 -> capacity 34
sb.ensureCapacity(100);
System.out.println("ensureCapacity(100) 后 capacity -> " + sb.capacity());
// => ensureCapacity(100) 后 capacity -> 100

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#capacity}}

## 参见

- {{Jref java.lang.StringBuffer#length}}：当前字符数，永远不超过容量
- {{Jref java.lang.StringBuffer#ensureCapacity}}：提前保证容量足够
- [`StringBuffer(...)`](../constructors/index.md)：构造时如何指定初始容量
- [`StringBuffer`](../index.md)：这个类型的全部成员
