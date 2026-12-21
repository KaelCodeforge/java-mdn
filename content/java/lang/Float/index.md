---
title: Float
compat: java.lang.Float
---

# Float

**`Float`** 是基本类型 `float` 的包装类：把 32 位单精度浮点数装箱成对象，并提供 `float` 与字符串互转、IEEE 754 位模式转换、比较、哈希与各类浮点常量。

```java
public final class Float extends Number implements Comparable<Float>
```

## 描述

`Float` 类把基本类型 `float` 的值包装在对象中：一个 `Float` 类型的对象只包含一个类型为 `float` 的字段。

此外，这个类还提供了若干方法，用于把 `float` 转换成 `String`、把 `String` 转换成 `float`，以及处理 `float` 时有用的其他常量和方法。除了把 `float` 当对象使用（泛型、集合、反射），这个类还提供了这些方法：

- **`float` 与字符串互转**：`toString` / `toHexString` 把 `float` 变成文本，`parseFloat` / `valueOf(String)` 把文本解析回 `float` 或 `Float`。
- **位模式转换**：`floatToIntBits`、`floatToRawIntBits`、`intBitsToFloat` 在 `float` 与 IEEE 754 的 32 位表示之间往返。
- **判定与比较**：`isNaN`、`isInfinite`、`isFinite` 识别特殊值；`compare`、`compareTo`、`equals`、`hashCode` 让 `Float` 能排序和进哈希表。
- **数值转换**：继承自 `Number` 的 `byteValue`、`shortValue`、`intValue`、`longValue`、`floatValue`、`doubleValue`。
- **常量字段**：`MAX_VALUE`、`MIN_VALUE`、`MIN_NORMAL`、`MAX_EXPONENT`、`MIN_EXPONENT`、`POSITIVE_INFINITY`、`NEGATIVE_INFINITY`、`NaN`、`SIZE`、`BYTES`、`TYPE`。

"单精度"意味着 32 位里只有 23 位显式尾数，十进制约 7 位有效数字；需要更高精度时用 `Double` 或 `BigDecimal`。

### 特殊值：NaN、无穷与带符号零

浮点运算不会抛算术异常，而是产生三个特殊值：

| 特殊值 | 产生方式 | 关键性质 |
|---|---|---|
| `NaN` | `0.0f / 0.0f`、`Infinity - Infinity` | 不等于任何值，包括自身；用 `Float.isNaN` 判断 |
| `Infinity` / `-Infinity` | 溢出（`MAX_VALUE * 2`）或非零除以零 | 参与大小比较；用 `Float.isInfinite` 判断 |
| `-0.0f` | 负零参与运算或 `-0.0f` 字面量 | `0.0f == -0.0f` 为 `true`，但 `Float.valueOf(0.0f).equals(Float.valueOf(-0.0f))` 为 `false` |

`Float.isFinite` 一次排除 `NaN` 和无穷，适合检查计算结果是否可用。

### 装箱、比较与哈希

装箱走 `Float.valueOf(float)`，拆箱走 `floatValue()`。`equals` 按 `floatToIntBits` 的位模式判断，所以 `NaN` 与 `NaN` 相等、`+0.0f` 与 `-0.0f` 不相等，与 `hashCode` 保持一致；`compareTo` 的自然顺序也遵守同样两条规则，因此 `Float` 可以安全地用作 `TreeMap` 的键。两个 `Float` 对象比较数值时应使用 `equals` / `compareTo`，不要用 `==`（`==` 比的是对象引用）。

```java
Float price = new Float(19.9f);
System.out.println("包装一个 float: " + price.floatValue());
System.out.println("解析文本: " + Float.parseFloat("3.14"));
System.out.println("NaN 不等于自身: " + (Float.NaN == Float.NaN));
System.out.println("Infinity 来自溢出: " + (Float.MAX_VALUE * 2));
System.out.println("比较大小: " + Float.compare(1.0f, 2.0f));
```

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#class-overview -->
```java
Float price = new Float(19.9f);
System.out.println("包装一个 float: " + price.floatValue());
// => 包装一个 float: 19.9
System.out.println("解析文本: " + Float.parseFloat("3.14"));
// => 解析文本: 3.14
System.out.println("再转回文本: " + price.toString());
// => 再转回文本: 19.9
System.out.println("NaN 不等于自身: " + (Float.NaN == Float.NaN));
// => NaN 不等于自身: false
System.out.println("Infinity 来自溢出: " + (Float.MAX_VALUE * 2));
// => Infinity 来自溢出: Infinity
System.out.println("比较大小: " + Float.compare(1.0f, 2.0f));
// => 比较大小: -1
```
<!-- /doctest -->

{{Members java.lang.Float}}

## 版本兼容性

下表逐行列出全部成员的兼容情况：

{{Compat java.lang.Float}}

{{MemberCompat java.lang.Float}}

## 参见

- [parseFloat()](parseFloat/) / [valueOf()](valueOf/)：字符串到 `float` / `Float`
- [toString()](toString/) / [toHexString()](toHexString/)：`float` 到文本
- [floatToIntBits()](floatToIntBits/) / [intBitsToFloat()](intBitsToFloat/)：位模式互转
- [compare()](compare/) / [compareTo()](compareTo/) / [equals()](equals/)：比较与相等
- [Double](../Double/index.md)：双精度包装类
- [`java.lang`](../index.md) —— 本包全部类型
