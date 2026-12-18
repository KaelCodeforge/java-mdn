---
title: toString()
compat: java.util.IntSummaryStatistics#toString
---

# toString()

```java
public String toString()
```

## 描述

`IntSummaryStatistics` 的 **`toString`** 返回一个**非空**的字符串表示，适合调试时打印查看，包含当前的各项统计量。

官方明确说明：**具体的呈现格式未作规定**，可能因实现和版本而异，所以不要依赖这个字符串做解析或比较。默认实现会给出形如 `IntSummaryStatistics{count=…, sum=…, min=…, average=…, max=…}` 的文本，其中平均值按浮点数格式化；需要精确数值时仍应调用对应的方法读取。

这个方法只读取统计状态，不会修改当前实例。

## 返回值

返回非空的 `String`，内容是当前统计信息的可读表示；格式未作规定，不保证跨实现或跨版本一致。返回的是新建的字符串，不是 `IntSummaryStatistics` 对象本身。

## 示例

<!-- doctest java/util/IntSummaryStatistics/IntSummaryStatisticsJob075.java#toString-basic -->
```java
{
    IntSummaryStatistics stats = new IntSummaryStatistics();
    stats.accept(1);
    stats.accept(2);
    stats.accept(3);
    String text = stats.toString();
    System.out.println("toString 非空 -> " + !text.isEmpty());
// => toString 非空 -> true
    System.out.println("包含 count=3 -> " + text.contains("count=3"));
// => 包含 count=3 -> true
    System.out.println("包含 sum=6 -> " + text.contains("sum=6"));
// => 包含 sum=6 -> true
    System.out.println("包含 min=1 -> " + text.contains("min=1"));
// => 包含 min=1 -> true
    System.out.println("包含 max=3 -> " + text.contains("max=3"));
// => 包含 max=3 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IntSummaryStatistics#toString}}

## 参见

- {{Jref java.util.IntSummaryStatistics#getCount}}：读取计数
- {{Jref java.util.IntSummaryStatistics#getAverage}}：读取平均值
- [`IntSummaryStatistics`](../index.md) —— 这个类型的全部成员
