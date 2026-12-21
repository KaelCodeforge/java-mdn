---
title: Exception(...)
compat: java.lang.Exception#constructors
---

# Exception(...)

```java
public Exception()
public Exception(String message)
public Exception(String message, Throwable cause)
protected Exception(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
public Exception(Throwable cause)
```

## 描述

`Exception` 的构造器重载组，共 5 个重载：无参构造器，以及可以指定消息、原因（cause）、是否启用抑制、栈回溯是否可写的各种组合。所有公开构造器都会调用 {{Jref java.lang.Throwable#fillInStackTrace}} 记录当前线程的调用栈；只有受保护的完整构造器可以在关闭抑制或关闭栈回溯时跳过记录。

- `Exception()`：详细消息为 `null`，原因未初始化（之后可以调用 {{Jref java.lang.Throwable#initCause}} 设置）。
- `Exception(String message)`：指定详细消息，原因未初始化，之后可以调用 `initCause` 设置。
- `Exception(String message, Throwable cause)`：指定详细消息和原因。注意 `cause` 自带的消息**不会**自动并入本异常的消息。`cause` 可以传 `null`，表示原因不存在或未知。
- `Exception(Throwable cause)`：指定原因，详细消息取自 `cause == null ? null : cause.toString()`（通常包含 `cause` 的类名和详细消息）。适合只是包装另一个异常的场合（例如 `java.security.PrivilegedActionException`）。
- `protected Exception(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)`：供子类使用。若禁用抑制，{{Jref java.lang.Throwable#getSuppressed}} 返回空数组，{{Jref java.lang.Throwable#addSuppressed}} 不起作用；若栈回溯不可写，构造器不记录调用栈，之后 `fillInStackTrace` 和 {{Jref java.lang.Throwable#setStackTrace}} 都不生效，`getStackTrace` 返回空数组。其他构造器都视抑制为启用、栈回溯为可写。

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>详细消息，之后由 <code>getMessage()</code> 取出；可以为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>引发本异常的原因，之后由 <code>getCause()</code> 取出。<code>null</code> 表示原因不存在或未知。</dd>
<dt><code>enableSuppression</code></dt>
<dd>是否启用抑制（suppression）。传 <code>false</code> 时本对象不记录被抑制的异常。</dd>
<dt><code>writableStackTrace</code></dt>
<dd>栈回溯是否可写。传 <code>false</code> 时不记录栈，之后的 <code>fillInStackTrace</code> 与 <code>setStackTrace</code> 也不生效。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器**

<!-- doctest java/lang/Exception/ExceptionConstructors.java#constructors-no-arg -->
```java
Exception noArg = new Exception();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.Exception
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/Exception/ExceptionConstructors.java#constructors-message -->
```java
Exception withMessage = new Exception("参数不合法");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 参数不合法
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
withMessage.initCause(new IllegalStateException("之后补原因"));
System.out.println("initCause 之后 -> " + withMessage.getCause());
// => initCause 之后 -> java.lang.IllegalStateException: 之后补原因
```
<!-- /doctest -->

**指定详细消息与原因**

<!-- doctest java/lang/Exception/ExceptionConstructors.java#constructors-message-cause -->
```java
IllegalStateException root = new IllegalStateException("根因");
Exception withBoth = new Exception("外层异常", root);
System.out.println("getMessage() -> " + withBoth.getMessage());
// => getMessage() -> 外层异常
System.out.println("cause 是传入对象 -> " + (withBoth.getCause() == root));
// => cause 是传入对象 -> true
Exception nullCause = new Exception("没有原因", null);
System.out.println("cause 传 null -> " + nullCause.getCause());
// => cause 传 null -> null
```
<!-- /doctest -->

**只指定原因**

<!-- doctest java/lang/Exception/ExceptionConstructors.java#constructors-cause -->
```java
Exception fromCause = new Exception(root);
System.out.println("消息取自 cause.toString() -> " + fromCause.getMessage());
// => 消息取自 cause.toString() -> java.lang.IllegalStateException: 根因
System.out.println("cause 是传入对象 -> " + (fromCause.getCause() == root));
// => cause 是传入对象 -> true
Exception nullOnly = new Exception((Throwable) null);
System.out.println("cause 为 null 时消息 -> " + nullOnly.getMessage());
// => cause 为 null 时消息 -> null
```
<!-- /doctest -->

**受保护的完整构造器：子类关闭抑制和栈回溯**

<!-- doctest java/lang/Exception/ExceptionConstructors.java#constructors-protected -->
```java
SuppressedOffException immutable = new SuppressedOffException("不可变异常", root);
immutable.addSuppressed(new IllegalStateException("被忽略"));
immutable.setStackTrace(new StackTraceElement[] {
        new StackTraceElement("Fake", "call", "Fake.java", 1)});
System.out.println("消息 -> " + immutable.getMessage());
// => 消息 -> 不可变异常
System.out.println("cause 是传入对象 -> " + (immutable.getCause() == root));
// => cause 是传入对象 -> true
System.out.println("禁用抑制后 suppressed 长度 -> " + immutable.getSuppressed().length);
// => 禁用抑制后 suppressed 长度 -> 0
System.out.println("栈回溯不可写后长度 -> " + immutable.getStackTrace().length);
// => 栈回溯不可写后长度 -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Exception#Exception, java.lang.Exception#Exception-String, java.lang.Exception#Exception-String-Throwable, java.lang.Exception#Exception-String-Throwable-boolean-boolean, java.lang.Exception#Exception-Throwable}}

## 参见

- [`Exception`](../index.md) —— 这个类型的全部成员
- [`Throwable`](../../Throwable/index.md) —— 直接父类
- [`RuntimeException`](../../RuntimeException/index.md) —— 非受检异常分支
- [`Error`](../../Error/index.md) —— 另一条分支，严重错误
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
