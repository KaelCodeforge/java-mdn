---
title: DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR
compat: java.lang.Character#DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR
---

# DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR

```java
public static final byte DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR
```

## 描述

Unicode 双向类别 `ES`（European Number Separator，欧洲数字分隔符）的常量，属于弱类型（Weak）。正号 `+`、负号 `-` 等紧邻欧洲数字的符号双向类别是 `ES`，`Character.getDirectionality('+')` 返回这个值。

## 字段值

类型 `byte`，值为 `4`，表示双向类别 `ES`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-european-number-separator-basic -->
```java
char es = '+';
System.out.println("DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR = "
        + Character.DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR);
// => DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR = 4
System.out.println("'+' 的 getDirectionality = " + Character.getDirectionality(es));
// => '+' 的 getDirectionality = 4
System.out.println("getDirectionality('+') == DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR -> "
        + (Character.getDirectionality(es) == Character.DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR));
// => getDirectionality('+') == DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR -> true
System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality('0')
        + "，是 ES -> "
        + (Character.getDirectionality('0') == Character.DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR));
// => '0' 的 getDirectionality = 3，是 ES -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_COMMON_NUMBER_SEPARATOR}}：通用数字分隔符的双向类别
- [`Character`](../index.md)：这个类型的全部成员
