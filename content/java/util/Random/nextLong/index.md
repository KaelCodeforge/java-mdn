---
title: nextLong()
compat: java.util.Random#nextLong
---

# nextLong()

```java
public long nextLong()
```

## 描述

`Random` 的 **`nextLong`** 返回下一个伪随机、均匀分布的 `long` 值。

`nextLong` 的一般约定是：伪随机产生并返回一个 `long` 值。类 `Random` 的实现等价于：

```
((long)next(32) << 32) + next(32)
```

因为 `Random` 类使用的种子只有 48 位，这个算法不会返回所有可能的 `long` 值。

## 返回值

返回该随机数生成器序列中下一个伪随机、均匀分布的 `long` 值。

## 示例

**生成随机 `long`**

<!-- doctest java/util/Random/RandomJob065.java#nextLong-basic -->
```java
Random longRng = new Random(42L);
System.out.println("nextLong() -> " + longRng.nextLong());
// => nextLong() -> -5025562857975149833
System.out.println("nextLong() -> " + longRng.nextLong());
// => nextLong() -> -5843495416241995736
```
<!-- /doctest -->

固定种子后每次得到的 `long` 都可复现。

## 版本兼容性

{{Compat java.util.Random#nextLong}}

## 参见

- {{Jref java.util.Random#nextInt}} —— 生成随机 `int`
- {{Jref java.util.Random#longs}} —— 批量生成随机 `long` 流
- [`Random`](../index.md) —— 这个类型的全部成员
