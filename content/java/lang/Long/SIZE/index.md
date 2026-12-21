---
title: SIZE
compat: java.lang.Long#SIZE
---

# SIZE

```java
public static final int SIZE
```

## 描述

`Long.SIZE` 是 `long` 值的二进制补码表示所占的位数，恒为 `64`。

## 字段值

类型为 `int` 的类常量，值为 `64`。`BYTES` 就是 `SIZE / Byte.SIZE`。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#field-size -->
```java
System.out.println("Long.SIZE = " + Long.SIZE);
// => Long.SIZE = 64
System.out.println("Long.SIZE == Long.BYTES * 8: " + (Long.SIZE == Long.BYTES * 8));
// => Long.SIZE == Long.BYTES * 8: true
System.out.println("Long.MAX_VALUE 的二进制位数: " + Long.toBinaryString(Long.MAX_VALUE).length());
// => Long.MAX_VALUE 的二进制位数: 63
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#SIZE}}

## 参见

- {{Jref java.lang.Long#BYTES}}：字节数 `8`
- {{Jref java.lang.Long#MAX_VALUE}}：最大值
- [`Long`](../index.md)：这个类型的全部成员
