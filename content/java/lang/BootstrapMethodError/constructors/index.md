---
title: BootstrapMethodError(...)
compat: java.lang.BootstrapMethodError#constructors
---

# BootstrapMethodError(...)

`BootstrapMethodError` 的构造器重载组，共 4 个：可以只创建不带消息的错误，也可以提供详细消息、详细消息与根因（cause），或者仅指定根因。

```java
public BootstrapMethodError()
public BootstrapMethodError(String string)
public BootstrapMethodError(String string, Throwable cause)
public BootstrapMethodError(Throwable cause)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取；允许为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>导致本错误的根因，保存在错误对象中供 <code>getCause()</code> 读取；允许为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- `(String, Throwable)`：同时设置详细消息与 cause，两者都允许为 `null`；`getMessage()` 返回传入的 `string`，不会自动并入 cause 的消息。
- `(Throwable cause)`：只指定 cause。cause 不为 `null` 时，详细消息取 `cause.toString()`，并通过 `initCause` 把 cause 记下；cause 为 `null` 时，`getMessage()` 与 `getCause()` 都返回 `null`。
- 四个构造器创建的对象都继承自 `LinkageError`，属于非受检错误。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/BootstrapMethodError/BootstrapMethodErrorConstructors.java#constructors-no-arg -->
```java
BootstrapMethodError noArg = new BootstrapMethodError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.BootstrapMethodError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/BootstrapMethodError/BootstrapMethodErrorConstructors.java#constructors-message -->
```java
BootstrapMethodError withMessage = new BootstrapMethodError("找不到 bootstrap 方法");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 找不到 bootstrap 方法
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.BootstrapMethodError: 找不到 bootstrap 方法
```
<!-- /doctest -->

**同时指定消息与根因**

<!-- doctest java/lang/BootstrapMethodError/BootstrapMethodErrorConstructors.java#constructors-message-cause -->
```java
IllegalStateException root = new IllegalStateException("目标类型不匹配");
BootstrapMethodError withCause = new BootstrapMethodError("bootstrap 失败", root);
System.out.println("getMessage() -> " + withCause.getMessage());
// => getMessage() -> bootstrap 失败
System.out.println("getCause() == root -> " + (withCause.getCause() == root));
// => getCause() == root -> true
BootstrapMethodError nullCause = new BootstrapMethodError("bootstrap 失败", null);
System.out.println("cause 为 null 时 getMessage() -> " + nullCause.getMessage());
// => cause 为 null 时 getMessage() -> bootstrap 失败
System.out.println("cause 为 null 时 getCause() -> " + nullCause.getCause());
// => cause 为 null 时 getCause() -> null
```
<!-- /doctest -->

**只指定根因**

<!-- doctest java/lang/BootstrapMethodError/BootstrapMethodErrorConstructors.java#constructors-cause -->
```java
BootstrapMethodError wrapped = new BootstrapMethodError(root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 目标类型不匹配
System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
// => getCause() == root -> true
BootstrapMethodError nullCauseOnly = new BootstrapMethodError((Throwable) null);
System.out.println("cause 为 null 时 getMessage() -> " + nullCauseOnly.getMessage());
// => cause 为 null 时 getMessage() -> null
System.out.println("cause 为 null 时 getCause() -> " + nullCauseOnly.getCause());
// => cause 为 null 时 getCause() -> null
```
<!-- /doctest -->

**按 `LinkageError` 捕获**

<!-- doctest java/lang/BootstrapMethodError/BootstrapMethodErrorConstructors.java#constructors-catch -->
```java
try {
    throw new BootstrapMethodError("直接抛出");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
// => 按 LinkageError 捕获 -> java.lang.BootstrapMethodError
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 直接抛出
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.BootstrapMethodError#BootstrapMethodError, java.lang.BootstrapMethodError#BootstrapMethodError-String, java.lang.BootstrapMethodError#BootstrapMethodError-String-Throwable, java.lang.BootstrapMethodError#BootstrapMethodError-Throwable}}

## 参见

- [`BootstrapMethodError`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
