---
title: BYTES
compat: java.lang.Long#BYTES
---

# BYTES

```java
public static final int BYTES
```

## 描述

`Long.BYTES` 是表示一个 `long` 值所需的字节数，恒为 `8`（等于 `SIZE / Byte.SIZE`）。写缓冲区大小、解析二进制布局时用它代替魔法数字 `8`。

## 字段值

类型为 `int` 的类常量，值为 `64 / 8 = 8`。声明为 `public static final`，属于 `Long` 类本身，不是实例字段。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#field-bytes -->
```java
System.out.println("Long.BYTES = " + Long.BYTES);
// => Long.BYTES = 8
System.out.println("Long.SIZE / 8 = " + (Long.SIZE / 8));
// => Long.SIZE / 8 = 8
System.out.println("SIZE == BYTES * 8: " + (Long.SIZE == Long.BYTES * 8));
// => SIZE == BYTES * 8: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#BYTES}}

## 参见

- {{Jref java.lang.Long#SIZE}}：位数 `64`
- {{Jref java.lang.Long#MAX_VALUE}}：一个 `long` 能表示的最大值
- [`Long`](../index.md)：这个类型的全部成员
