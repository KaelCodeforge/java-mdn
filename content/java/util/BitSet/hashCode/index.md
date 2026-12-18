---
title: hashCode()
compat: java.util.BitSet#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`BitSet` 的 **`hashCode`** 返回这个位集的哈希值。哈希值**只取决于哪些位被置为 `true`**，与位集的容量大小或内部存储布局无关；修改置位集合后哈希值也会变化。

哈希值按下面的公式计算：

```java
public int hashCode() {
    long h = 1234;
    long[] words = toLongArray();
    for (int i = words.length; --i >= 0; )
        h ^= words[i] * (i + 1);
    return (int)((h >> 32) ^ h);
}
```

## 返回值

返回这个位集的哈希值（`int`）。置位相同的两个位集哈希值相同；空位集的哈希值为 `1234`。位集被修改（置位集合改变）后哈希值也会改变。

## 示例

空位集的哈希值、置位相同但容量不同时哈希一致、修改置位后哈希改变：

<!-- doctest java/util/BitSet/BitSetJob040.java#hashCode-basic -->
```java
BitSet h1 = new BitSet();
h1.set(0);
h1.set(5);
BitSet h2 = new BitSet(1024);
h2.set(5);
h2.set(0);
System.out.println("空 BitSet 的 hashCode -> " + new BitSet().hashCode());
// => 空 BitSet 的 hashCode -> 1234
System.out.println("置位相同、容量不同 hashCode 相同 -> " + (h1.hashCode() == h2.hashCode()));
// => 置位相同、容量不同 hashCode 相同 -> true
int before = h1.hashCode();
h1.set(6);
System.out.println("置位改变后 hashCode 改变 -> " + (before != h1.hashCode()));
// => 置位改变后 hashCode 改变 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#hashCode}}

## 参见

- {{Jref java.util.BitSet#equals}} —— 哈希值一致的前提是置位相同
- {{Jref java.util.BitSet#toLongArray}} —— 公式中使用的内部字数组视图
- [`BitSet`](../index.md) —— 这个类型的全部成员
