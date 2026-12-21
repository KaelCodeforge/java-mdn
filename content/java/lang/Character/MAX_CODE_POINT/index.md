---
title: MAX_CODE_POINT
compat: java.lang.Character#MAX_CODE_POINT
---

# MAX_CODE_POINT

```java
public static final int MAX_CODE_POINT
```

## 描述

Unicode 码点的最大值，常量的值是 `0x10FFFF`（十进制 `1114111`）。`Character.isValidCodePoint` 只接受 `MIN_CODE_POINT` 到 `MAX_CODE_POINT` 之间的值，超出这个范围的整数不是合法码点。

## 字段值

类型 `int`，值为 `1114111`（`U+10FFFF`）。它不在基本多文种平面内，用 `Character.toChars` 编码成 UTF-16 时占两个 `char`，即一对代理项。

## 示例

<!-- doctest java/lang/Character/CharacterFieldLimitExamples.java#max-code-point-basic -->
```java
System.out.println("MAX_CODE_POINT = " + Character.MAX_CODE_POINT);
// => MAX_CODE_POINT = 1114111
System.out.println(String.format("MAX_CODE_POINT 十六进制 = U+%06X", Character.MAX_CODE_POINT));
// => MAX_CODE_POINT 十六进制 = U+10FFFF
System.out.println("isValidCodePoint(MAX_CODE_POINT) -> "
        + Character.isValidCodePoint(Character.MAX_CODE_POINT));
// => isValidCodePoint(MAX_CODE_POINT) -> true
System.out.println("isValidCodePoint(MAX_CODE_POINT + 1) -> "
        + Character.isValidCodePoint(Character.MAX_CODE_POINT + 1));
// => isValidCodePoint(MAX_CODE_POINT + 1) -> false
System.out.println("toChars(MAX_CODE_POINT).length -> "
        + Character.toChars(Character.MAX_CODE_POINT).length);
// => toChars(MAX_CODE_POINT).length -> 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MAX_CODE_POINT}}

## 参见

- {{Jref java.lang.Character#MIN_CODE_POINT}}：Unicode 码点的最小值
- {{Jref java.lang.Character#isValidCodePoint}}：判断一个 int 是否落在合法码点范围内
- {{Jref java.lang.Character#toChars}}：把码点转换为 UTF-16 的 char 数组
- [`Character`](../index.md)：这个类型的全部成员
