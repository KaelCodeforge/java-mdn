---
title: min()
compat: java.lang.Long#min
---

# min()

```java
public static long min(long value, long other)
```

## 描述

返回两个 `long` 中较小的那个，效果等同于调用 `Math.min(value, other)`。只做比较，不抛异常。

比较与参数顺序无关，所以可以直接作为方法引用传给归约，例如 `stream.reduce(Long::min)`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个操作数。</dd>
<dt><code>other</code></dt>
<dd>第二个操作数。</dd>
</dl>

## 返回值

返回 `value` 与 `other` 中较小的 `long`。两者相等时返回该值本身；`Long.MIN_VALUE` 与 `Long.MAX_VALUE` 也能直接比较，没有溢出问题。

## 示例

<!-- doctest java/lang/Long/LongExtrasMath.java#min-basic -->
```java
System.out.println("min(3, 9) = " + Long.min(3L, 9L));
// => min(3, 9) = 3
System.out.println("min(-5, -2) = " + Long.min(-5L, -2L));
// => min(-5, -2) = -5
System.out.println("min(Long.MIN_VALUE, Long.MAX_VALUE) = " + Long.min(Long.MIN_VALUE, Long.MAX_VALUE));
// => min(Long.MIN_VALUE, Long.MAX_VALUE) = -9223372036854775808
System.out.println("相等时：min(7, 7) = " + Long.min(7L, 7L));
// => 相等时：min(7, 7) = 7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#min}}

## 参见

- {{Jref java.lang.Long#max}}：取较大值
- {{Jref java.lang.Math#min}}：底层直接转发的实现
- [`Long`](../index.md) —— 这个类型的全部成员
