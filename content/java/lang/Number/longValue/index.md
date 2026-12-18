---
title: longValue()
compat: java.lang.Number#longValue
---

# longValue()

```java
public abstract long longValue()
```

## 描述

`Number` 的 **`longValue()`** 返回此数值转换为 `long` 后的值，转换过程可能涉及舍入或截断。

这是抽象方法，每个具体的 `Number` 子类都必须实现它。对平台数值类来说，语义通常类似于向 `long` 的窄化基本类型转换：

- 浮点数转 `long` 向零截断：`3.99` 变 `3`，`1.5f` 变 `1`；
- 超出 `long` 范围的浮点数按强转规则饱和到 `Long.MAX_VALUE` 或 `Long.MIN_VALUE`，`NaN` 转成 `0`；
- `int`、`short`、`byte` 转 `long` 是宽化，不丢信息。

## 返回值

返回 `long`，即此对象表示的数值转换为 `long` 类型后的结果。

| 原值 | `longValue()` |
|---|---|
| `Integer.valueOf(42)` | `42` |
| `Double.valueOf(3.99)` | `3` |
| `Float.valueOf(1.5f)` | `1` |
| `Long.valueOf(Long.MAX_VALUE)` | `9223372036854775807` |
| `Double.valueOf(1e30)` | `9223372036854775807`（饱和） |

## 示例

**整数宽化与浮点数截断、饱和**

<!-- doctest java/lang/Number/NumberJob080.java#longValue-basic -->
```java
Number i2 = Integer.valueOf(42);
System.out.println("Integer(42).longValue() = " + i2.longValue());
// => Integer(42).longValue() = 42
System.out.println("Double(3.99).longValue() = " + Double.valueOf(3.99).longValue());
// => Double(3.99).longValue() = 3
Number f2 = Float.valueOf(1.5f);
System.out.println("Float(1.5).longValue() = " + f2.longValue());
// => Float(1.5).longValue() = 1
Number max = Long.valueOf(Long.MAX_VALUE);
System.out.println("Long.MAX_VALUE.longValue() = " + max.longValue());
// => Long.MAX_VALUE.longValue() = 9223372036854775807
System.out.println("Double(1e30).longValue() = " + Double.valueOf(1e30).longValue());
// => Double(1e30).longValue() = 9223372036854775807
System.out.println("Truncating(12.9).longValue() = " + new Truncating(12.9).longValue());
// => Truncating(12.9).longValue() = 12
```
<!-- /doctest -->

`Integer(42)` 与 `Float(1.5)` 按向零规则得到整数值；`Double(1e30)` 远超 `long` 上限，饱和为 `Long.MAX_VALUE`；自定义子类 `Truncating(12.9)` 得到 `12`。

## 版本兼容性

{{Compat java.lang.Number#longValue}}

## 参见

- {{Jref java.lang.Number#intValue}} —— 转换为 32 位整数
- {{Jref java.lang.Number#doubleValue}} —— 转换为双精度浮点
- [`Number`](../index.md) —— 这个类型的全部成员
