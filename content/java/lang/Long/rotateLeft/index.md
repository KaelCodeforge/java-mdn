---
title: rotateLeft()
compat: java.lang.Long#rotateLeft
---

# rotateLeft()

```java
public static long rotateLeft(long value, int distance)
```

## 描述

返回把指定 `long` 的二进制补码表示循环左移指定位数后得到的值。从左边（高位）移出去的位会从右边（低位）重新进来，不丢位，与普通 `<<` 不同。

几条等价关系：

- 负距离的左移等价于右移：`rotateLeft(value, -distance) == rotateRight(value, distance)`。
- 旋转 64 的任何整数倍都是原地不动，因此只用到 `distance` 的低 6 位，即使 `distance` 是负数也成立：`rotateLeft(value, distance) == rotateLeft(value, distance & 0x3F)`。

没有异常，距离超出 0 到 63 也不会报错，而是按上述取模规则处理。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要循环左移的值。</dd>
<dt><code>distance</code></dt>
<dd>循环左移的位数，可以为负数。</dd>
</dl>

## 返回值

返回循环左移后的 `long`；只用到 `distance` 的低 6 位，负距离等价于反向旋转。

## 示例

<!-- doctest java/lang/Long/LongExtrasBits.java#rotate-left -->
```java
System.out.println("0x8000000000000001 循环左移 1 位：" + Long.toHexString(Long.rotateLeft(0x8000000000000001L, 1)));
// => 0x8000000000000001 循环左移 1 位：3
System.out.println("同样普通左移会丢掉最高位：" + Long.toHexString(0x8000000000000001L << 1));
// => 同样普通左移会丢掉最高位：2
System.out.println("旋转 64 位等于没动：" + Long.toHexString(Long.rotateLeft(0x8000000000000001L, 64)));
// => 旋转 64 位等于没动：8000000000000001
System.out.println("rotateLeft(1, -1) == rotateRight(1, 1)：" + (Long.rotateLeft(1L, -1) == Long.rotateRight(1L, 1)));
// => rotateLeft(1, -1) == rotateRight(1, 1)：true
System.out.println("rotateLeft(1, -1) = " + Long.toHexString(Long.rotateLeft(1L, -1)));
// => rotateLeft(1, -1) = 8000000000000000
```
<!-- /doctest -->

`0x8000000000000001L` 循环左移 1 位后最高位绕回最低位，结果变成 `0x3L`；同样的数做普通左移，最高位直接丢失，只剩 `0x2L`。

## 版本兼容性

{{Compat java.lang.Long#rotateLeft}}

## 参见

- {{Jref java.lang.Long#rotateRight}}：反方向循环移位
- {{Jref java.lang.Long#reverse}}：颠倒全部位序
- {{Jref java.lang.Integer#rotateLeft}}：32 位版本
- [`Long`](../index.md) —— 这个类型的全部成员
