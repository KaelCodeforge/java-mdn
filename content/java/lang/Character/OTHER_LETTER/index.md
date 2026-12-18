---
title: OTHER_LETTER
compat: java.lang.Character#OTHER_LETTER
---

# OTHER_LETTER

```java
public static final byte OTHER_LETTER
```

## 描述

`Character` 的 **`OTHER_LETTER`** 常量是 Unicode 通用类别「其他字母」（Other Letter）的类别值，固定为 `5`。

## 字段值

类型 `byte`，编译期常量，值为 `5`，对应 Unicode 通用类别 `Lo`（Other_Letter）。

其他字母指没有大小写之分的字母，覆盖范围很广：汉字、日文假名、谚文音节，以及泰文、阿拉伯文、希伯来文等文字系统中的字母，例如 `'中'`（U+4E2D）。有大小写区分的字母归入 `UPPERCASE_LETTER`、`LOWERCASE_LETTER` 或 {{Jref java.lang.Character#TITLECASE_LETTER}}，不归此类；{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符属于其他字母。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#other-letter-basic -->
```java
char lo = '中';
System.out.println("OTHER_LETTER = " + Character.OTHER_LETTER);
// => OTHER_LETTER = 5
System.out.println(String.format("U+%04X 的 getType = ", (int) lo) + Character.getType(lo));
// => U+4E2D 的 getType = 5
System.out.println("getType('中') == OTHER_LETTER -> "
        + (Character.getType(lo) == Character.OTHER_LETTER));
// => getType('中') == OTHER_LETTER -> true
System.out.println("'A' 的 getType = " + Character.getType('A')
        + "，是 Lo 吗 -> " + (Character.getType('A') == Character.OTHER_LETTER));
// => 'A' 的 getType = 1，是 Lo 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#OTHER_LETTER}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#TITLECASE_LETTER}}：带大小写的标题大写字母类别
- {{Jref java.lang.Character#OTHER_NUMBER}}：其他数字类别
- [`Character`](../index.md)：这个类型的全部成员
