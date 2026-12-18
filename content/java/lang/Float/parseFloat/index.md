---
title: parseFloat()
compat: java.lang.Float#parseFloat
---

# parseFloat()

```java
public static float parseFloat(String string)
```

## 描述

`Float` 的静态方法 **`parseFloat(String)`** 把字符串解析成原始类型 `float`，解析规则与 `Float.valueOf(String)` 相同，只是不装箱成 `Float` 对象。具体规则：

- 字符串首尾的空白按 `String.trim` 的方式去掉（ASCII 空格和控制字符），中间不允许有多余字符；
- 接受 `NaN`、`Infinity`、带符号的十进制浮点字面量、十六进制浮点字面量（如 `0x1.8p1`）以及带符号的整数；
- 末尾的 `f`、`F`、`d`、`D` 类型后缀不影响结果数值；
- 数字之间不接受下划线；
- 按 IEEE 754 就近舍入规则转换成 `float`，保留零的符号；数值过大时舍入成正或负无穷大，过小时舍入成带符号的零。

返回的是原始 `float`，不会抛受检异常；解析失败时抛出运行时异常，见下表。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要解析的字符串，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回字符串所表示的 `float` 值（原始类型，不是 `Float` 对象）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 字符串为 `null` | `NullPointerException` |
| 字符串不是合法的浮点数（如 `"abc"`、空串、`"1_0"`） | `NumberFormatException` |

## 示例

**常见格式**

<!-- doctest java/lang/Float/FloatJob033.java#parseFloat-basic -->
```java
System.out.println("Float.parseFloat(\"3.14\") = " + Float.parseFloat("3.14"));
// => Float.parseFloat("3.14") = 3.14
System.out.println("Float.parseFloat(\"  1.5f  \") = " + Float.parseFloat("  1.5f  "));
// => Float.parseFloat("  1.5f  ") = 1.5
System.out.println("Float.parseFloat(\"-2.5e2\") = " + Float.parseFloat("-2.5e2"));
// => Float.parseFloat("-2.5e2") = -250.0
System.out.println("Float.parseFloat(\"0x1.8p1\") = " + Float.parseFloat("0x1.8p1"));
// => Float.parseFloat("0x1.8p1") = 3.0
System.out.println("Float.parseFloat(\"NaN\") = " + Float.parseFloat("NaN"));
// => Float.parseFloat("NaN") = NaN
System.out.println("Float.parseFloat(\"Infinity\") = " + Float.parseFloat("Infinity"));
// => Float.parseFloat("Infinity") = Infinity
```
<!-- /doctest -->

首尾空白和后缀 `f` 都会被接受；十六进制浮点数、`NaN` 和 `Infinity` 也按语法解析。

**溢出、下溢与负零**

<!-- doctest java/lang/Float/FloatJob033.java#parseFloat-special -->
```java
System.out.println("溢出: Float.parseFloat(\"1e40\") = " + Float.parseFloat("1e40"));
// => 溢出: Float.parseFloat("1e40") = Infinity
System.out.println("下溢: Float.parseFloat(\"1e-50\") = " + Float.parseFloat("1e-50"));
// => 下溢: Float.parseFloat("1e-50") = 0.0
System.out.println("负零: 1.0f / Float.parseFloat(\"-0.0\") = "
        + (1.0f / Float.parseFloat("-0.0")));
// => 负零: 1.0f / Float.parseFloat("-0.0") = -Infinity
```
<!-- /doctest -->

`1e40` 超出 `float` 上限，舍入成 `Infinity`；`1e-50` 小于最小正次正规数的一半，舍入成 `0.0`；`-0.0` 保留了负号。

**非法输入**

<!-- doctest java/lang/Float/FloatJob033.java#parseFloat-errors -->
```java
try {
    Float.parseFloat("abc");
} catch (NumberFormatException ex) {
    System.out.println("parseFloat(\"abc\") -> " + ex.getClass().getName());
// => parseFloat("abc") -> java.lang.NumberFormatException
}
try {
    Float.parseFloat("");
} catch (NumberFormatException ex) {
    System.out.println("parseFloat(\"\") -> " + ex.getClass().getName());
// => parseFloat("") -> java.lang.NumberFormatException
}
try {
    Float.parseFloat("1_0");
} catch (NumberFormatException ex) {
    System.out.println("parseFloat(\"1_0\") -> " + ex.getClass().getName());
// => parseFloat("1_0") -> java.lang.NumberFormatException
}
try {
    Float.parseFloat(null);
} catch (NullPointerException ex) {
    System.out.println("parseFloat(null) -> " + ex.getClass().getName());
// => parseFloat(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

空串、字母、带下划线的数字都抛 `NumberFormatException`；传 `null` 抛 `NullPointerException`。

## 版本兼容性

{{Compat java.lang.Float#parseFloat}}

## 参见

- {{Jref java.lang.Float#valueOf}}：解析后返回包装好的 `Float` 对象
- {{Jref java.lang.Float#toString}}：把 `float` 转回十进制字符串
- {{Jref java.lang.Float#isNaN}}：判断解析结果是否为 `NaN`
- [`Float`](../index.md)：这个类型的全部成员
