---
title: getAvailableCurrencies()
compat: java.util.Currency#getAvailableCurrencies
---

# getAvailableCurrencies()

```java
public static Set<Currency> getAvailableCurrencies()
```

## 描述

`Currency` 的 **`getAvailableCurrencies()`** 返回运行时所有可用货币的集合。集合里可能包含代表已废止 ISO 4217 代码的货币；返回的集合是一份拷贝，修改它不会影响运行时的可用货币。

## 返回值

返回 `Set<Currency>`：包含运行时所有可用货币。每次调用得到的是独立的集合副本，对其增删不会改变运行时数据；如果运行时没有任何可用货币，返回空集合。

## 示例

<!-- doctest java/util/Currency/CurrencyJob079.java#getAvailableCurrencies-set -->
```java
Set<Currency> available = Currency.getAvailableCurrencies();
System.out.println("包含 USD: " + available.contains(Currency.getInstance("USD")));
// => 包含 USD: true
System.out.println("包含 EUR: " + available.contains(Currency.getInstance("EUR")));
// => 包含 EUR: true
System.out.println("包含 JPY: " + available.contains(Currency.getInstance("JPY")));
// => 包含 JPY: true
available.clear();
System.out.println("清空返回的集合不影响运行时: "
        + Currency.getAvailableCurrencies().contains(Currency.getInstance("USD")));
// => 清空返回的集合不影响运行时: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Currency#getAvailableCurrencies}}

## 参见

- {{Jref java.util.Currency#getInstance}}：按代码或 `Locale` 取得单个货币实例
- {{Jref java.util.Currency#getCurrencyCode}}：读取集合中某个货币的代码
- [`Currency`](../index.md)：这个类型的全部成员
