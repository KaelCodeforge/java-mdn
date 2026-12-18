---
title: rotateRight()
compat: java.lang.Long#rotateRight
---

# rotateRight()

```java
public static long rotateRight(long value, int distance)
```

## 描述

返回把指定 `long` 的二进制补码表示循环右移指定位数后得到的值。从右边（低位）移出去的位会从左边（高位）重新进来，不丢位，与普通 `>>>` 不同。

几条等价关系：

- 负距离的右移等价于左移：`rotateRight(value, -distance) == rotateLeft(value, distance)`。
- 旋转 64 的任何整数倍都是原地不动，因此只用到 `distance` 的低 6 位，即使 `distance` 是负数也成立：`rotateRight(value, distance) == rotateRight(value, distance & 0x3F)`。

没有异常，距离超出 0 到 63 也不会报错，而是按上述取模规则处理。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要循环右移的值。</dd>
<dt><code>distance</code></dt>
<dd>循环右移的位数，可以为负数。</dd>
</dl>

## 返回值

返回循环右移后的 `long`；只用到 `distance` 的低 6 位，负距离等价于反向旋转。

## 示例

<!-- doctest java/lang/Long/LongExtrasBits.java#rotate-right -->
```java
System.out.println("3 循环右移 1 位：" + Long.toHexString(Long.rotateRight(3L, 1)));
// => 3 循环右移 1 位：8000000000000001
System.out.println("3 普通右移 1 位：" + (3L >>> 1));
// => 3 普通右移 1 位：1
System.out.println("rotateRight(1, -1) == rotateLeft(1, 1)：" + (Long.rotateRight(1L, -1) == Long.rotateLeft(1L, 1)));
// => rotateRight(1, -1) == rotateLeft(1, 1)：true
System.out.println("旋转 65 位等于旋 1 位：" + Long.toHexString(Long.rotateRight(1L, 65)));
// => 旋转 65 位等于旋 1 位：8000000000000000
```
<!-- /doctest -->

`3L` 循环右移 1 位后最低位绕到最高位，得到 `0x8000000000000001L`；而普通右移 `3L >>> 1` 丢掉最低位，只剩 `1`。

## 版本兼容性

{{Compat java.lang.Long#rotateRight}}

## 参见

- {{Jref java.lang.Long#rotateLeft}}：反方向循环移位
- {{Jref java.lang.Long#reverse}}：颠倒全部位序
- {{Jref java.lang.Integer#rotateRight}}：32 位版本
- [`Long`](../index.md) —— 这个类型的全部成员
