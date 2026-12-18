---
title: DIRECTIONALITY_UNDEFINED
compat: java.lang.Character#DIRECTIONALITY_UNDEFINED
---

# DIRECTIONALITY_UNDEFINED

```java
public static final byte DIRECTIONALITY_UNDEFINED
```

## 描述

未定义双向类别的标志值。方向类别在 Unicode 规范中没有定义的 `char` 值，`Character.getDirectionality` 会返回这个常量，而不是某个有效类别。

## 字段值

类型 `byte`，值为 `-1`。它充当错误或未知标记；未分配码点如 U+FFFF 的 `getDirectionality` 返回它。

## 示例

<!-- doctest java/lang/Character/CharacterFieldBidiExamples.java#directionality-undefined-basic -->
```java
char undef = '\uFFFF';
System.out.println("DIRECTIONALITY_UNDEFINED = " + Character.DIRECTIONALITY_UNDEFINED);
// => DIRECTIONALITY_UNDEFINED = -1
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) undef)
        + Character.getDirectionality(undef));
// => U+FFFF 的 getDirectionality = -1
System.out.println("getDirectionality(U+FFFF) == DIRECTIONALITY_UNDEFINED -> "
        + (Character.getDirectionality(undef) == Character.DIRECTIONALITY_UNDEFINED));
// => getDirectionality(U+FFFF) == DIRECTIONALITY_UNDEFINED -> true
System.out.println("getDirectionality(U+10FFFF) = " + Character.getDirectionality(0x10FFFF));
// => getDirectionality(U+10FFFF) = -1
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 UNDEFINED -> "
        + (Character.getDirectionality('A') == Character.DIRECTIONALITY_UNDEFINED));
// => 'A' 的 getDirectionality = 0，是 UNDEFINED -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_UNDEFINED}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT}}：一个有效的强方向类别，可作对照
- [`Character`](../index.md)：这个类型的全部成员
