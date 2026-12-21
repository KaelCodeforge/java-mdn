---
title: reverseBytes()
compat: java.lang.Short#reverseBytes
---

# reverseBytes()

```java
public static short reverseBytes(short value)
```

## 描述

`Short` 的静态方法 **`reverseBytes(short)`** 返回把指定 `short` 值的二进制补码表示中高、低两个字节交换后的结果。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要交换字节的 <code>short</code> 值。</dd>
</dl>

## 返回值

返回 `short`：把 `value` 的高 8 位与低 8 位互换得到的结果。例如 `0x1234` 变成 `0x3412`，`0x00FF` 变成 `0xFF00`（即 `-256`）。对同一结果再调用一次 `reverseBytes` 会还原为原值。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#reverseBytes-basic -->
```java
short v = (short) 0x1234;
short r = Short.reverseBytes(v);
System.out.println("reverseBytes(0x1234) = 0x" + Integer.toHexString(r & 0xFFFF));
// => reverseBytes(0x1234) = 0x3412
System.out.println("reverseBytes(0x00FF) = " + Short.reverseBytes((short) 0x00FF));
// => reverseBytes(0x00FF) = -256
System.out.println("再反转一次还原: " + (Short.reverseBytes(r) == v));
// => 再反转一次还原: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#reverseBytes}}

## 参见

- {{Jref java.lang.Integer#reverseBytes}} —— `int` 版本的字节反转
- {{Jref java.lang.Long#reverseBytes}} —— `long` 版本的字节反转
- [`Short`](../index.md) —— 这个类型的全部成员
