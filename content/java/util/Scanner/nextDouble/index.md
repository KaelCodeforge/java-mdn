---
title: nextDouble()
compat: java.util.Scanner#nextDouble
generated: true
---

# nextDouble()

`Scanner` 的 `nextDouble` 是实例方法，不接收参数，返回 `double`。

```java
public double nextDouble()
```

> 规范原文：Scans the next token of the input as a double. This method will throw InputMismatchException if the next token cannot be translated into a valid double value. If the translation is successful, the scanner advances past the input that matched. If the next token matches the &lt;a href="#Float-regex"&gt;Float&lt;/a&gt; regular expression defined above then the token is converted into a double value a…

## 返回值

the double scanned from the input

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the next token does not match the Float regular expression, or is o… | `InputMismatchException` |
| if the input is exhausted | `NoSuchElementException` |
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#nextDouble}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员