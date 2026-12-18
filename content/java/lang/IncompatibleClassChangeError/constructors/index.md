---
title: IncompatibleClassChangeError(...)
compat: java.lang.IncompatibleClassChangeError#constructors
---

# IncompatibleClassChangeError(...)

`IncompatibleClassChangeError` 的构造器重载组，共 2 个：无参构造器创建一个不带详细消息的错误对象；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

```java
public IncompatibleClassChangeError()
public IncompatibleClassChangeError(String string)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在错误对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 它继承自 `LinkageError` 与 `Error`，属于非受检错误，可以在方法中直接抛出而无需声明 `throws`。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/IncompatibleClassChangeError/IncompatibleClassChangeErrorConstructors.java#constructors-no-arg -->
```java
IncompatibleClassChangeError noArg = new IncompatibleClassChangeError();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/IncompatibleClassChangeError/IncompatibleClassChangeErrorConstructors.java#constructors-message -->
```java
IncompatibleClassChangeError withMessage =
        new IncompatibleClassChangeError("方法已从静态改为实例方法");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 方法已从静态改为实例方法
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.IncompatibleClassChangeError: 方法已从静态改为实例方法
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/IncompatibleClassChangeError/IncompatibleClassChangeErrorConstructors.java#constructors-null-message -->
```java
IncompatibleClassChangeError nullMessage = new IncompatibleClassChangeError((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));
// => 等同于不带消息 -> true
```
<!-- /doctest -->

**按 `LinkageError` 捕获**

<!-- doctest java/lang/IncompatibleClassChangeError/IncompatibleClassChangeErrorConstructors.java#constructors-caught-as-linkage-error -->
```java
try {
    throw new IncompatibleClassChangeError("类定义不兼容");
} catch (LinkageError e) {
    System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
// => 按 LinkageError 捕获 -> java.lang.IncompatibleClassChangeError
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.IncompatibleClassChangeError#IncompatibleClassChangeError, java.lang.IncompatibleClassChangeError#IncompatibleClassChangeError-String}}

## 参见

- [`IncompatibleClassChangeError`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
