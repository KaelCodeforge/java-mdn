---
title: DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE
compat: java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE
---

# DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE

```java
public static final byte DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE
```

## 描述

Unicode 双向类别 `RLO`（Right-to-Left Override，从右到左覆盖）的常量，属于强类型（Strong）。格式控制字符 U+202E RIGHT-TO-LEFT OVERRIDE 的双向类别就是 `RLO`，它会强制其后的字符按从右到左的方向显示，直到对应的 `PDF`（U+202C）结束。

## 字段值

类型 `byte`，值为 `17`，表示双向类别 `RLO`。覆盖会改变字符的显示顺序而不是字符本身，解析不可信文本时留意这类控制字符可能被用来伪装扩展名或文件名。

## 示例

<!-- doctest java/lang/Character/CharacterFieldBidiExamples.java#directionality-right-to-left-override-basic -->
```java
char rlo = '\u202E';
System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE = "
        + Character.DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE);
// => DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE = 17
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) rlo)
        + Character.getDirectionality(rlo));
// => U+202E 的 getDirectionality = 17
System.out.println("getDirectionality(RLO) == DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE -> "
        + (Character.getDirectionality(rlo) == Character.DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE));
// => getDirectionality(RLO) == DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE -> true
System.out.println("U+202D 的 getDirectionality = " + Character.getDirectionality('\u202D')
        + "，是 RLO -> "
        + (Character.getDirectionality('\u202D') == Character.DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE));
// => U+202D 的 getDirectionality = 15，是 RLO -> false
System.out.println("U+202C 是弹出格式符 PDF，其方向类别 = " + Character.getDirectionality('\u202C'));
// => U+202C 是弹出格式符 PDF，其方向类别 = 18
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_POP_DIRECTIONAL_FORMAT}}：结束覆盖的格式控制字符 PDF
- [`Character`](../index.md)：这个类型的全部成员
