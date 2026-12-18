---
title: getCause()
compat: java.lang.Throwable#getCause
---

# getCause()

```java
public Throwable getCause()
```

## 描述

`Throwable` 的 **`getCause`** 方法返回这个异常的原因（cause）：导致本异常被抛出的那个 `Throwable`。原因不存在或未知时返回 `null`。

默认实现返回通过“带 `Throwable` 参数的构造器”传入的原因，或者创建之后用 {{Jref java.lang.Throwable#initCause}} 设置的原因。通常没有必要重写这个方法；只有“遗留的可链式异常”（在异常链机制出现之前就存在的类型，通过其他方式保存原因）才适合重写它。`printStackTrace` 系列方法都会调用 `getCause` 来决定要打印的原因，因此重写 `getCause` 后不需要再改打印方法。

## 返回值

返回原因 `Throwable`；原因不存在或未知时返回 `null`。没有设置过原因，或者构造时原因参数显式传了 `null`，都会得到 `null`。自身不会作为自己的原因返回。

## 示例

**没有原因**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getCause-none -->
```java
Throwable none = new Throwable("无原因");
System.out.println("默认 cause: " + none.getCause());
// => 默认 cause: null
Throwable explicitNull = new Throwable("显式 null", null);
System.out.println("显式 null 仍是: " + explicitNull.getCause());
// => 显式 null 仍是: null
```
<!-- /doctest -->

**由构造器设置的原因**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getCause-constructor -->
```java
IllegalArgumentException realRoot = new IllegalArgumentException("根因");
Throwable outer = new IllegalStateException("外层", realRoot);
System.out.println("getCause() 就是 root: " + (outer.getCause() == realRoot));
// => getCause() 就是 root: true
Throwable wrapper = new Throwable(realRoot);
System.out.println("只传 cause 的构造器: " + wrapper.getCause().getMessage());
// => 只传 cause 的构造器: 根因
```
<!-- /doctest -->

**由 initCause 设置的原因**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getCause-initCause -->
```java
Throwable laterCause = new Throwable("外层");
laterCause.initCause(new IllegalStateException("后来设置的原因"));
System.out.println("getCause(): " + laterCause.getCause());
// => getCause(): java.lang.IllegalStateException: 后来设置的原因
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#getCause}}

## 参见

- {{Jref java.lang.Throwable#initCause}} —— 创建后设置原因
- {{Jref java.lang.Throwable#getSuppressed}} —— 被抑制的异常
- {{Jref java.lang.Throwable#printStackTrace}} —— 打印 `Caused by:` 行
- [`Throwable`](../index.md) —— 这个类型的全部成员
