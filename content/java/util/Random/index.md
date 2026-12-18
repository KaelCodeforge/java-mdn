---
title: Random
compat: java.util.Random
---

# Random

**`Random`** 是伪随机数生成器：内部维护一个 48 位种子，用线性同余公式不断更新，由它产生 `int`、`long`、`double`、`boolean`、高斯分布随机数以及对应的流。

## 描述

`Random` 的实例用来生成一个伪随机数序列。类内部使用一个 **48 位种子**，按线性同余公式修改（参见 Donald Knuth，《The Art of Computer Programming》第 2 卷 3.2.1 节）。

如果用相同的种子创建两个 `Random` 实例，并对它们做相同的调用序列，两者会生成并返回完全相同的数字序列。为了绝对保证这种可移植性，`Random` 类的具体算法是有规定的，Java 实现必须使用这里展示的全部算法。不过 `Random` 的子类允许使用其他算法，只要遵守各个方法的一般约定。

`Random` 实现的算法依赖一个 `protected` 工具方法 `next(int bits)`，每次调用可以提供最多 32 个伪随机位。

```java
public class Random implements java.io.Serializable
```

很多应用会发现 `Math.random()` 用起来更简单。

### 线程安全与选型

`Random` 的实例是**线程安全**的。但是多个线程并发使用同一个 `Random` 实例时可能发生竞争，导致性能变差。多线程设计中可以考虑改用 `ThreadLocalRandom`。

`Random` 的实例**不是密码学安全的**。对安全性敏感的应用应当改用 `SecureRandom` 来获得密码学安全的伪随机数生成器。

### 常用方法速览

| 想做的事 | 方法 |
|---|---|
| 固定或重置序列 | [Random(...)](../constructors/)、{{Jref java.util.Random#setSeed}} |
| 生成 `int` | {{Jref java.util.Random#nextInt}} |
| 生成 `long` / `boolean` | {{Jref java.util.Random#nextLong}}、{{Jref java.util.Random#nextBoolean}} |
| 生成 `[0.0, 1.0)` 的小数 | {{Jref java.util.Random#nextFloat}}、{{Jref java.util.Random#nextDouble}} |
| 生成正态分布小数 | {{Jref java.util.Random#nextGaussian}} |
| 填充字节数组 / 底层随机位 | {{Jref java.util.Random#nextBytes}}、{{Jref java.util.Random#next}} |
| 生成随机数流 | {{Jref java.util.Random#ints}}、{{Jref java.util.Random#longs}}、{{Jref java.util.Random#doubles}} |

## 示例

**相同的种子产生相同的序列**

<!-- doctest java/util/Random/RandomJob065.java#class-overview -->
```java
Random first = new Random(42L);
Random second = new Random(42L);
System.out.println("first.nextInt() -> " + first.nextInt());
// => first.nextInt() -> -1170105035
System.out.println("second.nextInt() -> " + second.nextInt());
// => second.nextInt() -> -1170105035
System.out.println("下一次仍然一致 -> " + (first.nextInt() == second.nextInt()));
// => 下一次仍然一致 -> true
Random different = new Random(43L);
System.out.println("换一个 seed 的第一个值 -> " + different.nextInt());
// => 换一个 seed 的第一个值 -> -1170489784
```
<!-- /doctest -->

两个种子同为 `42` 的生成器依次得到完全一样的数字；换一个种子，序列立刻不同。正因为结果可复现，写测试或需要重放随机过程时应当显式传种子。

{{Members java.util.Random}}

## 版本兼容性

{{Compat java.util.Random}}

{{MemberCompat java.util.Random}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`SplittableRandom`](../SplittableRandom/index.md) —— 更适合并行计算的高质量随机数生成器
- [`java.lang.Math`](../../lang/Math/index.md) —— 只需要一个随机小数时可用 `Math.random()`
