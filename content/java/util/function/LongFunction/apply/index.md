---
title: apply()
compat: java.util.function.LongFunction#apply
---

# apply()

```java
public abstract R apply(long value)
```

## 描述

对给定的 `long` 参数应用这个函数，返回结果 `R`。

`apply` 是 `LongFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `v -> "值=" + v` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的 <code>long</code> 参数，可以是任意 <code>long</code> 值（正数、负数或零）。</dd>
</dl>

## 返回值

返回函数计算出的结果，类型是类型参数 `R`。怎么由 `value` 得到结果完全由实现决定，接口不限制输入范围，也不要求结果非 `null`；实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/LongFunction/LongFunctionBasics.java#apply-basic -->
```java
LongFunction<String> classify = v -> v < 0 ? "负数" : (v == 0 ? "零" : "正数");
System.out.println("classify.apply(Long.MIN_VALUE): " + classify.apply(Long.MIN_VALUE));
// => classify.apply(Long.MIN_VALUE): 负数
System.out.println("classify.apply(0L): " + classify.apply(0L));
// => classify.apply(0L): 零
System.out.println("classify.apply(3000000000L): " + classify.apply(3000000000L));
// => classify.apply(3000000000L): 正数
LongFunction<String> describe = v -> "long:" + v;
System.out.println("describe.apply(42L): " + describe.apply(42L));
// => describe.apply(42L): long:42
```
<!-- /doctest -->

**long 的边界值与溢出**

<!-- doctest java/util/function/LongFunction/LongFunctionBasics.java#apply-overflow -->
```java
System.out.println("plusOne.apply(Long.MAX_VALUE): " + plusOne.apply(Long.MAX_VALUE));
// => plusOne.apply(Long.MAX_VALUE): -9223372036854775808
System.out.println("plusOne.apply(Long.MIN_VALUE): " + plusOne.apply(Long.MIN_VALUE));
// => plusOne.apply(Long.MIN_VALUE): -9223372036854775807
LongFunction<Long> negate = v -> -v;
System.out.println("negate.apply(Long.MIN_VALUE): " + negate.apply(Long.MIN_VALUE));
// => negate.apply(Long.MIN_VALUE): -9223372036854775808
```
<!-- /doctest -->

`Long.MAX_VALUE + 1` 回绕成 `Long.MIN_VALUE`，`-Long.MIN_VALUE` 仍是 `Long.MIN_VALUE`，这些都不会抛异常。

## 版本兼容性

{{Compat java.util.function.LongFunction#apply}}

## 参见

- [`LongFunction`](../index.md) —— 这个接口的全部成员
- [`Function`](../../Function/index.md) —— 泛型版本 `Function<T, R>` 的 `apply`
- [`IntFunction`](../../IntFunction/index.md) —— 面向 `int` 的同族接口
