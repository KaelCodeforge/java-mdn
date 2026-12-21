---
title: applyAsLong()
compat: java.util.function.DoubleToLongFunction#applyAsLong
---

# applyAsLong()

```java
public abstract long applyAsLong(double value)
```

## 描述

对给定的 `double` 参数应用这个函数，返回 `long` 结果。

`applyAsLong` 是 `DoubleToLongFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> (long) value` 或直接传方法引用 `Math::round` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的 <code>double</code> 参数，可以是任意 <code>double</code>，包括 <code>NaN</code>、正负无穷和 <code>-0.0</code>。</dd>
</dl>

## 返回值

返回函数计算出的 `long` 结果，具体转换规则由实现决定，接口本身不做取整约定。写 `(long) value` 时走窄化转换：向零截断小数部分，`NaN` 得到 `0`，超出 `long` 范围的有限值饱和到 `Long.MAX_VALUE` 或 `Long.MIN_VALUE`。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/DoubleToLongFunction/DoubleToLongFunctionBasics.java#apply-as-long-basic -->
```java
DoubleToLongFunction seconds = value -> (long) (value * 1000);
System.out.println("seconds(1.5): " + seconds.applyAsLong(1.5));
// => seconds(1.5): 1500
DoubleToLongFunction huge = value -> (long) value;
System.out.println("huge.applyAsLong(3000000000.0): " + huge.applyAsLong(3000000000.0));
// => huge.applyAsLong(3000000000.0): 3000000000
```
<!-- /doctest -->

**窄化转换：截断、饱和与 NaN**

<!-- doctest java/util/function/DoubleToLongFunction/DoubleToLongFunctionBasics.java#apply-as-long-narrowing -->
```java
DoubleToLongFunction cast = value -> (long) value;
System.out.println("cast(3.99): " + cast.applyAsLong(3.99));
// => cast(3.99): 3
System.out.println("cast(-3.99): " + cast.applyAsLong(-3.99));
// => cast(-3.99): -3
System.out.println("cast(NaN): " + cast.applyAsLong(Double.NaN));
// => cast(NaN): 0
System.out.println("cast(1e30): " + cast.applyAsLong(1e30));
// => cast(1e30): 9223372036854775807
System.out.println("cast(-1e30): " + cast.applyAsLong(-1e30));
// => cast(-1e30): -9223372036854775808
```
<!-- /doctest -->

**异常原样传递**

<!-- doctest java/util/function/DoubleToLongFunction/DoubleToLongFunctionBasics.java#apply-as-long-exception -->
```java
DoubleToLongFunction boom = value -> {
    throw new IllegalStateException("bad value: " + value);
};
try {
    boom.applyAsLong(1.0);
} catch (IllegalStateException e) {
    System.out.println("异常原样传给调用方: " + e.getMessage());
// => 异常原样传给调用方: bad value: 1.0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoubleToLongFunction#applyAsLong}}

## 参见

- [`DoubleToLongFunction`](../index.md) —— 这个接口的全部成员
- [`DoubleToIntFunction`](../../DoubleToIntFunction/index.md) —— `double` 到 `int` 的同族接口
- [`LongToDoubleFunction`](../../LongToDoubleFunction/index.md) —— 相反方向：`long` 到 `double`
- [`Function`](../../Function/index.md) —— 泛型版本 `Function<T, R>`
