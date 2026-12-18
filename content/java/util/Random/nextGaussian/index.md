---
title: nextGaussian()
compat: java.util.Random#nextGaussian
---

# nextGaussian()

```java
public double nextGaussian()
```

## 描述

`Random` 的 **`nextGaussian`** 返回下一个伪随机、高斯（「正态」）分布的 `double` 值，均值为 `0.0`、标准差为 `1.0`。

`nextGaussian` 的一般约定是：从均值 `0.0`、标准差 `1.0` 的（近似）标准正态分布中选出一个 `double` 值并返回。

类 `Random` 的实现等价于下面代码的线程安全版本：

```
public double nextGaussian() {
    double v1, v2, s;
    do {
        v1 = 2 * nextDouble() - 1;   // between -1.0 and 1.0
        v2 = 2 * nextDouble() - 1;   // between -1.0 and 1.0
        s = v1 * v1 + v2 * v2;
    } while (s >= 1 || s == 0);
    double multiplier = StrictMath.sqrt(-2 * StrictMath.log(s)/s);
    nextNextGaussian = v2 * multiplier;
    haveNextNextGaussian = true;
    return v1 * multiplier;
}
```

它使用 G. E. P. Box、M. E. Muller 与 G. Marsaglia 的**极坐标法**（polar method），Donald E. Knuth 在《The Art of Computer Programming》第 3 卷 3.4.1 节算法 P 中有描述。每次生成两个独立值，只调用一次 `StrictMath.log` 和一次 `StrictMath.sqrt`；第二个值会被缓存，下一次调用直接返回。

## 返回值

返回下一个伪随机高斯分布的 `double` 值，均值为 `0.0`、标准差为 `1.0`。连续调用产生的值在统计上服从标准正态分布（两次调用共享同一对极坐标样本，但仍相互独立）。

## 示例

**生成正态分布小数**

<!-- doctest java/util/Random/RandomJob065.java#nextGaussian-basic -->
```java
Random gaussRng = new Random(42L);
double g1 = gaussRng.nextGaussian();
double g2 = gaussRng.nextGaussian();
System.out.println("前两个 nextGaussian -> " + Math.round(g1 * 10000) / 10000.0 + ", " + Math.round(g2 * 10000) / 10000.0);
// => 前两个 nextGaussian -> 1.1419, 0.9194
Random statsRng = new Random(42L);
double sum = 0.0;
double sumSq = 0.0;
int n = 10000;
for (int i = 0; i < n; i++) {
    double v = statsRng.nextGaussian();
    sum += v;
    sumSq += v * v;
}
double mean = sum / n;
double std = Math.sqrt(sumSq / n - mean * mean);
System.out.println("一万个样本均值(保留三位) -> " + Math.round(mean * 1000) / 1000.0);
// => 一万个样本均值(保留三位) -> 0.008
System.out.println("一万个样本标准差(保留三位) -> " + Math.round(std * 1000) / 1000.0);
// => 一万个样本标准差(保留三位) -> 0.996
```
<!-- /doctest -->

前两次调用的数值在固定种子下确定；大量样本的均值接近 `0`、标准差接近 `1`，符合标准正态分布。

## 版本兼容性

{{Compat java.util.Random#nextGaussian}}

## 参见

- {{Jref java.util.Random#nextDouble}} —— 极坐标法的底层均匀随机数来源
- {{Jref java.util.Random#setSeed}} —— 重置种子时会清掉缓存的第二个高斯值
- [`Random`](../index.md) —— 这个类型的全部成员
