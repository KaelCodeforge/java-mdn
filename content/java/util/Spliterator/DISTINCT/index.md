---
title: DISTINCT
compat: java.util.Spliterator#DISTINCT
---

# DISTINCT

```java
public static final int DISTINCT
```

## 描述

`Spliterator` 的 **`DISTINCT`** 特征常量表示相遇顺序里任意两个元素 `x`、`y` 都满足 `!x.equals(y)`，即元素互不相同。基于 `Set` 的 Spliterator 通常报告这个特征。

它只是对元素内容的一个承诺：实现者只有在确实保证不会遇到相等元素时才会报告 `DISTINCT`。`HashSet`、`TreeSet` 的 spliterator 报告它，而 `ArrayList` 不报告，因为列表允许重复元素。

## 字段值

类型 `int`，常量值 `0x00000001`（十进制 1），以 `static final` 声明。用 `hasCharacteristics(Spliterator.DISTINCT)` 检查即可。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#DISTINCT-basic -->
```java
{
Spliterator<String> setSp = new HashSet<String>(Arrays.asList("a", "b", "a")).spliterator();
System.out.println("HashSet 是否 DISTINCT -> " + setSp.hasCharacteristics(Spliterator.DISTINCT));
// => HashSet 是否 DISTINCT -> true
Spliterator<String> treeSp = new TreeSet<String>(Arrays.asList("b", "a")).spliterator();
System.out.println("TreeSet 是否 DISTINCT -> " + treeSp.hasCharacteristics(Spliterator.DISTINCT));
// => TreeSet 是否 DISTINCT -> true
Spliterator<String> listSp = new ArrayList<String>(Arrays.asList("a", "a")).spliterator();
System.out.println("ArrayList 是否 DISTINCT -> " + listSp.hasCharacteristics(Spliterator.DISTINCT));
// => ArrayList 是否 DISTINCT -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#DISTINCT}}

## 参见

- {{Jref java.util.Spliterator#ORDERED}}：元素有相遇顺序
- {{Jref java.util.Spliterator#SORTED}}：元素按某种顺序排序
- {{Jref java.util.Spliterator#characteristics}}：读取全部特征位
- {{Jref java.util.Spliterator#hasCharacteristics}}：检查是否包含某个特征
- [`Spliterator`](../index.md)：这个接口的全部成员
