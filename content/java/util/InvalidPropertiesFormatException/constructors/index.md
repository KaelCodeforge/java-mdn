---
title: InvalidPropertiesFormatException(...)
compat: java.util.InvalidPropertiesFormatException#constructors
---

# InvalidPropertiesFormatException(...)

`InvalidPropertiesFormatException` 的构造器重载组，共 2 个：一个用指定字符串作为详细消息，另一个用指定的原因构造异常。

```java
public InvalidPropertiesFormatException(String message)
public InvalidPropertiesFormatException(Throwable cause)
```

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；可以为 <code>null</code>。</dd>
<dt><code>cause</code></dt>
<dd>导致本次失败的原始原因，保存后可通过 <code>getCause()</code> 取回；为 <code>null</code> 时表示没有原因。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `(String message)`：把 `message` 原样保存为详细消息，`getCause()` 返回 `null`。
- `(Throwable cause)`：把 `cause.toString()` 作为详细消息，并用 `initCause(cause)` 记录原因，因此 `getCause()` 返回传入的同一个对象；传入 `null` 时详细消息与原因都为 `null`。

## 示例

**指定详细消息**

<!-- doctest java/util/InvalidPropertiesFormatException/InvalidPropertiesFormatExceptionDemo.java#constructors-message -->
```java
InvalidPropertiesFormatException withMessage =
        new InvalidPropertiesFormatException("属性文件 XML 格式不合法");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 属性文件 XML 格式不合法
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.util.InvalidPropertiesFormatException: 属性文件 XML 格式不合法
```
<!-- /doctest -->

**指定原因**

<!-- doctest java/util/InvalidPropertiesFormatException/InvalidPropertiesFormatExceptionDemo.java#constructors-cause -->
```java
IllegalArgumentException root = new IllegalArgumentException("缺少 DOCTYPE");
InvalidPropertiesFormatException withCause = new InvalidPropertiesFormatException(root);
System.out.println("getMessage() -> " + withCause.getMessage());
// => getMessage() -> java.lang.IllegalArgumentException: 缺少 DOCTYPE
System.out.println("getCause() 是同一个对象 -> " + (withCause.getCause() == root));
// => getCause() 是同一个对象 -> true
```
<!-- /doctest -->

**原因为 `null`**

<!-- doctest java/util/InvalidPropertiesFormatException/InvalidPropertiesFormatExceptionDemo.java#constructors-null-cause -->
```java
InvalidPropertiesFormatException nullCause =
        new InvalidPropertiesFormatException((Throwable) null);
System.out.println("cause 为 null 时 getMessage() -> " + nullCause.getMessage());
// => cause 为 null 时 getMessage() -> null
System.out.println("cause 为 null 时 getCause()   -> " + nullCause.getCause());
// => cause 为 null 时 getCause()   -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.InvalidPropertiesFormatException#InvalidPropertiesFormatException-String, java.util.InvalidPropertiesFormatException#InvalidPropertiesFormatException-Throwable}}

## 参见

- [`InvalidPropertiesFormatException`](../index.md)：这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}}：读取详细消息
- {{Jref java.lang.Throwable#getCause}}：读取原因
- {{Jref java.util.Properties#loadFromXML}}：输入不合法时抛出本异常的方法
