---
title: SORTED
compat: java.util.Spliterator#SORTED
---

# SORTED

```java
public static final int SORTED
```

## 描述

`Spliterator` 的 **`SORTED`** 特征常量表示相遇顺序遵循某种已定义的排序顺序。报告了它时，`getComparator()` 返回对应的比较器；如果全部元素都是 `Comparable` 且按自然顺序排序，`getComparator()` 返回 `null`。

报告 `SORTED` 的 Spliterator **必须同时报告** `ORDERED`。例如实现了 `NavigableSet` 或 `SortedSet` 的集合类（如 `TreeSet`），它们的 spliterator 都会报告 `SORTED`。

## 字段值

类型 `int`，常量值 `0x00000004`（十进制 4），以 `static final` 声明。用 `hasCharacteristics(Spliterator.SORTED)` 检查即可。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#SORTED-basic -->
```java
{
TreeSet<Integer> sorted = new TreeSet<Integer>(Arrays.asList(3, 1, 2));
Spliterator<Integer> sortedSp = sorted.spliterator();
System.out.println("TreeSet 是否 SORTED -> " + sortedSp.hasCharacteristics(Spliterator.SORTED));
// => TreeSet 是否 SORTED -> true
System.out.println("报告 SORTED 的 spliterator 也报告 ORDERED -> " + sortedSp.hasCharacteristics(Spliterator.ORDERED));
// => 报告 SORTED 的 spliterator 也报告 ORDERED -> true
System.out.println("自然排序时 getComparator() -> " + sortedSp.getComparator());
// => 自然排序时 getComparator() -> null
TreeSet<String> byLength = new TreeSet<String>(Comparator.comparingInt(String::length));
byLength.add("bbb");
byLength.add("a");
Spliterator<String> cmpSp = byLength.spliterator();
System.out.println("指定比较器时 getComparator() 就是它 -> " + (cmpSp.getComparator() == byLength.comparator()));
// => 指定比较器时 getComparator() 就是它 -> true
System.out.println("TreeSet 单元素 list 的 spliterator 是否 SORTED -> "
        + new TreeSet<Integer>(Arrays.asList(1)).spliterator().hasCharacteristics(Spliterator.SORTED));
// => TreeSet 单元素 list 的 spliterator 是否 SORTED -> true
Spliterator<Integer> listSp = new ArrayList<Integer>(Arrays.asList(1, 2, 3)).spliterator();
System.out.println("ArrayList 是否 SORTED -> " + listSp.hasCharacteristics(Spliterator.SORTED));
// => ArrayList 是否 SORTED -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#SORTED}}

## 参见

- {{Jref java.util.Spliterator#getComparator}}：取得排序所用的比较器
- {{Jref java.util.Spliterator#ORDERED}}：元素有相遇顺序
- {{Jref java.util.Spliterator#DISTINCT}}：元素互不相同
- {{Jref java.util.Spliterator#characteristics}}：读取全部特征位
- [`Spliterator`](../index.md)：这个接口的全部成员
