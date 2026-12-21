---
title: PI
compat: java.lang.Math#PI
---

# PI

```java
public static final double PI
```

## 描述

`PI` 是圆周率 π 的 `double` 常量，表示最接近 π 的那个 `double` 值，即圆周长与直径之比。

## 字段值

类型 `double`，值为 `3.141592653589793`，是 `public static final` 常量，通过 `Math.PI` 访问。三角函数的参数以弧度为单位，`PI / 2` 是直角（90 度），`PI` 是平角（180 度）。

## 示例

**使用 PI 计算角度**

<!-- doctest java/lang/Math/MathJob015.java#PI-basic -->
```java
{
    System.out.println("Math.PI -> " + Math.PI);
// => Math.PI -> 3.141592653589793
    System.out.println("cos(PI) -> " + Math.cos(Math.PI));
// => cos(PI) -> -1.0
    System.out.println("约等于 3.141592653589793 -> " + (Math.abs(Math.PI - 3.141592653589793) < 1e-15));
// => 约等于 3.141592653589793 -> true
    System.out.println("PI / 2 约等于 1.570796 -> " + fmt(Math.PI / 2));
// => PI / 2 约等于 1.570796 -> 1.570796
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#PI}}

## 参见

- {{Jref java.lang.Math#E}} —— 自然对数的底数
- {{Jref java.lang.Math#cos}} —— 余弦函数（弧度）
- {{Jref java.lang.Math#toRadians}} —— 角度转弧度
- [`Math`](../index.md) —— 这个类型的全部成员
