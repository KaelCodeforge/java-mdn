---
title: toGMTString()
compat: java.util.Date#toGMTString
generated: true
---

# toGMTString()

`Date` 的 `toGMTString` 是实例方法，不接收参数，返回 `String`。

```java
public String toGMTString()
```

> 规范原文：Creates a string representation of this Date object of the form: &lt;blockquote&gt;&lt;pre&gt; d mon yyyy hh:mm:ss GMT&lt;/pre&gt;&lt;/blockquote&gt; where:&lt;ul&gt; &lt;li&gt;d is the day of the month (1 through 31), as one or two decimal digits. &lt;li&gt;mon is the month (Jan, Feb, Mar, Apr, May, Jun, Jul, Aug, Sep, Oct, Nov, Dec). &lt;li&gt;yyyy is the year, as four decimal digits. &lt;li&gt…

## 返回值

a string representation of this date, using the Internet GMT conventions

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#toGMTString}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员