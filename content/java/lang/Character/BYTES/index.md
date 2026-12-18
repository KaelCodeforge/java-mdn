---
title: BYTES
compat: java.lang.Character#BYTES
---

# BYTES

```java
public static final int BYTES
```

## 描述

`char` 的字节数常量：一个 `char` 占 16 位，按无符号二进制表示即 2 个字节。

## 字段值

类型 `int`，编译期常量，值为 `2`，定义式为 `SIZE / Byte.SIZE`（`16 / 8`）。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#bytes-basic -->
```java
System.out.println("Character.BYTES   = " + Character.BYTES);
// => Character.BYTES   = 2
System.out.println("Character.SIZE    = " + Character.SIZE);
// => Character.SIZE    = 16
System.out.println("SIZE / Byte.SIZE  = " + (Character.SIZE / Byte.SIZE));
// => SIZE / Byte.SIZE  = 2
System.out.println("BYTES == 2        -> " + (Character.BYTES == 2));
// => BYTES == 2        -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#BYTES}}

## 参见

- {{Jref java.lang.Character#SIZE}}：同类的位宽常量，`char` 为 16 位
- {{Jref java.lang.Character#getType}}：按字符取通用类别
- [`Character`](../index.md)：这个类型的全部成员
