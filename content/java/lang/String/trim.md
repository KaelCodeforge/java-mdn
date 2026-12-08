---
title: String.trim()
compat: java.lang.String#trim
---

# String.trim()

`String` 的 **`trim()`** 方法去掉字符串首尾所有码点不超过 `U+0020` 的字符，返回新字符串。它是 Java 1.0 的老方法，判定范围和现代空白概念并不一致。

## 语法

```java
public String trim()
```

### 返回值

去掉首尾"码点 `<= ' '`"的字符后的字符串。首尾没有可删字符时返回原对象本身（`s.trim() == s` 为 `true`）；整个字符串都是可删字符时返回 `""`。方法无参数、不抛异常。

## 描述

`trim()` 的判定条件是一个**数值比较**：`c <= ' '`（即 `U+0020` 及以下），不是"这个字符是不是空白"。所以：

| 字符 | 码点 | `c <= ' '` | `trim()` 会删吗 |
|---|---|---|---|
| 空格、`\t`、`\n`、`\r` | `U+0020` 及以下 | `true` | ✅ |
| 控制字符 `U+0000`–`U+001F` | 低于空格 | `true` | ✅（连不可见控制字符也删） |
| 全角空格 `U+3000`、EM SPACE `U+2003` | 高于空格 | `false` | ❌ |
| 不换行空格 NBSP `U+00A0` | 高于空格 | `false` | ❌ |

也就是说，"看起来是空白"的中文全角空格、NBSP **都不会被删**。要按 Unicode 空白判定，用 {{Jref java.lang.String#strip}}（Java 11，按 `Character.isWhitespace()` 判定，两者差异详见该页）。

引用语义实测：无可删时 `trim()` 返回原对象；全空白串（如 `"   "`）的 `trim()` 结果 `equals("")` 为 `true`，但它和字面量 `""` 是否同一个对象取决于 JDK 实现（同为 JDK 8，8u201 是 `true`，更新的构建是 `false`），别依赖这个。它只删首尾，不碰中间；`String` 不可变，原字符串不受影响。

## 示例

### 基本用法

<!-- doctest java/lang/String/CaseWhitespace.java#trim-basic -->
```java
String s = "  Hello  ";
System.out.println("trim -> [" + s.trim() + "] 长度 " + s.trim().length());
// => trim -> [Hello] 长度 5
System.out.println("\\t\\n 也算：[\\tHi\\n] trim -> [" + "\tHi\n".trim() + "]");
// => \t\n 也算：[\tHi\n] trim -> [Hi]
System.out.println("控制字符 \\u0001\\u001F 也被 trim 删掉：" + ("\u0001\u001FX\u001F".trim().equals("X")));
// => 控制字符 \u0001\u001F 也被 trim 删掉：true
```
<!-- /doctest -->

### 判定范围：U+0020 及以下才删

<!-- doctest java/lang/String/CaseWhitespace.java#trim-range -->
```java
String full = "\u3000X\u3000";
String nbsp = "\u00A0X\u00A0";
System.out.println("全角空格 U+3000：trim 后长度 " + full.trim().length() + "（没删）");
// => 全角空格 U+3000：trim 后长度 3（没删）
System.out.println("不换行空格 U+00A0：trim 后长度 " + nbsp.trim().length() + "（没删）");
// => 不换行空格 U+00A0：trim 后长度 3（没删）
System.out.println("同串 strip 后长度：" + full.strip().length() + " / " + nbsp.strip().length() + "（都删了）");
// => 同串 strip 后长度：1 / 3（都删了）
```
<!-- /doctest -->

### 返回原对象还是新对象

<!-- doctest java/lang/String/CaseWhitespace.java#trim-identity -->
```java
String clean = "abc";
System.out.println("无可删时返回原对象：" + (clean.trim() == clean));
// => 无可删时返回原对象：true
String all = "   ";
String r = all.trim();
System.out.println("全空白 trim 后 isEmpty()：" + r.isEmpty() + "，equals(\"\")：" + r.equals(""));
// => 全空白 trim 后 isEmpty()：true，equals("")：true

// ---------- stripLeading ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#trim}}

## 参见

- {{Jref java.lang.String#strip}} —— Java 11 的替代品，按 Unicode 空白判定，全角空格也能删
- {{Jref java.lang.String#stripLeading}} / {{Jref java.lang.String#stripTrailing}} —— 只删一侧
- {{Jref java.lang.String#isBlank}} —— 只判断"是不是全空白"，不返回新字符串
