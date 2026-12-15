---
title: parseBoolean()
compat: java.lang.Boolean#parseBoolean
generated: true
---

# parseBoolean()

`Boolean` 的 `parseBoolean` 是静态方法，接收 1 个参数，返回 `boolean`。

```java
public static boolean parseBoolean(String string)
```

> 规范原文：Parses the string argument as a boolean. The boolean returned represents the value true if the string argument is not null and is equal, ignoring case, to the string "true". Example: Boolean.parseBoolean("True") returns true.&lt;br&gt; Example: Boolean.parseBoolean("yes") returns false

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>the String containing the boolean representation to be parsed</dd>
</dl>

## 返回值

the boolean represented by the string argument

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Boolean#parseBoolean}}

## 参见

- {{Jref java.lang.Boolean#booleanValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Boolean#compare}} —— 同类的方法，放在一起看更清楚
- [`Boolean`](../index.md) —— 这个类型的全部成员