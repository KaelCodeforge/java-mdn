---
title: initCause()
compat: java.lang.Throwable#initCause
generated: true
---

# initCause()

`Throwable` 的 `initCause` 是实例方法，接收 1 个参数，返回 `Throwable`。

```java
public Throwable initCause(Throwable cause)
```

> 规范原文：Initializes the cause of this throwable to the specified value. (The cause is the throwable that caused this throwable to get thrown.) This method can be called at most once. It is generally called from within the constructor, or immediately after creating the throwable. If this throwable was created with #Throwable(Throwable) or #Throwable(String,Throwable), this method cannot be called even once…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>cause</code></dt>
<dd>the cause (which is saved for later retrieval by the #getCause() method). (A null value is…</dd>
</dl>

## 返回值

a reference to this Throwable instance

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if cause is this throwable. (A throwable cannot be its own cause.) | `IllegalArgumentException` |
| if this throwable was created with #Throwable(Throwable) or #Throwable… | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Throwable#initCause}}

## 参见

- {{Jref java.lang.Throwable#addSuppressed}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Throwable#fillInStackTrace}} —— 同类的方法，放在一起看更清楚
- [`Throwable`](../index.md) —— 这个类型的全部成员