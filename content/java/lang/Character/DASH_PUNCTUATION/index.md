---
title: DASH_PUNCTUATION
compat: java.lang.Character#DASH_PUNCTUATION
---

# DASH_PUNCTUATION

```java
public static final byte DASH_PUNCTUATION
```

## 描述

Unicode 通用类别 `Pd`（Punctuation, dash，破折号标点）的类别常量。连字符 `-` 等用于连接或表示范围的短横属于这一类，`Character.getType('-')` 返回这个值。

## 字段值

类型 `byte`，值为 `20`，表示通用类别 `Pd`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#dash-punctuation-basic -->
```java
char pd = '-';
System.out.println("DASH_PUNCTUATION = " + Character.DASH_PUNCTUATION);
// => DASH_PUNCTUATION = 20
System.out.println("'-' 的 getType = " + Character.getType(pd));
// => '-' 的 getType = 20
System.out.println("getType('-') == DASH_PUNCTUATION -> "
        + (Character.getType(pd) == Character.DASH_PUNCTUATION));
// => getType('-') == DASH_PUNCTUATION -> true
System.out.println("'_' 的 getType = " + Character.getType('_')
        + "，是 Pd -> " + (Character.getType('_') == Character.DASH_PUNCTUATION));
// => '_' 的 getType = 23，是 Pd -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DASH_PUNCTUATION}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#CONNECTOR_PUNCTUATION}}：另一类标点：连接标点
- [`Character`](../index.md)：这个类型的全部成员
