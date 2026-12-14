---
title: getScript()
compat: java.util.Locale#getScript
generated: true
---

# getScript()

`Locale` 的 `getScript` 是实例方法，不接收参数，返回 `String`。

```java
public String getScript()
```

> 规范原文：Returns the script for this locale, which should either be the empty string or an ISO 15924 4-letter script code. The first letter is uppercase and the rest are lowercase, for example, 'Latn', 'Cyrl'

## 返回值

The script code, or the empty string if none is defined

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#getScript}}

## 参见

- {{Jref java.util.Locale#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Locale#equals}} —— 同类的方法，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员