---
title: IllegalCallerException(...)
compat: java.lang.IllegalCallerException#constructors
---

# IllegalCallerException(...)

```java
public IllegalCallerException()
public IllegalCallerException(String string)
public IllegalCallerException(String message, Throwable cause)
public IllegalCallerException(Throwable cause)
```

## 描述

`IllegalCallerException` 的构造器重载组，共 4 个：可以只创建不带消息的异常，也可以提供详细消息、根因（cause），或者把另一个 throwable 包装成本异常。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息；消息允许为 `null`。
- `(String, Throwable)`：同时设置详细消息与 cause，两者都允许为 `null`；`getMessage()` 返回 `message`，不会自动并入 cause 的消息。
- `(Throwable cause)`：只指定 cause，详细消息取 `(cause == null ? null : cause.toString())`，通常包含 cause 的类名和它自己的消息。
- 四个构造器创建的异常都继承自 `RuntimeException`，属于非受检异常。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>包含详细消息的字符串，保存在异常对象中供 <code>getMessage()</code> 读取；允许为 <code>null</code>。</dd>
<dt><code>message</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；允许为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>导致本异常的根因，保存在异常对象中供 <code>getCause()</code> 读取；允许为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/IllegalCallerException/IllegalCallerExceptionConstructors.java#constructors-no-arg -->
```java
IllegalCallerException noArg = new IllegalCallerException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.IllegalCallerException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/IllegalCallerException/IllegalCallerExceptionConstructors.java#constructors-message -->
```java
IllegalCallerException withMessage = new IllegalCallerException("不允许的调用方");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 不允许的调用方
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.IllegalCallerException: 不允许的调用方
```
<!-- /doctest -->

**同时指定消息与根因**

<!-- doctest java/lang/IllegalCallerException/IllegalCallerExceptionConstructors.java#constructors-message-cause -->
```java
IllegalStateException root = new IllegalStateException("调用者检查失败");
IllegalCallerException withCause = new IllegalCallerException("调用方不合法", root);
System.out.println("getMessage() -> " + withCause.getMessage());
// => getMessage() -> 调用方不合法
System.out.println("getCause() == root -> " + (withCause.getCause() == root));
// => getCause() == root -> true
IllegalCallerException nullCause = new IllegalCallerException("调用方不合法", null);
System.out.println("cause 传 null 时 getMessage() -> " + nullCause.getMessage());
// => cause 传 null 时 getMessage() -> 调用方不合法
System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());
// => cause 传 null 时 getCause() -> null
```
<!-- /doctest -->

**只指定根因：消息取自 `cause.toString()`**

<!-- doctest java/lang/IllegalCallerException/IllegalCallerExceptionConstructors.java#constructors-cause -->
```java
IllegalCallerException wrapped = new IllegalCallerException(root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 调用者检查失败
System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
// => getCause() == root -> true
IllegalCallerException nullCauseOnly = new IllegalCallerException((Throwable) null);
System.out.println("cause 传 null 时 getMessage() -> " + nullCauseOnly.getMessage());
// => cause 传 null 时 getMessage() -> null
System.out.println("cause 传 null 时 getCause() -> " + nullCauseOnly.getCause());
// => cause 传 null 时 getCause() -> null
```
<!-- /doctest -->

**消息允许为 `null`**

<!-- doctest java/lang/IllegalCallerException/IllegalCallerExceptionConstructors.java#constructors-null-message -->
```java
IllegalCallerException nullMessage = new IllegalCallerException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("消息允许为 null -> " + (nullMessage.getMessage() == null));
// => 消息允许为 null -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.IllegalCallerException#IllegalCallerException, java.lang.IllegalCallerException#IllegalCallerException-String, java.lang.IllegalCallerException#IllegalCallerException-String-Throwable, java.lang.IllegalCallerException#IllegalCallerException-Throwable}}

## 参见

- [`IllegalCallerException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
