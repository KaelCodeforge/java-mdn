---
title: nanoTime()
compat: java.lang.System#nanoTime
---

# nanoTime()

```java
public static long nanoTime()
```

## 描述

`System` 的 **`nanoTime()`** 返回当前正在运行的 Java 虚拟机高分辨率时间源的当前值，单位为纳秒。

这个方法**只能用于测量流逝的时间**，与任何其他系统时间或墙上时间（wall-clock time）概念无关。返回值表示从某个固定但任意的起点（origin）起经过的纳秒数；这个起点甚至可能在将来，因此返回值可能为负数。在同一个 Java 虚拟机实例内，这个方法的所有调用都使用同一个起点；其他虚拟机实例很可能使用不同的起点。

它提供纳秒级的精度，但不保证纳秒级的分辨率（即数值变化的频率）；除了分辨率至少与 `currentTimeMillis` 一样好之外，不作其他保证。连续两次调用之间若跨越约 292 年（2<sup>63</sup> 纳秒），由于数值溢出，差值将无法正确计算流逝时间。

只有对**同一个虚拟机实例内**取得的两个值求差时，这些值才有意义。例如测量一段代码的耗时：

```java
long startTime = System.nanoTime();
// ... 被测量的代码 ...
long estimatedTime = System.nanoTime() - startTime;
```

要比较两个 `nanoTime` 值的先后，应使用 `t1 - t0 < 0`，而不是 `t1 < t0`，因为可能存在数值溢出。

## 返回值

返回 `long`：当前虚拟机高分辨率时间源的当前值（纳秒）。该值本身没有日历含义，只能与同一虚拟机内取得的另一个值相减来得到流逝时间；相差超过约 292 年时差值会溢出。

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#nanoTime-basic -->
```java
long start = System.nanoTime();
long sumValue = 0;
for (int i = 0; i < 100000; i++) {
    sumValue += i;
}
long elapsed = System.nanoTime() - start;
System.out.println("计算校验 -> " + (sumValue == 4999950000L));
// => 计算校验 -> true
System.out.println("测量到的耗时非负 -> " + (elapsed >= 0));
// => 测量到的耗时非负 -> true
long t0 = System.nanoTime();
long t1 = System.nanoTime();
System.out.println("后一次减前一次非负 -> " + (t1 - t0 >= 0));
// => 后一次减前一次非负 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#nanoTime}}

## 参见

- {{Jref java.lang.System#currentTimeMillis}}：以毫秒为单位的墙上时间
- {{Jref java.lang.System#lineSeparator}}：另一个与系统环境相关的字符串查询
- [`System`](../index.md)：这个类型的全部成员
