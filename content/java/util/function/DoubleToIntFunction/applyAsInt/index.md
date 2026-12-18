---
title: applyAsInt()
compat: java.util.function.DoubleToIntFunction#applyAsInt
---

# applyAsInt()

```java
public abstract int applyAsInt(double value)
```

## 描述

对给定的 `double` 参数应用这个函数，返回 `int` 结果。

`applyAsInt` 是 `DoubleToIntFunction` 唯一的抽象方法（函数式方法），写 lambda 如 `value -> (int) value` 就是在实现这个方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>传给这次调用的 <code>double</code> 参数，可以是任意 <code>double</code>，包括 <code>NaN</code>、正负无穷和 <code>-0.0</code>。</dd>
</dl>

## 返回值

返回函数计算出的 `int` 结果，具体转换规则由实现决定，接口本身不做取整约定。写 `(int) value` 时走窄化转换：向零截断小数部分，`NaN` 得到 `0`，超出 `int` 范围的有限值饱和到 `Integer.MAX_VALUE` 或 `Integer.MIN_VALUE`。实现里抛出的异常会原样传给调用方。

## 示例

<!-- doctest java/util/function/DoubleToIntFunction/DoubleToIntFunctionBasics.java#apply-as-int-basic -->
```java
DoubleToIntFunction floor = value -> (int) Math.floor(value);
System.out.println("floor(2.7): " + floor.applyAsInt(2.7));
// => floor(2.7): 2
System.out.println("floor(-2.1): " + floor.applyAsInt(-2.1));
// => floor(-2.1): -3
DoubleToIntFunction length = value -> String.valueOf(value).length();
System.out.println("length(12.5): " + length.applyAsInt(12.5));
// => length(12.5): 4
```
<!-- /doctest -->

**窄化转换：截断、饱和与 NaN**

<!-- doctest java/util/function/DoubleToIntFunction/DoubleToIntFunctionBasics.java#apply-as-int-narrowing -->
```java
DoubleToIntFunction cast = value -> (int) value;
System.out.println("cast(3.99): " + cast.applyAsInt(3.99));
// => cast(3.99): 3
System.out.println("cast(-3.99): " + cast.applyAsInt(-3.99));
// => cast(-3.99): -3
System.out.println("cast(NaN): " + cast.applyAsInt(Double.NaN));
// => cast(NaN): 0
System.out.println("cast(1e20): " + cast.applyAsInt(1e20));
// => cast(1e20): 2147483647
System.out.println("cast(-1e20): " + cast.applyAsInt(-1e20));
// => cast(-1e20): -2147483648
```
<!-- /doctest -->

**异常原样传递**

<!-- doctest java/util/function/DoubleToIntFunction/DoubleToIntFunctionBasics.java#apply-as-int-exception -->
```java
DoubleToIntFunction boom = value -> {
    throw new IllegalArgumentException("bad value: " + value);
};
try {
    boom.applyAsInt(1.0);
} catch (IllegalArgumentException e) {
    System.out.println("异常原样传给调用方: " + e.getMessage());
// => 异常原样传给调用方: bad value: 1.0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoubleToIntFunction#applyAsInt}}

## 参见

- [`DoubleToIntFunction`](../index.md) —— 这个接口的全部成员
- [`DoubleToLongFunction`](../../DoubleToLongFunction/index.md) —— `double` 到 `long` 的同族接口
- [`IntToDoubleFunction`](../../IntToDoubleFunction/index.md) —— 相反方向：`int` 到 `double`
- [`Function`](../../Function/index.md) —— 泛型版本 `Function<T, R>`
