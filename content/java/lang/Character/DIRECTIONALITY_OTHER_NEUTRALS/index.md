---
title: DIRECTIONALITY_OTHER_NEUTRALS
compat: java.lang.Character#DIRECTIONALITY_OTHER_NEUTRALS
---

# DIRECTIONALITY_OTHER_NEUTRALS

```java
public static final byte DIRECTIONALITY_OTHER_NEUTRALS
```

## 描述

Unicode 双向类别 `ON`（Other Neutral，其他中性）的常量，属于中性类型（Neutral）。感叹号 `!`、问号 `?` 等既不属于数字也不属于字母的符号双向类别是 `ON`，`Character.getDirectionality('!')` 返回这个值。

## 字段值

类型 `byte`，值为 `13`，表示双向类别 `ON`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-other-neutrals-basic -->
```java
char on = '!';
System.out.println("DIRECTIONALITY_OTHER_NEUTRALS = " + Character.DIRECTIONALITY_OTHER_NEUTRALS);
// => DIRECTIONALITY_OTHER_NEUTRALS = 13
System.out.println("'!' 的 getDirectionality = " + Character.getDirectionality(on));
// => '!' 的 getDirectionality = 13
System.out.println("getDirectionality('!') == DIRECTIONALITY_OTHER_NEUTRALS -> "
        + (Character.getDirectionality(on) == Character.DIRECTIONALITY_OTHER_NEUTRALS));
// => getDirectionality('!') == DIRECTIONALITY_OTHER_NEUTRALS -> true
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 ON -> " + (Character.getDirectionality('A') == Character.DIRECTIONALITY_OTHER_NEUTRALS));
// => 'A' 的 getDirectionality = 0，是 ON -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_OTHER_NEUTRALS}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_WHITESPACE}}：另一类中性类型：空白
- [`Character`](../index.md)：这个类型的全部成员
