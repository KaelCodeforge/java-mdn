---
title: fromString()
compat: java.util.UUID#fromString
generated: true
---

# fromString()

`UUID` 的 `fromString` 是静态方法，接收 1 个参数，返回 `UUID`。

```java
public static UUID fromString(String name)
```

> 规范原文：Creates a UUID from the string standard representation as described in the #toString method

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>A string that specifies a UUID</dd>
</dl>

## 返回值

A UUID with the specified value

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If name does not conform to the string representation as described in… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.UUID#fromString}}

## 参见

- {{Jref java.util.UUID#clockSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.UUID#compareTo}} —— 同类的方法，放在一起看更清楚
- [`UUID`](../index.md) —— 这个类型的全部成员