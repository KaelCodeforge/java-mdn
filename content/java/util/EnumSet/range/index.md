---
title: range()
compat: java.util.EnumSet#range
---

# range()

```java
public static EnumSet<E> range(E from, E to)
```

## 描述

`EnumSet` 的 **`range`** 创建一个初始包含两个指定端点之间全部枚举常量的枚举集合，按枚举常量的自然顺序取值，两端都包含在内。

返回值会包含 `from` 与 `to` 本身；两端可以相同（得到只含这一个元素的集合），但不能颠倒顺序：`from` 在枚举自然顺序中排在 `to` 之后时抛 `IllegalArgumentException`。枚举常量的自然顺序就是它们的声明顺序。

## 参数

<dl class="api-list">
<dt><code>from</code></dt>
<dd>区间的第一个元素（起点，包含在结果中）。</dd>
<dt><code>to</code></dt>
<dd>区间的最后一个元素（终点，包含在结果中）。</dd>
</dl>

## 返回值

返回 `EnumSet<E>`，一个初始包含从 `from` 到 `to`（按自然顺序、含两端）所有枚举常量的新集合。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `from` 或 `to` 为 `null` | `NullPointerException` |
| `from.compareTo(to) > 0`，即 `from` 排在 `to` 之后 | `IllegalArgumentException` |

## 示例

**闭区间、单元素区间与非法输入**

<!-- doctest java/util/EnumSet/EnumSetJob080.java#range-basic -->
```java
System.out.println("MON..FRI = " + EnumSet.range(Day.MON, Day.FRI));
// => MON..FRI = [MON, TUE, WED, THU, FRI]
System.out.println("WED..WED = " + EnumSet.range(Day.WED, Day.WED));
// => WED..WED = [WED]
System.out.println("MON..SUN = " + EnumSet.range(Day.MON, Day.SUN));
// => MON..SUN = [MON, TUE, WED, THU, FRI, SAT, SUN]
try {
    EnumSet.range(Day.FRI, Day.MON);
} catch (IllegalArgumentException e) {
    System.out.println("from > to -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => from > to -> IllegalArgumentException: FRI > MON
}
try {
    EnumSet.range(null, Day.MON);
} catch (NullPointerException e) {
    System.out.println("from 为 null -> NullPointerException");
// => from 为 null -> NullPointerException
}
try {
    EnumSet.range(Day.MON, null);
} catch (NullPointerException e) {
    System.out.println("to 为 null -> NullPointerException");
// => to 为 null -> NullPointerException
}
```
<!-- /doctest -->

`range(MON, FRI)` 得到 `[MON, TUE, WED, THU, FRI]`；两端相同得到 `[WED]`；`range(FRI, MON)` 反序，抛出 `IllegalArgumentException`，消息为 `FRI > MON`；任一端为 `null` 都会抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.EnumSet#range}}

## 参见

- {{Jref java.util.EnumSet#of}} —— 按指定的离散元素创建
- {{Jref java.util.EnumSet#allOf}} —— 包含全部常量
- {{Jref java.lang.Enum#compareTo}} —— 决定枚举常量自然顺序的比较方法
- [`EnumSet`](../index.md) —— 这个类型的全部成员
