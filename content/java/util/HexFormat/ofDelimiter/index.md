---
title: ofDelimiter()
compat: java.util.HexFormat#ofDelimiter
generated: true
---

# ofDelimiter()

```java
public static HexFormat ofDelimiter(String delimiter)
```

## 描述

返回使用指定分隔符、小写字母的格式化器

`HexFormat` 的 `ofDelimiter` 是静态方法，接收 1 个参数，返回 `HexFormat`。

> 规范原文：Returns a hexadecimal formatter with the delimiter and lowercase characters. The prefix and suffix are empty. The methods withDelimiter, withUpperCase, withLowerCase, withPrefix, and withSuffix return copies of formatters with new parameters

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>delimiter</code></dt>
<dd>a delimiter, non-null, may be empty</dd>
</dl>

## 返回值

a HexFormat with the delimiter and lowercase characters

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HexFormat#ofDelimiter}}

## 参见

- {{Jref java.util.HexFormat#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HexFormat#equals}} —— 同类的方法，放在一起看更清楚
- [`HexFormat`](../index.md) —— 这个类型的全部成员