---
title: END_PUNCTUATION
compat: java.lang.Character#END_PUNCTUATION
---

# END_PUNCTUATION

```java
public static final byte END_PUNCTUATION
```

## 描述

Unicode 通用类别 `Pe`（Close Punctuation，结束标点）的类别常量。圆括号右括号 `)`、方括号右括号 `]`、花括号右括号 `}` 等成对标点的结束符号属于这一类，`Character.getType(')')` 返回这个值。

## 字段值

类型 `byte`，值为 `22`，表示通用类别 `Pe`。左括号 `(` 属于开始标点 `START_PUNCTUATION`（Ps），两者成对出现。

## 示例

<!-- doctest java/lang/Character/CharacterFieldCategoryExamples.java#end-punctuation-basic -->
```java
char pe = ')';
System.out.println("END_PUNCTUATION = " + Character.END_PUNCTUATION);
// => END_PUNCTUATION = 22
System.out.println("')' 的 getType = " + Character.getType(pe));
// => ')' 的 getType = 22
System.out.println("getType(')') == END_PUNCTUATION -> "
        + (Character.getType(pe) == Character.END_PUNCTUATION));
// => getType(')') == END_PUNCTUATION -> true
System.out.println("']' 的 getType = " + Character.getType(']')
        + "，是 Pe -> " + (Character.getType(']') == Character.END_PUNCTUATION));
// => ']' 的 getType = 22，是 Pe -> true
System.out.println("'(' 的 getType = " + Character.getType('(')
        + "，是 Pe -> " + (Character.getType('(') == Character.END_PUNCTUATION));
// => '(' 的 getType = 21，是 Pe -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#END_PUNCTUATION}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#START_PUNCTUATION}}：与之成对的开始标点类别 Ps
- [`Character`](../index.md)：这个类型的全部成员
