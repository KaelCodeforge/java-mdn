---
title: IllegalArgumentException(...)
compat: java.lang.IllegalArgumentException#constructors
---

# IllegalArgumentException(...)

```java
public IllegalArgumentException()
public IllegalArgumentException(String string)
public IllegalArgumentException(String message, Throwable cause)
public IllegalArgumentException(Throwable cause)
```

## 描述

`IllegalArgumentException` 的构造器重载组，共 4 个：可以只创建不带消息的异常，也可以提供详细消息、根因（cause），或者把另一个 throwable 包装成本异常。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息。
- `(String, Throwable)`：同时设置详细消息与 cause。注意 cause 自带的详细消息**不会**自动并入本异常的详细消息，`getMessage()` 返回的仍然只是 `message`。
- `(Throwable cause)`：只指定 cause，详细消息取 `(cause == null ? null : cause.toString())`，通常包含 cause 的类名和它自己的消息。它适合作为“只是包装另一个 throwable”的异常的构造器。
- 四个构造器创建的异常都继承自 `RuntimeException`，属于非受检异常。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
<dt><code>message</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；允许为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>导致本异常的根因，保存在异常对象中供 <code>getCause()</code> 读取；传 <code>null</code> 表示原因不存在或未知。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/IllegalArgumentException/IllegalArgumentExceptionConstructors.java#constructors-no-arg -->
```java
IllegalArgumentException noArg = new IllegalArgumentException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.IllegalArgumentException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/IllegalArgumentException/IllegalArgumentExceptionConstructors.java#constructors-message -->
```java
IllegalArgumentException withMessage = new IllegalArgumentException("年龄不能为负数: -1");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 年龄不能为负数: -1
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.IllegalArgumentException: 年龄不能为负数: -1
```
<!-- /doctest -->

**同时指定消息与根因**

<!-- doctest java/lang/IllegalArgumentException/IllegalArgumentExceptionConstructors.java#constructors-message-cause -->
```java
IllegalStateException root = new IllegalStateException("底层校验失败");
IllegalArgumentException withCause = new IllegalArgumentException("参数不合法", root);
System.out.println("getMessage() -> " + withCause.getMessage());
// => getMessage() -> 参数不合法
System.out.println("getCause() == root -> " + (withCause.getCause() == root));
// => getCause() == root -> true
IllegalArgumentException nullCause = new IllegalArgumentException("参数不合法", null);
System.out.println("cause 传 null 时 getMessage() -> " + nullCause.getMessage());
// => cause 传 null 时 getMessage() -> 参数不合法
System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());
// => cause 传 null 时 getCause() -> null
```
<!-- /doctest -->

**只指定根因：消息取自 `cause.toString()`**

<!-- doctest java/lang/IllegalArgumentException/IllegalArgumentExceptionConstructors.java#constructors-cause -->
```java
IllegalArgumentException wrapped = new IllegalArgumentException(root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 底层校验失败
System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
// => getCause() == root -> true
IllegalArgumentException nullCauseOnly = new IllegalArgumentException((Throwable) null);
System.out.println("cause 传 null 时 getMessage() -> " + nullCauseOnly.getMessage());
// => cause 传 null 时 getMessage() -> null
System.out.println("cause 传 null 时 getCause() -> " + nullCauseOnly.getCause());
// => cause 传 null 时 getCause() -> null
```
<!-- /doctest -->

**按 `RuntimeException` 捕获**

<!-- doctest java/lang/IllegalArgumentException/IllegalArgumentExceptionConstructors.java#constructors-unchecked -->
```java
try {
    throw new IllegalArgumentException("直接抛出");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.IllegalArgumentException#IllegalArgumentException, java.lang.IllegalArgumentException#IllegalArgumentException-String, java.lang.IllegalArgumentException#IllegalArgumentException-String-Throwable, java.lang.IllegalArgumentException#IllegalArgumentException-Throwable}}

## 参见

- [`IllegalArgumentException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
