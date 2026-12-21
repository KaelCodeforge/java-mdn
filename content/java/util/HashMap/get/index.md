---
title: get()
compat: java.util.HashMap#get
---

# get()

```java
public V get(Object key)
```

## 描述

`HashMap` 的 **`get`** 返回指定键所映射的值；如果这个 map 中不包含该键的映射，则返回 `null`。

更形式化地说，如果 map 中存在一个从键 `k` 到值 `v` 的映射，满足 `key == null ? k == null : key.equals(k)`，那么本方法返回 `v`，否则返回 `null`（这样的映射至多只有一个）。

返回 `null` 并不一定说明 map 里没有这个键：也可能是 map 显式地把该键映射到了 `null`。要区分这两种情况，可以配合 {{Jref java.util.HashMap#containsKey}} 使用。`HashMap` 允许 `null` 键和 `null` 值，查找用的键可以是 `null`，也可以是任意与已有键 `equals` 相等的对象，不要求是同一个引用。

在哈希函数把元素均匀分散到桶里的前提下，查找是常数时间操作。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查找其映射值的键；可以为 <code>null</code>，按 <code>equals</code> 比较，不要求与存入时的键是同一个对象。</dd>
</dl>

## 返回值

返回与指定键关联的值；如果 map 中没有该键的映射，返回 `null`。返回 `null` 也可能是该键被显式映射到了 `null`，可用 `containsKey` 区分。返回的是 map 中存放的值对象本身，不会复制它。

## 示例

**查找存在的键、缺失的键与 null 键**

<!-- doctest java/util/HashMap/HashMapJob047.java#get-basic -->
```java
HashMap<String, Integer> g = new HashMap<String, Integer>();
g.put("a", 1);
g.put("nullVal", null);
g.put(null, 7);
System.out.println("get(\"a\") -> " + g.get("a"));
// => get("a") -> 1
System.out.println("get(\"missing\") -> " + g.get("missing"));
// => get("missing") -> null
System.out.println("映射到 null 的键 get -> " + g.get("nullVal") + "，containsKey -> " + g.containsKey("nullVal"));
// => 映射到 null 的键 get -> null，containsKey -> true
System.out.println("get(null) -> " + g.get(null));
// => get(null) -> 7
System.out.println("相等的 String 键可命中 -> " + g.get(new String("a")));
// => 相等的 String 键可命中 -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#get}}

## 参见

- {{Jref java.util.HashMap#getOrDefault}} —— 缺失时返回指定的默认值
- {{Jref java.util.HashMap#containsKey}} —— 判断键是否存在，可区分「没有映射」与「映射为 null」
- {{Jref java.util.HashMap#put}} —— 存入键值对
- {{Jref java.util.HashMap#remove}} —— 删除指定键的映射
- [`HashMap`](../index.md) —— 这个类型的全部成员
