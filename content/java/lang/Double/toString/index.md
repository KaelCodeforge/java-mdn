---
title: toString()
compat: java.lang.Double#toString
---

# toString()

```java
public String toString()
public static String toString(double value)
```

## 描述

把 `double` 值转成十进制字符串。有两个重载：无参实例方法 `toString()` 把当前 `Double` 对象包装的值转成字符串，效果等同于调用静态方法 `Double.toString(double)`；静态方法接受原始 `double` 参数。

字符串里出现的字符都是 ASCII，规则如下：

- 参数是 `NaN` 时，结果是 `"NaN"`。
- 否则表示符号与绝对值 `m`：负数以 `'-'` 开头，正数不带符号。
- `m` 是无穷大时写作 `"Infinity"` / `"-Infinity"`。
- `m` 是零时写作 `"0.0"` 或 `"-0.0"`（带符号零会保留负号）。
- `10^-3 ≤ m < 10^7` 时用普通十进制小数形式：整数部分不带前导零，后跟 `'.'` 和至少一位小数数字。
- `m < 10^-3` 或 `m ≥ 10^7` 时用「计算机科学计数法」：取唯一的整数 `n` 使 `10^n ≤ m < 10^(n+1)`，令 `a = m / 10^n`（`1 ≤ a < 10`），写成 `a` 的一位整数部分 + `'.'` + 小数部分 + `'E'` + 十进制指数 `n`。

小数部分要打印多少位？至少一位，除此之外只打印「能把这个 `double` 值与相邻的 `double` 值唯一区分开」所需的位数。这保证了先用 `toString` 再 `Double.parseDouble` 能精确还原原值。例如 `0.1` 的输出是 `"0.1"`，但 `0.1 + 0.2` 的输出是 `"0.30000000000000004"`。

`Double.toString(d)` 与 `new Double(d).toString()` 结果相同，也不受系统区域设置影响；要做本地化格式（千分位、按语言的小数分隔符等），应使用 `java.text.NumberFormat` 的子类。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>静态重载要转换的 <code>double</code> 值；无参实例重载没有参数，转换的是对象自身包装的值。</dd>
</dl>

## 返回值

返回 `String`：该 `double` 值的十进制字符串表示，如 `"3.14"`、`"1.0E7"`、`"-0.0"`、`"NaN"`、`"Infinity"`。这个字符串能由 `Double.parseDouble` 精确解析回原值。

## 示例

<!-- doctest java/lang/Double/DoubleJob32.java#toString-basic -->
```java
System.out.println("new Double(2.5).toString() = " + new Double(2.5).toString());
// => new Double(2.5).toString() = 2.5
System.out.println("Double.toString(1.0) = " + Double.toString(1.0));
// => Double.toString(1.0) = 1.0
System.out.println("Double.toString(0.1) = " + Double.toString(0.1));
// => Double.toString(0.1) = 0.1
System.out.println("Double.toString(9999999.0) = " + Double.toString(9999999.0));
// => Double.toString(9999999.0) = 9999999.0
System.out.println("Double.toString(1.0E7) = " + Double.toString(10000000.0));
// => Double.toString(1.0E7) = 1.0E7
System.out.println("Double.toString(1.0E-3) = " + Double.toString(0.001));
// => Double.toString(1.0E-3) = 0.001
System.out.println("Double.toString(1.0E-4) = " + Double.toString(0.0001));
// => Double.toString(1.0E-4) = 1.0E-4
System.out.println("Double.toString(-0.0) = " + Double.toString(-0.0));
// => Double.toString(-0.0) = -0.0
System.out.println("Double.toString(NaN) = " + Double.toString(Double.NaN));
// => Double.toString(NaN) = NaN
System.out.println("Double.toString(Infinity) = " + Double.toString(Double.POSITIVE_INFINITY));
// => Double.toString(Infinity) = Infinity
System.out.println("Double.toString(-Infinity) = " + Double.toString(Double.NEGATIVE_INFINITY));
// => Double.toString(-Infinity) = -Infinity
System.out.println("0.1 + 0.2 = " + Double.toString(0.1 + 0.2));
// => 0.1 + 0.2 = 0.30000000000000004
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#toString, java.lang.Double#toString-double}}

## 参见

- {{Jref java.lang.Double#parseDouble}}：把字符串解析回 `double`
- {{Jref java.lang.Double#toHexString}}：精确的十六进制表示
- {{Jref java.lang.Double#valueOf-double}}：装箱时会间接用到这个转换
- [`Double`](../index.md) —— 这个类型的全部成员
