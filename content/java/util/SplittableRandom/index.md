---
title: SplittableRandom
compat: java.util.SplittableRandom
---

# SplittableRandom

**`SplittableRandom`** 是适用于并行计算的可分裂伪随机数生成器：它生成均匀分布的伪随机值，能够通过 `split()` 派生出与其他实例不共享可变状态的新生成器。

## 描述

`SplittableRandom` 是一个均匀伪随机值生成器，可用于（但不限于）可能继续产生子任务的、相互隔离的并行计算。它提供的 `int`、`long` 和 `double` 伪随机数生成方法与 [`Random`](../Random/index.md) 用法相似，不同之处有以下几点：

```java
public final class SplittableRandom
```

- 生成的序列通过 DieHarder 测试套件对随机数生成器独立性和均匀性的检验（最近一次用 3.31.1 版本验证）。这些测试只验证了某些类型和范围下的方法，但对其他类型和范围，预期也至少近似满足类似性质。它的**周期**（任何生成序列重复之前的长度）至少为 2<sup>64</sup>。
- `split()` 方法构造并返回一个新的 `SplittableRandom` 实例，与原实例**不共享任何可变状态**。两个对象合计生成的值，以极高的概率具有与「单线程使用单个 `SplittableRandom` 对象生成同样数量值」相同的统计性质。
- `SplittableRandom` 的实例**不是线程安全的**。它们被设计为在多个线程之间**拆分**，而不是共享。例如，fork/join 风格的、使用随机数的计算可以写成 `new Subtask(aSplittableRandom.split()).fork()` 这样的形式。
- 这个类还提供了生成随机流的额外方法；在 `stream.parallel()` 模式下它们会利用上述拆分技术。

`SplittableRandom` 的实例**不是密码学安全的**。对安全性敏感的应用应当考虑使用 `java.security.SecureRandom`。此外，默认构造出的实例不会使用密码学随机种子，除非把系统属性 `java.util.secureRandomSeed` 设为 `true`。

### 常用方法速览

| 想做的事 | 方法 |
|---|---|
| 固定种子或使用默认种子创建 | [SplittableRandom(...)](./constructors/index.md) |
| 拆分出不共享状态的新生成器 | {{Jref java.util.SplittableRandom#split}} |
| 生成单个 `int` / `long` / `double` / `boolean` | {{Jref java.util.SplittableRandom#nextInt}}、{{Jref java.util.SplittableRandom#nextLong}}、{{Jref java.util.SplittableRandom#nextDouble}}、{{Jref java.util.SplittableRandom#nextBoolean}} |
| 生成随机数流 | {{Jref java.util.SplittableRandom#ints}}、{{Jref java.util.SplittableRandom#longs}}、{{Jref java.util.SplittableRandom#doubles}} |

## 示例

**固定种子得到可复现的序列**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#class-overview -->
```java
SplittableRandom overview = new SplittableRandom(42L);
System.out.println("nextInt() -> " + overview.nextInt());
// => nextInt() -> -491277234
System.out.println("nextLong() -> " + overview.nextLong());
// => nextLong() -> 2949826092126892291
SplittableRandom first = new SplittableRandom(42L);
SplittableRandom second = new SplittableRandom(42L);
System.out.println("相同种子首值一致 -> " + (first.nextInt() == second.nextInt()));
// => 相同种子首值一致 -> true
```
<!-- /doctest -->

相同种子的两个生成器产生完全相同的首个值；需要可复现的测试或基准时，显式传入种子即可。

{{Members java.util.SplittableRandom}}

## 版本兼容性

{{Compat java.util.SplittableRandom}}

{{MemberCompat java.util.SplittableRandom}}

## 参见

- [`java.util`](../index.md) ：本包全部类型
- [`Random`](../Random/index.md) ：线程安全、但只能在多个线程间共享而不能拆分的经典伪随机数生成器
- `java.security.SecureRandom` ：对安全性敏感场景应使用的密码学安全随机数生成器
