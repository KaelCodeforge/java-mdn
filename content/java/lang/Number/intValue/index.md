---
title: intValue()
compat: java.lang.Number#intValue
---

# intValue()

```java
public abstract int intValue()
```

## 描述

`Number` 的 **`intValue()`** 返回此数值转换为 `int` 后的值，转换过程可能涉及舍入或截断。

这是抽象方法，每个具体的 `Number` 子类都必须实现它，由实现决定转换语义。对平台数值类来说，规则通常类似于向 `int` 的窄化基本类型转换：

- 浮点数转 `int` 向零截断：`3.99` 变 `3`，`-3.99` 变 `-3`；
- 超出 `int` 范围的浮点数按强转规则饱和到 `Integer.MAX_VALUE` 或 `Integer.MIN_VALUE`，`NaN` 转成 `0`；
- `long` 转 `int` 直接截取低 32 位，高位被丢弃，结果可能为负或与输入符号不同。

## 返回值

返回 `int`，即此对象表示的数值转换为 `int` 类型后的结果。

| 原值 | `intValue()` |
|---|---|
| `Integer.valueOf(42)` | `42` |
| `Double.valueOf(3.99)` | `3` |
| `Double.valueOf(-3.99)` | `-3` |
| `Long.valueOf(4294967297L)` | `1`（取低 32 位） |
| `Double.valueOf(1e20)` | `2147483647`（饱和） |
| `Double.valueOf(Double.NaN)` | `0` |

## 示例

**截断、溢出与特殊浮点值**

<!-- doctest java/lang/Number/NumberJob080.java#intValue-basic -->
```java
Number whole = Integer.valueOf(42);
System.out.println("Integer(42).intValue() = " + whole.intValue());
// => Integer(42).intValue() = 42
System.out.println("Double(3.99).intValue() = " + Double.valueOf(3.99).intValue());
// => Double(3.99).intValue() = 3
System.out.println("Double(-3.99).intValue() = " + Double.valueOf(-3.99).intValue());
// => Double(-3.99).intValue() = -3
Number wide = Long.valueOf(4294967297L);
System.out.println("Long(4294967297).intValue() = " + wide.intValue());
// => Long(4294967297).intValue() = 1
System.out.println("Double(1e20).intValue() = " + Double.valueOf(1e20).intValue());
// => Double(1e20).intValue() = 2147483647
System.out.println("Double(NaN).intValue() = " + Double.valueOf(Double.NaN).intValue());
// => Double(NaN).intValue() = 0
System.out.println("Truncating(9.9).intValue() = " + new Truncating(9.9).intValue());
// => Truncating(9.9).intValue() = 9
```
<!-- /doctest -->

`Double` 向零截断；`Long(4294967297)` 即 2<sup>32</sup>+1，取低 32 位得到 `1`；`1e20` 超出范围饱和为 `Integer.MAX_VALUE`；`NaN` 得到 `0`；自定义子类 `Truncating` 也按截断语义实现了本方法。

## 版本兼容性

{{Compat java.lang.Number#intValue}}

## 参见

- {{Jref java.lang.Number#longValue}} —— 转换为 64 位整数
- {{Jref java.lang.Number#byteValue}} —— 默认实现基于 `intValue()` 再收窄
- [`Number`](../index.md) —— 这个类型的全部成员
