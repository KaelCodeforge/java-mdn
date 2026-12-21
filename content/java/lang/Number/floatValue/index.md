---
title: floatValue()
compat: java.lang.Number#floatValue
---

# floatValue()

```java
public abstract float floatValue()
```

## 描述

`Number` 的 **`floatValue()`** 返回此数值转换为 `float` 后的值，转换过程可能涉及舍入。

这是抽象方法，每个具体的 `Number` 子类都要实现它。`float` 只有 24 位有效尾数，把 `double` 或较大的整数转成 `float` 时，超出精度部分会被舍入到最接近的可表示值，因此可能损失精度。需要保真转换时应当改用 [`doubleValue()`](../doubleValue/index.md)。

## 返回值

返回 `float`，即此对象表示的数值转换为 `float` 类型后的结果。对平台数值类来说，转换类似于向 `float` 的窄化基本类型转换，可能丢失精度：

| 原值 | `floatValue()` |
|---|---|
| `Double.valueOf(3.141592653589793)` | `3.1415927` |
| `Double.valueOf(2.5)` | `2.5`（二进制可精确表示） |
| `Integer.valueOf(16777217)` | `1.6777216E7`（2<sup>24</sup>+1 被舍入为 2<sup>24</sup>） |

## 示例

**双精度与整数转为单精度**

<!-- doctest java/lang/Number/NumberJob080.java#floatValue-basic -->
```java
Number d = Double.valueOf(3.141592653589793);
System.out.println("pi.floatValue() = " + d.floatValue());
// => pi.floatValue() = 3.1415927
Number twoHalf = Double.valueOf(2.5);
System.out.println("Double(2.5).floatValue() = " + twoHalf.floatValue());
// => Double(2.5).floatValue() = 2.5
Number above = Integer.valueOf(16777217);
System.out.println("Integer(16777217).floatValue() = " + above.floatValue());
// => Integer(16777217).floatValue() = 1.6777216E7
System.out.println("Truncating(1.25).floatValue() = " + new Truncating(1.25).floatValue());
// => Truncating(1.25).floatValue() = 1.25
```
<!-- /doctest -->

数学常量 π 从 `double` 转成 `float` 后打印为 `3.1415927`；`2.5` 是二进制精确值，转换不丢信息；`16777217` 超过 `float` 的 24 位尾数精度，被舍入回 2<sup>24</sup> 即 `1.6777216E7`。

## 版本兼容性

{{Compat java.lang.Number#floatValue}}

## 参见

- {{Jref java.lang.Number#doubleValue}} —— 双精度转换，精度更高
- {{Jref java.lang.Number#intValue}} —— 转换为 32 位整数
- [`Number`](../index.md) —— 这个类型的全部成员
