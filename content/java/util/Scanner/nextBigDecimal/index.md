---
title: nextBigDecimal()
compat: java.util.Scanner#nextBigDecimal
generated: true
---

# nextBigDecimal()

`Scanner` 的 `nextBigDecimal` 是实例方法，不接收参数，返回 `BigDecimal`。

```java
public BigDecimal nextBigDecimal()
```

> 规范原文：Scans the next token of the input as a java.math.BigDecimal BigDecimal. If the next token matches the &lt;a href="#Decimal-regex"&gt;Decimal&lt;/a&gt; regular expression defined above then the token is converted into a BigDecimal value as if by removing all group separators, mapping non-ASCII digits into ASCII digits via the Character.digit, and passing the resulting string to the BigDecimal(Strin…

## 返回值

the BigDecimal scanned from the input

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the next token does not match the Decimal regular expression, or is… | `InputMismatchException` |
| if the input is exhausted | `NoSuchElementException` |
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#nextBigDecimal}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员