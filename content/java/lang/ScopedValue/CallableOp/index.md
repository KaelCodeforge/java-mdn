---
title: CallableOp
compat: java.lang.ScopedValue#CallableOp
---

# CallableOp

一个返回结果、也可能抛出异常的操作接口，作为函数式接口供 `ScopedValue.Carrier.call` 使用。

```java
public static interface CallableOp<T, X>
```

## 描述

`CallableOp` 是 `ScopedValue` 中声明的嵌套接口，表示一个「返回结果并可能抛出异常」的操作。它只有一个抽象方法：

```java
T call() throws X;
```

- 类型参数 `T` 是操作的结果类型，结果可以为 `null`。
- 类型参数 `X` 是操作可能抛出的异常类型；操作抛出 `X` 时，异常会原样传出 `Carrier.call`。
- 由于它是函数式接口，可以直接用 lambda 表达式或方法引用实现，例如 `() -> "hello " + NAME.get()`。

它与 `Runnable` 的区别在于是否返回结果以及是否能声明受检异常：`Carrier.run` 接收 `Runnable`，不返回值；`Carrier.call` 接收 `CallableOp`，返回结果并把操作抛出的异常继续抛出。`Carrier.call` 在执行该操作期间会把载体中的全部作用域值绑定到对应值，操作正常结束或抛出异常后，这些绑定都会恢复为未绑定或之前的值。

## 示例

<!-- doctest java/lang/ScopedValue/ScopedValueJob073.java#CallableOp -->
```java
ScopedValue.CallableOp<String, RuntimeException> op = () -> "op:" + NAME.get();
String result = ScopedValue.where(NAME, "duke").call(op);
System.out.println("CallableOp 结果 -> " + result);
// => CallableOp 结果 -> op:duke
try {
    ScopedValue.where(NAME, "duke").call(() -> {
        throw new IllegalArgumentException("boom");
    });
} catch (IllegalArgumentException ex) {
    System.out.println("操作抛出的异常原样传播 -> " + ex.getMessage());
// => 操作抛出的异常原样传播 -> boom
}
```
<!-- /doctest -->


## 版本兼容性

{{Compat java.lang.ScopedValue#CallableOp}}

## 参见

- [`Carrier`](../Carrier/index.md) —— `call(CallableOp)` 与 `run(Runnable)`
- {{Jref java.lang.ScopedValue#where}} —— 创建带映射的 `Carrier`
- [`ScopedValue`](../index.md) —— 这个类型的全部成员
