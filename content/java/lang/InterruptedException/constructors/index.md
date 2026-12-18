---
title: InterruptedException(...)
compat: java.lang.InterruptedException#constructors
---

# InterruptedException(...)

```java
public InterruptedException()
public InterruptedException(String string)
```

## 描述

`InterruptedException` 的构造器重载组，共 2 个：无参构造器创建一个不带详细消息的实例；接收 `String` 的构造器把传入的字符串保存为详细消息，之后通过 `getMessage()` 读取。

- `()`：不设置详细消息，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String)`：只设置详细消息，不设置 cause；消息允许为 `null`。
- 两个构造器创建的异常都继承自 `Exception`，属于受检异常，抛出时需要在方法签名上声明 `throws InterruptedException` 或用 `try` / `catch` 处理。
- 抛出的 `InterruptedException` 不会自动恢复中断状态；如果希望调用方继续感知中断，可在捕获后调用 `Thread.currentThread().interrupt()`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；传 <code>null</code> 等同于不带消息。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：没有详细消息**

<!-- doctest java/lang/InterruptedException/InterruptedExceptionBasics.java#constructors-no-arg -->
```java
InterruptedException noArg = new InterruptedException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.lang.InterruptedException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/lang/InterruptedException/InterruptedExceptionBasics.java#constructors-message -->
```java
InterruptedException withMessage = new InterruptedException("线程被中断");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 线程被中断
System.out.println("getCause()   -> " + withMessage.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.lang.InterruptedException: 线程被中断
```
<!-- /doctest -->

**消息传 `null`**

<!-- doctest java/lang/InterruptedException/InterruptedExceptionBasics.java#constructors-null-message -->
```java
InterruptedException nullMessage = new InterruptedException((String) null);
System.out.println("getMessage() -> " + nullMessage.getMessage());
// => getMessage() -> null
System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));
// => 等同于不带消息 -> true
```
<!-- /doctest -->

**手工抛出并按 `Exception` 捕获**

<!-- doctest java/lang/InterruptedException/InterruptedExceptionBasics.java#throw-and-catch -->
```java
try {
    throw new InterruptedException("手工抛出");
} catch (Exception e) {
    System.out.println("按 Exception 捕获 -> " + e.getClass().getName());
// => 按 Exception 捕获 -> java.lang.InterruptedException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 手工抛出
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.InterruptedException#InterruptedException, java.lang.InterruptedException#InterruptedException-String}}

## 参见

- [`InterruptedException`](../index.md) —— 这个类型的全部成员
- [`Exception`](../../Exception/index.md) —— 直接父类
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- {{Jref java.lang.Throwable#getCause}} —— 读取根因
