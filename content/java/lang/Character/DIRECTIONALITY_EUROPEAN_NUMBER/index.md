---
title: DIRECTIONALITY_EUROPEAN_NUMBER
compat: java.lang.Character#DIRECTIONALITY_EUROPEAN_NUMBER
---

# DIRECTIONALITY_EUROPEAN_NUMBER

```java
public static final byte DIRECTIONALITY_EUROPEAN_NUMBER
```

## 描述

Unicode 双向类别 `EN`（European Number，欧洲数字）的常量，属于弱类型（Weak）。ASCII 数字 `0` 到 `9` 的双向类别是 `EN`，`Character.getDirectionality('0')` 返回这个值。

## 字段值

类型 `byte`，值为 `3`，表示双向类别 `EN`。同样是十进制数字，阿拉伯-印度数字的双向类别是 `AN`，而 ASCII 数字是 `EN`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-european-number-basic -->
```java
char en = '0';
System.out.println("DIRECTIONALITY_EUROPEAN_NUMBER = " + Character.DIRECTIONALITY_EUROPEAN_NUMBER);
// => DIRECTIONALITY_EUROPEAN_NUMBER = 3
System.out.println("'0' 的 getDirectionality = " + Character.getDirectionality(en));
// => '0' 的 getDirectionality = 3
System.out.println("getDirectionality('0') == DIRECTIONALITY_EUROPEAN_NUMBER -> "
        + (Character.getDirectionality(en) == Character.DIRECTIONALITY_EUROPEAN_NUMBER));
// => getDirectionality('0') == DIRECTIONALITY_EUROPEAN_NUMBER -> true
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 EN -> " + (Character.getDirectionality('A') == Character.DIRECTIONALITY_EUROPEAN_NUMBER));
// => 'A' 的 getDirectionality = 0，是 EN -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_EUROPEAN_NUMBER}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_ARABIC_NUMBER}}：阿拉伯数字的双向类别
- [`Character`](../index.md)：这个类型的全部成员
