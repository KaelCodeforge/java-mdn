---
title: START_PUNCTUATION
compat: java.lang.Character#START_PUNCTUATION
---

# START_PUNCTUATION

```java
public static final byte START_PUNCTUATION
```

## 描述

`Character` 的 **`START_PUNCTUATION`** 常量是 Unicode 通用类别「起始标点」（Open Punctuation）的类别值，固定为 `21`。

## 字段值

类型 `byte`，编译期常量，值为 `21`，对应 Unicode 通用类别 `Ps`（Open_Punctuation）。

起始标点是成对标点中的前半部分，例如圆括号 `(`、方括号 `[`、花括号 `{`，以及中文书名号 `《`、引号 `「` 等。与之配对的右半边归入 {{Jref java.lang.Character#END_PUNCTUATION}}（`Pe`）。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符是起始标点。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#start-punctuation-basic -->
```java
char ps = '(';
System.out.println("START_PUNCTUATION = " + Character.START_PUNCTUATION);
// => START_PUNCTUATION = 21
System.out.println(String.format("U+%04X 的 getType = ", (int) ps) + Character.getType(ps));
// => U+0028 的 getType = 21
System.out.println("getType('(') == START_PUNCTUATION -> "
        + (Character.getType(ps) == Character.START_PUNCTUATION));
// => getType('(') == START_PUNCTUATION -> true
System.out.println("')' 的 getType = " + Character.getType(')')
        + "，是 Ps 吗 -> " + (Character.getType(')') == Character.START_PUNCTUATION));
// => ')' 的 getType = 22，是 Ps 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#START_PUNCTUATION}}

## 参见

- {{Jref java.lang.Character#END_PUNCTUATION}}：成对标点的结束部分类别
- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#OTHER_PUNCTUATION}}：其他标点类别
- [`Character`](../index.md)：这个类型的全部成员
