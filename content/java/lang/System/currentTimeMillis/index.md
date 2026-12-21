---
title: currentTimeMillis()
compat: java.lang.System#currentTimeMillis
---

# currentTimeMillis()

```java
public static long currentTimeMillis()
```

## 描述

`System` 的 **`currentTimeMillis()`** 返回当前时间与 1970 年 1 月 1 日 00:00:00 UTC 之间的差值，单位为毫秒（即通常所说的 Unix 时间戳）。

返回值的单位虽然是毫秒，但精度取决于底层操作系统，可能比毫秒粗得多（例如不少操作系统以数十毫秒为单位计量时间）。它反映的是系统时钟（墙上时间），受时钟校准、时区设置调整等影响，不保证单调递增；如果要测量某段代码的耗时，应使用 {{Jref java.lang.System#nanoTime}}。

## 返回值

返回 `long`：当前时间距 1970-01-01 00:00:00 UTC 的毫秒数。

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#currentTimeMillis-basic -->
```java
long before = System.currentTimeMillis();
long sum = 0;
for (int i = 0; i < 100000; i++) {
    sum += i;
}
long after = System.currentTimeMillis();
System.out.println("时间戳为正数 -> " + (before > 0));
// => 时间戳为正数 -> true
System.out.println("后一次调用不早于前一次 -> " + (after >= before));
// => 后一次调用不早于前一次 -> true
System.out.println("计算校验 -> " + (sum == 4999950000L));
// => 计算校验 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#currentTimeMillis}}

## 参见

- {{Jref java.lang.System#nanoTime}}：高分辨率、仅用于测量耗时的时间源
- {{Jref java.util.Date#Date}}：基于该时间点的日期类
- [`System`](../index.md)：这个类型的全部成员
