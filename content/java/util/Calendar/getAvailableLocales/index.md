---
title: getAvailableLocales()
compat: java.util.Calendar#getAvailableLocales
generated: true
---

# getAvailableLocales()

`Calendar` 的 `getAvailableLocales` 是静态方法，不接收参数，返回 `Locale[]`。

```java
public static Locale[] getAvailableLocales()
```

> 规范原文：Returns an array of all locales for which the getInstance methods of this class can return localized instances. The array returned must contain at least a Locale instance equal to Locale.US

## 返回值

An array of locales for which localized Calendar instances are available

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Calendar#getAvailableLocales}}

## 参见

- {{Jref java.util.Calendar#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Calendar#after}} —— 同类的方法，放在一起看更清楚
- [`Calendar`](../index.md) —— 这个类型的全部成员