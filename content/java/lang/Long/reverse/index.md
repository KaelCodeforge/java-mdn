---
title: reverse()
compat: java.lang.Long#reverse
---

# reverse()

```java
public static long reverse(long value)
```

## 描述

返回把指定 `long` 的二进制补码表示中的位序完全颠倒后得到的值：第 63 位与第 0 位互换，第 62 位与第 1 位互换，依此类推，一共 64 位。

只反转比特，不反转字节顺序：`reverse(1L)` 把唯一的 1 从最低位送到最高位，得到 `Long.MIN_VALUE`；`reverse(-1L)` 仍是 `-1L`；0 仍是 0。对同一个值调用两次会还原成原值。

按字节或按位循环移动分别见 `reverseBytes`、`rotateLeft`、`rotateRight`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要反转各位的值。</dd>
</dl>

## 返回值

返回位序反转后的 `long`。

## 示例

<!-- doctest java/lang/Long/LongExtrasBits.java#reverse-bits -->
```java
System.out.println("reverse(0) = " + Long.reverse(0L));
// => reverse(0) = 0
System.out.println("reverse(1) = " + Long.reverse(1L));
// => reverse(1) = -9223372036854775808
System.out.println("reverse(1) 的十六进制：" + Long.toHexString(Long.reverse(1L)));
// => reverse(1) 的十六进制：8000000000000000
System.out.println("reverse(0x0123456789ABCDEF) = " + Long.toHexString(Long.reverse(0x0123456789ABCDEFL)));
// => reverse(0x0123456789ABCDEF) = f7b3d591e6a2c480
System.out.println("反两遍还原：" + (Long.reverse(Long.reverse(0x0123456789ABCDEFL)) == 0x0123456789ABCDEFL));
// => 反两遍还原：true
```
<!-- /doctest -->

`reverse(0x0123456789ABCDEFL)` 的十六进制结果是 `f7b3d591e6a2c480`。

## 版本兼容性

{{Compat java.lang.Long#reverse}}

## 参见

- {{Jref java.lang.Long#reverseBytes}}：反转字节顺序
- {{Jref java.lang.Long#rotateLeft}}：循环左移，不颠倒位序
- {{Jref java.lang.Long#rotateRight}}：循环右移
- {{Jref java.lang.Integer#reverse}}：32 位版本
- [`Long`](../index.md) —— 这个类型的全部成员
