---
title: getDefaultFractionDigits()
compat: java.util.Currency#getDefaultFractionDigits
---

# getDefaultFractionDigits()

```java
public int getDefaultFractionDigits()
```

## 描述

`Currency` 的 **`getDefaultFractionDigits()`** 返回这种货币默认使用的小数位数。例如欧元是 2 位，日元是 0 位；对于国际货币基金组织特别提款权这类伪货币，返回 `-1`。

格式化金额时，这个值决定了小数点后保留几位，以及舍入到哪个最小单位。

## 返回值

返回 `int`：这种货币默认的小数位数。普通货币是 `0` 或正数（如欧元 `2`、日元 `0`）；伪货币（如特别提款权 `XDR`）返回 `-1`。

## 示例

<!-- doctest java/util/Currency/CurrencyJob079.java#getDefaultFractionDigits-digits -->
```java
System.out.println("USD -> " + Currency.getInstance("USD").getDefaultFractionDigits());
// => USD -> 2
System.out.println("JPY -> " + Currency.getInstance("JPY").getDefaultFractionDigits());
// => JPY -> 0
System.out.println("XDR -> " + Currency.getInstance("XDR").getDefaultFractionDigits());
// => XDR -> -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Currency#getDefaultFractionDigits}}

## 参见

- {{Jref java.util.Currency#getNumericCode}}：同一货币的三位数字代码
- {{Jref java.util.Currency#getSymbol}}：格式化金额时显示的货币符号
- [`Currency`](../index.md)：这个类型的全部成员
