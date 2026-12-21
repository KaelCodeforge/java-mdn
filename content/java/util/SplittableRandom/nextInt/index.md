---
title: nextInt()
compat: java.util.SplittableRandom#nextInt
---

# nextInt()

```java
public int nextInt()
public int nextInt(int bound)
public int nextInt(int origin, int bound)
```

## 描述

`SplittableRandom` 的 **`nextInt()`** 返回一个伪随机的 `int` 值：无参形式可以是任意 `int`，单参数形式在 `[0, bound)` 内，双参数形式在 `[origin, bound)` 内。

## 参数

<dl class="api-list">
<dt><code>bound</code></dt>
<dd>上界（不包含），必须为正数（对于双参数重载，是与 <code>origin</code> 一起给出的上界）。</dd>
<dt><code>origin</code></dt>
<dd>返回值的下界（包含），是可能返回的最小值。</dd>
</dl>

## 返回值

- `nextInt()`：返回一个伪随机的 `int` 值，覆盖整个 `int` 取值范围。
- `nextInt(int bound)`：返回一个介于 `0`（包含）与 `bound`（不包含）之间的伪随机 `int` 值。
- `nextInt(int origin, int bound)`：返回一个介于 `origin`（包含）与 `bound`（不包含）之间的伪随机 `int` 值。

下界包含在内，上界永远取不到。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `bound` 不大于 0，单参数重载 | `IllegalArgumentException` |
| `origin` 大于或等于 `bound`，双参数重载 | `IllegalArgumentException` |

## 示例

**三种重载各取一个值**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#nextInt-basic -->
```java
SplittableRandom rngNextInt = new SplittableRandom(42L);
System.out.println("nextInt() -> " + rngNextInt.nextInt());
// => nextInt() -> -491277234
System.out.println("nextInt(100) -> " + rngNextInt.nextInt(100));
// => nextInt(100) -> 56
System.out.println("nextInt(10, 20) -> " + rngNextInt.nextInt(10, 20));
// => nextInt(10, 20) -> 11
```
<!-- /doctest -->

**非法边界抛 IllegalArgumentException**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#nextInt-invalid -->
```java
try {
    new SplittableRandom(42L).nextInt(0);
} catch (IllegalArgumentException e) {
    System.out.println("nextInt(0) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => nextInt(0) 抛 -> IllegalArgumentException，消息: bound must be positive
}
try {
    new SplittableRandom(42L).nextInt(5, 5);
} catch (IllegalArgumentException e) {
    System.out.println("nextInt(5, 5) 抛 -> " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => nextInt(5, 5) 抛 -> IllegalArgumentException，消息: bound must be greater than origin
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.SplittableRandom#nextInt, java.util.SplittableRandom#nextInt-int, java.util.SplittableRandom#nextInt-int-int}}

## 参见

- {{Jref java.util.SplittableRandom#ints}} ：批量生成 `int` 值流
- {{Jref java.util.SplittableRandom#nextLong}} ：取伪随机 `long` 值
- {{Jref java.util.SplittableRandom#nextDouble}} ：取 `[0.0, 1.0)` 内的伪随机 `double`
- [`SplittableRandom`](../index.md) ：这个类型的全部成员
