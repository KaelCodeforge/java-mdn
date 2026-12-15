---
title: addSuppressed()
compat: java.lang.Throwable#addSuppressed
generated: true
---

# addSuppressed()

`Throwable` 的 `addSuppressed` 是实例方法，接收 1 个参数。

```java
public void addSuppressed(Throwable exception)
```

> 规范原文：Appends the specified exception to the exceptions that were suppressed in order to deliver this exception. This method is thread-safe and typically called (automatically and implicitly) by the try-with-resources statement. The suppression behavior is enabled unless disabled constructor. When suppression is disabled, this method does nothing other than to validate its argument. Note that when one e…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>exception</code></dt>
<dd>the exception to be added to the list of suppressed exceptions</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if exception is this throwable; a throwable cannot suppress itself | `IllegalArgumentException` |
| if exception is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Throwable#addSuppressed}}

## 参见

- {{Jref java.lang.Throwable#fillInStackTrace}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Throwable#getCause}} —— 同类的方法，放在一起看更清楚
- [`Throwable`](../index.md) —— 这个类型的全部成员