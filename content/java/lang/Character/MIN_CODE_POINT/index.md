---
title: MIN_CODE_POINT
compat: java.lang.Character#MIN_CODE_POINT
---

# MIN_CODE_POINT

```java
public static final int MIN_CODE_POINT
```

## 描述

Unicode 码点的最小值，常量 `U+0000`（十进制 `0`）。`Character.isValidCodePoint` 要求码点落在 `MIN_CODE_POINT` 与 `MAX_CODE_POINT` 之间。

## 字段值

类型 `int`，值为 `0`。它是最小的码点，不是增补码点的起点：增补码点从 U+10000 开始，见 `MIN_SUPPLEMENTARY_CODE_POINT`。

## 示例

<!-- doctest java/lang/Character/CharacterFieldLimitExamples.java#min-code-point-basic -->
```java
System.out.println("MIN_CODE_POINT = " + Character.MIN_CODE_POINT);
// => MIN_CODE_POINT = 0
System.out.println("isValidCodePoint(MIN_CODE_POINT) -> "
        + Character.isValidCodePoint(Character.MIN_CODE_POINT));
// => isValidCodePoint(MIN_CODE_POINT) -> true
System.out.println("isBmpCodePoint(MIN_CODE_POINT) -> "
        + Character.isBmpCodePoint(Character.MIN_CODE_POINT));
// => isBmpCodePoint(MIN_CODE_POINT) -> true
System.out.println("(char) MIN_CODE_POINT 的整数值 -> " + (int) (char) Character.MIN_CODE_POINT);
// => (char) MIN_CODE_POINT 的整数值 -> 0
System.out.println("isValidCodePoint(MIN_CODE_POINT - 1) -> "
        + Character.isValidCodePoint(Character.MIN_CODE_POINT - 1));
// => isValidCodePoint(MIN_CODE_POINT - 1) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MIN_CODE_POINT}}

## 参见

- {{Jref java.lang.Character#MAX_CODE_POINT}}：Unicode 码点的最大值
- {{Jref java.lang.Character#MIN_SUPPLEMENTARY_CODE_POINT}}：增补码点的最小值
- {{Jref java.lang.Character#isValidCodePoint}}：判断一个 int 是否落在合法码点范围内
- [`Character`](../index.md)：这个类型的全部成员
