---
title: get()
compat: java.util.AbstractMap#get
---

# get()

```java
public V get(Object key)
```

## 描述

返回指定键所映射到的值，**没有该键的映射时返回 `null`**。更正式地说，如果此 map 包含从键 `k` 到值 `v` 的映射，且满足 `(key == null ? k == null : key.equals(k))`，则返回 `v`；否则返回 `null`（这样的映射至多只有一个）。如果此 map 允许 `null` 值，那么返回 `null` 并不*必然*表示 map 中没有该键的映射：map 也可能显式地把该键映射到 `null`。可以用 {{Jref java.util.AbstractMap#containsKey}} 区分这两种情况。由于值本身也可以是 `null`，单看 `get` 的返回值无法区分“键不存在”和“键存在但值为 `null`”，需要区分时配合 `containsKey` 使用。

`AbstractMap` 的默认实现线性遍历 `entrySet()` 查找键，时间复杂度是 O(n)；内部有哈希表或有序结构的子类应当重写它以获得更快的查找。

默认实现对 `key == null` 做了特殊处理，逐条检查 `getKey() == null`，所以传入 `null` 不会因为调用 `key.equals(...)` 而抛异常。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查找其对应值的键，可以传 <code>null</code>（能否接受 <code>null</code> 键取决于具体实现）。</dd>
</dl>

## 返回值

返回 `V`：

- 存在该键的映射时，返回对应的值；
- 不存在该键的映射时，返回 `null`；
- 如果值本身可以是 `null`，那么返回 `null` **无法区分**“键不存在”和“键存在但值为 `null`”。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 的类型不被此 map 允许（例如有序 map 收到不可比较的键） | `ClassCastException`（可选） |
| `key` 为 `null` 且此 map 不允许 `null` 键 | `NullPointerException`（可选） |

`AbstractMap` 的默认实现本身不抛这两个异常；异常是 `Map.get` 约定允许具体实现抛出的。

## 示例

普通键、`null` 键、不存在的键，以及值为 `null` 时的歧义：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#get -->
```java
ModifiableMap<String, Integer> g = new ModifiableMap<String, Integer>();
g.put("a", 1);
g.put("nil", null);
g.put(null, 7);
System.out.println("get(\"a\"): " + g.get("a"));
// => get("a"): 1
System.out.println("get(null): " + g.get(null));
// => get(null): 7
System.out.println("get(\"missing\"): " + g.get("missing"));
// => get("missing"): null
System.out.println("值为 null 与键不存在都返回 null: " + (g.get("nil") == null) + " / " + (g.get("missing") == null));
// => 值为 null 与键不存在都返回 null: true / true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#get}}

## 参见

- {{Jref java.util.AbstractMap#containsKey}} —— 判断键是否存在
- {{Jref java.util.AbstractMap#put}} —— 写入映射
- {{Jref java.util.AbstractMap#remove}} —— 删除映射
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
