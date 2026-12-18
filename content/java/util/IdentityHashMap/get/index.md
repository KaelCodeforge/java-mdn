---
title: get()
compat: java.util.IdentityHashMap#get
---

# get()

```java
public V get(Object key)
```

## 描述

返回指定键所映射到的值，如果 map 中不包含该键的映射则返回 `null`。更正式地说，如果 map 中存在从键 `k` 到值 `v` 的映射且满足 `(key == k)`（引用相等），就返回 `v`，否则返回 `null`；这样的映射最多只有一个。

返回 `null` 并不**一定**表示 map 中没有该键的映射：也可能该键被显式映射到了 `null`。想区分这两种情况，应当用 `containsKey`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查找其映射值的键，按对象身份（==）而不是 equals 匹配。</dd>
</dl>

## 返回值

返回与这个键引用相等的键所映射的值；没有该键的映射时返回 `null`。注意返回 `null` 也可能表示该键被显式映射到 `null`，此时 `containsKey` 为 `true`。返回值就是当初放入的同一个值引用，不会复制或包装。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#get -->
```java
String key = new String("k");
IdentityHashMap<String, String> g = new IdentityHashMap<String, String>();
g.put(key, "value");
System.out.println("同一引用 get: " + g.get(key));
// => 同一引用 get: value
System.out.println("相等但不同引用 get: " + g.get(new String("k")));
// => 相等但不同引用 get: null
String nullValKey = new String("n");
g.put(nullValKey, null);
System.out.println("映射到 null 的 get: " + g.get(nullValKey));
// => 映射到 null 的 get: null
System.out.println("containsKey 区分是否有映射: " + g.containsKey(nullValKey));
// => containsKey 区分是否有映射: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#get}}

## 参见

- {{Jref java.util.IdentityHashMap#put}}：建立键值映射
- {{Jref java.util.IdentityHashMap#containsKey}}：区分「无映射」与「映射到 null」
- [`IdentityHashMap`](../index.md)：这个类的全部成员
