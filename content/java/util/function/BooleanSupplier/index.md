---
title: BooleanSupplier
compat: java.util.function.BooleanSupplier
---

# BooleanSupplier

**`BooleanSupplier`** 是不接收参数、每次调用返回一个 `boolean` 结果的无参供应函数式接口，是 `Supplier<Boolean>` 面向 `boolean` 原始类型的特化版本。

```java
public interface BooleanSupplier
```

## 描述

`Supplier<Boolean>` 也能产出一个布尔值，但返回值要被装箱成 `Boolean` 对象。`BooleanSupplier` 的返回值是原始类型 `boolean`，省掉了装箱与拆箱的开销，适合需要反复求值条件的场合。

接口**不要求**每次调用都返回新的、不同的结果：每次都返回同一个常量是合法实现；实现对象也可以带状态，使多次调用的结果不同（例如每次取反的开关）。实现内部抛出的异常会原样传给调用方。

它是函数式接口，唯一的抽象方法（函数式方法）是 {{Jref java.util.function.BooleanSupplier#getAsBoolean}}：

```java
BooleanSupplier ready = () -> true;
boolean value = ready.getAsBoolean();   // true
```

## 示例

**lambda 实现与状态开关**

<!-- doctest java/util/function/BooleanSupplier/BooleanSupplierBasics.java#intro -->
```java
BooleanSupplier alwaysTrue = () -> true;
System.out.println("alwaysTrue.getAsBoolean(): " + alwaysTrue.getAsBoolean());
// => alwaysTrue.getAsBoolean(): true
System.out.println("再调一次仍是: " + alwaysTrue.getAsBoolean());
// => 再调一次仍是: true
```
<!-- /doctest -->

**带状态的供应者**

<!-- doctest java/util/function/BooleanSupplier/BooleanSupplierBasics.java#get-as-boolean-stateful -->
```java
BooleanSupplier toggle = new BooleanSupplier() {
    private boolean state;

    @Override
    public boolean getAsBoolean() {
        state = !state;
        return state;
    }
};
System.out.println("toggle 连续四次: " + toggle.getAsBoolean() + ", "
        + toggle.getAsBoolean() + ", " + toggle.getAsBoolean() + ", " + toggle.getAsBoolean());
// => toggle 连续四次: true, false, true, false
```
<!-- /doctest -->

**实现抛出的异常传给调用方**

<!-- doctest java/util/function/BooleanSupplier/BooleanSupplierBasics.java#get-as-boolean-exception -->
```java
BooleanSupplier broken = () -> {
    throw new IllegalStateException("supplier 内部出错");
};
try {
    broken.getAsBoolean();
} catch (IllegalStateException e) {
    System.out.println("实现抛出的异常原样传给调用方 -> "
            + e.getClass().getName() + ": " + e.getMessage());
// => 实现抛出的异常原样传给调用方 -> java.lang.IllegalStateException: supplier 内部出错
}
```
<!-- /doctest -->

{{Members java.util.function.BooleanSupplier}}

## 版本兼容性

{{Compat java.util.function.BooleanSupplier}}

{{MemberCompat java.util.function.BooleanSupplier}}

## 参见

- [`Supplier`](../Supplier/index.md)：泛型版本 `Supplier<T>`
- [`IntSupplier`](../IntSupplier/index.md)：返回 `int` 的同族原始类型供应接口
- {{Jref java.util.function.BooleanSupplier#getAsBoolean}}：本接口的函数式方法
- [`java.util.function`](../../index.md)：函数式接口包
