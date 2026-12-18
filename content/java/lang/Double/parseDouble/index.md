---
title: parseDouble()
compat: java.lang.Double#parseDouble
---

# parseDouble()

```java
public static double parseDouble(String string)
```

## 描述

`Double.parseDouble(String)` 把字符串解析成原始 `double` 值。它和 `Double.valueOf(String)` 的解析规则相同，区别是返回基本类型 `double` 而不是 `Double` 对象，适合不需要装箱的场景。

可接受的输入与 `Double.valueOf(String)` 一致：

- 字符串首尾的空白字符会先按 `String.trim()` 的方式去掉（ASCII 空格和控制字符）。
- 主体可以是带可选符号的 `NaN`、`Infinity`，十进制浮点字面量（如 `3.14`、`1.0E3`、`.5`、`42`）、带 `d` / `f` 后缀的写法，以及十六进制浮点字面量（如 `0x1.8p1`）。
- 数字之间**不允许**下划线分隔符。
- 类型后缀 `f` / `d` 不影响结果：字符串直接按目标类型 `double` 舍入，不会先转成 `float` 再转 `double`。例如 `"0.1f"` 得到的是 `0.1` 的 `double` 值，而不是先把 `0.1f` 转成 `double` 的结果。
- 舍入采用 IEEE 754 的最近舍入规则：数值大到超过 `MAX_VALUE` 附近的一半 `ulp` 时得到 `Infinity`，小到不超过 `MIN_VALUE / 2` 时得到 `0.0`（保留零的符号）。

输入不合法时抛 `NumberFormatException`；`null` 抛 `NullPointerException`。需要本地化格式（千分位、逗号小数点等）时，用 `java.text.NumberFormat`。若要提前校验字符串避免异常，`Double.valueOf(String)` 的文档给出了一个可参考的正则表达式。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要解析的字符串。</dd>
</dl>

## 返回值

返回 `double`：字符串表示的数值。`"NaN"` 返回 `NaN`，`"-Infinity"` 返回负无穷，溢出时返回 `Infinity` 或 `0.0`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 字符串为 `null` | `NullPointerException` |
| 字符串不符合可解析的数字格式（如 `"abc"`、空串） | `NumberFormatException` |

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#parseDouble-basic -->
```java
System.out.println("parseDouble(\"3.14\") = " + Double.parseDouble("3.14"));
// => parseDouble("3.14") = 3.14
System.out.println("parseDouble(\"  -2.5 \") = " + Double.parseDouble("  -2.5 "));
// => parseDouble("  -2.5 ") = -2.5
System.out.println("parseDouble(\"1.0E3\") = " + Double.parseDouble("1.0E3"));
// => parseDouble("1.0E3") = 1000.0
System.out.println("parseDouble(\"42\") = " + Double.parseDouble("42"));
// => parseDouble("42") = 42.0
System.out.println("parseDouble(\"0x1.8p1\") = " + Double.parseDouble("0x1.8p1"));
// => parseDouble("0x1.8p1") = 3.0
System.out.println("parseDouble(\"1.0d\") = " + Double.parseDouble("1.0d"));
// => parseDouble("1.0d") = 1.0
System.out.println("parseDouble(\"NaN\") isNaN = " + Double.isNaN(Double.parseDouble("NaN")));
// => parseDouble("NaN") isNaN = true
System.out.println("parseDouble(\"-Infinity\") = " + Double.parseDouble("-Infinity"));
// => parseDouble("-Infinity") = -Infinity
```
<!-- /doctest -->

**异常输入**

<!-- doctest java/lang/Double/DoubleJob32.java#parseDouble-exceptions -->
```java
try {
    Double.parseDouble("abc");
} catch (NumberFormatException ex) {
    System.out.println("parseDouble(\"abc\") -> " + ex.getClass().getName());
// => parseDouble("abc") -> java.lang.NumberFormatException
    System.out.println("消息: " + ex.getMessage());
// => 消息: For input string: "abc"
}
try {
    Double.parseDouble("");
} catch (NumberFormatException ex) {
    System.out.println("parseDouble(\"\") -> " + ex.getClass().getName());
// => parseDouble("") -> java.lang.NumberFormatException
}
try {
    Double.parseDouble(null);
} catch (NullPointerException ex) {
    System.out.println("parseDouble(null) -> " + ex.getClass().getName());
// => parseDouble(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#parseDouble}}

## 参见

- {{Jref java.lang.Double#valueOf-String}}：返回 `Double` 对象的解析方法，规则相同
- {{Jref java.lang.Double#toString-double}}：把 `double` 转回字符串
- {{Jref java.lang.Double#NaN}}：`NaN` 常量
- [`Double`](../index.md) —— 这个类型的全部成员
