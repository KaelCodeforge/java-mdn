---
title: range()
compat: java.util.stream.LongStream#range
---

# range()

```java
public static LongStream range(long startInclusive, long endExclusive)
```

## 描述

`range` 返回一个从 `startInclusive`（含）到 `endExclusive`（不含）顺序有序的 `LongStream`，步长为 1。它等价于 `for (long i = startInclusive; i < endExclusive; i++) { ... }` 所枚举的序列。

闭区间版本见 `rangeClosed`；需要任意步长时可以用 `iterate` 或 `generate` 配合 `limit`。

## 参数

<dl class="api-list">
<dt><code>startInclusive</code></dt>
<dd>起始值（包含）。</dd>
<dt><code>endExclusive</code></dt>
<dd>上界（不包含）。</dd>
</dl>

## 返回值

返回一个顺序有序的 `LongStream`：起点小于终点时依次包含 `startInclusive` 到 `endExclusive - 1` 的每个 `long`；起点等于或大于终点时返回空流。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#range-basic -->
```java
System.out.println("range(1, 5): " + Arrays.toString(LongStream.range(1, 5).toArray()));
// => range(1, 5): [1, 2, 3, 4]
System.out.println("range(-2, 2): " + Arrays.toString(LongStream.range(-2, 2).toArray()));
// => range(-2, 2): [-2, -1, 0, 1]
System.out.println("起点等于终点: " + Arrays.toString(LongStream.range(5, 5).toArray()));
// => 起点等于终点: []
System.out.println("起点大于终点: " + Arrays.toString(LongStream.range(5, 1).toArray()));
// => 起点大于终点: []
System.out.println("只差 1: " + Arrays.toString(LongStream.range(3, 4).toArray()));
// => 只差 1: [3]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#range}}

## 参见

- {{Jref java.util.stream.LongStream#rangeClosed}}：两端都包含的区间
- {{Jref java.util.stream.LongStream#of}}：按给定值创建流
- {{Jref java.util.stream.LongStream#iterate}}：按递推函数生成无限流
- [`LongStream`](../index.md) —— 这个类型的全部成员
