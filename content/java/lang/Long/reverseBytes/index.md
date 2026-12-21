---
title: reverseBytes()
compat: java.lang.Long#reverseBytes
---

# reverseBytes()

```java
public static long reverseBytes(long value)
```

## 描述

返回把指定 `long` 的二进制补码表示中的字节顺序颠倒后得到的值：8 个字节整体反转，最低位字节变成最高位字节，最高位字节变成最低位字节。

不做符号扩展之类处理，只是把 8 个字节倒过来；对同一个值调用两次会还原。它常用于大端序与小端序之间的字节序调整。

`reverseBytes(0x0102030405060708L)` 得到 `0x0807060504030201L`；`reverseBytes(Long.MIN_VALUE)` 得到 `0x80L`。注意用 `Long.toHexString` 打印时会省略前导 0，所以显示的十六进制会短于 16 位。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要反转字节顺序的值。</dd>
</dl>

## 返回值

返回字节序反转后的 `long`。

## 示例

<!-- doctest java/lang/Long/LongExtrasBits.java#reverse-bytes -->
```java
System.out.println("reverseBytes(0x0102030405060708) = " + Long.toHexString(Long.reverseBytes(0x0102030405060708L)));
// => reverseBytes(0x0102030405060708) = 807060504030201
System.out.println("reverseBytes(1) = " + Long.toHexString(Long.reverseBytes(1L)));
// => reverseBytes(1) = 100000000000000
System.out.println("reverseBytes(Long.MIN_VALUE) = " + Long.toHexString(Long.reverseBytes(Long.MIN_VALUE)));
// => reverseBytes(Long.MIN_VALUE) = 80
System.out.println("字节反转两遍还原：" + (Long.reverseBytes(Long.reverseBytes(0x0102030405060708L)) == 0x0102030405060708L));
// => 字节反转两遍还原：true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#reverseBytes}}

## 参见

- {{Jref java.lang.Long#reverse}}：反转全部 64 个比特
- {{Jref java.lang.Integer#reverseBytes}}：32 位版本
- [`Long`](../index.md) —— 这个类型的全部成员
