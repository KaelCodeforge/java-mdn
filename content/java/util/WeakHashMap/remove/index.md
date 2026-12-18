---
title: remove()
compat: java.util.WeakHashMap#remove
---

# remove()

```java
public V remove(Object key)
```

## 描述

如果本弱哈希 map 中存在指定键的映射，则移除这条映射。更形式化地说：如果 map 中存在从键 `k` 到值 `v` 的映射，使得 `key == null ? k == null : key.equals(k)`，该映射会被移除（这样的映射最多只有一个）。

返回之前与该键关联的值；如果 map 中本来没有该键的映射则返回 `null`。返回 `null` **不一定**表示之前没有映射，也可能该键之前显式映射到 `null`。方法返回之后，map 中将不再包含该键的映射。`WeakHashMap` 支持 `null` 键。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要从 map 中移除其映射的键。可以是 <code>null</code>。</dd>
</dl>

## 返回值

返回 `V`：该键之前关联的值；没有该键的映射时返回 `null`。与 `get` 一样，`null` 返回值可能对应“没有映射”或“旧值就是 `null`”。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#remove-basic -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put("空", null);
map.put(null, 0);
System.out.println("remove(甲) 返回: " + map.remove("甲") + "，containsKey(甲): " + map.containsKey("甲"));
// => remove(甲) 返回: 1，containsKey(甲): false
System.out.println("再 remove(甲) 返回: " + map.remove("甲"));
// => 再 remove(甲) 返回: null
System.out.println("remove(空) 返回: " + map.remove("空") + "，containsKey(空): " + map.containsKey("空"));
// => remove(空) 返回: null，containsKey(空): false
System.out.println("remove(null) 返回: " + map.remove(null) + "，size: " + map.size());
// => remove(null) 返回: 0，size: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#remove}}

## 参见

- {{Jref java.util.WeakHashMap#get}}：只读取不删除
- {{Jref java.util.WeakHashMap#clear}}：清空所有映射
- {{Jref java.util.WeakHashMap#containsKey}}：判断键是否存在
- [`WeakHashMap`](../index.md)：这个类型的全部成员
