---
title: String.stripTrailing()
compat: java.lang.String#stripTrailing
---

# String.stripTrailing()

`String` 的 **`stripTrailing()`** 方法去掉字符串**结尾**连续的空白，返回新字符串。空白按 `Character.isWhitespace()` 判定，与 {{Jref java.lang.String#strip}} 同一套口径。Java 11 加入。

## 语法

```java
public String stripTrailing()
```

### 返回值

去掉尾随空白后的字符串。没有尾随空白时返回原对象本身（`s.stripTrailing() == s` 为 `true`）。方法无参数、不抛异常。

## 描述

`stripTrailing()` 从最后一个字符开始向左扫，跳过结尾连续的 `isWhitespace` 字符，返回剩余部分。它**只处理结尾**：前导空白和字符串中间的空白原样保留——要去开头配合 {{Jref java.lang.String#stripLeading}}，要两端一起去用 {{Jref java.lang.String#strip}}。

空白的边界（全角空格 `U+3000` 算、NBSP `U+00A0` 不算等）和 `strip()` 完全一致，判定表在 [strip() 页](./strip.md)，这里不重复。

与 `strip()` 的关系与 `stripLeading()` 对称：当字符串**没有前导空白**时，`stripTrailing()` 的结果和 `strip()` 内容相等（`equals` 为 `true`）；但 JDK 17 实测两者 `==` 为 `false`——各自新建了字符串对象。只有首尾都没有可删空白时，两个方法才都返回原对象。别用 `==` 比较它们的返回值。

`String` 不可变，原字符串不受影响。Java 8 里没有这个方法；`trim()` 虽然也删尾随，但判定范围不同（见 {{Jref java.lang.String#trim}}），需要精确替代时可用 `replaceAll("\\s+$", "")`。

## 示例

### 只删结尾，开头和中间不动

<!-- doctest java/lang/String/CaseWhitespace.java#strip-trailing-basic -->
```java
String m2 = "  mid  dle  ";
System.out.println("原串           -> [" + m2 + "] 长度 " + m2.length());
// => 原串           -> [  mid  dle  ] 长度 12
System.out.println("stripTrailing  -> [" + m2.stripTrailing() + "] 长度 " + m2.stripTrailing().length());
// => stripTrailing  -> [  mid  dle] 长度 10
System.out.println("前导与中间空白原样保留");
// => 前导与中间空白原样保留
```
<!-- /doctest -->

### 返回引用的规则

<!-- doctest java/lang/String/CaseWhitespace.java#strip-trailing-identity -->
```java
String noTrail = "  abc";
System.out.println("无尾随空白：stripTrailing() == 原串 -> " + (noTrail.stripTrailing() == noTrail));
// => 无尾随空白：stripTrailing() == 原串 -> true
String tail = "abc  ";
System.out.println("只有尾随空白时 stripTrailing().equals(strip()) -> " + tail.stripTrailing().equals(tail.strip())
// => 只有尾随空白时 stripTrailing().equals(strip()) -> true，但 == 是 false（各建新串）
        + "，但 == 是 " + (tail.stripTrailing() == tail.strip()) + "（各建新串）");
```
<!-- /doctest -->

### 判定边界

<!-- doctest java/lang/String/CaseWhitespace.java#strip-trailing-range -->
```java
System.out.println("abc\\u3000：stripTrailing 长度 " + "abc\u3000".stripTrailing().length());
// => abc\u3000：stripTrailing 长度 3
System.out.println("abc\\u00A0：stripTrailing 长度 " + "abc\u00A0".stripTrailing().length());
// => abc\u00A0：stripTrailing 长度 4

// ---------- isBlank ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#stripTrailing}}

## 参见

- {{Jref java.lang.String#strip}} —— 两端都删，空白判定口径相同
- {{Jref java.lang.String#stripLeading}} —— 对称的另一侧
- {{Jref java.lang.String#trim}} —— Java 1.0 的老方法，判定范围更窄
- {{Jref java.lang.String#isBlank}} —— 判断"是不是全空白"
