---
title: size()
compat: java.util.HashMap#size
---

# size()

```java
public int size()
```

## 描述

`HashMap` 的 **`size`** 返回这个 map 中键值映射的数量。

计数的是实际存在的映射条目数，而不是底层哈希桶的容量。同一个键重复 `put` 只覆盖旧值，数量不变；键或值为 `null` 的条目同样计数。`size()` 为 0 等价于 {{Jref java.util.HashMap#isEmpty}} 返回 `true`。map 中的条目数理论上可以超过 `Integer.MAX_VALUE` 的边界情形，但实际容量受内存限制，返回值始终是当前条目数。

## 返回值

返回这个 map 中键值映射的数量，类型为 `int`。新建的空 map 返回 0；返回值的读取代价是常数时间。

## 示例

**条目数的变化**

<!-- doctest java/util/HashMap/HashMapJob047.java#size-basic -->
```java
HashMap<String, Integer> sz = new HashMap<String, Integer>();
System.out.println("新建 size -> " + sz.size());
// => 新建 size -> 0
sz.put("a", 1);
sz.put("b", 2);
System.out.println("put 两个键后 size -> " + sz.size());
// => put 两个键后 size -> 2
sz.put("a", 99);
System.out.println("覆盖同一个键 size 不变 -> " + sz.size());
// => 覆盖同一个键 size 不变 -> 2
sz.remove("b");
System.out.println("remove 一个键后 size -> " + sz.size());
// => remove 一个键后 size -> 1
sz.put(null, 0);
System.out.println("null 键也计数 -> " + sz.size());
// => null 键也计数 -> 2
sz.clear();
System.out.println("clear 后 size -> " + sz.size());
// => clear 后 size -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#size}}

## 参见

- {{Jref java.util.HashMap#isEmpty}} —— 判断是否为空
- {{Jref java.util.HashMap#put}} —— 存入键值对
- {{Jref java.util.HashMap#remove}} —— 删除指定键的映射
- {{Jref java.util.HashMap#clear}} —— 删除全部映射
- [`HashMap`](../index.md) —— 这个类型的全部成员
