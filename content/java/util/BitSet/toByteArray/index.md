---
title: toByteArray()
compat: java.util.BitSet#toByteArray
---

# toByteArray()

```java
public byte[] toByteArray()
```

## 描述

`BitSet` 的 **`toByteArray`** 返回一个包含位集中所有位的新字节数组，采用**小端（little-endian）**表示。

更精确地说，设 `byte[] bytes = s.toByteArray();`，则：

- `bytes.length == (s.length() + 7) / 8`；
- 对所有 `n < 8 * bytes.length`，都有 `s.get(n) == ((bytes[n / 8] & (1 << (n % 8))) != 0)`。

也就是说，位下标 `n` 落在第 `n / 8` 个字节的第 `n % 8` 位（从最低位算起）；数组长度刚好覆盖最高置位，不含多余的零字节。位集中没有任何置位时返回长度为 0 的数组。

## 返回值

返回一个新的 `byte[]`，以每个字节低位在前的形式包含全部位；空位集返回长度为 `0` 的数组。每次调用都返回新数组，修改它不会影响位集。

## 示例

置位 `0、1、7、8` 得到两个字节 `83 01`，并按键位公式反查：

<!-- doctest java/util/BitSet/BitSetJob040.java#toByteArray-basic -->
```java
BitSet bytes = of(0, 1, 7, 8);
byte[] arr = bytes.toByteArray();
System.out.println("{0,1,7,8} toByteArray() 长度 -> " + arr.length + "，字节 -> " + hex(arr));
// => {0,1,7,8} toByteArray() 长度 -> 2，字节 -> 83 01
System.out.println("bit0 对应第 0 字节 bit0 -> " + ((arr[0] & (1 << (0 % 8))) != 0));
// => bit0 对应第 0 字节 bit0 -> true
System.out.println("bit8 对应第 1 字节 bit0 -> " + ((arr[1] & (1 << (8 % 8))) != 0));
// => bit8 对应第 1 字节 bit0 -> true
System.out.println("空 BitSet toByteArray() 长度 -> " + new BitSet().toByteArray().length);
// => 空 BitSet toByteArray() 长度 -> 0
System.out.println("只置 bit8 -> 长度 " + of(8).toByteArray().length + "，字节 -> " + hex(of(8).toByteArray()));
// => 只置 bit8 -> 长度 2，字节 -> 00 01
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#toByteArray}}

## 参见

- {{Jref java.util.BitSet#valueOf-byte}} —— 从字节数组还原位集
- {{Jref java.util.BitSet#toLongArray}} —— 以 `long` 数组表示全部位
- {{Jref java.util.BitSet#length}} —— 决定返回数组长度的逻辑长度
- [`BitSet`](../index.md) —— 这个类型的全部成员
