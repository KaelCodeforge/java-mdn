---
title: of()
compat: java.util.HexFormat#of
generated: true
---

# of()

```java
public static HexFormat of()
```

## 描述

返回无分隔符、小写字母的默认格式化器

`HexFormat` 的 `of` 是静态方法，不接收参数，返回 `HexFormat`。

> 规范原文：Returns a hexadecimal formatter with no delimiter and lowercase characters. The delimiter, prefix, and suffix are empty. The methods withDelimiter, withUpperCase, withLowerCase, withPrefix, and withSuffix return copies of formatters with new parameters

## 返回值

a hexadecimal formatter with no delimiter and lowercase characters

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HexFormat#of}}

## 参见

- {{Jref java.util.HexFormat#delimiter}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HexFormat#equals}} —— 同类的方法，放在一起看更清楚
- [`HexFormat`](../index.md) —— 这个类型的全部成员