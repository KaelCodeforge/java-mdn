---
title: LOWERCASE_LETTER
compat: java.lang.Character#LOWERCASE_LETTER
---

# LOWERCASE_LETTER

```java
public static final byte LOWERCASE_LETTER
```

## 描述

Unicode 通用类别 `Ll`（Lowercase Letter，小写字母）的类别常量。英文字母 `a` 到 `z` 以及各文字系统的小写字母属于这一类，`Character.getType('a')` 返回这个值，`Character.isLowerCase('a')` 也为 `true`。

## 字段值

类型 `byte`，值为 `2`，表示通用类别 `Ll`。`isLowerCase` 还会考虑其他小写属性，判断通用类别请直接用 `getType`。

## 示例

<!-- doctest java/lang/Character/CharacterFieldCategoryExamples.java#lowercase-letter-basic -->
```java
char ll = 'a';
System.out.println("LOWERCASE_LETTER = " + Character.LOWERCASE_LETTER);
// => LOWERCASE_LETTER = 2
System.out.println("'a' 的 getType = " + Character.getType(ll));
// => 'a' 的 getType = 2
System.out.println("getType('a') == LOWERCASE_LETTER -> "
        + (Character.getType(ll) == Character.LOWERCASE_LETTER));
// => getType('a') == LOWERCASE_LETTER -> true
System.out.println("isLowerCase('a') -> " + Character.isLowerCase(ll));
// => isLowerCase('a') -> true
System.out.println("isLowerCase('A') -> " + Character.isLowerCase('A'));
// => isLowerCase('A') -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#LOWERCASE_LETTER}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#isLowerCase}}：判断字符是否为小写
- [`Character`](../index.md)：这个类型的全部成员
