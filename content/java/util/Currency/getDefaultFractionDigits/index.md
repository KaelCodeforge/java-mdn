---
title: getDefaultFractionDigits()
compat: java.util.Currency#getDefaultFractionDigits
generated: true
---

# getDefaultFractionDigits()

`Currency` 的 `getDefaultFractionDigits` 是实例方法，不接收参数，返回 `int`。

```java
public int getDefaultFractionDigits()
```

> 规范原文：Gets the default number of fraction digits used with this currency. For example, the default number of fraction digits for the Euro is 2, while for the Japanese Yen it's 0. In the case of pseudo-currencies, such as IMF Special Drawing Rights, -1 is returned

## 返回值

the default number of fraction digits used with this currency

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Currency#getDefaultFractionDigits}}

## 参见

- {{Jref java.util.Currency#getAvailableCurrencies}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Currency#getCurrencyCode}} —— 同类的方法，放在一起看更清楚
- [`Currency`](../index.md) —— 这个类型的全部成员