---
title: DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE
compat: java.lang.Character#DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE
---

# DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE

```java
public static final byte DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE
```

## 描述

Unicode 双向类别 `LRO`（Left-to-Right Override，从左到右覆盖）的常量，属于强类型（Strong）。格式化字符 U+202D 的双向类别是 `LRO`，`Character.getDirectionality('\u202D')` 返回这个值。

## 字段值

类型 `byte`，值为 `15`，表示双向类别 `LRO`。和 `LRE` 一样是双向算法里的格式控制字符，区别在于覆盖会强制把后续字符按从左到右的方向显示，直到对应的 `PDF`（U+202C）。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-left-to-right-override-basic -->
```java
char lro = '\u202D';
System.out.println("DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE = "
        + Character.DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE);
// => DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE = 15
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) lro)
        + Character.getDirectionality(lro));
// => U+202D 的 getDirectionality = 15
System.out.println("getDirectionality(LRO) == DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE -> "
        + (Character.getDirectionality(lro) == Character.DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE));
// => getDirectionality(LRO) == DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE -> true
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 LRO -> "
        + (Character.getDirectionality('A') == Character.DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE));
// => 'A' 的 getDirectionality = 0，是 LRO -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_POP_DIRECTIONAL_FORMAT}}：结束覆盖的格式控制字符
- [`Character`](../index.md)：这个类型的全部成员
