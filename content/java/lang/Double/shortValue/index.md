---
title: shortValue()
compat: java.lang.Double#shortValue
---

# shortValue()

```java
public short shortValue()
```

## 描述

把 `Double` 对象包装的 `double` 值经**窄化基本类型转换**（narrowing primitive conversion）转成 `short` 返回，效果等同于对原始值写 `(short) value`。它是继承自 `Number` 的数值转换方法之一，与 `byteValue`、`intValue`、`longValue` 并列。

实际转换按两步进行：先把 `double` 转成 `int`（向零截断；`NaN` 得 `0`；超出 `int` 范围时饱和到 `Integer.MAX_VALUE` 或 `Integer.MIN_VALUE`），再把 `int` 取低 16 位转成 `short`。因此：

| 情况 | 结果 |
|---|---|
| `3.99`、`-3.99` | 截断为 `3`、`-3` |
| `300.9` | `300` |
| `70000.0` | 先得 `70000` 再取低 16 位，得 `4464` |
| `NaN` | `0` |
| 正负无穷或远超出 `int` 范围 | 先饱和到 `Integer.MAX_VALUE` / `Integer.MIN_VALUE`，截断后分别是 `-1` 和 `0` |

本方法不做范围检查，也不提示精度丢失；需要检测溢出时用 `Math` 里的 `*Exact` 系列方法，或者先 `doubleValue()` 后再自行判断。

## 返回值

返回 `short`：`double` 值向零截断并取低 16 位的结果；`NaN` 返回 `0`；超出 `int` 范围时先按 `int` 饱和再截断。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#shortValue-basic -->
```java
System.out.println("new Double(300.9).shortValue() = " + new Double(300.9).shortValue());
// => new Double(300.9).shortValue() = 300
System.out.println("new Double(3.99).shortValue() = " + new Double(3.99).shortValue());
// => new Double(3.99).shortValue() = 3
System.out.println("new Double(-3.99).shortValue() = " + new Double(-3.99).shortValue());
// => new Double(-3.99).shortValue() = -3
System.out.println("new Double(70000.0).shortValue() = " + new Double(70000.0).shortValue());
// => new Double(70000.0).shortValue() = 4464
System.out.println("new Double(1e20).shortValue() = " + new Double(1e20).shortValue());
// => new Double(1e20).shortValue() = -1
System.out.println("new Double(Double.NaN).shortValue() = " + new Double(Double.NaN).shortValue());
// => new Double(Double.NaN).shortValue() = 0
System.out.println("new Double(Infinity).shortValue() = " + new Double(Double.POSITIVE_INFINITY).shortValue());
// => new Double(Infinity).shortValue() = -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#shortValue}}

## 参见

- {{Jref java.lang.Double#byteValue}}：窄化到 `byte`
- {{Jref java.lang.Double#intValue}}：窄化到 `int`
- {{Jref java.lang.Double#longValue}}：窄化到 `long`
- [`Double`](../index.md) —— 这个类型的全部成员
