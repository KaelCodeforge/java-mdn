---
title: Throwable(...)
compat: java.lang.Throwable#constructors
---

# Throwable(...)

```java
public Throwable()
public Throwable(String message)
public Throwable(String message, Throwable cause)
protected Throwable(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
public Throwable(Throwable cause)
```

## 描述

`Throwable` 的构造器重载组，共 5 个重载：无参构造器，以及可以指定消息、原因（cause）、是否启用抑制、栈回溯是否可写的各种组合。所有公开构造器都会调用 {{Jref java.lang.Throwable#fillInStackTrace}} 记录当前线程的调用栈；只有受保护的完整构造器可以在关闭抑制或关闭栈回溯时跳过记录。

- `Throwable()`：消息为 `null`，原因未初始化（之后可以调用 {{Jref java.lang.Throwable#initCause}} 设置）。
- `Throwable(String message)`：指定详细消息，原因未初始化，之后可以调用 {{Jref java.lang.Throwable#initCause}} 设置。
- `Throwable(String message, Throwable cause)`：指定详细消息和原因。注意 `cause` 自带的消息**不会**自动并入本异常的消息。`cause` 可以传 `null`，表示原因不存在或未知。
- `Throwable(Throwable cause)`：指定原因，详细消息取自 `cause == null ? null : cause.toString()`（通常包含 `cause` 的类名和详细消息）。适合只是包装另一个异常的场景（例如 `java.security.PrivilegedActionException`）。
- `protected Throwable(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)`：供子类使用。若禁用抑制，{{Jref java.lang.Throwable#getSuppressed}} 返回空数组，{{Jref java.lang.Throwable#addSuppressed}} 除了校验参数外不起作用；若栈回溯不可写，构造器不调用 `fillInStackTrace`，之后 `fillInStackTrace` 和 {{Jref java.lang.Throwable#setStackTrace}} 都不会设置栈，`getStackTrace` 返回空数组。其他构造器都视抑制为启用、栈回溯为可写；禁用抑制只应在特殊场合（例如虚拟机在低内存时复用异常对象）使用。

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

<!-- doctest java/lang/Throwable/ThrowableBasics.java#constructors-noarg -->
```java
Throwable noarg = new Throwable();
System.out.println("消息: " + noarg.getMessage() + "，原因: " + noarg.getCause());
// => 消息: null，原因: null
System.out.println("栈顶是当前方法: " + noarg.getStackTrace()[0].getMethodName());
// => 栈顶是当前方法: main
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#constructors-message -->
```java
Throwable withMessage = new Throwable("出错了");
System.out.println("消息: " + withMessage.getMessage() + "，原因: " + withMessage.getCause());
// => 消息: 出错了，原因: null
withMessage.initCause(new IllegalArgumentException("后来补上的原因"));
System.out.println("之后 initCause: " + withMessage.getCause());
// => 之后 initCause: java.lang.IllegalArgumentException: 后来补上的原因
```
<!-- /doctest -->

**指定详细消息与原因**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#constructors-message-cause -->
```java
Throwable root = new IllegalArgumentException("根因");
Throwable withBoth = new Throwable("外层出错", root);
System.out.println("消息: " + withBoth.getMessage());
// => 消息: 外层出错
System.out.println("原因就是传入的对象: " + (withBoth.getCause() == root));
// => 原因就是传入的对象: true
Throwable nullCause = new Throwable("没有原因", null);
System.out.println("cause 传 null 时 getCause: " + nullCause.getCause());
// => cause 传 null 时 getCause: null
Throwable nullMessage = new Throwable(null, root);
System.out.println("message 传 null 时 getMessage: " + nullMessage.getMessage() + "，原因仍在: " + (nullMessage.getCause() == root));
// => message 传 null 时 getMessage: null，原因仍在: true
```
<!-- /doctest -->

**只指定原因**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#constructors-cause -->
```java
IllegalStateException cause = new IllegalStateException("状态不对");
Throwable wrapped = new Throwable(cause);
System.out.println("消息取自 cause.toString(): " + wrapped.getMessage());
// => 消息取自 cause.toString(): java.lang.IllegalStateException: 状态不对
System.out.println("原因就是传入的对象: " + (wrapped.getCause() == cause));
// => 原因就是传入的对象: true
Throwable nullOnly = new Throwable((Throwable) null);
System.out.println("cause 为 null 时消息: " + nullOnly.getMessage() + "，原因: " + nullOnly.getCause());
// => cause 为 null 时消息: null，原因: null
```
<!-- /doctest -->

**受保护的完整构造器：子类关闭抑制和栈回溯**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#constructors-protected -->
```java
class Immutable extends Exception {
    Immutable(String message) {
        super(message, null, false, false);
    }
}
Immutable immutable = new Immutable("不可变");
immutable.addSuppressed(new IllegalStateException("被忽略"));
immutable.setStackTrace(new StackTraceElement[]{new StackTraceElement("Fake", "call", "Fake.java", 1)});
System.out.println("是 Throwable 的子类: " + (immutable instanceof Throwable));
// => 是 Throwable 的子类: true
System.out.println("消息: " + immutable.getMessage());
// => 消息: 不可变
System.out.println("禁用抑制后 suppressed 长度: " + immutable.getSuppressed().length);
// => 禁用抑制后 suppressed 长度: 0
System.out.println("不可写栈后 getStackTrace 长度: " + immutable.getStackTrace().length);
// => 不可写栈后 getStackTrace 长度: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#Throwable, java.lang.Throwable#Throwable-String, java.lang.Throwable#Throwable-String-Throwable, java.lang.Throwable#Throwable-String-Throwable-boolean-boolean, java.lang.Throwable#Throwable-Throwable}}

## 参见

- {{Jref java.lang.Throwable#getMessage}} —— 取出详细消息
- {{Jref java.lang.Throwable#getCause}} —— 取出原因
- {{Jref java.lang.Throwable#initCause}} —— 为未初始化的原因赋值
- {{Jref java.lang.Throwable#addSuppressed}} —— 添加被抑制的异常
- [`Throwable`](../index.md) —— 这个类型的全部成员
