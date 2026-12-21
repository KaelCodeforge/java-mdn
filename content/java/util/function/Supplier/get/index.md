---
title: get()
compat: java.util.function.Supplier#get
---

# get()

```java
public abstract T get()
```

## 描述

调用供应函数，取得一个结果。

`get` 是 `Supplier` 唯一的抽象方法（函数式方法），写 lambda 如 `() -> "你好"` 就是在实现这个方法。

它不接收参数。接口**不要求**每次调用都返回新的或不同的结果：每次返回同一个常量是合法的，实现对象也可以带状态、让每次调用返回不同的值（例如递增的序列发生器）。实现里抛出的异常会原样传给调用方。

## 返回值

返回本次调用产出的 `T` 类型结果。接口不要求每次调用都返回新对象或不同结果：实现可以反复返回同一个值或同一个引用，也可以每次重新计算、返回新对象；是否可能返回 `null` 完全由实现决定，接口本身不作限制。具体内容由实现决定，`Supplier` 只约定「调用一次得到一个结果」。

## 示例

<!-- doctest java/util/function/Supplier/SupplierBasics.java#get-basic -->
```java
Supplier<String> fixed = () -> "constant";
System.out.println("第一次 get(): " + fixed.get());
// => 第一次 get(): constant
System.out.println("第二次 get(): " + fixed.get());
// => 第二次 get(): constant
System.out.println("两次结果内容相等: " + fixed.get().equals(fixed.get()));
// => 两次结果内容相等: true
Supplier<Double> pi = () -> 3.14;
System.out.println("pi.get(): " + pi.get());
// => pi.get(): 3.14
```
<!-- /doctest -->

**延迟计算**

<!-- doctest java/util/function/Supplier/SupplierBasics.java#get-lazy -->
```java
StringBuilder log = new StringBuilder();
Supplier<String> lazy = () -> {
    log.append("计算了;");
    return "expensive-result";
};
System.out.println("创建后还没调用，log=[" + log + "]");
// => 创建后还没调用，log=[]
System.out.println("调用结果: " + lazy.get());
// => 调用结果: expensive-result
System.out.println("调用后 log=[" + log + "]");
// => 调用后 log=[计算了;]
```
<!-- /doctest -->

**带状态的供应者**

<!-- doctest java/util/function/Supplier/SupplierBasics.java#get-stateful -->
```java
Supplier<Integer> sequence = new Supplier<Integer>() {
    private int next = 1;

    @Override
    public Integer get() {
        return next++;
    }
};
System.out.println("连续三次: " + sequence.get() + ", " + sequence.get() + ", " + sequence.get());
// => 连续三次: 1, 2, 3
System.out.println("Stream.generate 取前 4 个: "
        + java.util.Arrays.toString(Stream.generate(sequence).limit(4).toArray()));
// => Stream.generate 取前 4 个: [4, 5, 6, 7]
```
<!-- /doctest -->

**返回 null 与匿名类实现**

<!-- doctest java/util/function/Supplier/SupplierBasics.java#get-null -->
```java
Supplier<String> nothing = () -> null;
System.out.println("nothing.get(): " + nothing.get());
// => nothing.get(): null
Supplier<String> tricky = new Supplier<String>() {
    @Override
    public String get() {
        return "computed";
    }
};
System.out.println("匿名类实现: " + tricky.get());
// => 匿名类实现: computed
```
<!-- /doctest -->

**实现抛出异常**

<!-- doctest java/util/function/Supplier/SupplierBasics.java#get-exception -->
```java
Supplier<Integer> broken = () -> {
    throw new IllegalStateException("供应者内部失败");
};
try {
    broken.get();
} catch (IllegalStateException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: IllegalStateException: 供应者内部失败
}
Supplier<Integer> parse = () -> Integer.parseInt("abc");
try {
    parse.get();
} catch (NumberFormatException e) {
    System.out.println("捕获: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获: NumberFormatException: For input string: "abc"
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.Supplier#get}}

## 参见

- [`Supplier`](../index.md) —— 这个接口的全部成员
- [`IntSupplier`](../../IntSupplier/index.md) —— 面向 `int` 的无参供应接口
