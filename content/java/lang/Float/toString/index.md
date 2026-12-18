---
title: toString()
compat: java.lang.Float#toString
---

# toString()

```java
public String toString()
public static String toString(float value)
```

## 描述

`Float` 的 **`toString`** 返回 `float` 的十进制字符串表示：无参数的实例方法转换自身包装的值，静态重载直接转换传入的 `float`。需要按本地化格式输出时，改用 `java.text.NumberFormat` 的子类。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>静态重载要转换的 <code>float</code> 值。实例重载不接受参数，转换自身包装的值。</dd>
</dl>

## 返回值

两个重载都返回十进制字符串，实例重载等价于调用静态重载。格式规则如下：

- `NaN` 返回 `"NaN"`；
- 负数的第一个字符是 `-`，正数不带符号；
- 无穷大返回 `"Infinity"` 或 `"-Infinity"`；
- 零返回 `"0.0"` 或 `"-0.0"`；
- 绝对值大于等于 10^-3 且小于 10^7 时，写成普通十进制形式（整数部分加 `.` 和小数部分）；
- 绝对值小于 10^-3 或大于等于 10^7 时，写成计算机科学计数法，例如 `1.0E7`、`1.0E-4`；
- 小数位数足以把当前值与相邻的 `float` 值区分开即可，不额外输出多余数字。

## 示例

**静态重载：普通数值与科学计数法**

<!-- doctest java/lang/Float/FloatJob033.java#toString-static -->
```java
System.out.println("Float.toString(1.5f) = " + Float.toString(1.5f));
// => Float.toString(1.5f) = 1.5
System.out.println("Float.toString(100.0f) = " + Float.toString(100.0f));
// => Float.toString(100.0f) = 100.0
System.out.println("Float.toString(0.001f) = " + Float.toString(0.001f));
// => Float.toString(0.001f) = 0.001
System.out.println("Float.toString(0.0001f) = " + Float.toString(0.0001f));
// => Float.toString(0.0001f) = 1.0E-4
System.out.println("Float.toString(10000000.0f) = " + Float.toString(10000000.0f));
// => Float.toString(10000000.0f) = 1.0E7
System.out.println("Float.toString(1.1f) = " + Float.toString(1.1f));
// => Float.toString(1.1f) = 1.1
```
<!-- /doctest -->

`0.001f` 仍用普通写法，`0.0001f` 和 `1e7f` 则切换成 `E` 记法。

**特殊值**

<!-- doctest java/lang/Float/FloatJob033.java#toString-special -->
```java
System.out.println("Float.toString(0.0f) = " + Float.toString(0.0f));
// => Float.toString(0.0f) = 0.0
System.out.println("Float.toString(-0.0f) = " + Float.toString(-0.0f));
// => Float.toString(-0.0f) = -0.0
System.out.println("Float.toString(Float.NaN) = " + Float.toString(Float.NaN));
// => Float.toString(Float.NaN) = NaN
System.out.println("Float.toString(Float.POSITIVE_INFINITY) = "
        + Float.toString(Float.POSITIVE_INFINITY));
// => Float.toString(Float.POSITIVE_INFINITY) = Infinity
System.out.println("Float.toString(Float.NEGATIVE_INFINITY) = "
        + Float.toString(Float.NEGATIVE_INFINITY));
// => Float.toString(Float.NEGATIVE_INFINITY) = -Infinity
```
<!-- /doctest -->

负零保留负号，`NaN` 和无穷大用文字表示。

**实例方法**

<!-- doctest java/lang/Float/FloatJob033.java#toString-instance -->
```java
System.out.println("new Float(2.5f).toString() = " + new Float(2.5f).toString());
// => new Float(2.5f).toString() = 2.5
System.out.println("new Float(0.0001f).toString() = " + new Float(0.0001f).toString());
// => new Float(0.0001f).toString() = 1.0E-4
System.out.println("new Float(Float.NaN).toString() = " + new Float(Float.NaN).toString());
// => new Float(Float.NaN).toString() = NaN
```
<!-- /doctest -->

实例方法只是把内部值交给静态重载，结果完全一致。

## 版本兼容性

{{Compat java.lang.Float#toString, java.lang.Float#toString-float}}

## 参见

- {{Jref java.lang.Float#toHexString}}：十六进制浮点表示
- {{Jref java.lang.Float#parseFloat}}：把字符串解析回 `float`
- {{Jref java.lang.Float#valueOf}}：解析并包装成 `Float`
- [`Float`](../index.md)：这个类型的全部成员
