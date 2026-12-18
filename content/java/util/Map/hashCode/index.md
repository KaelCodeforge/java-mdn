---
title: hashCode()
compat: java.util.Map#hashCode
---

# hashCode()

```java
public abstract int hashCode()
```

## 描述

`Map` 的 **`hashCode`** 返回这个 map 的哈希码，定义为其 `entrySet()` 视图中每个条目哈希码的总和。

条目 `e` 的哈希码由 `Map.Entry.hashCode` 定义：`(e.getKey()==null ? 0 : e.getKey().hashCode()) ^ (e.getValue()==null ? 0 : e.getValue().hashCode())`。把各条目的哈希相加（而不是再异或）保证了 `m1.equals(m2)` 时必有 `m1.hashCode()==m2.hashCode()`，符合 `Object.hashCode` 的一般约定。

因此两个内容相同的 map，不论具体实现是 `HashMap` 还是 `TreeMap`、不论迭代顺序如何，哈希码都相同。

## 返回值

返回这个 map 的哈希码 `int`，等于所有条目哈希码之和。空 map 的哈希码为 `0`。

## 示例

<!-- doctest java/util/Map/MapJob044.java#hashCode-basic -->
```java
Map<String, Integer> h1 = new HashMap<>();
h1.put("a", 1);
h1.put("b", 2);
Map<String, Integer> h2 = new TreeMap<>(h1);
int manual = ("a".hashCode() ^ Integer.valueOf(1).hashCode())
        + ("b".hashCode() ^ Integer.valueOf(2).hashCode());
System.out.println("两个等价 map 的 hashCode 相等 -> " + (h1.hashCode() == h2.hashCode()));
// => 两个等价 map 的 hashCode 相等 -> true
System.out.println("等于各条目哈希之和 -> " + (h1.hashCode() == manual));
// => 等于各条目哈希之和 -> true
System.out.println("手工计算值 -> " + manual);
// => 手工计算值 -> 192
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#hashCode}}

## 参见

- {{Jref java.util.Map#equals}} —— 与 `hashCode` 必须保持一致
- [`Entry`](../Entry/index.md) —— 每个条目哈希码的定义
- [`Map`](../index.md) —— 这个接口的全部成员
