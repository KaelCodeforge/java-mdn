---
title: String.stripLeading()
compat: java.lang.String#stripLeading
---

# String.stripLeading()

`String` 的 **`stripLeading()`** 方法去掉字符串**开头**连续的空白，返回新字符串。空白按 `Character.isWhitespace()` 判定，与 {{Jref java.lang.String#strip}} 同一套口径。Java 11 加入。

## 语法

```java
public String stripLeading()
```

### 返回值

去掉前导空白后的字符串。没有前导空白时返回原对象本身（`s.stripLeading() == s` 为 `true`）。方法无参数、不抛异常。

## 描述

`stripLeading()` 从下标 0 开始向右扫，跳过开头连续的 `isWhitespace` 字符，返回剩余部分。它**只处理开头**：尾随空白和字符串中间的空白原样保留——要去尾部配合 {{Jref java.lang.String#stripTrailing}}，要两端一起去用 {{Jref java.lang.String#strip}}。

空白的边界（全角空格 `U+3000` 算、NBSP `U+00A0` 不算等）和 `strip()` 完全一致，判定表在 [strip() 页](./strip.md)，这里不重复。

与 `strip()` 的关系值得实测一下：当字符串**没有尾随空白**时，`stripLeading()` 的结果和 `strip()` 内容相等（`equals` 为 `true`）；但 JDK 17 实测两者 `==` 为 `false`——各自新建了字符串对象，不是同一引用。只有首尾都没有可删空白时，两个方法才都返回原对象。所以别用 `==` 比较它们的返回值。

`String` 不可变，原字符串不受影响。Java 8 里没有这个方法；`trim()` 虽然也删前导，但判定范围不同（见 {{Jref java.lang.String#trim}}），需要精确替代时可用 `replaceFirst("^\\s+", "")`。

## 示例

### 只删开头，中间和尾部不动

<!-- doctest java/lang/String/CaseWhitespace.java#strip-leading-basic -->
```java
String m = "  mid  dle  ";
System.out.println("原串           -> [" + m + "] 长度 " + m.length());
// => 原串           -> [  mid  dle  ] 长度 12
System.out.println("stripLeading   -> [" + m.stripLeading() + "] 长度 " + m.stripLeading().length());
// => stripLeading   -> [mid  dle  ] 长度 10
System.out.println("中间与尾随空白原样保留");
// => 中间与尾随空白原样保留
```
<!-- /doctest -->

### 返回引用的规则

<!-- doctest java/lang/String/CaseWhitespace.java#strip-leading-identity -->
```java
String noLead = "abc  ";
System.out.println("无前导空白：stripLeading() == 原串 -> " + (noLead.stripLeading() == noLead));
// => 无前导空白：stripLeading() == 原串 -> true
String lead = "  abc";
System.out.println("只有前导空白时 stripLeading().equals(strip()) -> " + lead.stripLeading().equals(lead.strip())
// => 只有前导空白时 stripLeading().equals(strip()) -> true，但 == 是 false（各建新串）
        + "，但 == 是 " + (lead.stripLeading() == lead.strip()) + "（各建新串）");
String clean2 = "abc";
System.out.println("首尾都干净：stripLeading() == strip() == 原串 -> "
// => 首尾都干净：stripLeading() == strip() == 原串 -> true
        + (clean2.stripLeading() == clean2 && clean2.strip() == clean2));
```
<!-- /doctest -->

### 判定边界

<!-- doctest java/lang/String/CaseWhitespace.java#strip-leading-range -->
```java
System.out.println("\\u3000abc：stripLeading 长度 " + "\u3000abc".stripLeading().length());
// => \u3000abc：stripLeading 长度 3
System.out.println("\\u00A0abc：stripLeading 长度 " + "\u00A0abc".stripLeading().length());
// => \u00A0abc：stripLeading 长度 4

// ---------- stripTrailing ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#stripLeading}}

## 参见

- {{Jref java.lang.String#strip}} —— 两端都删，空白判定口径相同
- {{Jref java.lang.String#stripTrailing}} —— 对称的另一侧
- {{Jref java.lang.String#trim}} —— Java 1.0 的老方法，判定范围更窄
- {{Jref java.lang.String#isBlank}} —— 判断"是不是全空白"
