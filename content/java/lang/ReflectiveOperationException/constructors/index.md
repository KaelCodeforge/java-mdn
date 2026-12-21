---
title: ReflectiveOperationException(...)
compat: java.lang.ReflectiveOperationException#constructors
---

# ReflectiveOperationException(...)

```java
public ReflectiveOperationException()
public ReflectiveOperationException(String message)
public ReflectiveOperationException(String message, Throwable cause)
public ReflectiveOperationException(Throwable cause)
```

## 描述

`ReflectiveOperationException` 的构造器重载组，共 4 个重载：无参构造器，以及可以指定详细消息、原因（cause）或两者同时指定的构造器。所有构造器都会把原因初始化为「未初始化」或传入的 `cause`。

- `ReflectiveOperationException()`：详细消息为 `null`，原因未初始化，之后可以调用 {{Jref java.lang.Throwable#initCause}} 设置。
- `ReflectiveOperationException(String message)`：指定详细消息，原因未初始化，之后可以调用 `initCause` 设置。
- `ReflectiveOperationException(String message, Throwable cause)`：指定详细消息和原因。注意 `cause` 自带的消息**不会**自动并入本异常的消息。`cause` 可以传 `null`，表示原因不存在或未知。
- `ReflectiveOperationException(Throwable cause)`：指定原因，详细消息取自 `cause == null ? null : cause.toString()`（通常包含 `cause` 的类名和详细消息）。适合包装另一个异常的场合。

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>详细消息，之后由 <code>getMessage()</code> 取出；可以为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>引发本异常的原因，之后由 <code>getCause()</code> 取出。<code>null</code> 表示原因不存在或未知。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器**

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionConstructors.java#constructors-no-arg -->
```java
ReflectiveOperationException noArg = new ReflectiveOperationException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.ReflectiveOperationException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionConstructors.java#constructors-message -->
```java
ReflectiveOperationException withMessage = new ReflectiveOperationException("无法加载类");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 无法加载类
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
withMessage.initCause(new ClassNotFoundException("Target"));
System.out.println("initCause 之后 -> " + withMessage.getCause());
// => initCause 之后 -> java.lang.ClassNotFoundException: Target
```
<!-- /doctest -->

**指定详细消息与原因**

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionConstructors.java#constructors-message-cause -->
```java
IllegalStateException root = new IllegalStateException("根因");
ReflectiveOperationException withBoth = new ReflectiveOperationException("反射调用失败", root);
System.out.println("getMessage() -> " + withBoth.getMessage());
// => getMessage() -> 反射调用失败
System.out.println("cause 是传入对象 -> " + (withBoth.getCause() == root));
// => cause 是传入对象 -> true
ReflectiveOperationException nullCause = new ReflectiveOperationException("没有原因", null);
System.out.println("cause 传 null -> " + nullCause.getCause());
// => cause 传 null -> null
```
<!-- /doctest -->

**只指定原因**

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionConstructors.java#constructors-cause -->
```java
ReflectiveOperationException fromCause = new ReflectiveOperationException(root);
System.out.println("消息取自 cause.toString() -> " + fromCause.getMessage());
// => 消息取自 cause.toString() -> java.lang.IllegalStateException: 根因
System.out.println("cause 是传入对象 -> " + (fromCause.getCause() == root));
// => cause 是传入对象 -> true
ReflectiveOperationException nullOnly = new ReflectiveOperationException((Throwable) null);
System.out.println("cause 为 null 时消息 -> " + nullOnly.getMessage());
// => cause 为 null 时消息 -> null
```
<!-- /doctest -->

**包装另一个异常**

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionConstructors.java#constructors-wrapping -->
```java
try {
    Class.forName("com.example.NotExist");
} catch (ClassNotFoundException original) {
    ReflectiveOperationException wrapped =
            new ReflectiveOperationException("构建失败", original);
    System.out.println("包装后类型 -> " + wrapped.getClass().getSimpleName());
// => 包装后类型 -> ReflectiveOperationException
    System.out.println("getCause() 是原异常 -> " + (wrapped.getCause() == original));
// => getCause() 是原异常 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ReflectiveOperationException#ReflectiveOperationException, java.lang.ReflectiveOperationException#ReflectiveOperationException-String, java.lang.ReflectiveOperationException#ReflectiveOperationException-String-Throwable, java.lang.ReflectiveOperationException#ReflectiveOperationException-Throwable}}

## 参见

- [`ReflectiveOperationException`](../index.md) —— 这个类型的全部成员
- [`Exception(...)`](../../Exception/constructors/index.md) —— 父类的构造器
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取原因
