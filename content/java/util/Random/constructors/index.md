---
title: Random(...)
compat: java.util.Random#constructors
---

# Random(...)

```java
public Random()
public Random(long seed)
```

## 描述

`Random` 有两个构造器：无参构造器生成与以往调用都不同的种子，带 `long` 参数的构造器用指定种子初始化生成器。

- 无参构造器把种子设为一个很可能与任何其他调用都不同的值。
- 带种子的构造器使用单个 `long` 种子创建随机数生成器。种子是内部状态的初始值，之后由 `next` 方法维护。调用 `new Random(seed)` 等价于先 `new Random()` 再 `rnd.setSeed(seed)`。
- 两个构造器都不会抛异常。

## 参数

<dl class="api-list">
<dt><code>seed</code></dt>
<dd>初始种子。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**指定种子与 setSeed 等价**

<!-- doctest java/util/Random/RandomJob065.java#constructors-seed -->
```java
Random direct = new Random(7L);
Random viaSetSeed = new Random();
viaSetSeed.setSeed(7L);
System.out.println("new Random(7) 的 nextInt -> " + direct.nextInt());
// => new Random(7) 的 nextInt -> -1156638823
System.out.println("new Random()+setSeed(7) 的 nextInt -> " + viaSetSeed.nextInt());
// => new Random()+setSeed(7) 的 nextInt -> -1156638823
System.out.println("两者一致 -> " + (direct.nextInt() == viaSetSeed.nextInt()));
// => 两者一致 -> true
```
<!-- /doctest -->

`new Random(7)` 与 `new Random()` 后立刻 `setSeed(7)` 产生完全相同的序列，可用于需要复现结果的场景。

**无参构造器**

<!-- doctest java/util/Random/RandomJob065.java#constructors-no-arg -->
```java
Random noArg = new Random();
int bounded = noArg.nextInt(10);
System.out.println("无参构造后 nextInt(10) 落在 [0, 10) -> " + (bounded >= 0 && bounded < 10));
// => 无参构造后 nextInt(10) 落在 [0, 10) -> true
System.out.println("无参构造的 nextInt(1) 恒为 0 -> " + new Random().nextInt(1));
// => 无参构造的 nextInt(1) 恒为 0 -> 0
```
<!-- /doctest -->

无参构造器每次用不同的种子，所以具体数值不可预期；但范围的约定仍然成立，例如 `nextInt(1)` 恒为 `0`。

## 版本兼容性

{{Compat java.util.Random#Random, java.util.Random#Random-long}}

## 参见

- {{Jref java.util.Random#setSeed}} —— 重新设置种子，使生成器回到初始状态
- {{Jref java.util.Random#nextInt}} —— 用这个生成器产生随机整数
- [`Random`](../index.md) —— 这个类型的全部成员
