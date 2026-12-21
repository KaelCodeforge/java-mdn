---
title: ArithmeticException(...)
compat: java.lang.ArithmeticException#constructors
---

# ArithmeticException(...)

```java
public ArithmeticException()
public ArithmeticException(String string)
```

## 描述

`ArithmeticException` 的构造器重载组，共 2 个：无参构造器创建一个不带详细消息的异常；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 两个构造器创建的异常都继承自 `RuntimeException`，属于非受检异常，可以在方法中直接抛出而无需声明 `throws`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/ArithmeticException/ArithmeticExceptionConstructors.java#constructors-no-arg -->
```java
ArithmeticException noArg = new ArithmeticException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.ArithmeticException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/ArithmeticException/ArithmeticExceptionConstructors.java#constructors-message -->
```java
ArithmeticException withMessage = new ArithmeticException("除数不能为 0");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 除数不能为 0
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.ArithmeticException: 除数不能为 0
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/ArithmeticException/ArithmeticExceptionConstructors.java#constructors-null-message -->
```java
ArithmeticException nullMessage = new ArithmeticException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));
// => 等同于不带消息 -> true
```
<!-- /doctest -->

**作为非受检异常抛出并捕获**

<!-- doctest java/lang/ArithmeticException/ArithmeticExceptionConstructors.java#constructors-unchecked -->
```java
try {
    throw new ArithmeticException("直接抛出");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.ArithmeticException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ArithmeticException#ArithmeticException, java.lang.ArithmeticException#ArithmeticException-String}}

## 参见

- [`ArithmeticException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
