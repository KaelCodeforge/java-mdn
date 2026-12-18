---
title: toString()
compat: java.util.LongSummaryStatistics#toString
---

# toString()

```java
public String toString()
```

## 描述

`LongSummaryStatistics` 的 `toString` 返回一个非空的字符串表示，用于调试查看统计对象的内容。

默认实现会把类名以及计数、总和、最小值、平均值、最大值拼进字符串，但**确切的格式未作规定**，可能随实现或版本变化，只适合给人看，不要依赖它做解析或用它比较结果。

## 返回值

返回 `String`：非空的字符串表示，空统计对象同样返回非空字符串；具体格式未指定。

## 示例

**非空性与类名前缀**

<!-- doctest java/util/LongSummaryStatistics/LongSummaryStatisticsOps.java#to-string -->
```java
LongSummaryStatistics ts = new LongSummaryStatistics();
ts.accept(2);
ts.accept(8);
String text = ts.toString();
System.out.println("非空: " + !text.isEmpty());
// => 非空: true
System.out.println("以类简单名开头: " + text.startsWith("LongSummaryStatistics{"));
// => 以类简单名开头: true
System.out.println("空统计的 toString 也非空: " + !new LongSummaryStatistics().toString().isEmpty());
// => 空统计的 toString 也非空: true
```
<!-- /doctest -->

需要注意，即使一个值都没收录，`toString` 也返回非空字符串（里面包含的是计数、初值等字段），所以不应拿 `toString().isEmpty()` 判断统计对象是否有内容，应使用 `getCount()`。

## 版本兼容性

{{Compat java.util.LongSummaryStatistics#toString}}

## 参见

- {{Jref java.util.LongSummaryStatistics#getCount}}：判断是否收录过值的可靠方式
- {{Jref java.util.LongSummaryStatistics#getSum}}：读取总和
- [`LongSummaryStatistics`](../index.md)：这个类型的全部成员
