---
title: SecurityException(...)
compat: java.lang.SecurityException#constructors
---

# SecurityException(...)

`SecurityException` 的构造器重载组，共 4 个：可以创建不带消息的异常，也可以指定详细消息、原因（cause），或者把另一个 throwable 包装成本异常。

```java
public SecurityException()
public SecurityException(String string)
public SecurityException(String message, Throwable cause)
public SecurityException(Throwable cause)
```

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

## 说明

- `()`：不设置详细消息和 cause，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause。
- `(String, Throwable)`：同时设置详细消息与 cause。注意 cause 自带的详细消息**不会**自动并入本异常的详细消息，`getMessage()` 返回的仍然只是 `message`。
- `(Throwable)`：只指定 cause，详细消息取 `(cause == null ? null : cause.toString())`，通常包含 cause 的类名和它自己的消息。
- 四个构造器创建的异常都继承自 `RuntimeException`，属于非受检异常。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/SecurityException/SecurityExceptionConstructors.java#constructors-no-arg -->
```java
SecurityException noArg = new SecurityException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.SecurityException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/SecurityException/SecurityExceptionConstructors.java#constructors-message -->
```java
SecurityException withMessage = new SecurityException("无权访问该资源");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 无权访问该资源
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.SecurityException: 无权访问该资源
```
<!-- /doctest -->

**同时指定消息与根因**

<!-- doctest java/lang/SecurityException/SecurityExceptionConstructors.java#constructors-message-cause -->
```java
IllegalStateException root = new IllegalStateException("底层安全检查失败");
SecurityException withCause = new SecurityException("访问被拒绝", root);
System.out.println("getMessage() -> " + withCause.getMessage());
// => getMessage() -> 访问被拒绝
System.out.println("getCause() == root -> " + (withCause.getCause() == root));
// => getCause() == root -> true
SecurityException nullCause = new SecurityException("访问被拒绝", null);
System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());
// => cause 传 null 时 getCause() -> null
```
<!-- /doctest -->

**只指定根因：消息取自 `cause.toString()`**

<!-- doctest java/lang/SecurityException/SecurityExceptionConstructors.java#constructors-cause -->
```java
SecurityException wrapped = new SecurityException(root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 底层安全检查失败
System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
// => getCause() == root -> true
SecurityException nullCauseOnly = new SecurityException((Throwable) null);
System.out.println("cause 传 null 时 getMessage() -> " + nullCauseOnly.getMessage());
// => cause 传 null 时 getMessage() -> null
```
<!-- /doctest -->

**按 `RuntimeException` 捕获**

<!-- doctest java/lang/SecurityException/SecurityExceptionConstructors.java#constructors-catch -->
```java
try {
    throw new SecurityException("直接抛出");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.SecurityException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 直接抛出
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityException#SecurityException, java.lang.SecurityException#SecurityException-String, java.lang.SecurityException#SecurityException-String-Throwable, java.lang.SecurityException#SecurityException-Throwable}}

## 参见

- [`SecurityException`](../index.md) —— 这个类型的全部成员
- [`SecurityManager`](../../SecurityManager/index.md) —— 抛出该异常的权限检查入口
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
