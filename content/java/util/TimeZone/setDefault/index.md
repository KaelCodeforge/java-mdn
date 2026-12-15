---
title: setDefault()
compat: java.util.TimeZone#setDefault
generated: true
---

# setDefault()

`TimeZone` 的 `setDefault` 是静态方法，接收 1 个参数。

```java
public static void setDefault(java.util.TimeZone zone)
```

> 规范原文：Sets the TimeZone that is returned by the getDefault method. zone is cached. If zone is null, the cached default TimeZone is cleared. This method doesn't change the value of the user.timezone property

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>zone</code></dt>
<dd>the new default TimeZone, or null</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the security manager's checkPermission denies PropertyPermission("u… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimeZone#setDefault}}

## 参见

- {{Jref java.util.TimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimeZone#getAvailableIDs}} —— 同类的方法，放在一起看更清楚
- [`TimeZone`](../index.md) —— 这个类型的全部成员