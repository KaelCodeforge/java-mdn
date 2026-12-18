---
title: rangeClosed()
compat: java.util.stream.LongStream#rangeClosed
---

# rangeClosed()

```java
public static LongStream rangeClosed(long startInclusive, long endInclusive)
```

## 描述

`rangeClosed` 返回一个从 `startInclusive`（含）到 `endInclusive`（含）顺序有序的 `LongStream`，步长为 1。它等价于 `for (long i = startInclusive; i <= endInclusive; i++) { ... }` 所枚举的序列。

## 参数

<dl class="api-list">
<dt><code>startInclusive</code></dt>
<dd>起始值（包含）。</dd>
<dt><code>endInclusive</code></dt>
<dd>上界（包含）。</dd>
</dl>

## 返回值

返回一个顺序有序的 `LongStream`：起点不大于终点时依次包含 `startInclusive` 到 `endInclusive` 的每个 `long`（两端都含）；起点大于终点时返回空流。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#rangeClosed-basic -->
```java
System.out.println("rangeClosed(1, 5): " + Arrays.toString(LongStream.rangeClosed(1, 5).toArray()));
// => rangeClosed(1, 5): [1, 2, 3, 4, 5]
System.out.println("起点等于终点: " + Arrays.toString(LongStream.rangeClosed(5, 5).toArray()));
// => 起点等于终点: [5]
System.out.println("起点大于终点: " + Arrays.toString(LongStream.rangeClosed(5, 1).toArray()));
// => 起点大于终点: []
System.out.println("负数: " + Arrays.toString(LongStream.rangeClosed(-1, 1).toArray()));
// => 负数: [-1, 0, 1]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#rangeClosed}}

## 参见

- {{Jref java.util.stream.LongStream#range}}：上界不包含的区间
- {{Jref java.util.stream.LongStream#of}}：按给定值创建流
- {{Jref java.util.stream.LongStream#iterate}}：按递推函数生成无限流
- [`LongStream`](../index.md) —— 这个类型的全部成员
