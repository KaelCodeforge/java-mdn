---
title: getCurrencyCode()
compat: java.util.Currency#getCurrencyCode
---

# getCurrencyCode()

```java
public String getCurrencyCode()
```

## 描述

`Currency` 的 **`getCurrencyCode()`** 返回这个货币的 ISO 4217 货币代码，也就是创建实例时使用的三个大写字母，例如 `USD`、`EUR`、`JPY`。

它返回的字符串与 {{Jref java.util.Currency#toString}} 的结果完全相同。

## 返回值

返回 `String`：这个货币的 ISO 4217 货币代码，始终是 3 个大写字母，不会为 `null`。

## 示例

<!-- doctest java/util/Currency/CurrencyJob079.java#getCurrencyCode-iso-code -->
```java
System.out.println("USD -> " + Currency.getInstance("USD").getCurrencyCode());
// => USD -> USD
System.out.println("Locale.US 对应的货币代码 -> " + Currency.getInstance(Locale.US).getCurrencyCode());
// => Locale.US 对应的货币代码 -> USD
System.out.println("JPY -> " + Currency.getInstance("JPY").getCurrencyCode());
// => JPY -> JPY
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Currency#getCurrencyCode}}

## 参见

- {{Jref java.util.Currency#getInstance}}：按货币代码取得 `Currency` 实例
- {{Jref java.util.Currency#getNumericCode}}：读取同一货币的三位数字代码
- {{Jref java.util.Currency#toString}}：返回同样的货币代码
- [`Currency`](../index.md)：这个类型的全部成员
