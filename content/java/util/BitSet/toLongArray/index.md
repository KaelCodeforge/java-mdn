---
title: toLongArray()
compat: java.util.BitSet#toLongArray
---

# toLongArray()

```java
public long[] toLongArray()
```

## 描述

`BitSet` 的 **`toLongArray`** 返回一个新数组，里面按小端顺序装着这个位集的全部置位信息：第 `i` 个 `long` 的第 `b` 位为 1，当且仅当位集的下标 `i * 64 + b` 为 `true`。

它与 {{Jref java.util.BitSet#valueOf}} 的 `long[]` 重载互为逆操作，适合把位集序列化成紧凑的二进制数据；如果只需要打印有哪些下标，用 {{Jref java.util.BitSet#toString}} 更直观。

## 返回值

返回一个**新建**的 `long[]`，内容是这个位集的小端表示。数组长度与位集的逻辑长度 `length()` 满足：

```text
longs.length == (s.length() + 63) / 64
s.get(n) == ((longs[n / 64] & (1L << (n % 64))) != 0)   对 0 <= n < 64 * longs.length
```

空位集（没有任何置位）返回长度为 0 的数组。返回的数组是副本，修改它不会影响位集本身；每次调用都会分配新数组。

## 示例

置位跨两个 `long` 字时的结果：

<!-- doctest java/util/BitSet/BitSetJob041.java#toLongArray-basic -->
```java
{
BitSet s = of(0, 1, 63, 64);
long[] longs = s.toLongArray();
System.out.println("{0,1,63,64} toLongArray() 长度 -> " + longs.length + "（(length()+63)/64 = " + ((s.length() + 63) / 64) + "）");
// => {0,1,63,64} toLongArray() 长度 -> 2（(length()+63)/64 = 2）
System.out.println("longs[0] 十六进制 -> " + String.format("0x%016x", longs[0]) + "（bit0、bit1、bit63）");
// => longs[0] 十六进制 -> 0x8000000000000003（bit0、bit1、bit63）
System.out.println("longs[1] 十六进制 -> " + String.format("0x%016x", longs[1]) + "（bit64 落在第 1 个 long 的 bit0）");
// => longs[1] 十六进制 -> 0x0000000000000001（bit64 落在第 1 个 long 的 bit0）
System.out.println("按公式还原 s.get(64) -> " + ((longs[64 / 64] & (1L << (64 % 64))) != 0));
// => 按公式还原 s.get(64) -> true
System.out.println("空 BitSet toLongArray() 长度 -> " + new BitSet().toLongArray().length);
// => 空 BitSet toLongArray() 长度 -> 0
longs[0] = 0L;
System.out.println("改返回数组后原 BitSet 不变 -> " + s);
// => 改返回数组后原 BitSet 不变 -> {0, 1, 63, 64}
}
```
<!-- /doctest -->

与 `valueOf` 往返，以及返回数组是副本：

<!-- doctest java/util/BitSet/BitSetJob041.java#toLongArray-roundtrip -->
```java
{
BitSet src = of(0, 5, 64, 130);
BitSet restored = BitSet.valueOf(src.toLongArray());
System.out.println("toLongArray 再 valueOf 还原 -> " + restored + "，equals=" + src.equals(restored));
// => toLongArray 再 valueOf 还原 -> {0, 5, 64, 130}，equals=true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#toLongArray}}

## 参见

- {{Jref java.util.BitSet#toByteArray}}：同样的内容按字节打包
- {{Jref java.util.BitSet#valueOf}}：从 `long[]` 等输入还原一个位集
- {{Jref java.util.BitSet#length}}：数组长度由它决定
- [`BitSet`](../index.md)：这个类型的全部成员
