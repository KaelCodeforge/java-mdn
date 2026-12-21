---
title: OTHER_NUMBER
compat: java.lang.Character#OTHER_NUMBER
---

# OTHER_NUMBER

```java
public static final byte OTHER_NUMBER
```

## 描述

`Character` 的 **`OTHER_NUMBER`** 常量是 Unicode 通用类别「其他数字」（Other Number）的类别值，固定为 `11`。

## 字段值

类型 `byte`，编译期常量，值为 `11`，对应 Unicode 通用类别 `No`（Other_Number）。

其他数字指十进制数字以外的数字字符，例如上标数字 `²`（U+00B2）、分数 `½`（U+00BD）、带圈数字、罗马数字等。`'0'` 到 `'9'` 以及各文字系统的十进制数字属于 `DECIMAL_DIGIT_NUMBER`（`Nd`），字母数字（如罗马数字的字母形式）属于 `LETTER_NUMBER`（`Nl`），都不属于此类。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符属于其他数字。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#other-number-basic -->
```java
char no = '\u00B2';
System.out.println("OTHER_NUMBER = " + Character.OTHER_NUMBER);
// => OTHER_NUMBER = 11
System.out.println(String.format("U+%04X 的 getType = ", (int) no) + Character.getType(no));
// => U+00B2 的 getType = 11
System.out.println("getType(U+00B2) == OTHER_NUMBER -> "
        + (Character.getType(no) == Character.OTHER_NUMBER));
// => getType(U+00B2) == OTHER_NUMBER -> true
System.out.println("'2' 的 getType = " + Character.getType('2')
        + "，是 No 吗 -> " + (Character.getType('2') == Character.OTHER_NUMBER));
// => '2' 的 getType = 9，是 No 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#OTHER_NUMBER}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#DECIMAL_DIGIT_NUMBER}}：十进制数字类别
- {{Jref java.lang.Character#LETTER_NUMBER}}：字母数字类别
- [`Character`](../index.md)：这个类型的全部成员
