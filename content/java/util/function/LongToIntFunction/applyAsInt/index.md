---
title: applyAsInt()
compat: java.util.function.LongToIntFunction#applyAsInt
---

# applyAsInt()

```java
public abstract int applyAsInt(long value)
```

## 描述

对给定的 `long` 参数应用这个函数，返回 `int` 结果。

`applyAsInt` 是 `LongToIntFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `v -> (int) v` 就是在实现这个方法。

若实现用 `(int) v` 直接窄化，只保留低 32 位：超出 `int` 范围的值静默截断而不抛异常（`4294967297L` 得到 `1`，`Long.MAX_VALUE` 得到 `-1`）；若需要范围检查，可在实现里用 `Math.toIntExact`，溢出时抛 `ArithmeticException`。接口不限制输入范围，实现里抛出的异常会原样传给调用方。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的 <code>long</code> 参数，可以是任意 <code>long</code> 值（正数、负数或零）。</dd>
</dl>

## 返回值

返回函数计算出的 `int` 结果，可以是任意 `int` 值（包括 `Integer.MIN_VALUE` 和 `Integer.MAX_VALUE`），具体由实现决定。

## 示例

<!-- doctest java/util/function/LongToIntFunction/LongToIntFunctionBasics.java#apply-as-int-basic -->
```java
LongToIntFunction length = v -> Long.toString(v).length();
System.out.println("length.applyAsInt(7L): " + length.applyAsInt(7L));
// => length.applyAsInt(7L): 1
System.out.println("length.applyAsInt(10000000000L): " + length.applyAsInt(10000000000L));
// => length.applyAsInt(10000000000L): 11
LongToIntFunction sign = v -> v < 0 ? -1 : (v == 0 ? 0 : 1);
System.out.println("sign.applyAsInt(Long.MIN_VALUE): " + sign.applyAsInt(Long.MIN_VALUE));
// => sign.applyAsInt(Long.MIN_VALUE): -1
System.out.println("sign.applyAsInt(0L): " + sign.applyAsInt(0L));
// => sign.applyAsInt(0L): 0
System.out.println("sign.applyAsInt(Long.MAX_VALUE): " + sign.applyAsInt(Long.MAX_VALUE));
// => sign.applyAsInt(Long.MAX_VALUE): 1
```
<!-- /doctest -->

**窄化转换的截断规则**

<!-- doctest java/util/function/LongToIntFunction/LongToIntFunctionBasics.java#apply-as-int-narrowing -->
```java
LongToIntFunction cast = v -> (int) v;
System.out.println("(int) 4294967297L: " + cast.applyAsInt(4294967297L));
// => (int) 4294967297L: 1
System.out.println("(int) 3000000000L: " + cast.applyAsInt(3000000000L));
// => (int) 3000000000L: -1294967296
System.out.println("(int) -1L: " + cast.applyAsInt(-1L));
// => (int) -1L: -1
System.out.println("(int) Long.MAX_VALUE: " + cast.applyAsInt(Long.MAX_VALUE));
// => (int) Long.MAX_VALUE: -1
System.out.println("(int) Long.MIN_VALUE: " + cast.applyAsInt(Long.MIN_VALUE));
// => (int) Long.MIN_VALUE: 0
```
<!-- /doctest -->

`(int) v` 等价于取 `v` 对 2 的 32 次方取模后的结果再按有符号 `int` 解释，所以 `3000000000L` 变成负数，`Long.MAX_VALUE` 的低 32 位全是 1，得到 `-1`。

**用 `Math.toIntExact` 拒绝溢出**

<!-- doctest java/util/function/LongToIntFunction/LongToIntFunctionBasics.java#apply-as-int-exact -->
```java
LongToIntFunction exact = Math::toIntExact;
try {
    exact.applyAsInt(3000000000L);
} catch (ArithmeticException e) {
    System.out.println("exact.applyAsInt(3000000000L) 抛出: "
            + e.getClass().getSimpleName() + " " + e.getMessage());
// => exact.applyAsInt(3000000000L) 抛出: ArithmeticException integer overflow
}
System.out.println("exact.applyAsInt(42L): " + exact.applyAsInt(42L));
// => exact.applyAsInt(42L): 42
```
<!-- /doctest -->

`Math.toIntExact` 先做同样的强转再比对原值，不相等就抛 `ArithmeticException`，适合不希望静默截断的场合。

## 版本兼容性

{{Compat java.util.function.LongToIntFunction#applyAsInt}}

## 参见

- [`LongToIntFunction`](../index.md) —— 这个接口的全部成员
- [`LongToDoubleFunction`](../../LongToDoubleFunction/index.md) —— `long` 到 `double` 的同族接口
- [`ToIntFunction`](../../ToIntFunction/index.md) —— 泛型入参 `T` 到 `int` 的接口
