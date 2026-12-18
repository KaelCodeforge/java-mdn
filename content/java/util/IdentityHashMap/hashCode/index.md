---
title: hashCode()
compat: java.util.IdentityHashMap#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

返回这个 map 的哈希码值。map 的哈希码定义为 `entrySet()` 视图中每个条目的哈希码之和。这保证了对于任意两个 `IdentityHashMap` 实例 `m1` 和 `m2`，`m1.equals(m2)` 蕴含 `m1.hashCode() == m2.hashCode()`，满足 `Object.hashCode` 的通用契约。

由于 `entrySet()` 返回的 `Map.Entry` 实例以引用相等定义键和值的相等性，当比较的一方是 `IdentityHashMap` 而另一方是普通 map 时，上一段提到的 `Object.hashCode` 要求可能被违反。每个条目的哈希码是键和值的**身份哈希码**（`System.identityHashCode`）按位异或的结果。

## 返回值

返回这个 map 的哈希码值 `int`；空 map 返回 `0`。条目哈希码基于 `System.identityHashCode`，因此同一组对象引用组成的两个 map 哈希码相等，而内容相等但引用不同的条目所得哈希码不保证相等。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#hash-code -->
```java
String hk = new String("k");
IdentityHashMap<String, String> ha = new IdentityHashMap<String, String>();
ha.put(hk, "v");
System.out.println("空 map hashCode: " + new IdentityHashMap<String, String>().hashCode());
// => 空 map hashCode: 0
IdentityHashMap<String, String> hb = new IdentityHashMap<String, String>();
hb.put(hk, "v");
System.out.println("相同引用条目 hashCode 相等: " + (ha.hashCode() == hb.hashCode()));
// => 相同引用条目 hashCode 相等: true
int sum = 0;
for (Map.Entry<String, String> entry : ha.entrySet()) {
    sum += entry.hashCode();
}
System.out.println("等于 entrySet 各条目 hashCode 之和: " + (ha.hashCode() == sum));
// => 等于 entrySet 各条目 hashCode 之和: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#hashCode}}

## 参见

- {{Jref java.util.IdentityHashMap#equals}}：比较两个 map 是否表示相同的引用映射
- {{Jref java.util.IdentityHashMap#entrySet}}：条目哈希码的来源
- [`IdentityHashMap`](../index.md)：这个类的全部成员
