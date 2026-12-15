---
title: setTimeZone()
compat: java.util.Calendar#setTimeZone
generated: true
---

# setTimeZone()

`Calendar` 的 `setTimeZone` 是实例方法，接收 1 个参数。

```java
public void setTimeZone(java.util.TimeZone zone)
```

> 规范原文：Sets the time zone parameter to the given zone. If no time zone parameter is given to this Caledar.Builder, the TimeZone will be used in the build method

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>zone</code></dt>
<dd>the TimeZone</dd>
</dl>

## 返回值

this Calendar.Builder

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if zone is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#setTimeZone}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员