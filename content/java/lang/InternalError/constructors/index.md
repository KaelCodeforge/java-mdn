---
title: InternalError(...)
compat: java.lang.InternalError#constructors
---

# InternalError(...)

`InternalError` 的构造器重载组，共 4 个：可以只创建不带消息的错误对象，也可以提供详细消息、根因（cause），或者把另一个 throwable 包装成本错误。

```java
public InternalError()
public InternalError(String message)
public InternalError(String message, Throwable cause)
public InternalError(Throwable cause)
```

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取；允许为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>导致本错误的根因，保存在错误对象中供 <code>getCause()</code> 读取；传 <code>null</code> 表示原因不存在或未知。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息和 cause，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息。
- `(String, Throwable)`：同时设置详细消息与 cause。注意 cause 自带的详细消息**不会**自动并入本错误的详细消息，`getMessage()` 返回的仍然只是 `message`。
- `(Throwable)`：只指定 cause，详细消息取 `(cause == null ? null : cause.toString())`，通常包含 cause 的类名和它自己的消息。
- 四个构造器创建的对象都继承自 `VirtualMachineError` 与 `Error`，属于非受检错误。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/InternalError/InternalErrorConstructors.java#constructors-no-arg -->
```java
InternalError noArg = new InternalError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/InternalError/InternalErrorConstructors.java#constructors-message -->
```java
InternalError withMessage = new InternalError("虚拟机内部错误");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 虚拟机内部错误
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.InternalError: 虚拟机内部错误
```
<!-- /doctest -->

**同时指定消息与根因**

<!-- doctest java/lang/InternalError/InternalErrorConstructors.java#constructors-message-cause -->
```java
IllegalStateException root = new IllegalStateException("底层状态异常");
InternalError withCause = new InternalError("内部错误", root);
System.out.println("getMessage() -> " + withCause.getMessage());
// => getMessage() -> 内部错误
System.out.println("getCause() == root -> " + (withCause.getCause() == root));
// => getCause() == root -> true
InternalError nullCause = new InternalError("内部错误", null);
System.out.println("cause 传 null 时 getCause() -> " + nullCause.getCause());
// => cause 传 null 时 getCause() -> null
```
<!-- /doctest -->

**只指定根因：消息取自 `cause.toString()`**

<!-- doctest java/lang/InternalError/InternalErrorConstructors.java#constructors-cause -->
```java
InternalError wrapped = new InternalError(root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 底层状态异常
System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
// => getCause() == root -> true
InternalError nullCauseOnly = new InternalError((Throwable) null);
System.out.println("cause 传 null 时 getMessage() -> " + nullCauseOnly.getMessage());
// => cause 传 null 时 getMessage() -> null
```
<!-- /doctest -->

**按 `VirtualMachineError` 捕获**

<!-- doctest java/lang/InternalError/InternalErrorConstructors.java#constructors-unchecked -->
```java
try {
    throw new InternalError("直接抛出");
} catch (VirtualMachineError e) {
    System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getName());
// => 按 VirtualMachineError 捕获 -> java.lang.InternalError
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.InternalError#InternalError, java.lang.InternalError#InternalError-String, java.lang.InternalError#InternalError-String-Throwable, java.lang.InternalError#InternalError-Throwable}}

## 参见

- [`InternalError`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
