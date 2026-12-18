---
title: nextFloat()
compat: java.util.Random#nextFloat
---

# nextFloat()

```java
public float nextFloat()
```

## 描述

`Random` 的 **`nextFloat`** 返回下一个伪随机、均匀分布的 `float` 值，取值范围从 `0.0f`（包含）到 `1.0f`（不含）。

`nextFloat` 的一般约定是：从 `[0.0f, 1.0f)` 中（近似）均匀地选出一个 `float` 值并返回。所有形如 `m × 2⁻²⁴`（`m` 是小于 2²⁴ 的正整数）的 2²⁴ 个 `float` 值以近似相等的概率产生。类 `Random` 的实现等价于：

```
next(24) / ((float)(1 << 24))
```

这里的「近似」同样只是因为 `next` 方法提供的随机位只是近似无偏、独立；如果位源完美，上面的算法会完全均匀。早期实现曾用 `next(30) / (float)(1 << 30)` 计算，由于浮点舍入偏置会导致轻微的不均匀，现在已不这样计算。

## 返回值

返回下一个伪随机、均匀分布的 `float` 值，落在 `[0.0f, 1.0f)` 内。

## 示例

**生成 `[0.0f, 1.0f)` 的小数**

<!-- doctest java/util/Random/RandomJob065.java#nextFloat-basic -->
```java
Random floatRng = new Random(42L);
float f = floatRng.nextFloat();
System.out.println("nextFloat() -> " + f);
// => nextFloat() -> 0.7275637
System.out.println("落在 [0.0f, 1.0f) -> " + (f >= 0.0f && f < 1.0f));
// => 落在 [0.0f, 1.0f) -> true
```
<!-- /doctest -->

固定种子后数值可复现；结果始终满足 `0.0f <= x < 1.0f`。

## 版本兼容性

{{Compat java.util.Random#nextFloat}}

## 参见

- {{Jref java.util.Random#nextDouble}} —— 生成 `[0.0, 1.0)` 的 `double`
- {{Jref java.util.Random#nextInt}} —— 生成随机整数
- [`Random`](../index.md) —— 这个类型的全部成员
