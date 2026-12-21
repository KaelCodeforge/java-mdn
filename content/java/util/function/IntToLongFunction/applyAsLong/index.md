---
title: applyAsLong()
compat: java.util.function.IntToLongFunction#applyAsLong
---

# applyAsLong()

```java
public abstract long applyAsLong(int value)
```

## 描述

对给定的 `int` 参数应用这个函数，返回 `long` 结果。

`applyAsLong` 是 `IntToLongFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `v -> (long) v * v` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的 <code>int</code> 参数，可以是任意 <code>int</code> 值（正数、负数或零）。</dd>
</dl>

## 返回值

返回函数计算出的 `long` 结果。`int` 到 `long` 的拓宽转换总是精确的，但实现里的算术运算在 `long` 范围内溢出时会静默回绕，接口本身不做检查。接口不限制输入范围，实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/IntToLongFunction/IntToLongFunctionBasics.java#apply-as-long-basic -->
```java
IntToLongFunction widen = v -> v;
IntToLongFunction negateLong = v -> -(long) v;
System.out.println("widen.applyAsLong(-7): " + widen.applyAsLong(-7));
// => widen.applyAsLong(-7): -7
System.out.println("negateLong.applyAsLong(Integer.MIN_VALUE): " + negateLong.applyAsLong(Integer.MIN_VALUE));
// => negateLong.applyAsLong(Integer.MIN_VALUE): 2147483648
IntToLongFunction fact = IntToLongFunctionBasics::factorial;
System.out.println("fact.applyAsLong(10): " + fact.applyAsLong(10));
// => fact.applyAsLong(10): 3628800
System.out.println("fact.applyAsLong(20): " + fact.applyAsLong(20));
// => fact.applyAsLong(20): 2432902008176640000
```
<!-- /doctest -->

**先拓宽再计算，避免 int 溢出**

<!-- doctest java/util/function/IntToLongFunction/IntToLongFunctionBasics.java#apply-as-long-overflow -->
```java
IntToLongFunction intOverflow = v -> v * v;
System.out.println("先乘 int 再拓宽: " + intOverflow.applyAsLong(100000));
// => 先乘 int 再拓宽: 1410065408
System.out.println("先转 long 再乘: " + square.applyAsLong(100000));
// => 先转 long 再乘: 10000000000
```
<!-- /doctest -->

`v * v` 两个操作数都是 `int`，乘法按 `int` 进行，`100000 * 100000` 先溢出回绕成 `1410065408` 再拓宽成 `long`；写成 `(long) v * v` 则按 `long` 相乘，得到正确结果 `10000000000`。

## 版本兼容性

{{Compat java.util.function.IntToLongFunction#applyAsLong}}

## 参见

- [`IntToLongFunction`](../index.md) —— 这个接口的全部成员
- [`IntToDoubleFunction`](../../IntToDoubleFunction/index.md) —— `int` 到 `double` 的同族接口
- [`ToLongFunction`](../../ToLongFunction/index.md) —— 泛型入参 `T` 到 `long` 的接口
