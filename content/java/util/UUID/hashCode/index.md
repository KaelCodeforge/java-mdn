---
title: hashCode()
compat: java.util.UUID#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

返回这个 UUID 的哈希码。

当前实现先把高 64 位与低 64 位异或（`hilo = mostSigBits ^ leastSigBits`），再把结果的低 32 位与其高 32 位异或作为 `int` 返回。因此相等的 UUID 哈希值必然相同，全零 UUID 的哈希码是 0。

## 返回值

返回这个 UUID 的哈希码，类型为 `int`；相同的 UUID 总是得到相同的哈希码，可以直接用在 `HashMap`、`HashSet` 等以哈希为索引的容器中。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#hashCode-basic -->
```java
UUID h1 = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
UUID h2 = UUID.fromString("123E4567-E89B-12D3-A456-426614174000");
long hilo = h1.getMostSignificantBits() ^ h1.getLeastSignificantBits();
System.out.println("hashCode -> " + h1.hashCode());
// => hashCode -> 1256478162
System.out.println("等于 ((int)(hilo >> 32)) ^ (int) hilo -> " + (((int) (hilo >> 32)) ^ (int) hilo));
// => 等于 ((int)(hilo >> 32)) ^ (int) hilo -> 1256478162
System.out.println("相同值的 hashCode 相等 -> " + (h1.hashCode() == h2.hashCode()));
// => 相同值的 hashCode 相等 -> true
System.out.println("全零 UUID 的 hashCode -> " + new UUID(0L, 0L).hashCode());
// => 全零 UUID 的 hashCode -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#hashCode}}

## 参见

- {{Jref java.util.UUID#equals}} —— 与哈希码配套的判等方式
- {{Jref java.util.UUID#getMostSignificantBits}} / {{Jref java.util.UUID#getLeastSignificantBits}} —— 参与计算的两个 long
- [`UUID`](../index.md) —— 这个类的全部成员
