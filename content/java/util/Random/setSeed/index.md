---
title: setSeed()
compat: java.util.Random#setSeed
---

# setSeed()

```java
public void setSeed(long seed)
```

## 描述

`Random` 的 **`setSeed`** 用一个 `long` 种子重新设置随机数生成器：调用之后对象的状态与刚用这个种子新建时完全相同。

`setSeed` 的一般约定是：改变随机数生成器的状态，使其与刚刚以参数 `seed` 为种子创建出来时处于完全相同的状态。类 `Random` 的实现是原子地把种子更新为：

```
(seed ^ 0x5DEECE66DL) & ((1L << 48) - 1)
```

并清除 `nextGaussian` 使用的 `haveNextNextGaussian` 标志。因此已经缓存的第二个高斯值会被丢弃。

`Random` 的实现只使用给定种子的低 48 位；一般情况下，重写方法可以使用 `long` 参数的全部 64 位作为种子。

## 参数

<dl class="api-list">
<dt><code>seed</code></dt>
<dd>初始种子。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**重置种子，复现序列**

<!-- doctest java/util/Random/RandomJob065.java#setSeed-reset -->
```java
Random reseeded = new Random(99L);
int beforeReset = reseeded.nextInt();
reseeded.setSeed(99L);
System.out.println("setSeed 后回到初始状态 -> " + (reseeded.nextInt() == beforeReset));
// => setSeed 后回到初始状态 -> true
Random reference = new Random(99L);
reference.nextInt();
System.out.println("重置后 nextLong 也可复现 -> " + (reseeded.nextLong() == reference.nextLong()));
// => 重置后 nextLong 也可复现 -> true
```
<!-- /doctest -->

重置到同一个种子后，接下来的 `int` 与 `long` 序列与新建的同种子生成器一致。

**清除缓存的高斯值**

<!-- doctest java/util/Random/RandomJob065.java#setSeed-gaussian-cache -->
```java
Random cached = new Random(5L);
cached.nextGaussian();
cached.setSeed(5L);
Random fresh = new Random(5L);
System.out.println("setSeed 清掉缓存的第二个高斯值 -> " + (cached.nextGaussian() == fresh.nextGaussian()));
// => setSeed 清掉缓存的第二个高斯值 -> true
```
<!-- /doctest -->

`nextGaussian` 会缓存一对极坐标结果中的第二个值；`setSeed` 把这个缓存清掉，所以重置后再次调用得到的是新序列的第一个高斯值。

**只使用种子的低 48 位**

<!-- doctest java/util/Random/RandomJob065.java#setSeed-48-bits -->
```java
Random low = new Random(1L);
Random high = new Random(1L | (1L << 48));
System.out.println("只差第 49 位的两个 seed 产生相同序列 -> " + (low.nextInt() == high.nextInt() && low.nextLong() == high.nextLong()));
// => 只差第 49 位的两个 seed 产生相同序列 -> true
```
<!-- /doctest -->

两个只相差第 49 位的种子经过掩码后相同，因而产生完全一样的随机序列。

## 版本兼容性

{{Compat java.util.Random#setSeed}}

## 参见

- [Random(...)](../constructors/index.md) —— 构造时直接指定种子
- {{Jref java.util.Random#next}} —— 维护种子的底层方法
- {{Jref java.util.Random#nextGaussian}} —— 其缓存标志会被 `setSeed` 清除
- [`Random`](../index.md) —— 这个类型的全部成员
