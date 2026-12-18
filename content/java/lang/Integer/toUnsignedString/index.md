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

## 返回值

按无符号解释的字符串，**不带负号**（`-1` → `4294967295`）；进制版同规则但换进制。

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
