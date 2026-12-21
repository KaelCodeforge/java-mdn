---
title: sorted()
compat: java.util.stream.LongStream#sorted
---

# sorted()

```java
public abstract LongStream sorted()
```

## 描述

`sorted` 返回元素按自然顺序（`long` 数值从小到大）排列后的流。它是一个有状态中间操作：必须看到全部元素才能确定排序结果，因此不能在无限流上单独使用。

## 返回值

返回一个新的 `LongStream`，包含原流的所有元素，按 `long` 数值升序排列；重复元素全部保留，空流返回空流。原流不会被修改。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#sorted-basic -->
```java
System.out.println("升序: " + Arrays.toString(LongStream.of(3, -1, 4, 1, -5).sorted().toArray()));
// => 升序: [-5, -1, 1, 3, 4]
System.out.println("已有序: " + Arrays.toString(LongStream.of(1, 2, 3).sorted().toArray()));
// => 已有序: [1, 2, 3]
System.out.println("空流长度: " + LongStream.empty().sorted().toArray().length);
// => 空流长度: 0
System.out.println("重复元素保留: " + Arrays.toString(LongStream.of(2, 1, 2, 1).sorted().toArray()));
// => 重复元素保留: [1, 1, 2, 2]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#sorted}}

## 参见

- {{Jref java.util.stream.LongStream#distinct}}：去除重复元素
- {{Jref java.util.stream.LongStream#max}} / {{Jref java.util.stream.LongStream#min}}：只求最值，无需全排序
- {{Jref java.util.stream.Stream#sorted}}：引用类型流的排序
- [`LongStream`](../index.md) —— 这个类型的全部成员
