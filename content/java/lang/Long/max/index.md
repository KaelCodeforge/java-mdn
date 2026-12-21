---
title: max()
compat: java.lang.Long#max
---

# max()

```java
public static long max(long value, long other)
```

## 描述

返回两个 `long` 中较大的那个，效果等同于调用 `Math.max(value, other)`。只做比较，不抛异常。

比较与参数顺序无关，所以很适合作为方法引用传给归约，例如 `stream.reduce(Long::max)`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个操作数。</dd>
<dt><code>other</code></dt>
<dd>第二个操作数。</dd>
</dl>

## 返回值

返回 `value` 与 `other` 中较大的 `long`。两者相等时返回该值本身；`Long.MIN_VALUE` 与 `Long.MAX_VALUE` 也能直接比较，没有溢出问题。

## 示例

<!-- doctest java/lang/Long/LongExtrasMath.java#max-basic -->
```java
System.out.println("max(3, 9) = " + Long.max(3L, 9L));
// => max(3, 9) = 9
System.out.println("max(-5, -2) = " + Long.max(-5L, -2L));
// => max(-5, -2) = -2
System.out.println("max(Long.MIN_VALUE, Long.MAX_VALUE) = " + Long.max(Long.MIN_VALUE, Long.MAX_VALUE));
// => max(Long.MIN_VALUE, Long.MAX_VALUE) = 9223372036854775807
System.out.println("相等时：max(7, 7) = " + Long.max(7L, 7L));
// => 相等时：max(7, 7) = 7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#max}}

## 参见

- {{Jref java.lang.Long#min}}：取较小值
- {{Jref java.lang.Math#max}}：底层直接转发的实现
- [`Long`](../index.md) —— 这个类型的全部成员
