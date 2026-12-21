---
title: split()
compat: java.util.SplittableRandom#split
---

# split()

```java
public SplittableRandom split()
```

## 描述

`SplittableRandom` 的 **`split()`** 构造并返回一个新的 `SplittableRandom` 实例，它与当前实例**不共享任何可变状态**；两个实例合计生成的值，以极高概率具有与单线程用单个实例生成同样数量值相同的统计性质。

两个对象中的任意一个或两个还可以继续调用 `split()` 再拆分，递归拆分构造出的整组生成器同样满足预期的统计性质。

## 返回值

返回一个新的 `SplittableRandom` 实例，它与本实例不共享可变状态。

返回的是**新对象**（不是 `this`）；原实例的后续取值序列不会被这次拆分改变。

## 示例

**拆分出新实例，既可复现又互不影响**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#split-basic -->
```java
SplittableRandom original = new SplittableRandom(42L);
SplittableRandom child = original.split();
System.out.println("split() 返回与原对象不同的新实例 -> " + (child != original));
// => split() 返回与原对象不同的新实例 -> true
System.out.println("original.nextInt(1000) -> " + original.nextInt(1000));
// => original.nextInt(1000) -> 481
int childFirst = child.nextInt(1000);
System.out.println("child.nextInt(1000) -> " + childFirst);
// => child.nextInt(1000) -> 177
SplittableRandom reference = new SplittableRandom(42L);
System.out.println("同种子的 split 序列可复现 -> " + (reference.split().nextInt(1000) == childFirst));
// => 同种子的 split 序列可复现 -> true
```
<!-- /doctest -->

同一个种子拆分出的子生成器序列可复现，因此可以在并行任务中为每个子任务分配一个独立生成器，而不必共享、同步同一个随机数对象。

## 版本兼容性

{{Compat java.util.SplittableRandom#split}}

## 参见

- [SplittableRandom(...)](../constructors/index.md) ：带种子的构造器，可用于复现序列
- {{Jref java.util.SplittableRandom#ints}} ：流式方法在并行模式下会自动拆分
- [`SplittableRandom`](../index.md) ：这个类型的全部成员
