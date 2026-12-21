---
title: SplittableRandom(...)
compat: java.util.SplittableRandom#constructors
---

# SplittableRandom(...)

```java
public SplittableRandom()
public SplittableRandom(long seed)
```

## 描述

`SplittableRandom` 有两个构造器：无参构造器创建一个**与当前程序中其他实例的序列很可能统计独立**的生成器，并可能在多次程序运行之间变化；`SplittableRandom(long seed)` 使用指定的初始种子，相同种子在同一程序中生成完全相同的序列。

- 无参构造器：新实例很可能生成与当前程序中任何其他实例统计独立的序列，并且通常会随程序调用而变化；内部相当于从一个公共的默认生成器拆分出来。
- `SplittableRandom(long seed)`：使用指定的初始种子；**在同一个程序中，用相同种子创建的实例会生成完全相同的值序列**，因此它适合需要可复现结果的场景。

## 参数

<dl class="api-list">
<dt><code>seed</code></dt>
<dd>初始种子。只有 <code>SplittableRandom(long seed)</code> 重载接收这个参数。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**指定种子：相同种子、相同序列**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#constructors-seed -->
```java
SplittableRandom a = new SplittableRandom(42L);
SplittableRandom b = new SplittableRandom(42L);
System.out.println("a.nextInt() -> " + a.nextInt());
// => a.nextInt() -> -491277234
System.out.println("b.nextInt() -> " + b.nextInt());
// => b.nextInt() -> -491277234
System.out.println("同种子序列相同 -> " + (a.nextInt() == b.nextInt()));
// => 同种子序列相同 -> true
SplittableRandom c = new SplittableRandom(43L);
System.out.println("换一个种子首值不同 -> " + (new SplittableRandom(42L).nextInt() != c.nextInt()));
// => 换一个种子首值不同 -> true
```
<!-- /doctest -->

**无参构造：每次新建的生成器都能正常产生范围内的值**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#constructors-noarg -->
```java
SplittableRandom rngNoArg = new SplittableRandom();
boolean inRangeNoArg = true;
for (int i = 0; i < 20; i++) {
    int v = rngNoArg.nextInt(100);
    if (v < 0 || v >= 100) inRangeNoArg = false;
}
System.out.println("无参构造的 nextInt(100) 全落在 [0, 100) -> " + inRangeNoArg);
// => 无参构造的 nextInt(100) 全落在 [0, 100) -> true
SplittableRandom otherNoArg = new SplittableRandom();
int otherValue = otherNoArg.nextInt(100);
System.out.println("另一个无参实例也落在 [0, 100) -> " + (otherValue >= 0 && otherValue < 100));
// => 另一个无参实例也落在 [0, 100) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SplittableRandom#SplittableRandom, java.util.SplittableRandom#SplittableRandom-long}}

## 参见

- {{Jref java.util.SplittableRandom#split}} ：从现有生成器派生出不共享状态的新实例
- {{Jref java.util.SplittableRandom#nextInt}} ：创建后最常用的取值方法
- [`SplittableRandom`](../index.md) ：这个类型的全部成员
