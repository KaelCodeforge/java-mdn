---
title: VirtualMachineError(...)
compat: java.lang.VirtualMachineError#constructors
---

# VirtualMachineError(...)

`VirtualMachineError` 的构造器重载组，共 4 个：无参构造器创建不带详细消息的实例；接收 `String` 的构造器设置详细消息；接收 `Throwable` 的构造器把异常对象作为 cause；同时接收两者的构造器分别设置消息和 cause。由于 `VirtualMachineError` 是抽象类，这些构造器都由子类在自身构造器里通过 `super(...)` 调用。

```java
public VirtualMachineError()
public VirtualMachineError(String message)
public VirtualMachineError(String message, Throwable cause)
public VirtualMachineError(Throwable cause)
```

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取。</dd>
<dt><code>cause</code></dt>
<dd>根因（cause），保存在错误对象中供 <code>getCause()</code> 读取；传 <code>null</code> 表示原因不存在或未知。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String message)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- `(String message, Throwable cause)`：同时设置消息和 cause；`cause` 自带的详细消息**不会**自动并入本错误的详细消息。
- `(Throwable cause)`：只设置 cause，详细消息取 `(cause==null ? null : cause.toString())`；`cause` 为 `null` 时消息也为 `null`。
- 这个类继承自 `Error`，属于非受检错误；按 `Error` 或 `VirtualMachineError` 捕获即可。
- 自定义子类时，通常让子类构造器把参数原样传给 `super(...)`。

## 示例

示例里定义了 `VirtualMachineError` 的子类 `VirtualMachineErrorSubclass`，它的四个构造器分别调用对应的父类构造器。

**无参构造器：没有详细消息**

<!-- doctest java/lang/VirtualMachineError/VirtualMachineErrorConstructorsJob106.java#constructors-no-arg -->
```java
VirtualMachineErrorSubclass noArg = new VirtualMachineErrorSubclass();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/VirtualMachineError/VirtualMachineErrorConstructorsJob106.java#constructors-message -->
```java
VirtualMachineErrorSubclass withMessage = new VirtualMachineErrorSubclass("虚拟机内部错误");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 虚拟机内部错误
System.out.println("toString() 末尾 -> "
        + withMessage.toString().endsWith(": 虚拟机内部错误"));
// => toString() 末尾 -> true
```
<!-- /doctest -->

**同时指定消息和 cause**

<!-- doctest java/lang/VirtualMachineError/VirtualMachineErrorConstructorsJob106.java#constructors-message-cause -->
```java
Throwable root = new OutOfMemoryError("no memory");
VirtualMachineErrorSubclass withBoth = new VirtualMachineErrorSubclass("资源耗尽", root);
System.out.println("getMessage() -> " + withBoth.getMessage());
// => getMessage() -> 资源耗尽
System.out.println("cause 是 root -> " + (withBoth.getCause() == root));
// => cause 是 root -> true
```
<!-- /doctest -->

**只指定 cause：消息取自 `cause.toString()`**

<!-- doctest java/lang/VirtualMachineError/VirtualMachineErrorConstructorsJob106.java#constructors-cause-only -->
```java
VirtualMachineErrorSubclass causeOnly = new VirtualMachineErrorSubclass(root);
System.out.println("getMessage() -> " + causeOnly.getMessage());
// => getMessage() -> java.lang.OutOfMemoryError: no memory
System.out.println("消息等于 cause.toString() -> "
        + causeOnly.getMessage().equals(root.toString()));
// => 消息等于 cause.toString() -> true
System.out.println("getCause() == root -> " + (causeOnly.getCause() == root));
// => getCause() == root -> true
```
<!-- /doctest -->

**cause 传 `null`**

<!-- doctest java/lang/VirtualMachineError/VirtualMachineErrorConstructorsJob106.java#constructors-null-cause -->
```java
VirtualMachineErrorSubclass nullCause = new VirtualMachineErrorSubclass("无原因", null);
System.out.println("getMessage() -> " + nullCause.getMessage());
// => getMessage() -> 无原因
System.out.println("getCause() -> " + nullCause.getCause());
// => getCause() -> null
```
<!-- /doctest -->

**作为 `Error` 抛出并捕获**

<!-- doctest java/lang/VirtualMachineError/VirtualMachineErrorConstructorsJob106.java#constructors-unchecked -->
```java
try {
    throw new VirtualMachineErrorSubclass("直接抛出");
} catch (Error e) {
    System.out.println("按 Error 捕获 -> " + e.getClass().getSuperclass().getName());
// => 按 Error 捕获 -> java.lang.VirtualMachineError
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.VirtualMachineError#VirtualMachineError, java.lang.VirtualMachineError#VirtualMachineError-String, java.lang.VirtualMachineError#VirtualMachineError-String-Throwable, java.lang.VirtualMachineError#VirtualMachineError-Throwable}}

## 参见

- [`VirtualMachineError`](../index.md) —— 这个类型的全部成员
- [`Error`](../../Error/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
