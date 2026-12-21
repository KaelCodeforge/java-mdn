---
title: IllegalThreadStateException(...)
compat: java.lang.IllegalThreadStateException#constructors
---

# IllegalThreadStateException(...)

```java
public IllegalThreadStateException()
public IllegalThreadStateException(String string)
```

## 描述

`IllegalThreadStateException` 的构造器重载组，共 2 个：无参构造器创建一个不带详细消息的异常；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 它继承自 `IllegalArgumentException`，属于非受检异常，可以在方法中直接抛出而无需声明 `throws`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/IllegalThreadStateException/IllegalThreadStateExceptionConstructors.java#constructors-no-arg -->
```java
IllegalThreadStateException noArg = new IllegalThreadStateException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/IllegalThreadStateException/IllegalThreadStateExceptionConstructors.java#constructors-message -->
```java
IllegalThreadStateException withMessage = new IllegalThreadStateException("线程已经启动，不能重复 start");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 线程已经启动，不能重复 start
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.IllegalThreadStateException: 线程已经启动，不能重复 start
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/IllegalThreadStateException/IllegalThreadStateExceptionConstructors.java#constructors-null-message -->
```java
IllegalThreadStateException nullMessage = new IllegalThreadStateException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));
// => 等同于不带消息 -> true
```
<!-- /doctest -->

**按 `RuntimeException` 捕获**

<!-- doctest java/lang/IllegalThreadStateException/IllegalThreadStateExceptionConstructors.java#constructors-unchecked -->
```java
try {
    throw new IllegalThreadStateException("状态不对");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
// => 按 RuntimeException 捕获 -> java.lang.IllegalThreadStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.IllegalThreadStateException#IllegalThreadStateException, java.lang.IllegalThreadStateException#IllegalThreadStateException-String}}

## 参见

- [`IllegalThreadStateException`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
