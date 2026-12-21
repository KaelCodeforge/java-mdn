---
title: ints()
compat: java.util.SplittableRandom#ints
---

# ints()

```java
public IntStream ints()
public IntStream ints(int randomNumberOrigin, int randomNumberBound)
public IntStream ints(long streamSize)
public IntStream ints(long streamSize, int randomNumberOrigin, int randomNumberBound)
```

## 描述

`SplittableRandom` 的 **`ints()`** 返回由本生成器（和/或由此拆分出的生成器）产生的伪随机 `int` 值流：无参形式是无限流，带 `origin`/`bound` 的形式限定在 `[origin, bound)` 内，带 `streamSize` 的形式只产生指定数量的值。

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

返回一个 `IntStream`：

- `ints()`：一个实际上无限的伪随机 `int` 值流，每个值可以是任意 `int` 取值范围；实现上等价于 `ints(Long.MAX_VALUE)`。
- `ints(long streamSize)`：产生 `streamSize` 个伪随机 `int` 值。
- `ints(int randomNumberOrigin, int randomNumberBound)`：一个实际上无限的流，每个值满足 `randomNumberOrigin <= v < randomNumberBound`。
- `ints(long streamSize, int randomNumberOrigin, int randomNumberBound)`：产生 `streamSize` 个满足上述范围约束的值。

`streamSize` 为 0 时得到空流。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `streamSize` 小于零（带 `streamSize` 的重载） | `IllegalArgumentException` |
| `randomNumberOrigin` 大于或等于 `randomNumberBound`（带两个边界参数的重载） | `IllegalArgumentException` |

## 示例

**固定种子产生确定的值流**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#ints-basic -->
```java
SplittableRandom rngInts = new SplittableRandom(42L);
System.out.println("ints(5) -> " + Arrays.toString(rngInts.ints(5).toArray()));
// => ints(5) -> [-491277234, 909395113, -1877322334, -1024560952, -1540993733]
```
<!-- /doctest -->

**指定上下界**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#ints-bounded -->
```java
SplittableRandom rngIntsBounded = new SplittableRandom(42L);
int[] intArr = rngIntsBounded.ints(5, 10, 20).toArray();
boolean intInRange = true;
for (int v : intArr) {
    if (v < 10 || v >= 20) intInRange = false;
}
System.out.println("ints(5, 10, 20) -> " + Arrays.toString(intArr));
// => ints(5, 10, 20) -> [11, 16, 11, 12, 11]
System.out.println("全落在 [10, 20) -> " + intInRange);
// => 全落在 [10, 20) -> true
```
<!-- /doctest -->

**非法参数抛 IllegalArgumentException**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#ints-invalid -->
```java
try {
    new SplittableRandom(42L).ints(-1);
} catch (IllegalArgumentException e) {
    System.out.println("ints(-1) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => ints(-1) 抛 -> IllegalArgumentException，消息: size must be non-negative
}
try {
    new SplittableRandom(42L).ints(5, 5);
} catch (IllegalArgumentException e) {
    System.out.println("ints(5, 5) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => ints(5, 5) 抛 -> IllegalArgumentException，消息: bound must be greater than origin
}
try {
    new SplittableRandom(42L).ints(3, 20, 10);
} catch (IllegalArgumentException e) {
    System.out.println("ints(3, 20, 10) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => ints(3, 20, 10) 抛 -> IllegalArgumentException，消息: bound must be greater than origin
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SplittableRandom#ints, java.util.SplittableRandom#ints-int-int, java.util.SplittableRandom#ints-long, java.util.SplittableRandom#ints-long-int-int}}

## 参见

- {{Jref java.util.SplittableRandom#nextInt}} ：一次取一个随机整数
- {{Jref java.util.SplittableRandom#longs}} ：`long` 值流
- {{Jref java.util.SplittableRandom#doubles}} ：`double` 值流
- [`SplittableRandom`](../index.md) ：这个类型的全部成员
