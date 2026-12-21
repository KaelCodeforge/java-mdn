---
title: toOctalString()
compat: java.lang.Integer#toOctalString
---

# toOctalString()

```java
public static String toOctalString(int value)
```

## 描述

静态工具：转**八进制字符串**。负数同样按补码全 32 位输出（`-1` → 37777777777）。

官方定义：返回整数参数作为**无符号整数**时的 8 进制（base 8）字符串表示。

如果参数为负，无符号整数值等于参数加上 2<sup>32</sup>；否则就等于参数本身。该值被转换为不带多余前导 `0` 的 ASCII 八进制数字字符串。

参数值可以从返回的字符串 `s` 通过调用 `Integer.parseUnsignedInt(s, 8)` 还原。

如果无符号数值为零，用单个零字符 `'0'`（`'\u005Cu0030'`）表示；否则表示的第一个字符不会是零字符。使用的八进制数字为 `01234567`，即字符 `'\u005Cu0030'` 到 `'\u005Cu0037'`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换为字符串的整数。</dd>
</dl>

## 返回值

返回 `String`：由该参数表示的按无符号整数解释的 8 进制（base 8）字符串表示。负数按补码给满 11 位，**不带负号**。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#octal-string -->
```java
System.out.println("255 的八进制：" + Integer.toOctalString(255));
// => 255 的八进制：377
System.out.println("-1 的八进制：" + Integer.toOctalString(-1));
// => -1 的八进制：37777777777
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#toOctalString}}
