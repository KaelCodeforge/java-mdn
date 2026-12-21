---
title: DIRECTIONALITY_COMMON_NUMBER_SEPARATOR
compat: java.lang.Character#DIRECTIONALITY_COMMON_NUMBER_SEPARATOR
---

# DIRECTIONALITY_COMMON_NUMBER_SEPARATOR

```java
public static final byte DIRECTIONALITY_COMMON_NUMBER_SEPARATOR
```

## 描述

Unicode 双向类别 `CS`（Common Number Separator，通用数字分隔符）的常量，属于弱类型（Weak）。逗号 `,`、句点 `.` 等用于分隔数字的字符双向类别是 `CS`，`Character.getDirectionality(char)` 对它们返回这个值。

## 字段值

类型 `byte`，值为 `7`，表示双向类别 `CS`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-common-number-separator-basic -->
```java
char cs = ',';
System.out.println("DIRECTIONALITY_COMMON_NUMBER_SEPARATOR = "
        + Character.DIRECTIONALITY_COMMON_NUMBER_SEPARATOR);
// => DIRECTIONALITY_COMMON_NUMBER_SEPARATOR = 7
System.out.println("',' 的 getDirectionality = " + Character.getDirectionality(cs));
// => ',' 的 getDirectionality = 7
System.out.println("getDirectionality(',') == DIRECTIONALITY_COMMON_NUMBER_SEPARATOR -> "
        + (Character.getDirectionality(cs) == Character.DIRECTIONALITY_COMMON_NUMBER_SEPARATOR));
// => getDirectionality(',') == DIRECTIONALITY_COMMON_NUMBER_SEPARATOR -> true
System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality('0')
        + "，是 CS -> "
        + (Character.getDirectionality('0') == Character.DIRECTIONALITY_COMMON_NUMBER_SEPARATOR));
// => '0' 的 getDirectionality = 3，是 CS -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_COMMON_NUMBER_SEPARATOR}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR}}：欧洲数字分隔符的双向类别
- [`Character`](../index.md)：这个类型的全部成员
