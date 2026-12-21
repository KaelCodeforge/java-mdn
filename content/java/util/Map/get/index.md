---
title: get()
compat: java.util.Map#get
---

# get()

```java
public abstract V get(Object key)
```

## 描述

`Map` 的 **`get`** 返回指定键所映射到的值；如果这个 map 不包含该键的映射，则返回 `null`。

形式化地说，如果这个 map 包含一个从键 `k` 到值 `v` 的映射，且满足 `(key==null ? k==null : key.equals(k))`，则返回 `v`，否则返回 `null`（最多只有一个这样的映射）。

如果 map 允许 `null` 值，那么返回 `null` 并**不一定**表示 map 中没有该键的映射：键也可能被显式映射到了 `null`。这时可以用 {{Jref java.util.Map#containsKey}} 区分两种情况。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要返回其关联值的键。</dd>
</dl>

## 返回值

返回指定键所映射的值；没有该键的映射时返回 `null`。若键存在但映射值为 `null`，同样返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 键的类型不适合这个 map（可选） | `ClassCastException` |
| 指定的键为 `null`，且这个 map 不允许 `null` 键（可选） | `NullPointerException` |

## 示例

**取值与 null 的歧义**

<!-- doctest java/util/Map/MapJob044.java#get-basic -->
```java
Map<String, String> getMap = new HashMap<>();
getMap.put("k", "v");
getMap.put("nullable", null);
System.out.println("get(\"k\") -> " + getMap.get("k"));
// => get("k") -> v
System.out.println("get(\"missing\") -> " + getMap.get("missing"));
// => get("missing") -> null
System.out.println("键映射到 null 时 get -> " + getMap.get("nullable"));
// => 键映射到 null 时 get -> null
System.out.println("配合 containsKey 区分 -> " + getMap.containsKey("nullable"));
// => 配合 containsKey 区分 -> true
```
<!-- /doctest -->

**不允许 null 键的 map**

<!-- doctest java/util/Map/MapJob044.java#get-errors -->
```java
Map<String, String> getTree = new TreeMap<>();
getTree.put("a", "1");
try {
    getTree.get(null);
} catch (NullPointerException ex) {
    System.out.println("自然顺序 TreeMap get(null) -> " + ex.getClass().getSimpleName());
// => 自然顺序 TreeMap get(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#get}}

## 参见

- {{Jref java.util.Map#getOrDefault}} —— 缺失时返回一个默认值
- {{Jref java.util.Map#containsKey}} —— 区分“没有映射”与“映射到 null”
- {{Jref java.util.Map#put}} —— 写入映射
- [`Map`](../index.md) —— 这个接口的全部成员
