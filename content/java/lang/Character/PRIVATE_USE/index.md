---
title: PRIVATE_USE
compat: java.lang.Character#PRIVATE_USE
---

# PRIVATE_USE

```java
public static final byte PRIVATE_USE
```

## 描述

`Character` 的 **`PRIVATE_USE`** 常量是 Unicode 通用类别「私用区」（Private Use）的类别值，固定为 `18`。

## 字段值

类型 `byte`，编译期常量，值为 `18`，对应 Unicode 通用类别 `Co`（Private_Use）。

私用区里的码位保留给应用程序按自己的约定赋予含义，Unicode 标准没有为它们规定统一的字形，因此不适合在公开交换的文本里使用。BMP 内的私用区是 `U+E000` 到 `U+F8FF`，例如 U+E000 的类别就是私用区。{{Jref java.lang.Character#getType-char}} 返回这个常量时，表示传入的字符属于私用区。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#private-use-basic -->
```java
char co = '\uE000';
System.out.println("PRIVATE_USE = " + Character.PRIVATE_USE);
// => PRIVATE_USE = 18
System.out.println(String.format("U+%04X 的 getType = ", (int) co) + Character.getType(co));
// => U+E000 的 getType = 18
System.out.println("getType(U+E000) == PRIVATE_USE -> "
        + (Character.getType(co) == Character.PRIVATE_USE));
// => getType(U+E000) == PRIVATE_USE -> true
System.out.println("'A' 的 getType = " + Character.getType('A')
        + "，是 Co 吗 -> " + (Character.getType('A') == Character.PRIVATE_USE));
// => 'A' 的 getType = 1，是 Co 吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#PRIVATE_USE}}

## 参见

- {{Jref java.lang.Character#getType-char}}：查询字符的 Unicode 通用类别
- {{Jref java.lang.Character#SURROGATE}}：代理项类别
- {{Jref java.lang.Character#CONTROL}}：控制字符类别
- [`Character`](../index.md)：这个类型的全部成员
