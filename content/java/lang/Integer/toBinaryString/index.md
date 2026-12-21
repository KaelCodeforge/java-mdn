---
title: toBinaryString()
compat: java.lang.Integer#toBinaryString
---

# toBinaryString()

```java
public static String toBinaryString(int value)
```

## 描述

返回整数参数的字符串表示，把参数当作以 2 为底的无符号整数：静态工具转**二进制字符串**，不带前缀、不看符号——负数直接是 32 位补码全貌。

如果参数为负数，无符号整数值等于参数加 2<sup>32</sup>；否则等于参数本身。该值会转换成由 ASCII 数字组成的二进制（基 2）字符串，没有额外的前导 `0`。

参数的值可以从返回的字符串 `s` 通过 `Integer.parseUnsignedInt(s, 2)` 还原。

如果无符号数值为零，则用单个零字符 `'0'` 表示；否则表示中的第一个字符不会是零字符。二进制数字使用 `'0'` 和 `'1'`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换为字符串的整数。</dd>
</dl>

## 返回值

返回 `String`：参数所表示的无符号整数值的二进制（基 2）字符串表示。最高位的 0 略去（正数通常不满 32 位）；数值为 0 时返回单个 `'0'`。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#binary-string -->
```java
System.out.println("5 的二进制：" + Integer.toBinaryString(5));
// => 5 的二进制：101
System.out.println("-1 的二进制正好 32 位：" + Integer.toBinaryString(-1).length());
// => -1 的二进制正好 32 位：32
```
<!-- /doctest -->

**参见**：[toHexString()](../toHexString/) / [toOctalString()](../toOctalString/) —— 同族，进制不同；[toString(int, int)](../toString/) —— 要符号时用它

## 版本兼容性

{{Compat java.lang.Integer#toBinaryString}}
