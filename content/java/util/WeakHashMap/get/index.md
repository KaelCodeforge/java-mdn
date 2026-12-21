---
title: get()
compat: java.util.WeakHashMap#get
---

# get()

```java
public V get(Object key)
```

## 描述

返回指定键映射到的值，或者当本 map 不包含该键的映射时返回 `null`。更形式化地说：如果 map 中存在从键 `k` 到值 `v` 的映射，使得 `key == null ? k == null : key.equals(k)`，则返回 `v`，否则返回 `null`（这样的映射最多只有一个）。

返回 `null` **不一定**表示 map 中没有该键的映射：也可能 map 显式地把该键映射到了 `null`。要区分这两种情况，可以配合 `containsKey` 判断。`WeakHashMap` 支持 `null` 键与 `null` 值。查找时会顺便清理已失效的弱引用条目；如果某个键已不再被强引用而被回收，它的映射会被当作不存在，`get` 返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查找其关联值的键。可以是 <code>null</code>；相等的判断使用该键的 <code>equals</code> 方法。</dd>
</dl>

## 返回值

返回 `V`：与该键关联的值；没有该键的映射时返回 `null`。返回 `null` 有两种可能：键不存在，或者键显式映射到 `null`，用 `containsKey` 可以区分。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#get-basic -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put(null, 99);
map.put("空", null);
System.out.println("get(甲): " + map.get("甲"));
// => get(甲): 1
System.out.println("get(丙): " + map.get("丙"));
// => get(丙): null
System.out.println("get(null): " + map.get(null));
// => get(null): 99
System.out.println("get(空): " + map.get("空") + "，但 containsKey(空): " + map.containsKey("空"));
// => get(空): null，但 containsKey(空): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#get}}

## 参见

- {{Jref java.util.WeakHashMap#containsKey}}：区分“没有映射”和“映射到 null”
- {{Jref java.util.WeakHashMap#put}}：写入映射
- {{Jref java.util.WeakHashMap#remove}}：删除映射并返回旧值
- [`WeakHashMap`](../index.md)：这个类型的全部成员
