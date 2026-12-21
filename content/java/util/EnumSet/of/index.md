---
title: of()
compat: java.util.EnumSet#of
---

# of()

```java
public static EnumSet<E> of(E element)
public static EnumSet<E> of(E element, E otherElement)
public static EnumSet<E> of(E first, E[] rest)
public static EnumSet<E> of(E element, E otherElement, E element3)
public static EnumSet<E> of(E element, E otherElement, E element3, E element4)
public static EnumSet<E> of(E element, E otherElement, E element3, E element4, E element5)
```

## 描述

`EnumSet` 的 **`of`** 创建一个初始就包含指定元素的枚举集合，共 6 个重载：1 到 5 个元素的定参重载，加上一个使用可变参数、可容纳任意数量元素的万能重载。

第 6 个重载使用可变参数，但通常比不使用可变参数的重载慢一些，所以元素个数在 5 个以内时编译器会优先匹配定参重载。所有元素都必须来自同一个枚举类型，集合的元素类型由传入元素自动推断；传入重复的枚举常量只保留一份。

## 参数

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>指定元素所属的枚举类型，也是返回集合的元素类型。</dd>
<dt><code>element</code></dt>
<dd>集合初始要包含的元素（单元素重载、3 到 5 元素重载的第一个元素）。</dd>
<dt><code>otherElement</code></dt>
<dd>集合初始要包含的另一个元素（2 到 5 元素重载的第二个元素）。</dd>
<dt><code>first</code></dt>
<dd>可变参数重载中的第一个元素，用来推断枚举类型。</dd>
<dt><code>rest</code></dt>
<dd>可变参数重载中除第一个元素外其余要包含的元素，可以是零个或多个，但不能是 <code>null</code> 数组。</dd>
<dt><code>element3</code></dt>
<dd>集合初始要包含的第三个元素（3 到 5 元素重载）。</dd>
<dt><code>element4</code></dt>
<dd>集合初始要包含的第四个元素（4 到 5 元素重载）。</dd>
<dt><code>element5</code></dt>
<dd>集合初始要包含的第五个元素（5 元素重载）。</dd>
</dl>

## 返回值

返回 `EnumSet<E>`，一个初始包含指定元素的新枚举集合。元素按枚举常量的声明顺序排列；6 个重载的返回语义一致。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 单元素重载的 `element` 为 `null` | `NullPointerException` |
| 多元素定参重载的任一元素参数为 `null` | `NullPointerException` |
| 可变参数重载的 `first` 或 `rest` 中任一元素为 `null`，或 `rest` 数组本身为 `null` | `NullPointerException` |

## 示例

**1 到 5 个元素的定参重载**

<!-- doctest java/util/EnumSet/EnumSetJob080.java#of-fixed-arity -->
```java
System.out.println("1 个 = " + EnumSet.of(Day.MON));
// => 1 个 = [MON]
System.out.println("2 个 = " + EnumSet.of(Day.MON, Day.FRI));
// => 2 个 = [MON, FRI]
System.out.println("3 个 = " + EnumSet.of(Day.MON, Day.WED, Day.FRI));
// => 3 个 = [MON, WED, FRI]
System.out.println("4 个 = " + EnumSet.of(Day.MON, Day.TUE, Day.WED, Day.THU));
// => 4 个 = [MON, TUE, WED, THU]
System.out.println("5 个 = " + EnumSet.of(Day.MON, Day.TUE, Day.WED, Day.THU, Day.FRI));
// => 5 个 = [MON, TUE, WED, THU, FRI]
```
<!-- /doctest -->

传入 1、2、3、4、5 个元素分别命中最短的定参重载，集合内容按枚举声明顺序打印。

**可变参数重载、去重与 `null` 检查**

<!-- doctest java/util/EnumSet/EnumSetJob080.java#of-varargs -->
```java
EnumSet<Day> allDays = EnumSet.of(Day.MON, Day.TUE, Day.WED, Day.THU, Day.FRI, Day.SAT, Day.SUN);
System.out.println("7 个走 varargs = " + allDays);
// => 7 个走 varargs = [MON, TUE, WED, THU, FRI, SAT, SUN]
System.out.println("重复元素去重 = " + EnumSet.of(Day.SUN, Day.SUN));
// => 重复元素去重 = [SUN]
try {
    EnumSet.of(Day.MON, (Day) null);
} catch (NullPointerException e) {
    System.out.println("元素为 null -> NullPointerException");
// => 元素为 null -> NullPointerException
}
try {
    EnumSet.of(Day.MON, (Day[]) null);
} catch (NullPointerException e) {
    System.out.println("rest 为 null -> NullPointerException");
// => rest 为 null -> NullPointerException
}
```
<!-- /doctest -->

超过 5 个元素时走可变参数重载，七个常量全部进入集合；重复的 `SUN` 只保留一份；元素为 `null` 或 `rest` 数组本身为 `null` 都会抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.EnumSet#of-T, java.util.EnumSet#of-T-T, java.util.EnumSet#of-T-T-2, java.util.EnumSet#of-T-T-T, java.util.EnumSet#of-T-T-T-T, java.util.EnumSet#of-T-T-T-T-T}}

## 参见

- {{Jref java.util.EnumSet#noneOf}} —— 从空集合开始，再按需添加
- {{Jref java.util.EnumSet#allOf}} —— 包含该枚举全部常量
- {{Jref java.util.EnumSet#range}} —— 按自然顺序取连续区间
- [`EnumSet`](../index.md) —— 这个类型的全部成员
