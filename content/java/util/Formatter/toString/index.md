---
title: toString()
compat: java.util.Formatter#toString
generated: true
---

# toString()

`Formatter` 的 `toString` 是实例方法，不接收参数，返回 `String`。

```java
public String toString()
```

> 规范原文：Returns the result of invoking toString() on the destination for the output. For example, the following code formats text into a StringBuilder then retrieves the resultant string: &lt;blockquote&gt;&lt;pre&gt; Formatter f = new Formatter(); f.format("Last reboot at %tc", lastRebootDate); String s = f.toString(); // - s == "Last reboot at Sat Jan 01 00:00:00 PST 2000" &lt;/pre&gt;&lt;/blockquote&gt…

## 返回值

The result of invoking toString() on the destination for the output

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If this formatter has been closed by invoking its #close() method | `FormatterClosedException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Formatter#toString}}

## 参见

- {{Jref java.util.Formatter#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Formatter#flush}} —— 同类的方法，放在一起看更清楚
- [`Formatter`](../index.md) —— 这个类型的全部成员