---
title: toString()
compat: java.util.Currency#toString
---

# toString()

```java
public String toString()
```

## 描述

`Currency` 的 **`toString()`** 返回这个货币的 ISO 4217 货币代码。它覆写了 `Object.toString`，结果与 {{Jref java.util.Currency#getCurrencyCode}} 完全一致。

正因如此，把 `Currency` 直接拼进字符串或交给 `println` 打印时，看到的就是诸如 `USD`、`EUR` 的三字母代码。

## 返回值

返回 `String`：这个货币的 ISO 4217 货币代码，与 `getCurrencyCode()` 相同，不会为 `null`。

## 示例

<!-- doctest java/util/Currency/CurrencyJob079.java#toString-code -->
```java
Currency eur = Currency.getInstance("EUR");
System.out.println("eur.toString() -> " + eur);
// => eur.toString() -> EUR
System.out.println("与 getCurrencyCode 相同: " + eur.toString().equals(eur.getCurrencyCode()));
// => 与 getCurrencyCode 相同: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Currency#toString}}

## 参见

- {{Jref java.util.Currency#getCurrencyCode}}：返回同样的货币代码
- {{Jref java.util.Currency#getDisplayName}}：面向用户的本地化名称
- [`Currency`](../index.md)：这个类型的全部成员
