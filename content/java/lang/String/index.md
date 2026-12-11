---
title: String
compat: java.lang.String
---

# String

**`String`** 表示字符序列，是 Java 里唯一的字符串类型：所有字符串字面量（如 `"abc"`）都是它的实例，并且它不可变——任何"修改"都会返回一个新对象。

## 描述

字符串是最常用的数据类型之一。日常操作无非是：取长度、拼接、查找子串、截取、比较。Java 把这些都做成了 `String` 的方法，代价是字符串不可变——每次修改都产生新对象，所以循环里拼接要用 `StringBuilder`。

### 创建字符串

字面量直接进字符串池；`new String(...)` 一定在堆上新建对象，绕开池：

<!-- doctest java/lang/String/StringBasics.java#literal-and-new -->
```java
String s1 = "hello";
String s2 = new String("hello");
System.out.println("字面量      : " + s1);
// => 字面量      : hello
System.out.println("new String  : " + s2);
// => new String  : hello
System.out.println("s1 == s2    : " + (s1 == s2));
// => s1 == s2    : false
System.out.println("s1.equals(s2): " + s1.equals(s2));
// => s1.equals(s2): true
System.out.println("s2.intern() == s1: " + (s2.intern() == s1));
// => s2.intern() == s1: true
```
<!-- /doctest -->

### 字符串不可变

`concat`、`replace`、`substring`、`toUpperCase` 都不修改原对象，忘记接返回值是最常见的 bug：

<!-- doctest java/lang/String/StringBasics.java#immutable -->
```java
String a = "abc";
String b = a.concat("def");
a.replace('a', 'z');
System.out.println("a = " + a);
// => a = abc
System.out.println("b = " + b);
// => b = abcdef
System.out.println("a.replace 的返回值 = " + a.replace('a', 'z'));
// => a.replace 的返回值 = zbc
System.out.println("调用之后 a 还是 = " + a);
// => 调用之后 a 还是 = abc
```
<!-- /doctest -->

### 字符串池

字面量和编译期可确定的拼接结果共享池里的对象；运行时拼出来的新串可以通过 `intern()` 回到池里：

<!-- doctest java/lang/String/StringBasics.java#pool -->
```java
String x = "java";
String y = "ja" + "va";
String z = "ja";
String w = z + "va";
System.out.println("y == x（编译期常量折叠）: " + (y == x));
// => y == x（编译期常量折叠）: true
System.out.println("w == x（运行时拼接）    : " + (w == x));
// => w == x（运行时拼接）    : false
System.out.println("w.intern() == x         : " + (w.intern() == x));
// => w.intern() == x         : true
```
<!-- /doctest -->

### UTF-16、代码单元与代码点

`String` 内部按下标访问的最小单位是 UTF-16 代码单元（`char`，16 位）。BMP 之外的字符（emoji、部分生僻字）一个字符占**两个**代码单元，于是 `length()` 会比"肉眼字符数"大。按字符处理要用 `codePointCount()` / `codePoints()`：

<!-- doctest java/lang/String/StringBasics.java#unicode-length -->
```java
String emoji = "\uD83D\uDE04";
System.out.println("emoji = " + emoji);
// => emoji = 😄
System.out.println("length()（代码单元）    = " + emoji.length());
// => length()（代码单元）    = 2
System.out.println("codePointCount（代码点） = " + emoji.codePointCount(0, emoji.length()));
// => codePointCount（代码点） = 1
String rare = "\uD842\uDFB7野家";
System.out.println("rare = " + rare + "，length() = " + rare.length());
// => rare = 𠮷野家，length() = 4
rare.codePoints().forEach(cp -> System.out.println("  代码点 U+" + Integer.toHexString(cp).toUpperCase()));
// =>   代码点 U+20BB7
// =>   代码点 U+91CE
// =>   代码点 U+5BB6
```
<!-- /doctest -->

### 比较字符串

内容比较一律 `equals`，排序用 `compareTo`，忽略大小写用 `equalsIgnoreCase`；`==` 比的是引用地址：

<!-- doctest java/lang/String/StringBasics.java#compare -->
```java
String m = "apple";
String n = "banana";
System.out.println("compareTo(banana)      = " + m.compareTo(n));
// => compareTo(banana)      = -1
System.out.println("equals(banana)         = " + m.equals(n));
// => equals(banana)         = false
System.out.println("equalsIgnoreCase(APPLE) = " + m.equalsIgnoreCase("APPLE"));
// => equalsIgnoreCase(APPLE) = true
```
<!-- /doctest -->

{{Members java.lang.String}}

## 版本兼容性

`String` 类从 JDK 1.0 就有，下面的表逐行列出全部 96 个成员的起始版本：

{{Compat java.lang.String}}

{{MemberCompat java.lang.String}}

## 参见

- [equals](equals/) —— 内容比较的正确方式
- [strip](strip/) —— 去掉首尾空白，按 `Character.isWhitespace()` 判定
