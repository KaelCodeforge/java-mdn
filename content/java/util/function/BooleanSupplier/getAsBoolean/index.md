---
title: getAsBoolean()
compat: java.util.function.BooleanSupplier#getAsBoolean
---

# getAsBoolean()

```java
public abstract boolean getAsBoolean()
```

## 描述

调用供应函数，取得一个 `boolean` 结果。

`getAsBoolean` 是 `BooleanSupplier` 唯一的抽象方法（函数式方法），写 lambda 如 `() -> true` 就是在实现这个方法。

它不接收参数。接口**不要求**多次调用返回不同的结果：每次都返回同一个常量是合法的，实现对象也可以带状态、让每次调用返回不同的布尔值（例如每次取反的开关）。实现里抛出的异常会原样传给调用方。

## 返回值

返回本次调用产出的 `boolean` 值，只能是 `true` 或 `false`，具体值完全由实现决定。

## 示例

**返回常量的两个供应者**

<!-- doctest java/util/function/BooleanSupplier/BooleanSupplierBasics.java#get-as-boolean-constants -->
```java
BooleanSupplier yes = () -> true;
BooleanSupplier no = () -> false;
System.out.println("yes -> " + yes.getAsBoolean());
// => yes -> true
System.out.println("no -> " + no.getAsBoolean());
// => no -> false
```
<!-- /doctest -->

**带状态的供应者：每次调用取反**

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

**在循环中反复求值直到返回 `true`**

<!-- doctest java/util/function/BooleanSupplier/BooleanSupplierBasics.java#get-as-boolean-loop -->
```java
final int[] attempts = {0};
BooleanSupplier thirdTry = new BooleanSupplier() {
    @Override
    public boolean getAsBoolean() {
        attempts[0]++;
        return attempts[0] == 3;
    }
};
int loops = 0;
while (!thirdTry.getAsBoolean()) {
    loops++;
}
System.out.println("返回 true 前循环了: " + loops + " 次，共调用 " + attempts[0] + " 次");
// => 返回 true 前循环了: 2 次，共调用 3 次
```
<!-- /doctest -->

**捕获外部变量**

<!-- doctest java/util/function/BooleanSupplier/BooleanSupplierBasics.java#get-as-boolean-capture -->
```java
String text = "";
BooleanSupplier isBlank = () -> text.trim().isEmpty();
System.out.println("捕获外部变量 text 判空 -> " + isBlank.getAsBoolean());
// => 捕获外部变量 text 判空 -> true
```
<!-- /doctest -->

**实现抛出的异常原样传给调用方**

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

## 版本兼容性

{{Compat java.util.function.BooleanSupplier#getAsBoolean}}

## 参见

- [`BooleanSupplier`](../index.md)：这个接口的全部成员
- {{Jref java.util.function.Supplier#get}}：泛型版本 `Supplier<T>` 的取值方法
- [`IntSupplier`](../../IntSupplier/index.md)：返回 `int` 的同族接口
