---
title: InputMismatchException(...)
compat: java.util.InputMismatchException#constructors
---

# InputMismatchException(...)

```java
public InputMismatchException()
public InputMismatchException(String string)
```

## 描述

`InputMismatchException` 的构造器重载组，共 2 个：一个不设置详细消息，另一个把错误消息字符串保存下来供 `getMessage()` 读取。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`；`Scanner` 抛出的本异常通常就是这种没有消息的形式。
- `(String string)`：把错误消息字符串保存下来供 `getMessage()` 读取，消息允许为 `null`。
- 两个构造器创建的异常都继承自 `NoSuchElementException`，属于非受检异常。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；允许为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/util/InputMismatchException/InputMismatchExceptionDemo.java#constructors-no-arg -->
```java
InputMismatchException noArg = new InputMismatchException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.util.InputMismatchException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/util/InputMismatchException/InputMismatchExceptionDemo.java#constructors-message -->
```java
InputMismatchException withMessage = new InputMismatchException("输入的不是整数");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 输入的不是整数
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.util.InputMismatchException: 输入的不是整数
```
<!-- /doctest -->

**消息允许为 `null`**

<!-- doctest java/util/InputMismatchException/InputMismatchExceptionDemo.java#constructors-null-message -->
```java
InputMismatchException nullMessage = new InputMismatchException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("消息允许为 null -> " + (nullMessage.getMessage() == null));
// => 消息允许为 null -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.InputMismatchException#InputMismatchException, java.util.InputMismatchException#InputMismatchException-String}}

## 参见

- [`InputMismatchException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- [`Scanner`](../../Scanner/index.md) —— 抛出本异常的扫描器
