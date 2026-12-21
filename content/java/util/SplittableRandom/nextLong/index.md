---
title: nextLong()
compat: java.util.SplittableRandom#nextLong
---

# nextLong()

```java
public long nextLong()
public long nextLong(long bound)
public long nextLong(long origin, long bound)
```

## 描述

`SplittableRandom` 的 **`nextLong()`** 返回一个伪随机的 `long` 值：无参形式可以是任意 `long`，单参数形式在 `[0, bound)` 内，双参数形式在 `[origin, bound)` 内。

## 参数

<dl class="api-list">
<dt><code>bound</code></dt>
<dd>上界（不包含），必须为正数（对于双参数重载，是与 <code>origin</code> 一起给出的上界）。</dd>
<dt><code>origin</code></dt>
<dd>返回值的下界（包含），是可能返回的最小值。</dd>
</dl>

## 返回值

- `nextLong()`：返回一个伪随机的 `long` 值，覆盖整个 `long` 取值范围。
- `nextLong(long bound)`：返回一个介于 `0`（包含）与 `bound`（不包含）之间的伪随机 `long` 值。
- `nextLong(long origin, long bound)`：返回一个介于 `origin`（包含）与 `bound`（不包含）之间的伪随机 `long` 值。

下界包含在内，上界永远取不到。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `bound` 不大于 0，单参数重载 | `IllegalArgumentException` |
| `origin` 大于或等于 `bound`，双参数重载 | `IllegalArgumentException` |

## 示例

**三种重载各取一个值**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#nextLong-basic -->
```java
SplittableRandom rngNextLong = new SplittableRandom(42L);
System.out.println("nextLong() -> " + rngNextLong.nextLong());
// => nextLong() -> -4767286540954276203
System.out.println("nextLong(100) -> " + rngNextLong.nextLong(100));
// => nextLong(100) -> 45
System.out.println("nextLong(10, 20) -> " + rngNextLong.nextLong(10, 20));
// => nextLong(10, 20) -> 19
```
<!-- /doctest -->

**非法边界抛 IllegalArgumentException**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#nextLong-invalid -->
```java
try {
    new SplittableRandom(42L).nextLong(-1L);
} catch (IllegalArgumentException e) {
    System.out.println("nextLong(-1) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => nextLong(-1) 抛 -> IllegalArgumentException，消息: bound must be positive
}
try {
    new SplittableRandom(42L).nextLong(5, 5);
} catch (IllegalArgumentException e) {
    System.out.println("nextLong(5, 5) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => nextLong(5, 5) 抛 -> IllegalArgumentException，消息: bound must be greater than origin
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SplittableRandom#nextLong, java.util.SplittableRandom#nextLong-long, java.util.SplittableRandom#nextLong-long-long}}

## 参见

- {{Jref java.util.SplittableRandom#longs}} ：批量生成 `long` 值流
- {{Jref java.util.SplittableRandom#nextInt}} ：取伪随机 `int` 值
- [`SplittableRandom`](../index.md) ：这个类型的全部成员
