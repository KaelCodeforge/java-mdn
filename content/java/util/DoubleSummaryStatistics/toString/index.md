---
title: toString()
compat: java.util.DoubleSummaryStatistics#toString
---

# toString()

```java
public String toString()
```

## 描述

返回这个对象的非空字符串表示，适合调试时查看当前的计数、总和、最小值、平均值和最大值。

javadoc 明确说明：**确切的展示格式没有规定**，不同实现、不同版本之间都可能不同，不应依赖这个字符串做解析。当前实现返回的格式形如 `DoubleSummaryStatistics{count=…, sum=…, min=…, average=…, max=…}`，数值部分用默认区域格式化，所以受默认区域的小数分隔符影响；页面示例展示的是默认区域下的实际输出。

## 返回值

返回 `String`：对当前统计对象调用 `toString()` 得到的非空调试字符串。即使没有任何记录值，返回的也是包含各项初始值的完整字符串，永远不会为空串。

## 示例

**打印统计对象的字符串表示**

<!-- doctest java/util/DoubleSummaryStatistics/DoubleSummaryStatisticsJob074.java#toString-basic -->
```java
DoubleSummaryStatistics printStats = new DoubleSummaryStatistics();
printStats.accept(1.0);
printStats.accept(2.0);
printStats.accept(3.0);
System.out.println("toString() -> " + printStats.toString());
// => toString() -> DoubleSummaryStatistics{count=3, sum=6.000000, min=1.000000, average=2.000000, max=3.000000}
System.out.println("非空字符串 -> " + !new DoubleSummaryStatistics().toString().isEmpty());
// => 非空字符串 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DoubleSummaryStatistics#toString}}

## 参见

- {{Jref java.util.DoubleSummaryStatistics#getCount}}：读取计数
- {{Jref java.util.DoubleSummaryStatistics#getSum}}：读取总和
- {{Jref java.util.DoubleSummaryStatistics#getAverage}}：读取平均值
- [`DoubleSummaryStatistics`](../index.md)：这个类型的全部成员
