---
title: getAsDouble()
compat: java.util.function.DoubleSupplier#getAsDouble
---

# getAsDouble()

```java
public abstract double getAsDouble()
```

## 描述

调用供应函数，取得一个 `double` 结果。

`getAsDouble` 是 `DoubleSupplier` 唯一的抽象方法（函数式方法），写 lambda 如 `() -> 3.14` 就是在实现这个方法。

它不接收参数。接口**不要求**多次调用返回不同的结果：每次都返回同一个常量是合法的，实现对象也可以带状态、让每次调用返回不同的值（例如每次递减的序列发生器）。实现里抛出的异常会原样传给调用方。

## 返回值

返回本次调用产出的 `double` 值，可以是任意有限数、`NaN`、正负无穷或 `-0.0`。具体值完全由实现决定。

## 示例

<!-- doctest java/util/function/DoubleSupplier/DoubleSupplierBasics.java#get-as-double-basic -->
```java
DoubleSupplier oneThird = () -> 1.0 / 3.0;
System.out.println("oneThird.getAsDouble(): " + oneThird.getAsDouble());
// => oneThird.getAsDouble(): 0.3333333333333333
DoubleSupplier max = () -> Double.MAX_VALUE;
System.out.println("MAX_VALUE: " + max.getAsDouble());
// => MAX_VALUE: 1.7976931348623157E308
```
<!-- /doctest -->

**带状态的供应者**

<!-- doctest java/util/function/DoubleSupplier/DoubleSupplierBasics.java#get-as-double-stateful -->
```java
DoubleSupplier countdown = new DoubleSupplier() {
    private double next = 2.5;

    @Override
    public double getAsDouble() {
        double current = next;
        next -= 0.5;
        return current;
    }
};
System.out.println("连续三次: " + countdown.getAsDouble() + ", "
        + countdown.getAsDouble() + ", " + countdown.getAsDouble());
// => 连续三次: 2.5, 2.0, 1.5
```
<!-- /doctest -->

**特殊浮点值**

<!-- doctest java/util/function/DoubleSupplier/DoubleSupplierBasics.java#get-as-double-special -->
```java
DoubleSupplier nan = () -> Double.NaN;
DoubleSupplier infinity = () -> 1.0 / 0.0;
System.out.println("nan.getAsDouble(): " + nan.getAsDouble());
// => nan.getAsDouble(): NaN
System.out.println("isNaN: " + Double.isNaN(nan.getAsDouble()));
// => isNaN: true
System.out.println("infinity.getAsDouble(): " + infinity.getAsDouble());
// => infinity.getAsDouble(): Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.DoubleSupplier#getAsDouble}}

## 参见

- [`DoubleSupplier`](../index.md) —— 这个接口的全部成员
- [`Supplier`](../../Supplier/index.md) —— 泛型版本 `Supplier<T>` 的 `get`
- [`IntSupplier`](../../IntSupplier/index.md) —— 返回 `int` 的同族接口
