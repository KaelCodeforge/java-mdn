---
title: ConcurrentModificationException(...)
compat: java.util.ConcurrentModificationException#constructors
---

# ConcurrentModificationException(...)

```java
public ConcurrentModificationException()
public ConcurrentModificationException(String message)
public ConcurrentModificationException(String message, Throwable cause)
public ConcurrentModificationException(Throwable cause)
```

## 描述

`ConcurrentModificationException` 的构造器重载组，共 4 个：可以创建不带消息的异常，也可以提供详细消息、根因（cause），或者把另一个 throwable 包装成本异常。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息；消息允许为 `null`。
- `(String, Throwable)`：同时设置详细消息与 cause，两者都允许为 `null`；`getMessage()` 返回 `message`，不会自动并入 cause 的消息。
- `(Throwable cause)`：只指定 cause，详细消息取 `(cause == null ? null : cause.toString())`，通常包含 cause 的类名和它自己的消息。
- 四个构造器创建的异常都继承自 `RuntimeException`，属于非受检异常。集合的 fail-fast 迭代器在检测到修改时通常就是使用无参构造器抛出的，因此 `getMessage()` 往往为 `null`。

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>与本异常相关的详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；允许为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>导致本异常的根因，保存在异常对象中供 <code>getCause()</code> 读取；允许为 <code>null</code>，表示根因不存在或未知。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/util/ConcurrentModificationException/ConcurrentModificationExceptionDemo.java#constructors-no-arg -->
```java
ConcurrentModificationException noArg = new ConcurrentModificationException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.util.ConcurrentModificationException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/util/ConcurrentModificationException/ConcurrentModificationExceptionDemo.java#constructors-message -->
```java
ConcurrentModificationException withMessage = new ConcurrentModificationException("遍历时集合被修改");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 遍历时集合被修改
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.util.ConcurrentModificationException: 遍历时集合被修改
```
<!-- /doctest -->

**同时指定消息与根因**

<!-- doctest java/util/ConcurrentModificationException/ConcurrentModificationExceptionDemo.java#constructors-message-cause -->
```java
IllegalStateException root = new IllegalStateException("列表被并发修改");
ConcurrentModificationException withCause = new ConcurrentModificationException("遍历失败", root);
System.out.println("getMessage() -> " + withCause.getMessage());
// => getMessage() -> 遍历失败
System.out.println("getCause() == root -> " + (withCause.getCause() == root));
// => getCause() == root -> true
ConcurrentModificationException nullCause = new ConcurrentModificationException("遍历失败", null);
System.out.println("cause 传 null 时 getMessage() -> " + nullCause.getMessage());
// => cause 传 null 时 getMessage() -> 遍历失败
System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());
// => cause 传 null 时 getCause() -> null
```
<!-- /doctest -->

**只指定根因**

<!-- doctest java/util/ConcurrentModificationException/ConcurrentModificationExceptionDemo.java#constructors-cause -->
```java
ConcurrentModificationException causeOnly = new ConcurrentModificationException(root);
System.out.println("getMessage() -> " + causeOnly.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 列表被并发修改
System.out.println("getCause() == root -> " + (causeOnly.getCause() == root));
// => getCause() == root -> true
```
<!-- /doctest -->

**消息允许为 `null`**

<!-- doctest java/util/ConcurrentModificationException/ConcurrentModificationExceptionDemo.java#constructors-null-message -->
```java
ConcurrentModificationException nullMessage = new ConcurrentModificationException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("消息允许为 null -> " + (nullMessage.getMessage() == null));
// => 消息允许为 null -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ConcurrentModificationException#ConcurrentModificationException, java.util.ConcurrentModificationException#ConcurrentModificationException-String, java.util.ConcurrentModificationException#ConcurrentModificationException-String-Throwable, java.util.ConcurrentModificationException#ConcurrentModificationException-Throwable}}

## 参见

- [`ConcurrentModificationException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
