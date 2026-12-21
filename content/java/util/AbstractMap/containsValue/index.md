---
title: containsValue()
compat: java.util.AbstractMap#containsValue
---

# containsValue()

```java
public boolean containsValue(Object value)
```

## 描述

判断 map 中**是否至少有一个键映射到指定的值**。`AbstractMap` 的默认实现线性遍历 `entrySet()`，逐个用值的 `equals` 比较；时间复杂度是 O(n)，除非具体实现另有索引，一般难以更快。

默认实现对 `value == null` 单独处理：检查是否存在 `getValue() == null` 的条目。

更形式化地说，当且仅当此 map 中至少存在一个映射到值 `v` 且满足 `(value == null ? v == null : value.equals(v))` 的条目时返回 `true`。对大多数 `Map` 接口实现来说，该操作可能需要与 map 大小成线性关系的时间。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要检查是否存在的值，可以传 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：存在某个映射的值等于给定值时返回 `true`，否则返回 `false`。只要有一个条目匹配就立即返回，不要求唯一。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `value` 的类型不被此 map 允许（例如值类型受限的 map） | `ClassCastException`（可选） |
| `value` 为 `null` 且此 map 不允许 `null` 值 | `NullPointerException`（可选） |

`AbstractMap` 的默认实现本身会容忍 `null`，不抛这两个异常；异常是接口约定允许具体实现抛出的。

## 示例

普通值、不存在的值以及 `null` 值：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#containsValue -->
```java
ModifiableMap<String, Integer> cv = new ModifiableMap<String, Integer>();
cv.put("a", 1);
cv.put("b", null);
System.out.println("containsValue(1): " + cv.containsValue(1));
// => containsValue(1): true
System.out.println("containsValue(2): " + cv.containsValue(2));
// => containsValue(2): false
System.out.println("containsValue(null): " + cv.containsValue(null));
// => containsValue(null): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#containsValue}}

## 参见

- {{Jref java.util.AbstractMap#containsKey}} —— 判断键是否存在
- {{Jref java.util.AbstractMap#values}} —— 取得全部值的视图
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
