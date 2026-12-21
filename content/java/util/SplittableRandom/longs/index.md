---
title: longs()
compat: java.util.SplittableRandom#longs
---

# longs()

```java
public LongStream longs()
public LongStream longs(long streamSize)
public LongStream longs(long randomNumberOrigin, long randomNumberBound)
public LongStream longs(long streamSize, long randomNumberOrigin, long randomNumberBound)
```

## 描述

`SplittableRandom` 的 **`longs()`** 返回由本生成器（和/或由此拆分出的生成器）产生的伪随机 `long` 值流：无参形式是无限流，带 `origin`/`bound` 的形式限定在 `[origin, bound)` 内，带 `streamSize` 的形式只产生指定数量的值。

在流的 `parallel()` 模式下，流的各个分段会从本生成器或其拆分出的生成器取值。

## 参数

<dl class="api-list">
<dt><code>streamSize</code></dt>
<dd>要生成的值的个数，不能为负。</dd>
<dt><code>randomNumberOrigin</code></dt>
<dd>每个随机值的下界（包含）。</dd>
<dt><code>randomNumberBound</code></dt>
<dd>每个随机值的上界（不包含）。</dd>
</dl>

## 返回值

返回一个 `LongStream`：

- `longs()`：一个实际上无限的伪随机 `long` 值流，每个值可以是任意 `long` 取值范围；实现上等价于 `longs(Long.MAX_VALUE)`。
- `longs(long streamSize)`：产生 `streamSize` 个伪随机 `long` 值。
- `longs(long randomNumberOrigin, long randomNumberBound)`：一个实际上无限的流，每个值满足 `randomNumberOrigin <= v < randomNumberBound`。
- `longs(long streamSize, long randomNumberOrigin, long randomNumberBound)`：产生 `streamSize` 个满足上述范围约束的值。

`streamSize` 为 0 时得到空流。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `streamSize` 小于零（带 `streamSize` 的重载） | `IllegalArgumentException` |
| `randomNumberOrigin` 大于或等于 `randomNumberBound`（带两个边界参数的重载） | `IllegalArgumentException` |

## 示例

**固定种子产生确定的值流**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#longs-basic -->
```java
SplittableRandom rngLongs = new SplittableRandom(42L);
System.out.println("longs(4) -> " + Arrays.toString(rngLongs.longs(4).toArray()));
// => longs(4) -> [-4767286540954276203, 2949826092126892291, 5139283748462763858, 6349198060258255764]
```
<!-- /doctest -->

**指定上下界**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#longs-bounded -->
```java
SplittableRandom rngLongsBounded = new SplittableRandom(42L);
long[] longArr = rngLongsBounded.longs(4, 100L, 200L).toArray();
boolean longInRange = true;
for (long v : longArr) {
    if (v < 100L || v >= 200L) longInRange = false;
}
System.out.println("longs(4, 100, 200) -> " + Arrays.toString(longArr));
// => longs(4, 100, 200) -> [106, 145, 129, 182]
System.out.println("全落在 [100, 200) -> " + longInRange);
// => 全落在 [100, 200) -> true
```
<!-- /doctest -->

**非法参数抛 IllegalArgumentException**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#longs-invalid -->
```java
try {
    new SplittableRandom(42L).longs(-1);
} catch (IllegalArgumentException e) {
    System.out.println("longs(-1) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => longs(-1) 抛 -> IllegalArgumentException，消息: size must be non-negative
}
try {
    new SplittableRandom(42L).longs(1L, 1L);
} catch (IllegalArgumentException e) {
    System.out.println("longs(1, 1) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => longs(1, 1) 抛 -> IllegalArgumentException，消息: bound must be greater than origin
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SplittableRandom#longs, java.util.SplittableRandom#longs-long, java.util.SplittableRandom#longs-long-long, java.util.SplittableRandom#longs-long-long-long}}

## 参见

- {{Jref java.util.SplittableRandom#nextLong}} ：一次取一个随机长整数
- {{Jref java.util.SplittableRandom#ints}} ：`int` 值流
- {{Jref java.util.SplittableRandom#doubles}} ：`double` 值流
- [`SplittableRandom`](../index.md) ：这个类型的全部成员
