---
title: SUBSIZED
compat: java.util.Spliterator#SUBSIZED
---

# SUBSIZED

```java
public static final int SUBSIZED
```

## 描述

`Spliterator` 的 **`SUBSIZED`** 特征常量表示：所有由 `trySplit()` 产生的 Spliterator **都同时是** {{Jref java.util.Spliterator#SIZED}} 和 `SUBSIZED` 的。也就是说，不论直接还是间接分出来的子 Spliterator 都是 `SIZED`。

报告 `SUBSIZED` 却不报告 `SIZED` 的 Spliterator 是自相矛盾的，基于它的任何计算都没有保证。有些 Spliterator 只报告 `SIZED` 而不报告 `SUBSIZED`，例如近似平衡二叉树顶层的 Spliterator：整棵树的大小通常已知，但各个子树的确切大小未必知道。

## 字段值

类型 `int`，常量值 `0x00004000`（十进制 16384），以 `static final` 声明。用 `hasCharacteristics(Spliterator.SUBSIZED)` 检查即可。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#SUBSIZED-basic -->
```java
{
Spliterator<String> listSp = new ArrayList<String>(Arrays.asList("a", "b", "c", "d")).spliterator();
System.out.println("ArrayList 是否 SUBSIZED -> " + listSp.hasCharacteristics(Spliterator.SUBSIZED));
// => ArrayList 是否 SUBSIZED -> true
Spliterator<String> prefix = listSp.trySplit();
System.out.println("分出的子 Spliterator 是否 SIZED -> " + prefix.hasCharacteristics(Spliterator.SIZED)
        + "，是否 SUBSIZED -> " + prefix.hasCharacteristics(Spliterator.SUBSIZED));
// => 分出的子 Spliterator 是否 SIZED -> true，是否 SUBSIZED -> true
Spliterator<String> hashSp = new HashSet<String>(Arrays.asList("a", "b", "c")).spliterator();
System.out.println("HashSet 是否 SIZED -> " + hashSp.hasCharacteristics(Spliterator.SIZED)
        + "，是否 SUBSIZED -> " + hashSp.hasCharacteristics(Spliterator.SUBSIZED));
// => HashSet 是否 SIZED -> true，是否 SUBSIZED -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#SUBSIZED}}

## 参见

- {{Jref java.util.Spliterator#SIZED}}：已知的有限精确大小
- {{Jref java.util.Spliterator#trySplit}}：分片方法
- {{Jref java.util.Spliterator#estimateSize}}：估计剩余元素个数
- {{Jref java.util.Spliterator#characteristics}}：读取全部特征位
- [`Spliterator`](../index.md)：这个接口的全部成员
