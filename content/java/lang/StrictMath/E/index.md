---
title: E
compat: java.lang.StrictMath#E
---

# E

```java
public static final double E
```

## 描述

`StrictMath.E` 是自然对数的底数 *e*（约 2.718281828）最接近的 `double` 常量。

## 字段值

`double` 常量，值为 `2.718281828459045`。它标记为 `static final`，是 `StrictMath` 类本身提供的数学常数，和 {{Jref java.lang.StrictMath#PI}} 一样可以当编译期常量使用。自然指数 {{Jref java.lang.StrictMath#exp}} 与自然对数 {{Jref java.lang.StrictMath#log}} 都以它为底：`log(E)` 精确等于 `1.0`。

## 示例

**读取常量并验证它与 log 的关系**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#E-value -->
```java
System.out.println("StrictMath.E -> " + StrictMath.E);
// => StrictMath.E -> 2.718281828459045
System.out.println("StrictMath.log(StrictMath.E) -> " + StrictMath.log(StrictMath.E));
// => StrictMath.log(StrictMath.E) -> 1.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#E}}

## 参见

- {{Jref java.lang.StrictMath#PI}} —— 圆周率常量
- {{Jref java.lang.StrictMath#exp}} —— 计算 e 的幂
- {{Jref java.lang.StrictMath#log}} —— 以 e 为底的自然对数
- [`StrictMath`](../index.md) —— 这个类型的全部成员
