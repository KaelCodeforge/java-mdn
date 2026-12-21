---
title: valueOf()
compat: java.lang.Double#valueOf
---

# valueOf()

```java
public static Double valueOf(String string)
public static Double valueOf(double value)
```

## 描述

把字符串或原始 `double` 值转成 `Double` 对象。两个重载分别对应文本框解析和自动装箱两条路径：

### valueOf(String)

返回一个 `Double` 对象，保存参数字符串 `s`（本页签名中名为 `string`）所表示的 `double` 值，效果等同于 `new Double(Double.parseDouble(string))`。如果 `s` 为 `null`，抛出 `NullPointerException`。

解析规则与 `Double.parseDouble` 完全相同：

- 忽略 `s` 首尾的空白字符，去除方式如同 `String.trim()`，即 ASCII 空格和控制字符都会被去掉。
- 去掉空白后的其余部分应构成一个 *FloatValue*：可选符号后接 `NaN`、`Infinity`、十进制浮点字面量、十六进制浮点字面量，或带符号整数。十六进制浮点字面量由十六进制有效数（`HexNumeral`、`HexNumeral.`、`0x` 后接可选 `HexDigits` 再接 `.` 与 `HexDigits`，或 `0X` 同样形式）后接二进制指数组成；二进制指数指示符为 `p` 或 `P`，后接带符号整数。
- 上述 `Sign`、`FloatingPointLiteral`、`HexNumeral`、`HexDigits`、`SignedInteger` 和 `FloatTypeSuffix` 按《Java 语言规范》词法结构章节的定义，但数字之间**不**接受下划线。
- 如果 `s` 不符合 *FloatValue* 形式，抛出 `NumberFormatException`。
- 否则，把 `s` 视为精确的十进制值（通常的“计算机科学计数法”）或精确的十六进制值；这个精确数值在概念上转换为“无限精度”的二进制值，再按 IEEE 754 浮点运算通常的“舍入到最近”规则舍入为 `double`，其中也包括保留零值的符号。
- 舍入到最近也意味着溢出与下溢行为：若 `s` 的精确值绝对值足够大（大于或等于 `Double.MAX_VALUE + Math.ulp(Double.MAX_VALUE)/2`），舍入为 `double` 的结果是无穷大；若精确值绝对值足够小（小于或等于 `Double.MIN_VALUE/2`），舍入为 `double` 的结果是零。
- 舍入之后，返回表示这个 `double` 值的 `Double` 对象。

还要注意以下事项：

- 如果要解释浮点值的本地化字符串表示，请使用 `java.text.NumberFormat` 的子类。
- 末尾的格式说明符（决定浮点字面量类型的说明符：`1.0f` 是 `float` 值，`1.0d` 是 `double` 值）**不会**影响本方法的结果。也就是说，输入字符串的数值会被直接转换为目标浮点类型；先由字符串转成 `float` 再转成 `double` 的两步转换与直接把字符串转成 `double` **不等价**。例如 `float` 字面量 `0.1f` 等于 `double` 值 `0.10000000149011612`，它和 `double` 字面量 `0.1` 表示的数值不同（数值 0.1 无法用二进制浮点数精确表示）。
- 为避免在非法字符串上调用本方法而抛出 `NumberFormatException`，官方文档给出了一段正则表达式 `fpRegex` 用于预先筛选输入字符串：它匹配首尾可选的空白（`[\x00-\x20]*`）、可选符号，以及 `NaN`、`Infinity`、十进制浮点数（可带指数部分和 `f`/`d` 后缀，也允许纯整数形式）、十六进制浮点数（带 `p`/`P` 二进制指数和可选的 `f`/`d` 后缀）。

### valueOf(double)

返回表示指定 `double` 值 `d`（本页签名中名为 `value`）的 `Double` 实例，也是自动装箱走的方法。如果不需要新的 `Double` 实例，通常应优先使用本方法，而不是构造器 `Double(double)`：由于会缓存经常请求的值，本方法可能显著改善空间和时间性能。比较两个 `Double` 的数值一律用 `equals`，不要用 `==`，因为 `==` 比较的是对象引用。

需要把结果作为本地化文本展示时用 `java.text.NumberFormat`；要把字符串转成原始 `double` 而不要对象时直接调用 `Double.parseDouble`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要解析的字符串，不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>原始 <code>double</code> 重载要装箱的数值。</dd>
</dl>

## 返回值

返回 `Double`：

- `valueOf(String)` 返回包装了字符串所表示数值的 `Double` 对象，永远不会返回 `null`。
- `valueOf(double)` 返回表示给定 `double` 值的 `Double` 对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `valueOf(String)` 的字符串为 `null` | `NullPointerException` |
| `valueOf(String)` 的字符串不是可解析的数字 | `NumberFormatException` |

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#valueOf-basic -->
```java
System.out.println("Double.valueOf(\"3.14\") = " + Double.valueOf("3.14"));
// => Double.valueOf("3.14") = 3.14
System.out.println("Double.valueOf(\" 2.5 \") = " + Double.valueOf(" 2.5 "));
// => Double.valueOf(" 2.5 ") = 2.5
System.out.println("Double.valueOf(\"1.0d\") = " + Double.valueOf("1.0d"));
// => Double.valueOf("1.0d") = 1.0
System.out.println("Double.valueOf(\"0x1.8p1\") = " + Double.valueOf("0x1.8p1"));
// => Double.valueOf("0x1.8p1") = 3.0
System.out.println("Double.valueOf(\"NaN\").isNaN() = " + Double.valueOf("NaN").isNaN());
// => Double.valueOf("NaN").isNaN() = true
System.out.println("Double.valueOf(\"-Infinity\") = " + Double.valueOf("-Infinity"));
// => Double.valueOf("-Infinity") = -Infinity
System.out.println("Double.valueOf(3.14) = " + Double.valueOf(3.14));
// => Double.valueOf(3.14) = 3.14
System.out.println("valueOf(double) 与 new Double 相等: "
        + Double.valueOf(3.14).equals(new Double(3.14)));
// => valueOf(double) 与 new Double 相等: true
System.out.println("+0.0 与 -0.0 equals = " + Double.valueOf(0.0).equals(Double.valueOf(-0.0)));
// => +0.0 与 -0.0 equals = false
```
<!-- /doctest -->

**异常输入**

<!-- doctest java/lang/Double/DoubleJob32.java#valueOf-exceptions -->
```java
try {
    Double.valueOf("abc");
} catch (NumberFormatException ex) {
    System.out.println("Double.valueOf(\"abc\") -> " + ex.getClass().getName());
// => Double.valueOf("abc") -> java.lang.NumberFormatException
    System.out.println("消息: " + ex.getMessage());
// => 消息: For input string: "abc"
}
try {
    Double.valueOf((String) null);
} catch (NullPointerException ex) {
    System.out.println("Double.valueOf((String) null) -> " + ex.getClass().getName());
// => Double.valueOf((String) null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#valueOf-String, java.lang.Double#valueOf-double}}

## 参见

- {{Jref java.lang.Double#parseDouble}}：返回原始 `double` 的解析方法
- {{Jref java.lang.Double#toString}}：把 `Double` 对象转回字符串
- {{Jref java.lang.Double#equals}}：判断两个 `Double` 的数值是否相等
- [`Double`](../index.md) —— 这个类型的全部成员
