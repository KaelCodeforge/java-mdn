---
title: SIZED
compat: java.util.Spliterator#SIZED
---

# SIZED

```java
public static final int SIZED
```

## 描述

`Spliterator` 的 **`SIZED`** 特征常量表示：在遍历或分片之前调用 `estimateSize()` 得到的是一个**有限大小**，在没有结构性修改的前提下，它精确等于完整遍历将会遇到的元素个数。

大多数覆盖整个 `Collection` 全部元素的 Spliterator 都报告这个特征。只覆盖一部分元素、并且大小是近似估计的子 Spliterator（例如 `HashSet` 的子 spliterator）则不报告。

## 字段值

类型 `int`，常量值 `0x00000040`（十进制 64），以 `static final` 声明。用 `hasCharacteristics(Spliterator.SIZED)` 检查即可。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#SIZED-basic -->
```java
{
List<String> list = new ArrayList<String>(Arrays.asList("x", "y", "z"));
Spliterator<String> sized = list.spliterator();
System.out.println("ArrayList 是否 SIZED -> " + sized.hasCharacteristics(Spliterator.SIZED)
        + "，estimateSize=" + sized.estimateSize()
        + "，getExactSizeIfKnown=" + sized.getExactSizeIfKnown());
// => ArrayList 是否 SIZED -> true，estimateSize=3，getExactSizeIfKnown=3
sized.tryAdvance(v -> { });
System.out.println("消费一个后 estimateSize=" + sized.estimateSize());
// => 消费一个后 estimateSize=2
Spliterator<String> unknown = Spliterators.spliteratorUnknownSize(list.iterator(), Spliterator.ORDERED);
System.out.println("spliteratorUnknownSize 是否 SIZED -> " + unknown.hasCharacteristics(Spliterator.SIZED)
        + "，estimateSize=" + unknown.estimateSize());
// => spliteratorUnknownSize 是否 SIZED -> false，estimateSize=9223372036854775807
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#SIZED}}

## 参见

- {{Jref java.util.Spliterator#estimateSize}}：估计剩余元素个数
- {{Jref java.util.Spliterator#getExactSizeIfKnown}}：`SIZED` 时返回精确大小，否则 `-1`
- {{Jref java.util.Spliterator#SUBSIZED}}：分片后的子 Spliterator 也报告 `SIZED`
- {{Jref java.util.Spliterator#characteristics}}：读取全部特征位
- [`Spliterator`](../index.md)：这个接口的全部成员
