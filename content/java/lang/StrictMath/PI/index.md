---
title: PI
compat: java.lang.StrictMath#PI
---

# PI

```java
public static final double PI
```

## 描述

`StrictMath.PI` 是圆周率 *π*（圆周长与直径之比，约 3.1415926535）最接近的 `double` 常量。

## 字段值

`double` 常量，值为 `3.141592653589793`。标记为 `static final`，属于 `StrictMath` 类本身。它与 {{Jref java.lang.StrictMath#E}} 一起构成角度换算（{{Jref java.lang.StrictMath#toDegrees}}、{{Jref java.lang.StrictMath#toRadians}}）和三角函数计算的常用基准。

## 示例

**读取常量并换算成角度**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#PI-value -->
```java
System.out.println("StrictMath.PI -> " + StrictMath.PI);
// => StrictMath.PI -> 3.141592653589793
System.out.println("StrictMath.toDegrees(StrictMath.PI) -> " + StrictMath.toDegrees(StrictMath.PI));
// => StrictMath.toDegrees(StrictMath.PI) -> 180.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#PI}}

## 参见

- {{Jref java.lang.StrictMath#E}} —— 自然对数底数常量
- {{Jref java.lang.StrictMath#toDegrees}} —— 弧度转角度
- {{Jref java.lang.StrictMath#toRadians}} —— 角度转弧度
- [`StrictMath`](../index.md) —— 这个类型的全部成员
