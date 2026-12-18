---
title: NoSuchElementException(...)
compat: java.util.NoSuchElementException#constructors
---

# NoSuchElementException(...)

`NoSuchElementException` 的构造器重载组，共 2 个：一个不设置错误消息，另一个把指定的消息字符串保存下来供 `getMessage()` 读取。

```java
public NoSuchElementException()
public NoSuchElementException(String string)
```

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，保存在异常对象中供 <code>getMessage()</code> 读取；可以为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 说明

- `()`：以 `null` 作为错误消息字符串，`getMessage()` 与 `getCause()` 都返回 `null`。
- `(String string)`：把 `string` 保存为错误消息，`getMessage()` 返回它；传入 `null` 时 `getMessage()` 也返回 `null`。
- 两个构造器都不设置原因，`getCause()` 返回 `null`。

## 示例

**无参构造器**

<!-- doctest java/util/NoSuchElementException/NoSuchElementExceptionDemo.java#constructors-no-arg -->
```java
NoSuchElementException noArg = new NoSuchElementException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.util.NoSuchElementException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/util/NoSuchElementException/NoSuchElementExceptionDemo.java#constructors-message -->
```java
NoSuchElementException withMessage = new NoSuchElementException("没有更多元素了");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 没有更多元素了
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.util.NoSuchElementException: 没有更多元素了
NoSuchElementException nullMessage = new NoSuchElementException((String) null);
System.out.println("消息为 null 时 getMessage() -> " + nullMessage.getMessage());
// => 消息为 null 时 getMessage() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.NoSuchElementException#NoSuchElementException, java.util.NoSuchElementException#NoSuchElementException-String}}

## 参见

- [`NoSuchElementException`](../index.md)：这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}}：读取详细消息
- {{Jref java.util.Iterator#next}}：没有下一个元素时抛出本异常的方法
