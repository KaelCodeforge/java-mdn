---
title: nextDouble()
compat: java.util.Random#nextDouble
---

# nextDouble()

```java
public double nextDouble()
```

## 描述

`Random` 的 **`nextDouble`** 返回下一个伪随机、均匀分布的 `double` 值，取值范围从 `0.0`（包含）到 `1.0`（不含）。

`nextDouble` 的一般约定是：从 `[0.0d, 1.0d)` 中（近似）均匀地选出一个 `double` 值并返回。类 `Random` 的实现等价于：

```
(((long)next(26) << 27) + next(27)) / (double)(1L << 53)
```

描述里的「近似」只是因为 `next` 方法提供的位只是近似无偏、独立；如果 `next` 是完美随机位源，上面的算法会以完全均匀的方式选取该范围内的值。

## 返回值

返回下一个伪随机、均匀分布的 `double` 值，落在 `[0.0, 1.0)` 内。

## 示例

**生成 `[0.0, 1.0)` 的小数**

<!-- doctest java/util/Random/RandomJob065.java#nextDouble-basic -->
```java
Random doubleRng = new Random(42L);
double d = doubleRng.nextDouble();
System.out.println("nextDouble() -> " + d);
// => nextDouble() -> 0.7275636800328681
System.out.println("落在 [0.0, 1.0) -> " + (d >= 0.0 && d < 1.0));
// => 落在 [0.0, 1.0) -> true
```
<!-- /doctest -->

固定种子后数值可复现；无论种子如何，结果都满足 `0.0 <= x < 1.0`。

## 版本兼容性

{{Compat java.util.Random#nextDouble}}

## 参见

- {{Jref java.util.Random#nextFloat}} —— 生成 `[0.0f, 1.0f)` 的 `float`
- {{Jref java.util.Random#nextInt}} —— 生成随机整数
- {{Jref java.util.Random#nextGaussian}} —— 生成正态分布小数
- [`Random`](../index.md) —— 这个类型的全部成员
