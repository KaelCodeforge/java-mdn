---
title: nextInt()
compat: java.util.Random#nextInt
---

# nextInt()

```java
public int nextInt()
public int nextInt(int bound)
```

## 描述

`Random` 的 **`nextInt`** 返回伪随机整数：无参重载返回整个 `int` 范围内的值，带 `bound` 的重载返回 `[0, bound)` 内的值。

- `nextInt()` 的一般约定是：伪随机产生并返回一个 `int` 值，全部 2³² 个 `int` 值以（近似）相等的概率产生。类 `Random` 的实现等价于 `next(32)`。
- `nextInt(int bound)` 的一般约定是：伪随机产生并返回指定范围 `[0, bound)` 内的一个 `int` 值，`bound` 个可能的 `int` 值以（近似）相等的概率产生。实现会拒绝会造成分布不均的候选值；当 `bound` 是 2 的幂时，直接取底层随机数的高位，以获得更好的低比特质量。
- `bound` 必须为正数，否则抛 `IllegalArgumentException`，消息为 `bound must be positive`。

## 参数

<dl class="api-list">
<dt><code>bound</code></dt>
<dd>上界（不包含），必须为正数。</dd>
</dl>

## 返回值

- `nextInt()` 返回该随机数生成器序列中下一个伪随机、均匀分布的 `int` 值，在整个 `int` 范围内近似均匀。
- `nextInt(int bound)` 返回 `[0, bound)` 内的下一个伪随机、均匀分布的 `int` 值；`bound` 为 `1` 时恒返回 `0`。

## 异常

| 情况 | 抛出的异常 | 消息 |
|---|---|---|
| `bound` 不为正数（`<= 0`） | `IllegalArgumentException` | `bound must be positive` |

## 示例

**全范围随机整数**

<!-- doctest java/util/Random/RandomJob065.java#nextInt-basic -->
```java
Random intsRng = new Random(42L);
System.out.println("nextInt() -> " + intsRng.nextInt());
// => nextInt() -> -1170105035
System.out.println("nextInt() -> " + intsRng.nextInt());
// => nextInt() -> 234785527
System.out.println("nextInt(1) 永远为 0 -> " + intsRng.nextInt(1));
// => nextInt(1) 永远为 0 -> 0
```
<!-- /doctest -->

**指定上界**

<!-- doctest java/util/Random/RandomJob065.java#nextInt-bound -->
```java
Random boundRng = new Random(42L);
StringBuilder bounds = new StringBuilder();
for (int i = 0; i < 5; i++) {
    if (i > 0) bounds.append(", ");
    bounds.append(boundRng.nextInt(10));
}
System.out.println("nextInt(10) 五次 -> " + bounds);
// => nextInt(10) 五次 -> 0, 3, 8, 4, 0
boolean allInRange = true;
for (int i = 0; i < 20; i++) {
    int v = boundRng.nextInt(16);
    if (v < 0 || v >= 16) allInRange = false;
}
System.out.println("nextInt(16) 全落在 [0, 16) -> " + allInRange);
// => nextInt(16) 全落在 [0, 16) -> true
```
<!-- /doctest -->

`nextInt(bound)` 的结果恒在 `[0, bound)` 内。

**非法上界**

<!-- doctest java/util/Random/RandomJob065.java#nextInt-invalid -->
```java
try {
    new Random(42L).nextInt(0);
} catch (IllegalArgumentException e) {
    System.out.println("bound=0 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => bound=0 抛: IllegalArgumentException，消息 bound must be positive
}
try {
    new Random(42L).nextInt(-5);
} catch (IllegalArgumentException e) {
    System.out.println("bound=-5 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => bound=-5 抛: IllegalArgumentException，消息 bound must be positive
}
```
<!-- /doctest -->

`bound` 为 `0` 或负数都会抛 `IllegalArgumentException`。

## 版本兼容性

{{Compat java.util.Random#nextInt, java.util.Random#nextInt-int}}

## 参见

- {{Jref java.util.Random#nextLong}} —— 生成随机 `long`
- [`Random`](../index.md) —— 这个类型的全部成员
- {{Jref java.util.Random#ints}} —— 批量生成随机 `int` 流
