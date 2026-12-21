---
title: longs()
compat: java.util.Random#longs
---

# longs()

```java
public LongStream longs()
public LongStream longs(long streamSize)
public LongStream longs(long randomNumberOrigin, long randomNumberBound)
public LongStream longs(long streamSize, long randomNumberOrigin, long randomNumberBound)
```

## 描述

`Random` 的 **`longs`** 返回伪随机 `long` 值的流：四个重载分别指定流的长度，以及每个值所在的范围 `[origin, bound)`。

- 无参重载返回**实际无限**的流，每个值相当于调用 `nextLong()` 的结果。
- 带 `streamSize` 的重载返回正好 `streamSize` 个值，每个值相当于 `nextLong()` 的结果。
- 带 `origin` 与 `bound` 的重载返回范围 `[randomNumberOrigin, randomNumberBound)` 内的值，生成方式对 2 的幂次区间做掩码、对其他区间做拒绝采样，区间无法用 `long` 表示时改用 `nextLong()` 循环拒绝。
- 无限流的实现等价于传入 `Long.MAX_VALUE` 作为长度，使用时需要 `limit` 之类的短路操作截取所需数量。
- 范围要求 `randomNumberOrigin < randomNumberBound`；不满足时抛 `IllegalArgumentException`。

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

返回 `LongStream`：无 `streamSize` 的重载返回实际无限的流，有 `streamSize` 的重载返回恰好 `streamSize` 个值；带范围的流每个值都落在 `[randomNumberOrigin, randomNumberBound)` 内，否则每个值相当于一次 `nextLong()`。

## 异常

| 情况 | 抛出的异常 | 消息 |
|---|---|---|
| `streamSize` 小于 0 | `IllegalArgumentException` | `size must be non-negative` |
| `randomNumberOrigin` 大于或等于 `randomNumberBound` | `IllegalArgumentException` | `bound must be greater than origin` |

## 示例

**固定长度**

<!-- doctest java/util/Random/RandomJob065.java#longs-streamSize -->
```java
long[] longsFixed = new Random(42L).longs(3).toArray();
System.out.println("longs(3) -> " + Arrays.toString(longsFixed));
// => longs(3) -> [-5025562857975149833, -5843495416241995736, 5694868678511409995]
```
<!-- /doctest -->

**指定范围**

<!-- doctest java/util/Random/RandomJob065.java#longs-range -->
```java
long[] longsBounded = new Random(42L).longs(4, 10L, 20L).toArray();
boolean longsInRange = true;
for (long v : longsBounded) {
    if (v < 10L || v >= 20L) longsInRange = false;
}
System.out.println("longs(4, 10, 20) -> " + Arrays.toString(longsBounded));
// => longs(4, 10, 20) -> [11, 10, 17, 18]
System.out.println("全部落在 [10, 20) -> " + longsInRange);
// => 全部落在 [10, 20) -> true
long[] longsUnboundedRange = new Random(42L).longs(100L, 200L).limit(3).toArray();
System.out.println("longs(100, 200).limit(3) -> " + Arrays.toString(longsUnboundedRange));
// => longs(100, 200).limit(3) -> [191, 140, 197]
```
<!-- /doctest -->

带两个参数的重载是无限流，示例用 `limit` 截取了前三个值；所有值都落在 `[origin, bound)` 内。

**无参无限流**

<!-- doctest java/util/Random/RandomJob065.java#longs-unbounded -->
```java
long[] longsPrefix = new Random(42L).longs().limit(3).toArray();
System.out.println("longs().limit(3) -> " + Arrays.toString(longsPrefix));
// => longs().limit(3) -> [-5025562857975149833, -5843495416241995736, 5694868678511409995]
```
<!-- /doctest -->

**非法参数**

<!-- doctest java/util/Random/RandomJob065.java#longs-invalid -->
```java
try {
    new Random(42L).longs(-1);
} catch (IllegalArgumentException e) {
    System.out.println("streamSize=-1 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => streamSize=-1 抛: IllegalArgumentException，消息 size must be non-negative
}
try {
    new Random(42L).longs(5L, 5L);
} catch (IllegalArgumentException e) {
    System.out.println("origin>=bound 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => origin>=bound 抛: IllegalArgumentException，消息 bound must be greater than origin
}
try {
    new Random(42L).longs(1, 100L, 50L);
} catch (IllegalArgumentException e) {
    System.out.println("带 size 的非法范围抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 带 size 的非法范围抛: IllegalArgumentException，消息 bound must be greater than origin
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Random#longs, java.util.Random#longs-long, java.util.Random#longs-long-long, java.util.Random#longs-long-long-long}}

## 参见

- {{Jref java.util.Random#nextLong}} —— 单个随机 `long`
- {{Jref java.util.Random#ints}} —— 对应的 `int` 流
- {{Jref java.util.Random#doubles}} —— 对应的 `double` 流
- [`Random`](../index.md) —— 这个类型的全部成员
