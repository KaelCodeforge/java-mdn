---
title: nextBoolean()
compat: java.util.SplittableRandom#nextBoolean
---

# nextBoolean()

```java
public boolean nextBoolean()
```

## 描述

`SplittableRandom` 的 **`nextBoolean()`** 返回一个伪随机的 `boolean` 值。

## 返回值

返回一个伪随机的 `boolean` 值，可能是 `true` 也可能是 `false`。每次调用都会推进本生成器的内部状态，因此连续调用得到的结果取决于此前的取值序列。

## 示例

**固定种子下的连续结果**

<!-- doctest java/util/SplittableRandom/SplittableRandomJob077.java#nextBoolean-basic -->
```java
SplittableRandom rngBool = new SplittableRandom(42L);
StringBuilder boolSeq = new StringBuilder();
for (int i = 0; i < 8; i++) {
    if (i > 0) boolSeq.append(", ");
    boolSeq.append(rngBool.nextBoolean());
}
System.out.println("nextBoolean() 八次 -> " + boolSeq);
// => nextBoolean() 八次 -> true, false, true, true, true, true, false, true
```
<!-- /doctest -->

使用相同种子创建的两个生成器会得到完全相同的 `boolean` 序列；需要可复现时显式传入种子。

## 版本兼容性

{{Compat java.util.SplittableRandom#nextBoolean}}

## 参见

- {{Jref java.util.SplittableRandom#nextInt}} ：取伪随机 `int` 值
- {{Jref java.util.SplittableRandom#nextDouble}} ：取 `[0.0, 1.0)` 内的伪随机 `double`
- [`SplittableRandom`](../index.md) ：这个类型的全部成员
