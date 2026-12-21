---
title: hashCode()
compat: java.lang.Long#hashCode
---

# hashCode()

```java
public int hashCode()
public static int hashCode(long value)
```

## 描述

两个重载都返回 `long` 的哈希码：把 64 位值拆成高、低两个 32 位，做异或后取低 32 位，即 `(int)(value ^ (value >>> 32))`。实例方法 `hashCode()` 为当前 `Long` 对象计算哈希；静态方法 `hashCode(long)` 为任意 `long` 值计算，与实例方法结果兼容。

高 32 位与低 32 位相同的值（如 `0x0000000100000001L`）异或后为 `0`；相等 `Long` 对象一定得到相同哈希，符合 `equals` / `hashCode` 约定。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算哈希的 <code>long</code> 值（只有静态重载有参数）。</dd>
</dl>

## 返回值

返回 `int` 哈希码：

- `hashCode()`：等价于 `hashCode(longValue())`，即 `(int)(longValue() ^ (longValue() >>> 32))`；
- `hashCode(long value)`：`(int)(value ^ (value >>> 32))`。

## 示例

**实例重载与静态重载一致**

<!-- doctest java/lang/Long/LongJob24.java#hashCode-basic -->
```java
Long hOne = Long.valueOf(1L);
Long hCancelled = Long.valueOf(0x00000001_00000001L);
System.out.println("Long.valueOf(1L).hashCode() = " + hOne.hashCode());
// => Long.valueOf(1L).hashCode() = 1
System.out.println("高低 32 位相同则异或为 0: " + hCancelled.hashCode());
// => 高低 32 位相同则异或为 0: 0
System.out.println("静态方法 Long.hashCode(1L) = " + Long.hashCode(1L));
// => 静态方法 Long.hashCode(1L) = 1
System.out.println("实例方法与静态方法一致: " + (hOne.hashCode() == Long.hashCode(hOne.longValue())));
// => 实例方法与静态方法一致: true
```
<!-- /doctest -->

**高低 32 位异或的计算方式**

<!-- doctest java/lang/Long/LongJob24.java#hashCode-large -->
```java
long v = 0x123456789ABCDEF0L;
System.out.println("v 的 longValue(): " + v);
// => v 的 longValue(): 1311768467463790320
System.out.println("Long.hashCode(v) = " + Long.hashCode(v));
// => Long.hashCode(v) = -2004318072
System.out.println("低 32 位 ^ 高 32 位 = " + Integer.toHexString(0x9ABCDEF0 ^ 0x12345678));
// => 低 32 位 ^ 高 32 位 = 88888888
System.out.println("hashCode 就是低 32 位 ^ 高 32 位: " + (Long.hashCode(v) == (0x9ABCDEF0 ^ 0x12345678)));
// => hashCode 就是低 32 位 ^ 高 32 位: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#hashCode, java.lang.Long#hashCode-long}}

## 参见

- {{Jref java.lang.Long#equals}}：与哈希码配套的相等判断
- [`Long`](../index.md)：这个类型的全部成员
