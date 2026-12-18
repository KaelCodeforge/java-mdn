---
title: byteValue()
compat: java.lang.Float#byteValue
---

# byteValue()

```java
public byte byteValue()
```

## 描述

把 `Float` 对象包装的 `float` 值经**窄化基本类型转换**（narrowing primitive conversion）转成 `byte` 返回，效果等同于对原始值写 `(byte) value`。它是继承自 `Number` 的数值转换方法之一，与 `shortValue`、`intValue`、`longValue` 并列。

转换分两步：先把 `float` 转成 `int`（向零截断；`NaN` 得 `0`；超出 `int` 范围时饱和到 `Integer.MAX_VALUE` 或 `Integer.MIN_VALUE`），再截取低 8 位转成 `byte`。例如：

| 情况 | 结果 |
|---|---|
| `100.5f` | `100` |
| `-3.9f` | `-3` |
| `130.0f` | `130` 截断取低 8 位，回绕成 `-126` |
| `300.0f` | `300` 回绕成 `44` |
| `NaN` | `0` |
| 正负无穷 | 先按 `int` 饱和再截断，分别为 `-1` 和 `0` |

本方法不做范围检查，也不提示溢出或精度丢失。需要无符号解释时可用 `Byte.toUnsignedInt(f.byteValue())`。

## 返回值

返回 `byte`：`float` 值向零截断后取低 8 位的结果；`NaN` 返回 `0`；超出范围时先按 `int` 饱和再截断。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#byteValue-basic -->
```java
System.out.println("new Float(100.5f).byteValue() = " + new Float(100.5f).byteValue());
// => new Float(100.5f).byteValue() = 100
System.out.println("new Float(130.0f).byteValue() = " + new Float(130.0f).byteValue());
// => new Float(130.0f).byteValue() = -126
System.out.println("new Float(300.0f).byteValue() = " + new Float(300.0f).byteValue());
// => new Float(300.0f).byteValue() = 44
System.out.println("new Float(-3.9f).byteValue() = " + new Float(-3.9f).byteValue());
// => new Float(-3.9f).byteValue() = -3
System.out.println("new Float(Float.NaN).byteValue() = " + new Float(Float.NaN).byteValue());
// => new Float(Float.NaN).byteValue() = 0
System.out.println("new Float(Infinity).byteValue() = " + new Float(Float.POSITIVE_INFINITY).byteValue());
// => new Float(Infinity).byteValue() = -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#byteValue}}

## 参见

- {{Jref java.lang.Float#shortValue}}：窄化到 `short`
- {{Jref java.lang.Float#intValue}}：窄化到 `int`
- {{Jref java.lang.Float#floatValue}}：取回原始 `float` 值
- [`Float`](../index.md) —— 这个类型的全部成员
