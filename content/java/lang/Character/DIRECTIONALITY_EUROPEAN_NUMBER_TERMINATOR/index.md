---
title: DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR
compat: java.lang.Character#DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR
---

# DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR

```java
public static final byte DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR
```

## 描述

Unicode 双向类别 `ET`（European Number Terminator，欧洲数字终结符）的常量，属于弱类型（Weak）。井号 `#`、货币符号 `$` 等与数字组合的符号双向类别是 `ET`，`Character.getDirectionality('#')` 返回这个值。

## 字段值

类型 `byte`，值为 `5`，表示双向类别 `ET`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-european-number-terminator-basic -->
```java
char et = '#';
System.out.println("DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR = "
        + Character.DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR);
// => DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR = 5
System.out.println("'#' 的 getDirectionality = " + Character.getDirectionality(et));
// => '#' 的 getDirectionality = 5
System.out.println("getDirectionality('#') == DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR -> "
        + (Character.getDirectionality(et) == Character.DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR));
// => getDirectionality('#') == DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR -> true
System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality('0')
        + "，是 ET -> "
        + (Character.getDirectionality('0') == Character.DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR));
// => '0' 的 getDirectionality = 3，是 ET -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_EUROPEAN_NUMBER}}：欧洲数字的双向类别
- [`Character`](../index.md)：这个类型的全部成员
