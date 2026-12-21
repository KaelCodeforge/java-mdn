---
title: DIRECTIONALITY_BOUNDARY_NEUTRAL
compat: java.lang.Character#DIRECTIONALITY_BOUNDARY_NEUTRAL
---

# DIRECTIONALITY_BOUNDARY_NEUTRAL

```java
public static final byte DIRECTIONALITY_BOUNDARY_NEUTRAL
```

## 描述

Unicode 双向类别 `BN`（Boundary Neutral，边界中性）的常量，属于弱类型（Weak）。软连字符 U+00AD 等字符的双向类别是 `BN`，`Character.getDirectionality(char)` 对它们返回这个值。

## 字段值

类型 `byte`，值为 `9`，表示双向类别 `BN`。这类字符不参与视觉上的方向排布，在双向算法中通常被忽略或作为边界处理。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#directionality-boundary-neutral-basic -->
```java
char bn = '\u00AD';
System.out.println("DIRECTIONALITY_BOUNDARY_NEUTRAL = " + Character.DIRECTIONALITY_BOUNDARY_NEUTRAL);
// => DIRECTIONALITY_BOUNDARY_NEUTRAL = 9
System.out.println(String.format("U+%04X 的 getDirectionality = ", (int) bn)
        + Character.getDirectionality(bn));
// => U+00AD 的 getDirectionality = 9
System.out.println("getDirectionality(BN) == DIRECTIONALITY_BOUNDARY_NEUTRAL -> "
        + (Character.getDirectionality(bn) == Character.DIRECTIONALITY_BOUNDARY_NEUTRAL));
// => getDirectionality(BN) == DIRECTIONALITY_BOUNDARY_NEUTRAL -> true
System.out.println("'A' 的 getDirectionality = " + Character.getDirectionality('A')
        + "，是 BN -> " + (Character.getDirectionality('A') == Character.DIRECTIONALITY_BOUNDARY_NEUTRAL));
// => 'A' 的 getDirectionality = 0，是 BN -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#DIRECTIONALITY_BOUNDARY_NEUTRAL}}

## 参见

- {{Jref java.lang.Character#getDirectionality}}：取字符的双向类别，与本常量比较
- {{Jref java.lang.Character#DIRECTIONALITY_NONSPACING_MARK}}：另一类弱双向类型：非间距标记
- [`Character`](../index.md)：这个类型的全部成员
