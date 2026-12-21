---
title: random()
compat: java.lang.Math#random
---

# random()

```java
public static double random()
```

## 描述

`Math` 的 **`random`** 返回一个带正号、大于等于 `0.0` 且小于 `1.0` 的伪随机 `double`，返回值在该区间内近似均匀分布。

第一次调用时会创建一个单一的伪随机数生成器，效果等同于 `new java.util.Random()`；此后所有对 `Math.random()` 的调用都共用它，不会用在别处。这个方法已正确同步，可以在多个线程里使用；但如果很多线程需要高速大量地生成随机数，让每个线程持有自己的生成器可以减少竞争（例如使用 `ThreadLocalRandom` 或各自持有 `Random` 实例）。

要得到 `[0, n)` 的整数，常用写法是 `(int) (Math.random() * n)`；要得到 `[1, n]` 则再加 1，例如掷六面骰子 `(int) (Math.random() * 6) + 1`。需要可复现的序列或对分布质量有要求时，直接用 `java.util.Random` 或 `java.util.concurrent.ThreadLocalRandom`，可以自己控制种子和算法。

## 返回值

返回大于等于 `0.0` 且小于 `1.0` 的伪随机 `double`。区间是左闭右开：结果可能是 `0.0`，但一定不会等于 `1.0`，也不会是 `NaN`，符号位恒为 0。

## 示例

**返回值的范围**

<!-- doctest java/lang/Math/MathRandomDemo.java#random-range -->
```java
int count = 1000;
boolean inRange = true;
double min = Double.POSITIVE_INFINITY;
double max = Double.NEGATIVE_INFINITY;
int negativeSign = 0;
for (int i = 0; i < count; i++) {
    double value = Math.random();
    if (!(value >= 0.0 && value < 1.0)) {
        inRange = false;
    }
    if (Double.doubleToRawLongBits(value) < 0) {
        negativeSign++;
    }
    if (value < min) {
        min = value;
    }
    if (value > max) {
        max = value;
    }
}
System.out.println(count + " 次 Math.random() 都在 [0.0, 1.0) 内 -> " + inRange);
// => 1000 次 Math.random() 都在 [0.0, 1.0) 内 -> true
System.out.println("最小的一次 >= 0.0 -> " + (min >= 0.0) + "，最大的一次 < 1.0 -> " + (max < 1.0));
// => 最小的一次 >= 0.0 -> true，最大的一次 < 1.0 -> true
System.out.println("符号位为负的次数 -> " + negativeSign);
// => 符号位为负的次数 -> 0
```
<!-- /doctest -->

一千次调用全部落在 `[0.0, 1.0)` 内，且符号位为负的次数为 0。

**缩放成骰子点数**

<!-- doctest java/lang/Math/MathRandomDemo.java#random-dice -->
```java
boolean diceOk = true;
int[] hits = new int[6];
for (int i = 0; i < 6000; i++) {
    int die = (int) (Math.random() * 6) + 1;
    if (die < 1 || die > 6) {
        diceOk = false;
    } else {
        hits[die - 1]++;
    }
}
System.out.println("6000 次掷骰子结果都在 1..6 -> " + diceOk);
// => 6000 次掷骰子结果都在 1..6 -> true
System.out.println("每个点数都至少出现过一次 -> " + (hits[0] > 0 && hits[1] > 0 && hits[2] > 0
        && hits[3] > 0 && hits[4] > 0 && hits[5] > 0));
// => 每个点数都至少出现过一次 -> true
```
<!-- /doctest -->

`(int) (Math.random() * 6) + 1` 把 `[0.0, 1.0)` 映射为 1 到 6 的整数；六千次结果都合法，每个点数都出现过。

## 版本兼容性

{{Compat java.lang.Math#random}}

## 参见

- {{Jref java.util.Random#nextDouble}} —— 可传入种子的独立随机数生成器
- {{Jref java.lang.Math#round}} —— 把随机小数取整的常用搭档
- [`Math`](../index.md) —— 这个类型的全部成员
