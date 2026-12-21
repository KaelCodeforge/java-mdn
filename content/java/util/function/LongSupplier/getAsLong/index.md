---
title: getAsLong()
compat: java.util.function.LongSupplier#getAsLong
---

# getAsLong()

```java
public abstract long getAsLong()
```

## 描述

调用供应函数，取得一个 `long` 结果。

`getAsLong` 是 `LongSupplier` 唯一的抽象方法（函数式方法），写 lambda 如 `() -> 42L` 就是在实现这个方法。

它不接收参数。接口**不要求**多次调用返回不同的结果：每次都返回同一个常量是合法的，实现对象也可以带状态、让每次调用返回不同的值（例如递增的序列发生器）。实现里抛出的异常会原样传给调用方。

## 返回值

返回本次调用产出的 `long` 值，可以是任意 64 位整数（包括 `Long.MIN_VALUE` 和 `Long.MAX_VALUE`）。具体值完全由实现决定。

## 示例

<!-- doctest java/util/function/LongSupplier/LongSupplierBasics.java#get-as-long-basic -->
```java
LongSupplier maxValue = () -> Long.MAX_VALUE;
LongSupplier minValue = () -> Long.MIN_VALUE;
System.out.println("MAX_VALUE: " + maxValue.getAsLong());
// => MAX_VALUE: 9223372036854775807
System.out.println("MIN_VALUE: " + minValue.getAsLong());
// => MIN_VALUE: -9223372036854775808
```
<!-- /doctest -->

**带状态的供应者**

<!-- doctest java/util/function/LongSupplier/LongSupplierBasics.java#get-as-long-stateful -->
```java
LongSupplier countdown = new LongSupplier() {
    private long next = 3L;

    @Override
    public long getAsLong() {
        return next--;
    }
};
System.out.println("countdown 连续四次: " + countdown.getAsLong() + ", "
        + countdown.getAsLong() + ", " + countdown.getAsLong() + ", " + countdown.getAsLong());
// => countdown 连续四次: 3, 2, 1, 0
```
<!-- /doctest -->

每次调用都会修改内部状态，所以连续调用得到递减的序列；状态用完了也没有任何约束，继续调用会得到零和负数。

**配合 `LongStream.generate` 反复取数**

<!-- doctest java/util/function/LongSupplier/LongSupplierBasics.java#get-as-long-stream -->
```java
LongSupplier sequence = new LongSupplier() {
    private long current = 1L;

    @Override
    public long getAsLong() {
        return current++;
    }
};
System.out.println("前 5 个: " + Arrays.toString(LongStream.generate(sequence).limit(5).toArray()));
// => 前 5 个: [1, 2, 3, 4, 5]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.LongSupplier#getAsLong}}

## 参见

- [`LongSupplier`](../index.md) —— 这个接口的全部成员
- [`Supplier`](../../Supplier/index.md) —— 泛型版本 `Supplier<T>` 的 `get`
- [`LongFunction`](../../LongFunction/index.md) —— 接收 `long` 并返回结果的接口
