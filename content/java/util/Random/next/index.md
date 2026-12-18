---
title: next()
compat: java.util.Random#next
---

# next()

```java
protected int next(int bits)
```

## 描述

`Random` 的 **`next`** 是受保护的底层方法，生成下一个伪随机数；其他所有 `nextXxx` 方法都建立在它之上，子类应当重写它。

`next` 的一般约定是：返回一个 `int` 值，如果参数 `bits` 在 1 到 32（含）之间，那么返回值中这么多低位是（近似）相互独立、且各自（近似）以相等概率取 `0` 或 `1` 的位。类 `Random` 对 `next` 的实现是原子地把种子更新为：

```
(seed * 0x5DEECE66DL + 0xBL) & ((1L << 48) - 1)
```

然后返回：

```
(int)(seed >>> (48 - bits))
```

这是一个线性同余伪随机数生成器，由 D. H. Lehmer 定义，Donald E. Knuth 在《The Art of Computer Programming》第 3 卷《Seminumerical Algorithms》3.2.1 节中有描述。

## 参数

<dl class="api-list">
<dt><code>bits</code></dt>
<dd>要生成的随机位数，有效范围是 1 到 32。</dd>
</dl>

## 返回值

返回该随机数生成器序列中的下一个伪随机值，类型为 `int`：其低 `bits` 位是（近似）独立且均匀随机的位。当 `bits` 为 32 时，结果与 `nextInt()` 相同。

## 示例

**在子类中调用受保护方法**

<!-- doctest java/util/Random/RandomJob065.java#next-basic -->
```java
ExposedRandom exposed = new ExposedRandom(123456789L);
System.out.println("next(1) -> " + exposed.nextBits(1));
// => next(1) -> 1
System.out.println("next(4) -> " + exposed.nextBits(4));
// => next(4) -> 12
System.out.println("next(31) -> " + exposed.nextBits(31));
// => next(31) -> 981296483
ExposedRandom compareExposed = new ExposedRandom(123456789L);
Random compareRef = new Random(123456789L);
System.out.println("next(32) 与 nextInt() 一致 -> " + (compareExposed.nextBits(32) == compareRef.nextInt()));
// => next(32) 与 nextInt() 一致 -> true
```
<!-- /doctest -->

示例用一个子类把 `next(bits)` 暴露出来：`next(32)` 与同一初始种子下 `nextInt()` 的首个结果一致，`next(bits)` 产生对应位数的随机值。

## 版本兼容性

{{Compat java.util.Random#next}}

## 参见

- {{Jref java.util.Random#nextInt}} —— 基于 `next(32)` 的随机整数
- {{Jref java.util.Random#setSeed}} —— 设置种子，决定 `next` 产生的序列
- [`Random`](../index.md) —— 这个类型的全部成员
