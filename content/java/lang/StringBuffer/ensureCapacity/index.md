---
title: ensureCapacity()
compat: java.lang.StringBuffer#ensureCapacity
---

# ensureCapacity()

```java
public void ensureCapacity(int minimumCapacity)
```

## 描述

`StringBuffer` 的 **`ensureCapacity`** 保证容量至少达到指定的最小值：如果当前容量小于参数，就重新分配一个更大的内部数组，避免后续多次追加时反复扩容。

扩容后的新容量取 `minimumCapacity` 与「旧容量的两倍加 2」两者中的较大者。如果 `minimumCapacity` 非正，本方法什么也不做直接返回。需要注意，之后对该对象的操作仍可能把实际容量降到请求值以下（例如 `trimToSize`）。

## 参数

<dl class="api-list">
<dt><code>minimumCapacity</code></dt>
<dd>期望的最小容量（以字符数计）。非正数时不做任何事。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**提前扩容与无效参数**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#ensureCapacity-basic -->
```java
{
StringBuffer sb = new StringBuffer();
System.out.println("初始 capacity -> " + sb.capacity());
// => 初始 capacity -> 16
sb.ensureCapacity(100);
System.out.println("ensureCapacity(100) -> " + sb.capacity());
// => ensureCapacity(100) -> 100
sb.ensureCapacity(50);
System.out.println("ensureCapacity(50) 后不变 -> " + sb.capacity());
// => ensureCapacity(50) 后不变 -> 100
sb.ensureCapacity(0);
sb.ensureCapacity(-5);
System.out.println("非正参数不动 -> " + sb.capacity() + "，length 仍为 " + sb.length());
// => 非正参数不动 -> 100，length 仍为 0

}
```
<!-- /doctest -->

**扩容规则：两倍加二或请求值**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#ensureCapacity-growth-rule -->
```java
{
StringBuffer small = new StringBuffer(10);
small.ensureCapacity(11);
System.out.println("10 扩到 11，按两倍加二 -> " + small.capacity());
// => 10 扩到 11，按两倍加二 -> 22
StringBuffer large = new StringBuffer(10);
large.ensureCapacity(100);
System.out.println("10 扩到 100 -> " + large.capacity());
// => 10 扩到 100 -> 100

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#ensureCapacity}}

## 参见

- {{Jref java.lang.StringBuffer#capacity}}：查看当前容量
- [`StringBuffer(...)`](../constructors/index.md)：构造时直接指定初始容量
- [`StringBuffer`](../index.md)：这个类型的全部成员
