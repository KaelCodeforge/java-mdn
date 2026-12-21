---
title: get()
compat: java.util.LinkedHashMap#get
---

# get()

```java
public V get(Object key)
```

## 描述

`LinkedHashMap` 的 **`get`** 返回指定键所映射到的值；如果 map 中不包含该键的映射，则返回 `null`。

更正式地说，如果 map 中存在从键 `k` 到值 `v` 的映射，且满足 `key == null ? k == null : key.equals(k)`，则返回 `v`；否则返回 `null`（最多只可能有一个这样的映射）。返回 `null` **并不一定**说明 map 中没有该键的映射：也可能 map 显式地把该键映射到 `null`，这时可以用 `containsKey` 加以区分。

在**访问顺序**的 `LinkedHashMap` 中，`get` 本身是一次访问操作：如果键存在，对应条目会被移动到最近访问的位置（迭代顺序的末尾）；如果键不存在，顺序不变。`LinkedHashMap` 允许 `null` 键，因此 `key` 可以是 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查询其关联值的键；可以为 <code>null</code>，按 <code>equals</code> 比较。</dd>
</dl>

## 返回值

返回 `V`：该键当前映射到的值；没有该键的映射时返回 `null`。键存在但被显式映射为 `null` 时同样返回 `null`。在访问顺序 map 上命中已有键会调整迭代顺序。

## 示例

**存在、缺失与映射为 null 的键**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#get-basic -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("a", 1);
    map.put("b", null);
    map.put(null, 9);
    System.out.println("get(\"a\") -> " + map.get("a"));
// => get("a") -> 1
    System.out.println("get(\"z\") -> " + map.get("z"));
// => get("z") -> null
    System.out.println("get(\"b\")（映射为 null）-> " + map.get("b")
            + ", containsKey(\"b\") -> " + map.containsKey("b"));
// => get("b")（映射为 null）-> null, containsKey("b") -> true
    System.out.println("get(null) -> " + map.get(null));
// => get(null) -> 9
}
```
<!-- /doctest -->

**访问顺序 map 上的 get**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#get-access-order -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>(16, 0.75f, true);
    map.put("a", 1);
    map.put("b", 2);
    map.put("c", 3);
    System.out.println("get 前 -> " + map);
// => get 前 -> {a=1, b=2, c=3}
    map.get("a");
    System.out.println("get(\"a\") 后 -> " + map);
// => get("a") 后 -> {b=2, c=3, a=1}
    map.get("missing");
    System.out.println("get 不存在的键后 -> " + map);
// => get 不存在的键后 -> {b=2, c=3, a=1}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#get}}

## 参见

- {{Jref java.util.LinkedHashMap#getOrDefault}}：键不存在时返回默认值
- {{Jref java.util.LinkedHashMap#containsValue}}：按值查找
- {{Jref java.util.LinkedHashMap#LinkedHashMap-int-float-boolean}}：创建访问顺序 map
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
