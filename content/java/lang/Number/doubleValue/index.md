---
title: doubleValue()
compat: java.lang.Number#doubleValue
---

# doubleValue()

```java
public abstract double doubleValue()
```

## 描述

`Number` 的 **`doubleValue()`** 返回此数值转换为 `double` 后的值，转换过程可能涉及舍入。

这是抽象方法，每个具体的 `Number` 子类都要实现它，说明自己的数值如何转成 `double`。整数类型转 `double` 通常是宽化：`int` 与 `long` 的值未必都能被 `double` 精确表示（`double` 只有 53 位有效尾数），超出精确范围的大整数会舍入；`float` 转 `double` 会把 `float` 的二进制值原样保留为 `double`，所以 `1.1f` 转出来带有一串尾数，而不是十进制意义上的 `1.1`。

## 返回值

返回 `double`，即此对象表示的数值转换为 `double` 类型后的结果。对平台数值类来说，这与把数值宽化为 `double` 的效果一致，可能丢失精度：

| 原值 | `doubleValue()` |
|---|---|
| `Integer.valueOf(42)` | `42.0` |
| `Float.valueOf(1.1f)` | `1.100000023841858` |
| `Long.valueOf(9007199254740993L)` | `9.007199254740992E15`（2<sup>53</sup>+1 被舍入） |

## 示例

**整数、单精度与大整数的转换**

<!-- doctest java/lang/Number/NumberJob080.java#doubleValue-basic -->
```java
Number i = Integer.valueOf(42);
System.out.println("Integer(42).doubleValue() = " + i.doubleValue());
// => Integer(42).doubleValue() = 42.0
Number f = Float.valueOf(1.1f);
System.out.println("Float(1.1f).doubleValue() = " + f.doubleValue());
// => Float(1.1f).doubleValue() = 1.100000023841858
Number big = Long.valueOf(9007199254740993L);
System.out.println("Long(9007199254740993).doubleValue() = " + big.doubleValue());
// => Long(9007199254740993).doubleValue() = 9.007199254740992E15
System.out.println("Truncating(9.9).doubleValue() = " + new Truncating(9.9).doubleValue());
// => Truncating(9.9).doubleValue() = 9.9
```
<!-- /doctest -->

`Integer` 转 `double` 得到 `42.0`；`Float(1.1f)` 保留的是 `float` 的精确二进制值，所以打印出 `1.100000023841858`；超出 2<sup>53</sup> 的 `long` 值在转换时发生舍入。

## 版本兼容性

{{Compat java.lang.Number#doubleValue}}

## 参见

- {{Jref java.lang.Number#floatValue}} —— 转换为单精度 `float`
- {{Jref java.lang.Number#longValue}} —— 转换为 64 位整数
- [`Number`](../index.md) —— 这个类型的全部成员
