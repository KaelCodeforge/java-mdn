---
title: toUnsignedString()
compat: java.lang.Integer#toUnsignedString
---

# toUnsignedString()

```java
public static String toUnsignedString(int value)
public static String toUnsignedString(int value, int radix)
```

## 描述

两个重载：把 `int` 当无符号数转**十进制**或**指定进制**字符串。与 [toUnsignedLong()](../toUnsignedLong/) 同一套解释规则。

- `toUnsignedString(int value)`：返回参数的无符号十进制表示，效果与把该参数和进制 `10` 传给 `toUnsignedString(int, int)` 完全相同。
- `toUnsignedString(int value, int radix)`：返回第一个参数按第二个参数指定进制表示的无符号整数字符串。
  - 如果 `radix` 小于 `Character.MIN_RADIX` 或大于 `Character.MAX_RADIX`，则改用进制 `10`。
  - 由于第一个参数被当作无符号值处理，输出**不带正负号字符**。
  - 如果数值为零，用单个字符 `'0'` 表示；否则表示的首字符不会是 `'0'`。
  - 进制和数字字符的规则与 `toString` 相同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换为无符号字符串的整数。</dd>
<dt><code>radix</code></dt>
<dd>字符串表示所使用的进制（只用于带进制的重载）。</dd>
</dl>

## 返回值

返回 `String`：参数的**无符号**字符串表示，**不带负号**（`-1` → `4294967295`）；进制版返回参数在指定进制下的无符号表示，进制超出 `Character.MIN_RADIX` 到 `Character.MAX_RADIX` 范围时按十进制处理。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#unsigned-string -->
```java
System.out.println("把 -1 当无符号数转十进制：" + Integer.toUnsignedString(-1));
// => 把 -1 当无符号数转十进制：4294967295
System.out.println("和 toUnsignedLong 的结果一致：" + (Long.parseLong(Integer.toUnsignedString(-1)) == Integer.toUnsignedLong(-1)));
// => 和 toUnsignedLong 的结果一致：true
```
<!-- /doctest -->

带进制的版本同样负数无符号化：

<!-- doctest java/lang/Integer/IntegerBits.java#unsigned-string-radix -->
```java
System.out.println("-1 的无符号十六进制：" + Integer.toUnsignedString(-1, 16));
// => -1 的无符号十六进制：ffffffff
System.out.println("-1 的无符号二进制长度：" + Integer.toUnsignedString(-1, 2).length());
// => -1 的无符号二进制长度：32
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#toUnsignedString-int, java.lang.Integer#toUnsignedString-int-int}}
