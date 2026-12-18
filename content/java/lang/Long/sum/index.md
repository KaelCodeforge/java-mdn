---
title: sum()
compat: java.lang.Long#sum
---

# sum()

```java
public static long sum(long value, long other)
```

## 描述

把两个 `long` 按 `+` 运算符相加并返回结果。它主要方便当作方法引用使用，例如 `stream.reduce(0L, Long::sum)`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个操作数。</dd>
<dt><code>other</code></dt>
<dd>第二个操作数。</dd>
</dl>

## 返回值

返回 `value + other` 的 `long` 结果。溢出时按补码整数规则静默回绕，不抛异常：`sum(Long.MAX_VALUE, 1L)` 得到 `Long.MIN_VALUE`。需要在溢出时抛异常，请用 `Math.addExact`。

## 示例

<!-- doctest java/lang/Long/LongExtrasMath.java#sum-basic -->
```java
System.out.println("sum(2, 3) = " + Long.sum(2L, 3L));
// => sum(2, 3) = 5
System.out.println("sum(Long.MAX_VALUE, 1) = " + Long.sum(Long.MAX_VALUE, 1L));
// => sum(Long.MAX_VALUE, 1) = -9223372036854775808
System.out.println("溢出回绕到 Long.MIN_VALUE 了吗：" + (Long.sum(Long.MAX_VALUE, 1L) == Long.MIN_VALUE));
// => 溢出回绕到 Long.MIN_VALUE 了吗：true
System.out.println("sum(Long.MIN_VALUE, -1) = " + Long.sum(Long.MIN_VALUE, -1L));
// => sum(Long.MIN_VALUE, -1) = 9223372036854775807
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#sum}}

## 参见

- {{Jref java.lang.Math#addExact}}：溢出时抛 `ArithmeticException`
- {{Jref java.lang.Long#max}}：配套的二操作归约函数
- {{Jref java.lang.Long#min}}：配套的二操作归约函数
- [`Long`](../index.md) —— 这个类型的全部成员
