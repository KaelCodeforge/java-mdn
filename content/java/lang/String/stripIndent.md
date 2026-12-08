---
title: String.stripIndent()
compat: java.lang.String#stripIndent
---

# String.stripIndent()

`String` 的 **`stripIndent()`** 方法去掉每行行首的**最小公共缩进**和行尾空白，并把行尾统一成 `\n`。

## 语法

```java
public String stripIndent()
```

### 返回值

处理后的新字符串。空串返回 `""`；输入不以行终止符结尾时，结果也不以 `\n` 结尾。

## 描述

Java 15 起才有（和文本块一起加的），Java 8 里没有它。"最小公共缩进"（min）是算出来的，规则两条：

1. 只统计**非空行**，取每行行首空白字符个数的最小值；
2. 如果最后一行是空白行，它的长度（全是空白）也参与取最小值。

然后每行去掉 min 个前导空白、去掉行尾全部空白，纯空白行变成 `""`，最后用 `\n` 连接。

**关键边界：字符串以 `\n` 或 `\r` 结尾时，去缩进整个不做。** 此时只做后两步——每行去掉行尾空白、行尾统一成 `\n`，行首缩进原样保留。这是为文本块设计的：文本块编译出的字符串一般以换行结尾，缩进已经由编译器按结束定界符算好，运行期不该再算一次。手写的多行字符串也常常以 `\n` 结尾，于是 `stripIndent()` 看起来"没生效"，八成是撞上了这条。

实测（`·` 表示一个空格）：

| 输入 | 结果 | 说明 |
|---|---|---|
| `"····Hello\n······World\n····!"` | `"Hello\n··World\n!"` | 以 `!` 结尾，min=4 |
| `"····Hello\n····World\n"` | 原样 | 以 `\n` 结尾，不去缩进 |
| `"···a\n·b"` | `"··a\nb"` | 长短不齐，按最小（1）算 |
| `"··a\n\n··b"` | `"a\n\nb"` | 空白行变空串 |
| `"··a\n··b  "` | `"a\nb"` | 行尾空白一律去掉 |

与 `indent(-n)` 的区别：`indent(-n)` 删固定 `n` 个字符、保留行尾空白、且一定补上结尾 `\n`；`stripIndent()` 的数量是算出来的，还会删行尾空白。下面最后一个示例把两种结果摆在一起对比。

## 示例

### 典型文本块形态：算出公共缩进再删

<!-- doctest java/lang/String/NewTextApi.java#stripIndent-basic -->
```java
String ragged = "    Hello\n      World\n    !";
System.out.println("原串          -> " + ragged.replace(" ", "·").replace("\n", "\\n"));
// => 原串          -> ····Hello\n······World\n····!
System.out.println("stripIndent() -> " + ragged.stripIndent().replace(" ", "·").replace("\n", "\\n"));
// => stripIndent() -> Hello\n··World\n!
String uneven = "   a\n b";
System.out.println("缩进不齐取最小 -> [" + uneven.stripIndent().replace(" ", "·").replace("\n", "\\n") + "]");
// => 缩进不齐取最小 -> [··a\nb]
```
<!-- /doctest -->

### 以 \n 结尾时不去缩进

<!-- doctest java/lang/String/NewTextApi.java#stripIndent-trailing-newline -->
```java
String withNl = "    Hello\n    World\n";
System.out.println("以 \\n 结尾   -> " + withNl.stripIndent().replace(" ", "·").replace("\n", "\\n"));
// => 以 \n 结尾   -> ····Hello\n····World\n
String noNl = "    Hello\n    World";
System.out.println("不以 \\n 结尾 -> " + noNl.stripIndent().replace(" ", "·").replace("\n", "\\n"));
// => 不以 \n 结尾 -> Hello\nWorld
System.out.println("两者结果不同 -> " + withNl.stripIndent().equals(noNl.stripIndent()));
// => 两者结果不同 -> false
```
<!-- /doctest -->

### 与 indent(-3) 对比

<!-- doctest java/lang/String/NewTextApi.java#stripIndent-vs-indent -->
```java
String padded = "   a   \n   b";
System.out.println("stripIndent() -> [" + padded.stripIndent().replace(" ", "·").replace("\n", "\\n") + "]");
// => stripIndent() -> [a\nb]
System.out.println("indent(-3)    -> [" + padded.indent(-3).replace(" ", "·").replace("\n", "\\n") + "]");
// => indent(-3)    -> [a···\nb\n]
System.out.println("长度 " + padded.stripIndent().length() + " vs " + padded.indent(-3).length());
// => 长度 3 vs 7
System.out.println("内容相等吗 -> " + padded.stripIndent().equals(padded.indent(-3)));
// => 内容相等吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#stripIndent}}

## 参见

- {{Jref java.lang.String#indent}} —— 按固定数量缩进，不判断公共缩进
- {{Jref java.lang.String#strip}} —— 只去整串首尾空白，不按行处理
- {{Jref java.lang.String#lines}} —— 拆行规则与它一致
- {{Jref java.lang.String#translateEscapes}} —— 文本块另一个配套方法
