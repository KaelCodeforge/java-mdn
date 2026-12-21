---
title: isEmpty()
compat: java.util.BitSet#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

`BitSet` 的 **`isEmpty`** 判断位集中是否**没有任何**被置为 `true` 的位。

没有任何位为 `true` 时返回 `true`；只要至少有一位是 `true` 就返回 `false`。一个刚创建、尚未置位的位集是空的；把最后一位清除后又会变为空。

## 返回值

没有任何位置位时返回 `true`，否则返回 `false`。它等价于 `cardinality() == 0`。

## 示例

新建、置位、清单个位以及清空全部后的返回值：

<!-- doctest java/util/BitSet/BitSetJob040.java#isEmpty-basic -->
```java
BitSet isE = new BitSet();
System.out.println("新建 -> " + isE.isEmpty());
// => 新建 -> true
isE.set(100);
System.out.println("set(100) 后 -> " + isE.isEmpty());
// => set(100) 后 -> false
isE.clear(100);
System.out.println("clear(100) 后 -> " + isE.isEmpty());
// => clear(100) 后 -> true
isE.set(3);
isE.clear();
System.out.println("clear() 后 -> " + isE.isEmpty());
// => clear() 后 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#isEmpty}}

## 参见

- {{Jref java.util.BitSet#cardinality}} —— 统计置位数
- {{Jref java.util.BitSet#length}} —— 空位集的长度为 0
- [`BitSet`](../index.md) —— 这个类型的全部成员
