---
title: TooManyListenersException(...)
compat: java.util.TooManyListenersException#constructors
---

# TooManyListenersException(...)

```java
public TooManyListenersException()
public TooManyListenersException(String string)
```

## 描述

`TooManyListenersException` 的构造器重载组，共 2 个：一个不设置详细消息，另一个把指定的详细消息保存下来供 `getMessage()` 读取。

- `()`：不设置详细消息，`getMessage()` 返回 `null`。
- `(String string)`：把字符串保存为详细消息，`getMessage()` 返回该字符串；传入 `null` 时同样返回 `null`。
- 两个构造器都不设置原因，`getCause()` 返回 `null`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>详细消息，是一段描述本次异常情况的字符串；可以为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器**

<!-- doctest java/util/TooManyListenersException/TooManyListenersExceptionDemo.java#constructors-no-arg -->
```java
TooManyListenersException noArg = new TooManyListenersException();
System.out.println("getMessage() -> " + noArg.getMessage());
// => getMessage() -> null
System.out.println("getCause()   -> " + noArg.getCause());
// => getCause()   -> null
System.out.println("toString()   -> " + noArg);
// => toString()   -> java.util.TooManyListenersException
```
<!-- /doctest -->

**指定详细消息**

<!-- doctest java/util/TooManyListenersException/TooManyListenersExceptionDemo.java#constructors-message -->
```java
TooManyListenersException withMessage =
        new TooManyListenersException("已经有监听器了");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 已经有监听器了
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.util.TooManyListenersException: 已经有监听器了
TooManyListenersException nullMessage = new TooManyListenersException(null);
System.out.println("消息为 null 时 getMessage() -> " + nullMessage.getMessage());
// => 消息为 null 时 getMessage() -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TooManyListenersException#TooManyListenersException, java.util.TooManyListenersException#TooManyListenersException-String}}

## 参见

- [`TooManyListenersException`](../index.md)：这个类型的全部成员
- {{Jref java.lang.Throwable#getMessage}}：读取详细消息
- [`EventListener`](../../EventListener/index.md)：事件模型中的监听器标记接口
