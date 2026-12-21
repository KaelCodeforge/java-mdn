---
title: WrongThreadException(...)
compat: java.lang.WrongThreadException#constructors
---

# WrongThreadException(...)

```java
public WrongThreadException()
public WrongThreadException(String string)
public WrongThreadException(String message, Throwable cause)
public WrongThreadException(Throwable cause)
```

## 描述

`WrongThreadException` 的构造器重载组，共 4 个：可以创建不带消息的异常，也可以提供详细消息、根因（cause），或者把另一个 throwable 包装成本异常。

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

<!-- doctest java/lang/WrongThreadException/WrongThreadExceptionConstructors.java#constructors-no-arg -->
```java
WrongThreadException noArg = new WrongThreadException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.WrongThreadException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/WrongThreadException/WrongThreadExceptionConstructors.java#constructors-message -->
```java
WrongThreadException withMessage = new WrongThreadException("不允许的线程访问");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 不允许的线程访问
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.WrongThreadException: 不允许的线程访问
```
<!-- /doctest -->

**同时指定消息与根因**

<!-- doctest java/lang/WrongThreadException/WrongThreadExceptionConstructors.java#constructors-message-cause -->
```java
IllegalStateException root = new IllegalStateException("线程归属检查失败");
WrongThreadException withCause = new WrongThreadException("在不允许的线程里访问", root);
System.out.println("getMessage() -> " + withCause.getMessage());
// => getMessage() -> 在不允许的线程里访问
System.out.println("getCause() == root -> " + (withCause.getCause() == root));
// => getCause() == root -> true
WrongThreadException nullCause = new WrongThreadException("在不允许的线程里访问", null);
System.out.println("cause 传 null 时 getMessage() -> " + nullCause.getMessage());
// => cause 传 null 时 getMessage() -> 在不允许的线程里访问
System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());
// => cause 传 null 时 getCause() -> null
```
<!-- /doctest -->

**只指定根因**

<!-- doctest java/lang/WrongThreadException/WrongThreadExceptionConstructors.java#constructors-cause -->
```java
WrongThreadException causeOnly = new WrongThreadException(root);
System.out.println("getMessage() -> " + causeOnly.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 线程归属检查失败
System.out.println("getCause() == root -> " + (causeOnly.getCause() == root));
// => getCause() == root -> true
```
<!-- /doctest -->

**消息允许为 `null`**

<!-- doctest java/lang/WrongThreadException/WrongThreadExceptionConstructors.java#constructors-null-message -->
```java
WrongThreadException nullMessage = new WrongThreadException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("消息允许为 null -> " + (nullMessage.getMessage() == null));
// => 消息允许为 null -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.WrongThreadException#WrongThreadException, java.lang.WrongThreadException#WrongThreadException-String, java.lang.WrongThreadException#WrongThreadException-String-Throwable, java.lang.WrongThreadException#WrongThreadException-Throwable}}

## 参见

- [`WrongThreadException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
