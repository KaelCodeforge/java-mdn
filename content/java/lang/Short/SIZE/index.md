---
title: SIZE
compat: java.lang.Short#SIZE
---

# SIZE

```java
public static final int SIZE
```

## 描述

`Short` 的 **`SIZE`** 常量表示一个 `short` 值在二进制补码形式下占用的位数，值为 `16`。

## 字段值

类型 `int`，值为 `16`。标记为 `static final`，属于类本身，是编译期常量。一个 `short` 是 16 位，也就是 2<sup>16</sup> = 65536 个可能取值；字节数见 {{Jref java.lang.Short#BYTES}}。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#SIZE-basic -->
```java
System.out.println("Short.SIZE = " + Short.SIZE);
// => Short.SIZE = 16
System.out.println("Integer.SIZE / Short.SIZE = " + (Integer.SIZE / Short.SIZE));
// => Integer.SIZE / Short.SIZE = 2
System.out.println("1 << Short.SIZE = " + (1 << Short.SIZE));
// => 1 << Short.SIZE = 65536
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#SIZE}}

## 参见

- {{Jref java.lang.Short#BYTES}} —— 字节数，`SIZE / 8`
- {{Jref java.lang.Integer#SIZE}} —— `int` 的位数
- [`Short`](../index.md) —— 这个类型的全部成员
