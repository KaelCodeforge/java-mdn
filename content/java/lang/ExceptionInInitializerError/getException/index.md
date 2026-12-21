---
title: getException()
compat: java.lang.ExceptionInInitializerError#getException
---

# getException()

```java
public Throwable getException()
```

## 描述

`getException()` 返回导致创建这个错误的静态初始化期间发生的异常；如果这个 `ExceptionInInitializerError` 没有保存 throwable 对象，则返回 `null`。这是通用异常链机制出现之前就存在的旧式方法，现在更推荐使用 `Throwable.getCause()`。

- 这个方法早于通用的异常链机制（`Throwable.getCause()` 与 `initCause()`）。在 `getCause()` 出现之前，`ExceptionInInitializerError` 用自己单独保存的字段来记录“静态初始化期间发生的异常”；后来这个异常被纳入了通用的 cause 概念，`getCause()` 也被重写为返回同一个对象。
- 新代码应该优先使用 `getCause()`；`getException()` 主要为了兼容旧代码而保留，语义与 `getCause()` 没有区别。
- 只有接收 `Throwable` 的构造器会保存对象；无参构造器和只接收 `String` 的构造器产生的实例，`getException()` 返回 `null`。
- 和 `getCause()` 一样，无法在构造之后用 `initCause` 设置这个值（会抛 `IllegalStateException`）。
- 本方法的返回值与 `getCause()` 完全一致：两者读取同一个字段，对任何实例都有 `getException() == getCause()`。

## 返回值

返回这个 `ExceptionInInitializerError` 保存的 throwable 对象，也就是构造时通过 `ExceptionInInitializerError(Throwable)` 传入的那个异常（返回引用本身，不是副本）；如果没有保存 throwable 对象，返回 `null`。

## 示例

**各种构造方式下的返回值**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#getException-scenarios -->
```java
System.out.println("没有 saved throwable: " + new ExceptionInInitializerError().getException());
// => 没有 saved throwable: null
System.out.println("仅消息构造器没有 saved throwable: " + new ExceptionInInitializerError("m").getException());
// => 仅消息构造器没有 saved throwable: null
ExceptionInInitializerError saved = new ExceptionInInitializerError(thrown);
System.out.println("getException().getMessage(): " + saved.getException().getMessage());
// => getException().getMessage(): 初始化异常
System.out.println("getException() == getCause(): " + (saved.getException() == saved.getCause()));
// => getException() == getCause(): true
System.out.println("是 LinkageError: " + (saved instanceof LinkageError));
// => 是 LinkageError: true
```
<!-- /doctest -->

**从静态初始化失败中取出原始异常**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#static-initializer-failure -->
```java
ExceptionInInitializerError failure = null;
try {
    int value = BrokenConfig.VALUE;
} catch (ExceptionInInitializerError e) {
    failure = e;
}
System.out.println("抛出: " + failure.getClass().getName());
// => 抛出: java.lang.ExceptionInInitializerError
System.out.println("getMessage(): " + failure.getMessage());
// => getMessage(): null
System.out.println("getCause().getMessage(): " + failure.getCause().getMessage());
// => getCause().getMessage(): 配置文件缺失
System.out.println("getException() == getCause(): " + (failure.getException() == failure.getCause()));
// => getException() == getCause(): true
System.out.println("getCause() 类型: " + failure.getCause().getClass().getSimpleName());
// => getCause() 类型: IllegalStateException
```
<!-- /doctest -->

**与 `getCause()` 返回同一个对象**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#getCause-scenarios -->
```java
System.out.println("没有 saved throwable: " + new ExceptionInInitializerError("m").getCause());
// => 没有 saved throwable: null
ExceptionInInitializerError stored = new ExceptionInInitializerError(thrown);
System.out.println("getCause().getMessage(): " + stored.getCause().getMessage());
// => getCause().getMessage(): 初始化异常
System.out.println("getCause() 与 getException() 是同一对象: " + (stored.getCause() == stored.getException()));
// => getCause() 与 getException() 是同一对象: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ExceptionInInitializerError#getException}}

## 参见

- {{Jref java.lang.ExceptionInInitializerError#getCause}} —— 推荐替代方法，返回同一个对象
- [`ExceptionInInitializerError(...)`](../constructors/index.md) —— 构造器与 `thrown` 参数
- {{Jref java.lang.Throwable#getCause}} —— 通用的异常链读取方法
- [`ExceptionInInitializerError`](../index.md) —— 这个类型的全部成员
