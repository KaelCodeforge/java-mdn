---
title: OTHER_PUNCTUATION
compat: java.lang.Character#OTHER_PUNCTUATION
---

# OTHER_PUNCTUATION

```java
public static final byte OTHER_PUNCTUATION
```

## 描述

`Character` 的 **`OTHER_PUNCTUATION`** 常量是 Unicode 通用类别「其他标点」（Other Punctuation）的类别值，固定为 `24`。

## 字段值

类型 `byte`，编译期常量，值为 `24`，对应 Unicode 通用类别 `Po`（Other_Punctuation）。

其他标点指不属于其他标点子类的标点字符，例如 `!`、`?`、`.`、`,`、`;`、`:`、`@`、`#` 等。成对出现的括号归入 {{Jref java.lang.Character#START_PUNCTUATION}} 或 {{Jref java.lang.Character#END_PUNCTUATION}}，连接符 `_` 归入 `CONNECTOR_PUNCTUATION`，破折号归入 `DASH_PUNCTUATION`。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符属于其他标点。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#other-punctuation-basic -->
```java
char po = '!';
System.out.println("OTHER_PUNCTUATION = " + Character.OTHER_PUNCTUATION);
// => OTHER_PUNCTUATION = 24
System.out.println(String.format("U+%04X 的 getType = ", (int) po) + Character.getType(po));
// => U+0021 的 getType = 24
System.out.println("getType('!') == OTHER_PUNCTUATION -> "
        + (Character.getType(po) == Character.OTHER_PUNCTUATION));
// => getType('!') == OTHER_PUNCTUATION -> true
System.out.println("'(' 的 getType = " + Character.getType('(')
        + "，是 Po 吗 -> " + (Character.getType('(') == Character.OTHER_PUNCTUATION));
// => '(' 的 getType = 21，是 Po 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#OTHER_PUNCTUATION}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#START_PUNCTUATION}}：成对标点的起始部分类别
- {{Jref java.lang.Character#END_PUNCTUATION}}：成对标点的结束部分类别
- [`Character`](../index.md)：这个类型的全部成员
