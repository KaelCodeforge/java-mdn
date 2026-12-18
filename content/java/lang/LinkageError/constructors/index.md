---
title: LinkageError(...)
compat: java.lang.LinkageError#constructors
---

# LinkageError(...)

```java
public LinkageError()
public LinkageError(String string)
public LinkageError(String string, Throwable cause)
```

## 描述

`LinkageError` 的构造器重载组，共 3 个：无参构造器创建一个不带详细消息的错误；接收 `String` 的构造器保存详细消息；同时接收 `String` 与 `Throwable` 的构造器设置详细消息与根因。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- `(String, Throwable)`：同时设置详细消息与 cause，两者都允许为 `null`；`getMessage()` 返回传入的 `string`，不会自动并入 cause 的消息。
- 三个构造器创建的对象都继承自 `Error`，属于非受检错误，可以在方法中直接抛出而无需声明 `throws`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取；允许为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>导致本错误的根因，保存在错误对象中供 <code>getCause()</code> 读取；允许为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/LinkageError/LinkageErrorBasics.java#constructors-no-arg -->
```java
LinkageError noArg = new LinkageError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.LinkageError
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/LinkageError/LinkageErrorBasics.java#constructors-message -->
```java
LinkageError withMessage = new LinkageError("类链接失败");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 类链接失败
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.LinkageError: 类链接失败
```
<!-- /doctest -->

**同时指定详细消息与根因**

<!-- doctest java/lang/LinkageError/LinkageErrorBasics.java#constructors-message-cause -->
```java
NoClassDefFoundError cause = new NoClassDefFoundError("缺少依赖类");
LinkageError withBoth = new LinkageError("链接失败", cause);
System.out.println("getMessage() -> " + withBoth.getMessage());
// => getMessage() -> 链接失败
System.out.println("getCause() == cause -> " + (withBoth.getCause() == cause));
// => getCause() == cause -> true
```
<!-- /doctest -->

**消息或根因传 `null`**

<!-- doctest java/lang/LinkageError/LinkageErrorBasics.java#constructors-null-values -->
```java
LinkageError nullMessage = new LinkageError((String) null);
System.out.println("message 为 null 时 getMessage() -> " + nullMessage.getMessage());
// => message 为 null 时 getMessage() -> null
LinkageError nullCause = new LinkageError("链接失败", null);
System.out.println("cause 为 null 时 getCause() -> " + nullCause.getCause());
// => cause 为 null 时 getCause() -> null
System.out.println("cause 为 null 时 getMessage() -> " + nullCause.getMessage());
// => cause 为 null 时 getMessage() -> 链接失败
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.LinkageError#LinkageError, java.lang.LinkageError#LinkageError-String, java.lang.LinkageError#LinkageError-String-Throwable}}

## 参见

- [`LinkageError`](../index.md) —— 这个类型的全部成员
- [`Error`](../../Error/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
