---
title: getAvailableCurrencies()
compat: java.util.Currency#getAvailableCurrencies
generated: true
---

# getAvailableCurrencies()

`Currency` 的 `getAvailableCurrencies` 是静态方法，不接收参数，返回 `Set<Currency>`。

```java
public static Set<Currency> getAvailableCurrencies()
```

> 规范原文：Gets the set of available currencies. The returned set of currencies contains all of the available currencies, which may include currencies that represent obsolete ISO 4217 codes. The set can be modified without affecting the available currencies in the runtime

## 返回值

the set of available currencies. If there is no currency available in the runtime, the returned set is empty

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Currency#getAvailableCurrencies}}

## 参见

- {{Jref java.util.Currency#getCurrencyCode}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Currency#getDefaultFractionDigits}} —— 同类的方法，放在一起看更清楚
- [`Currency`](../index.md) —— 这个类型的全部成员