---
title: hashCode()
compat: java.util.AbstractMap#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

返回当前 map 的**哈希码**。map 的哈希码定义为 `entrySet()` 视图中**每个条目的哈希码之和**，这保证了只要 `m1.equals(m2)`，就有 `m1.hashCode() == m2.hashCode()`，满足 `Object.hashCode` 的一般约定。

`AbstractMap` 的默认实现遍历 `entrySet()`，对每个条目调用 `hashCode()` 并累加。单个条目的哈希码按 `(key == null ? 0 : key.hashCode()) ^ (value == null ? 0 : value.hashCode())` 计算，所以哈希码与条目的迭代顺序无关。

## 返回值

返回 `int`：所有条目哈希码之和（允许 int 溢出，这是约定的一部分）。空 map 返回 `0`；内容相同、实现不同的两个 map 返回相同的值。

## 示例

手动按“每条 `key.hashCode() ^ value.hashCode()` 再求和”算出的结果与 `hashCode()` 一致；顺序不同但内容相等的两个 map 哈希码相同：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#hashCode -->
```java
SimpleMap<String, Integer> h1 = new SimpleMap<String, Integer>();
h1.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
h1.entries.add(new AbstractMap.SimpleEntry<String, Integer>("b", 2));
ModifiableMap<String, Integer> h2 = new ModifiableMap<String, Integer>();
h2.put("b", 2);
h2.put("a", 1);
int manual = ("a".hashCode() ^ Integer.valueOf(1).hashCode())
        + ("b".hashCode() ^ Integer.valueOf(2).hashCode());
System.out.println("hashCode: " + h1.hashCode());
// => hashCode: 192
System.out.println("等于各条目 hashCode 之和: " + (h1.hashCode() == manual));
// => 等于各条目 hashCode 之和: true
System.out.println("equals 的两个 map 哈希相同: " + (h1.hashCode() == h2.hashCode()));
// => equals 的两个 map 哈希相同: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#hashCode}}

## 参见

- {{Jref java.util.AbstractMap#equals}} —— 与哈希码配套的相等性判断
- [`Map.Entry`](../../Map/Entry/index.md) —— 条目哈希码的定义
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
