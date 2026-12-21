---
title: SIZE
compat: java.lang.Character#SIZE
---

# SIZE

```java
public static final int SIZE
```

## 描述

`Character` 的 **`SIZE`** 常量是 `char` 值按无符号二进制表示时所使用的位数，固定为 `16`。

## 字段值

类型 `int`，编译期常量，值为 `16`。

一个 `char` 是一个 16 位的 UTF-16 码元，能表示 `0` 到 `65535`，所以比特数为 `16`，与 `Short.SIZE` 相等。想按字节算，一个 `char` 占 `SIZE / Byte.SIZE` 即 `2` 个字节，对应 {{Jref java.lang.Character#BYTES}}。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#size-basic -->
```java
System.out.println("Character.SIZE = " + Character.SIZE);
// => Character.SIZE = 16
System.out.println("SIZE == Short.SIZE -> " + (Character.SIZE == Short.SIZE));
// => SIZE == Short.SIZE -> true
System.out.println("(1 << SIZE) - 1 == 0xFFFF -> "
        + (((1 << Character.SIZE) - 1) == 0xFFFF));
// => (1 << SIZE) - 1 == 0xFFFF -> true
System.out.println("SIZE / Byte.SIZE -> " + (Character.SIZE / Byte.SIZE));
// => SIZE / Byte.SIZE -> 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#SIZE}}

## 参见

- {{Jref java.lang.Character#BYTES}}：一个 `char` 占用的字节数 `2`
- {{Jref java.lang.Character#MAX_VALUE}}：16 位无符号最大值 `'\uFFFF'`
- [`Character`](../index.md)：这个类型的全部成员
