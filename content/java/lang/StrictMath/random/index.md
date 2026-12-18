---
title: random()
compat: java.lang.StrictMath#random
---

# random()

```java
public static double random()
```

## 描述

`StrictMath` 的 **`random()`** 返回一个带正号、大于等于 `0.0` 且小于 `1.0` 的伪随机 `double` 值。

返回值在该区间内近似均匀分布。第一次调用时会新建一个单一的伪随机数生成器，效果等同于 `new java.util.Random()`；此后所有对 `random()` 的调用都使用这个生成器，其他地方不会用到它。方法本身是正确的同步的，多线程可以安全调用；但如果很多线程都以很高的频率生成随机数，为每个线程准备自己的生成器（如 `ThreadLocalRandom` 或各自的 `Random` 实例）可以减少竞争。

## 返回值

返回一个伪随机 `double`，范围是 `[0.0, 1.0)`：一定大于等于 `0.0`，一定小于 `1.0`，并且带正号。具体数值由内部共享的生成器决定，每次调用都可能不同。

## 示例

**取值范围**

<!-- doctest java/lang/StrictMath/StrictMathRandomDemo.java#random-range -->
```java
int count = 1000;
int inRange = 0;
for (int i = 0; i < count; i++) {
    double v = StrictMath.random();
    if (v >= 0.0 && v < 1.0) {
        inRange++;
    }
}
System.out.println("1000 次全部落在 [0.0, 1.0) -> " + (inRange == count));
// => 1000 次全部落在 [0.0, 1.0) -> true
```
<!-- /doctest -->

**映射到整数区间**

<!-- doctest java/lang/StrictMath/StrictMathRandomDemo.java#random-mapping -->
```java
int draws = 100;
boolean allBucketsValid = true;
for (int i = 0; i < draws; i++) {
    int roll = (int) (StrictMath.random() * 6) + 1;
    if (roll < 1 || roll > 6) {
        allBucketsValid = false;
    }
}
System.out.println("映射到 1 到 6 的骰子点数后都在合法范围内 -> " + allBucketsValid);
// => 映射到 1 到 6 的骰子点数后都在合法范围内 -> true
System.out.println("StrictMath.random() 的返回值永不为负 -> " + (StrictMath.random() >= 0.0));
// => StrictMath.random() 的返回值永不为负 -> true
System.out.println("StrictMath.random() 的返回值永不为 1.0 -> " + (StrictMath.random() < 1.0));
// => StrictMath.random() 的返回值永不为 1.0 -> true
```
<!-- /doctest -->

因为返回值严格小于 `1.0`，`1.0` 永远是开区间上界，乘以整数宽度后取整不会越界。

## 版本兼容性

{{Compat java.lang.StrictMath#random}}

## 参见

- {{Jref java.lang.StrictMath#round-double}} —— 把浮点数舍入到最近的整数
- {{Jref java.lang.StrictMath#rint}} —— 按银行家舍入法取整
- [`StrictMath`](../index.md) —— 这个类型的全部成员
