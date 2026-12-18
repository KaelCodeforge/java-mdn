---
title: FORMAT
compat: java.lang.Character#FORMAT
---

# FORMAT

```java
public static final byte FORMAT
```

## 描述

Unicode 通用类别 `Cf`（Format，格式字符）的类别常量。格式字符本身通常不显示，用于影响文本的排版或解析，例如零宽空格 U+200B 和软连字符 U+00AD，`Character.getType('\u200B')` 返回这个值。

## 字段值

类型 `byte`，值为 `16`，表示通用类别 `Cf`。双向格式控制符如 U+202B 也属于 `Cf`，所以不能用通用类别判断字符是否可见。

## 示例

<!-- doctest java/lang/Character/CharacterFieldCategoryExamples.java#format-basic -->
```java
char cf = '\u200B';
System.out.println("FORMAT = " + Character.FORMAT);
// => FORMAT = 16
System.out.println(String.format("U+%04X 的 getType = ", (int) cf) + Character.getType(cf));
// => U+200B 的 getType = 16
System.out.println("getType(U+200B) == FORMAT -> "
        + (Character.getType(cf) == Character.FORMAT));
// => getType(U+200B) == FORMAT -> true
System.out.println("' ' 的 getType = " + Character.getType(' ')
        + "，是 Cf -> " + (Character.getType(' ') == Character.FORMAT));
// => ' ' 的 getType = 12，是 Cf -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#FORMAT}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#CONTROL}}：另一类控制字符 Cc
- [`Character`](../index.md)：这个类型的全部成员
