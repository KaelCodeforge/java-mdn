---
title: getNumericCode()
compat: java.util.Currency#getNumericCode
---

# getNumericCode()

```java
public int getNumericCode()
```

## 描述

`Currency` 的 **`getNumericCode()`** 返回这个货币的 ISO 4217 三位数字代码，例如美元是 `840`、日元是 `392`、欧元是 `978`。

与三个字母的货币代码相比，数字代码主要用于不便于使用字母的金融报文和数据处理场景。

## 返回值

返回 `int`：这个货币的 ISO 4217 数字代码（0 到 999 之间的整数）。

## 示例

<!-- doctest java/util/Currency/CurrencyJob079.java#getNumericCode-numeric -->
```java
System.out.println("USD -> " + Currency.getInstance("USD").getNumericCode());
// => USD -> 840
System.out.println("JPY -> " + Currency.getInstance("JPY").getNumericCode());
// => JPY -> 392
System.out.println("EUR -> " + Currency.getInstance("EUR").getNumericCode());
// => EUR -> 978
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Currency#getNumericCode}}

## 参见

- {{Jref java.util.Currency#getCurrencyCode}}：同一货币的字母代码
- {{Jref java.util.Currency#getDefaultFractionDigits}}：同一货币的默认小数位数
- [`Currency`](../index.md)：这个类型的全部成员
