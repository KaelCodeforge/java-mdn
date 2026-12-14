---
title: locale()
compat: java.util.Formatter#locale
generated: true
---

# locale()

`Formatter` 的 `locale` 是实例方法，不接收参数，返回 `Locale`。

```java
public Locale locale()
```

> 规范原文：Returns the locale set by the construction of this formatter. The format method for this object which has a locale argument does not change this value

## 返回值

null if no localization is applied, otherwise a locale

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If this formatter has been closed by invoking its #close() method | `FormatterClosedException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Formatter#locale}}

## 参见

- {{Jref java.util.Formatter#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Formatter#flush}} —— 同类的方法，放在一起看更清楚
- [`Formatter`](../index.md) —— 这个类型的全部成员