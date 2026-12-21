---
title: complementOf()
compat: java.util.EnumSet#complementOf
---

# complementOf()

```java
public static EnumSet<E> complementOf(java.util.EnumSet<E> set)
```

## 描述

`EnumSet` 的 **`complementOf`** 创建一个元素类型与给定枚举集合相同的枚举集合，其中包含该枚举类型中所有**不在**给定集合里的元素。

结果就是「给定集合在同一枚举全集中的补集」：给定集合里有的元素，结果里没有；给定集合里没有的元素，结果里全都有。结果是一个新集合，不会修改传入的集合。若传入的是全集，补集为空集合；若传入的是空集合，补集就是全集。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>用来求补集的枚举集合，它的枚举类型决定结果集合的元素类型。</dd>
</dl>

## 返回值

返回 `EnumSet<E>`，给定集合在「该枚举类型全集」中的补集。它是新集合，与参数集合互不影响。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `set` 为 `null` | `NullPointerException` |

## 示例

**求周末的补集以及两个边界**

<!-- doctest java/util/EnumSet/EnumSetJob080.java#complementOf-basic -->
```java
EnumSet<Day> weekend2 = EnumSet.of(Day.SAT, Day.SUN);
EnumSet<Day> workdays = EnumSet.complementOf(weekend2);
System.out.println("weekend 的补集 = " + workdays);
// => weekend 的补集 = [MON, TUE, WED, THU, FRI]
System.out.println("原集合未被修改 = " + weekend2);
// => 原集合未被修改 = [SAT, SUN]
System.out.println("allOf 的补集 = " + EnumSet.complementOf(EnumSet.allOf(Day.class)));
// => allOf 的补集 = []
System.out.println("noneOf 的补集 = " + EnumSet.complementOf(EnumSet.noneOf(Day.class)));
// => noneOf 的补集 = [MON, TUE, WED, THU, FRI, SAT, SUN]
try {
    EnumSet.complementOf(null);
} catch (NullPointerException e) {
    System.out.println("complementOf(null) -> NullPointerException");
// => complementOf(null) -> NullPointerException
}
```
<!-- /doctest -->

`{SAT, SUN}` 的补集是 `[MON, TUE, WED, THU, FRI]`，原集合保持不变；全集的补集是空集合 `[]`；空集合的补集是全集；传入 `null` 抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.EnumSet#complementOf}}

## 参见

- {{Jref java.util.EnumSet#allOf}} —— 全集，可用于求补集的对照
- {{Jref java.util.EnumSet#noneOf}} —— 空集合
- {{Jref java.util.EnumSet#copyOf}} —— 复制而不是取反
- [`EnumSet`](../index.md) —— 这个类型的全部成员
