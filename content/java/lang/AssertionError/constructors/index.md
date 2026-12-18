---
title: AssertionError(...)
compat: java.lang.AssertionError#constructors
---

# AssertionError(...)

`AssertionError` 的构造器重载组，共 9 个：无参构造器不带详细消息；`Object` 与六个基本类型 `boolean`、`char`、`int`、`long`、`float`、`double` 的单参数构造器把实参转换成字符串作为详细消息；`(String, Throwable)` 同时指定详细消息与根因。

```java
public AssertionError()
public AssertionError(Object detailMessage)
public AssertionError(String message, Throwable cause)
public AssertionError(boolean detailMessage)
public AssertionError(char detailMessage)
public AssertionError(double detailMessage)
public AssertionError(float detailMessage)
public AssertionError(int detailMessage)
public AssertionError(long detailMessage)
```

## 参数

<dl class="api-list">
<dt><code>detailMessage</code></dt>
<dd>用于构造详细消息的值：传入基本类型时按其字符串转换结果保存；传入 <code>Object</code> 时用 <code>String.valueOf(object)</code>，值为 <code>null</code> 时得到字符串 <code>null</code>。</dd>
<dt><code>message</code></dt>
<dd>详细消息，允许为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>导致本错误的根因，允许为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(Object detailMessage)`：详细消息取该对象的字符串转换结果。如果对象是 `Throwable` 的实例，它还会成为新错误的 cause，可以通过 `getCause()` 读取。
- `(boolean)`、`(char)`、`(int)`、`(long)`、`(float)`、`(double)`：把基本类型实参转换成字符串作为详细消息，分别使用 `String.valueOf` 对应重载的转换结果。
- `(String message, Throwable cause)`：同时指定详细消息与 cause，两者都允许为 `null`。注意 cause 自带的详细消息**不会**自动并入本错误的详细消息。
- 九个构造器创建的对象都继承自 `Error`，属于非受检错误。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/AssertionError/AssertionErrorConstructors.java#constructors-no-arg -->
```java
AssertionError noArg = new AssertionError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.AssertionError
```
<!-- /doctest -->

**对象参数：转换为字符串**

<!-- doctest java/lang/AssertionError/AssertionErrorConstructors.java#constructors-object -->
```java
AssertionError fromString = new AssertionError((Object) "断言失败：x 必须为正数");
System.out.println("getMessage() -> " + fromString.getMessage());
// => getMessage() -> 断言失败：x 必须为正数
AssertionError fromNull = new AssertionError((Object) null);
System.out.println("对象为 null 时 getMessage() -> " + fromNull.getMessage());
// => 对象为 null 时 getMessage() -> null
System.out.println("对象为 null 时 getCause() -> " + fromNull.getCause());
// => 对象为 null 时 getCause() -> null
```
<!-- /doctest -->

**基本类型参数：转换为字符串**

<!-- doctest java/lang/AssertionError/AssertionErrorConstructors.java#constructors-primitives -->
```java
System.out.println("boolean -> " + new AssertionError(true).getMessage());
// => boolean -> true
System.out.println("char    -> " + new AssertionError('x').getMessage());
// => char    -> x
System.out.println("int     -> " + new AssertionError(42).getMessage());
// => int     -> 42
System.out.println("long    -> " + new AssertionError(42L).getMessage());
// => long    -> 42
System.out.println("float   -> " + new AssertionError(1.5f).getMessage());
// => float   -> 1.5
System.out.println("double  -> " + new AssertionError(2.5d).getMessage());
// => double  -> 2.5
```
<!-- /doctest -->

**对象参数是 `Throwable`：同时成为 cause**

<!-- doctest java/lang/AssertionError/AssertionErrorConstructors.java#constructors-object-throwable -->
```java
IllegalStateException root = new IllegalStateException("底层失败");
AssertionError withThrowable = new AssertionError((Object) root);
System.out.println("getMessage() -> " + withThrowable.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 底层失败
System.out.println("getCause() == root -> " + (withThrowable.getCause() == root));
// => getCause() == root -> true
```
<!-- /doctest -->

**同时指定消息与根因**

<!-- doctest java/lang/AssertionError/AssertionErrorConstructors.java#constructors-message-cause -->
```java
AssertionError withCause = new AssertionError("断言失败", root);
System.out.println("getMessage() -> " + withCause.getMessage());
// => getMessage() -> 断言失败
System.out.println("getCause() == root -> " + (withCause.getCause() == root));
// => getCause() == root -> true
AssertionError nulls = new AssertionError(null, null);
System.out.println("都为 null 时 getMessage() -> " + nulls.getMessage());
// => 都为 null 时 getMessage() -> null
System.out.println("都为 null 时 getCause() -> " + nulls.getCause());
// => 都为 null 时 getCause() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.AssertionError#AssertionError, java.lang.AssertionError#AssertionError-Object, java.lang.AssertionError#AssertionError-String-Throwable, java.lang.AssertionError#AssertionError-boolean, java.lang.AssertionError#AssertionError-char, java.lang.AssertionError#AssertionError-double, java.lang.AssertionError#AssertionError-float, java.lang.AssertionError#AssertionError-int, java.lang.AssertionError#AssertionError-long}}

## 参见

- [`AssertionError`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
