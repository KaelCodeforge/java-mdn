---
title: toString()
compat: java.util.Date#toString
generated: true
---

# toString()

`Date` 的 `toString` 是实例方法，不接收参数，返回 `String`。

```java
public String toString()
```

> 规范原文：Converts this Date object to a String of the form: &lt;blockquote&gt;&lt;pre&gt; dow mon dd hh:mm:ss zzz yyyy&lt;/pre&gt;&lt;/blockquote&gt; where:&lt;ul&gt; &lt;li&gt;dow is the day of the week (Sun, Mon, Tue, Wed, Thu, Fri, Sat). &lt;li&gt;mon is the month (Jan, Feb, Mar, Apr, May, Jun, Jul, Aug, Sep, Oct, Nov, Dec). &lt;li&gt;dd is the day of the month (01 through 31), as two decimal digits. &l…

## 返回值

a string representation of this date

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Date#toString}}

## 参见

- {{Jref java.util.Date#UTC}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Date#after}} —— 同类的方法，放在一起看更清楚
- [`Date`](../index.md) —— 这个类型的全部成员