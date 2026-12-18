---
title: ExceptionInInitializerError(...)
compat: java.lang.ExceptionInInitializerError#constructors
---

# ExceptionInInitializerError(...)

```java
public ExceptionInInitializerError()
public ExceptionInInitializerError(String string)
public ExceptionInInitializerError(Throwable thrown)
```

## 描述

`ExceptionInInitializerError` 的构造器重载组，共 3 个：无参构造器创建一个没有详细消息、没有保存 throwable 的实例；带 `String` 的构造器保存详细消息；带 `Throwable` 的构造器把传入的异常保存为原因，供 `getException()` 与 `getCause()` 读取，并把详细消息设为 `null`。

- `ExceptionInInitializerError()`：详细消息为 `null`，没有保存 throwable 对象，`getCause()` 与 `getException()` 都返回 `null`。
- `ExceptionInInitializerError(String)`：把传入字符串保存为详细消息，`getMessage()` 返回它；没有保存 throwable 对象，`getCause()` 与 `getException()` 都返回 `null`。
- `ExceptionInInitializerError(Throwable)`：保存 `thrown` 的引用供 `getException()` 和 `getCause()` 返回；详细消息为 `null`，`getMessage()` 返回 `null`。
- 三个构造器都在内部调用 `initCause(null)`，把 `Throwable` 的 cause 字段置为 `null` 并禁止之后再次设置，所以构造完成后再调用 `initCause` 会抛 `IllegalStateException`。要附带原因，请用接收 `Throwable` 的构造器。
- 传入 `Throwable` 时只保存引用，不复制、不修改那个异常，`getException() == thrown` 为 `true`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，描述这次具体的异常，保存起来供 <code>getMessage()</code> 读取。使用这个构造器时没有保存 throwable 对象。</dd>
<dt><code>thrown</code></dt>
<dd>被抛出的异常。会保存它的引用，之后通过 <code>getException()</code>（以及推荐的 <code>getCause()</code>）取回。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#constructors-no-arg -->
```java
ExceptionInInitializerError noArg = new ExceptionInInitializerError();
System.out.println("getMessage(): " + noArg.getMessage());
// => getMessage(): null
System.out.println("getCause(): " + noArg.getCause());
// => getCause(): null
System.out.println("getException(): " + noArg.getException());
// => getException(): null
System.out.println("toString(): " + noArg);
// => toString(): java.lang.ExceptionInInitializerError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#constructors-message -->
```java
ExceptionInInitializerError withMessage = new ExceptionInInitializerError("静态初始化失败");
System.out.println("getMessage(): " + withMessage.getMessage());
// => getMessage(): 静态初始化失败
System.out.println("getCause(): " + withMessage.getCause());
// => getCause(): null
System.out.println("getException(): " + withMessage.getException());
// => getException(): null
System.out.println("toString(): " + withMessage);
// => toString(): java.lang.ExceptionInInitializerError: 静态初始化失败
```
<!-- /doctest -->

**保存被抛出的异常**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#constructors-throwable -->
```java
IllegalStateException thrown = new IllegalStateException("初始化异常");
ExceptionInInitializerError withThrown = new ExceptionInInitializerError(thrown);
System.out.println("getMessage(): " + withThrown.getMessage());
// => getMessage(): null
System.out.println("getException() == thrown: " + (withThrown.getException() == thrown));
// => getException() == thrown: true
System.out.println("getCause() == thrown: " + (withThrown.getCause() == thrown));
// => getCause() == thrown: true
System.out.println("getCause().toString(): " + withThrown.getCause());
// => getCause().toString(): java.lang.IllegalStateException: 初始化异常
```
<!-- /doctest -->

**构造之后不能再用 `initCause`**

<!-- doctest java/lang/ExceptionInInitializerError/ExceptionInInitializerErrorBasics.java#init-cause-disallowed -->
```java
try {
    new ExceptionInInitializerError().initCause(new RuntimeException("x"));
} catch (IllegalStateException e) {
    System.out.println("无参构造器 initCause -> " + e.getClass().getSimpleName());
// => 无参构造器 initCause -> IllegalStateException
}
try {
    new ExceptionInInitializerError("msg").initCause(new RuntimeException("x"));
} catch (IllegalStateException e) {
    System.out.println("String 构造器 initCause -> " + e.getClass().getSimpleName());
// => String 构造器 initCause -> IllegalStateException
}
try {
    new ExceptionInInitializerError(new RuntimeException("x")).initCause(new RuntimeException("y"));
} catch (IllegalStateException e) {
    System.out.println("Throwable 构造器 initCause -> " + e.getClass().getSimpleName());
// => Throwable 构造器 initCause -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ExceptionInInitializerError#ExceptionInInitializerError, java.lang.ExceptionInInitializerError#ExceptionInInitializerError-String, java.lang.ExceptionInInitializerError#ExceptionInInitializerError-Throwable}}

## 参见

- {{Jref java.lang.ExceptionInInitializerError#getCause}} —— 读取保存的异常（推荐）
- {{Jref java.lang.ExceptionInInitializerError#getException}} —— 读取保存的异常（旧式方法）
- [`ExceptionInInitializerError`](../index.md) —— 这个类型的全部成员
