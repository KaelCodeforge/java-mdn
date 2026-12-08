---
title: String.strip()
compat: java.lang.String#strip
---

# String.strip()

`String` 的 **`strip()`** 方法去掉字符串首尾的空白，返回新字符串。空白按 `Character.isWhitespace()` 判定，所以全角空格这类"看起来是空格"的字符也能去掉。

## 语法

```java
public String strip()
```

### 返回值

去掉首尾空白后的字符串。没有可去掉的空白时返回原对象本身（`s.strip() == s` 为 `true`）；全是空白时返回 `""`。方法无参数、不抛异常。

## 描述

`strip()` 从两端向中间扫，逐个跳过 `Character.isWhitespace()` 为 `true` 的字符，碰到第一个非空白字符就停，返回中间那段的新字符串。

判定的边界值得记一下：

| 字符 | `isWhitespace` | `strip()` 会去掉吗 |
|---|---|---|
| 空格 `U+0020`、制表符 `\t`、换行 `\n` | `true` | ✅ |
| 全角空格 `U+3000` | `true` | ✅ |
| EM SPACE `U+2003` | `true` | ✅ |
| 不换行空格 `U+00A0` | `false` | ❌ |

它只管两端，不碰中间；要去掉字符串内部的空白得自己 `replace` 或走正则。`String` 不可变，原字符串不受影响。

## 示例

### 首尾混着全角空格、EM SPACE 和半角空格

<!-- doctest java/lang/String/Strip11.java#strip -->
```java
String s = "\u3000\u2003 Hello \u2003\u3000";
System.out.println("strip  -> [" + s.strip() + "] 长度 " + s.strip().length());
// => strip  -> [Hello] 长度 5
System.out.println("leading-> [" + s.stripLeading() + "]");
// => leading-> [Hello  　]
System.out.println("trailing->[" + s.stripTrailing() + "]");
// => trailing->[　  Hello]
```
<!-- /doctest -->

### 边界情况

全是空白、没有可去掉的空白、以及 `isWhitespace` 不认的不换行空格：

<!-- doctest java/lang/String/Strip11.java#edge -->
```java
String all = "\u3000 \t\n";
System.out.println("全空白：strip 后长度 = " + all.strip().length() + "，isEmpty = " + all.strip().isEmpty());
// => 全空白：strip 后长度 = 0，isEmpty = true

String tidy = "Hello";
System.out.println("无可去空白：返回同一对象 = " + (tidy.strip() == tidy));
// => 无可去空白：返回同一对象 = true

String nbsp = "\u00A0Hello\u00A0";
System.out.println("不换行空格 U+00A0：length " + nbsp.length() + " -> " + nbsp.strip().length());
// => 不换行空格 U+00A0：length 7 -> 7

String full = "\u3000Hello\u3000";
System.out.println("全角空格 U+3000：length " + full.length() + " -> " + full.strip().length());
// => 全角空格 U+3000：length 7 -> 5
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#strip}}

## 参见

- {{Jref java.lang.String#trim}} —— Java 1.0 的去空白方法，判定范围与 `strip()` 不同
- {{Jref java.lang.String#stripLeading}} / {{Jref java.lang.String#stripTrailing}} —— 只去一侧
- {{Jref java.lang.String#isBlank}} —— 只判断"是不是全空白"，不返回新字符串
- {{Jref java.lang.String#replace}} —— 去掉字符串内部的空白
