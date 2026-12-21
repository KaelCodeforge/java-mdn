---
title: getAsInt()
compat: java.util.function.IntSupplier#getAsInt
---

# getAsInt()

```java
public abstract int getAsInt()
```

## 描述

调用供应函数，取得一个 `int` 结果。

`getAsInt` 是 `IntSupplier` 唯一的抽象方法（函数式方法），写 lambda 如 `() -> 42` 就是在实现这个方法。

它不接收参数。接口**不要求**多次调用返回不同的结果：每次都返回同一个常量是合法的，实现对象也可以带状态、让每次调用返回不同的值（例如递增的序列发生器）。实现里抛出的异常会原样传给调用方。

## 返回值

返回本次调用产出的 `int` 值，可以是任意 `int`（包括 `Integer.MIN_VALUE` 和 `Integer.MAX_VALUE`）。具体值完全由实现决定。

## 示例

<!-- doctest java/util/function/IntSupplier/IntSupplierBasics.java#get-as-int-basic -->
```java
IntSupplier maxValue = () -> Integer.MAX_VALUE;
IntSupplier minValue = () -> Integer.MIN_VALUE;
System.out.println("MAX_VALUE: " + maxValue.getAsInt());
// => MAX_VALUE: 2147483647
System.out.println("MIN_VALUE: " + minValue.getAsInt());
// => MIN_VALUE: -2147483648
```
<!-- /doctest -->

**带状态的供应者**

<!-- doctest java/util/function/IntSupplier/IntSupplierBasics.java#get-as-int-stateful -->
```java
IntSupplier countdown = new IntSupplier() {
    private int next = 3;

    @Override
    public int getAsInt() {
        return next--;
    }
};
System.out.println("countdown 连续四次: " + countdown.getAsInt() + ", "
        + countdown.getAsInt() + ", " + countdown.getAsInt() + ", " + countdown.getAsInt());
// => countdown 连续四次: 3, 2, 1, 0
```
<!-- /doctest -->

每次调用都修改了内部状态，所以连续调用得到 `3, 2, 1, 0`；状态用完了也没有任何约束，继续调用会得到负一、负二。

## 版本兼容性

{{Compat java.util.function.IntSupplier#getAsInt}}

## 参见

- [`IntSupplier`](../index.md) —— 这个接口的全部成员
- [`Supplier`](../../Supplier/index.md) —— 泛型版本 `Supplier<T>` 的 `get`
- [`IntFunction`](../../IntFunction/index.md) —— 接收 `int` 并返回结果的接口
