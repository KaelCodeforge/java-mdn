---
title: E
compat: java.lang.Math#E
---

# E

```java
public static final double E
```

## 描述

`E` 是自然对数的底数 e 的 `double` 常量，表示最接近 e 的那个 `double` 值。

## 字段值

类型 `double`，值为 `2.718281828459045`，是 `public static final` 常量，通过 `Math.E` 访问。它经常和 {{Jref java.lang.Math#exp}}、{{Jref java.lang.Math#log}} 一起使用：`Math.log(Math.E)` 是 `1.0`，`Math.exp(1)` 与 `Math.E` 相等。

## 示例

**使用 E 求自然对数和幂**

<!-- doctest java/lang/Math/MathJob015.java#E-basic -->
```java
{
    System.out.println("Math.E -> " + Math.E);
// => Math.E -> 2.718281828459045
    System.out.println("exp(1) 与 E 相等 -> " + (Math.exp(1) == Math.E));
// => exp(1) 与 E 相等 -> true
    System.out.println("log(E) -> " + Math.log(Math.E));
// => log(E) -> 1.0
    System.out.println("E 约等于 2.718281828 -> " + (Math.abs(Math.E - 2.718281828459045) < 1e-15));
// => E 约等于 2.718281828 -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#E}}

## 参见

- {{Jref java.lang.Math#PI}} —— 圆周率常量
- {{Jref java.lang.Math#exp}} —— 计算 e 的幂
- {{Jref java.lang.Math#log}} —— 自然对数
- [`Math`](../index.md) —— 这个类型的全部成员
