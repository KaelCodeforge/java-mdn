---
title: remove()
compat: java.util.AbstractMap#remove
---

# remove()

```java
public V remove(Object key)
```

## 描述

如果存在指定键的映射，就**删除这条映射**并返回它原来的值（可选操作）。更形式化地说，如果此 map 包含从键 `k` 到值 `v` 的映射，并且满足 `key == null ? k == null : key.equals(k)`，那么该映射会被移除（map 中最多只能包含一条这样的映射）。调用返回后，此 map 不再包含指定键的映射。

`AbstractMap` 的默认实现先遍历 `entrySet()` 找到对应条目，记下它的值，再调用迭代器的 `remove()` 把它从 map 中删掉；时间复杂度是 O(n)。

默认实现要求 `entrySet()` 返回的迭代器支持 `remove()`：如果迭代器不支持删除，且 map 中确实存在该键的映射，就会抛出 `UnsupportedOperationException`；如果键本来就不存在，不会调用 `remove()`，也就不会抛异常。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要删除其映射的键，可以传 <code>null</code>。</dd>
</dl>

## 返回值

返回 `V`：

- 键存在时，返回被删除映射**之前关联的值**（该值可能是 `null`）；
- 键不存在时，返回 `null`；
- 如果允许 `null` 值，单看返回值无法区分“删掉了一条值为 `null` 的映射”和“键本来就不存在”。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `entrySet()` 的迭代器不支持 `remove`，且 map 中存在该键 | `UnsupportedOperationException`（默认实现） |
| `key` 的类型不被此 map 允许 | `ClassCastException`（可选） |
| `key` 为 `null` 且此 map 不允许 `null` 键 | `NullPointerException`（可选） |

## 示例

`ModifiableMap` 的迭代器支持删除，`remove` 返回旧值；`null` 键同样可以删除。没有该键时返回 `null`：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#remove -->
```java
ModifiableMap<String, Integer> rm = new ModifiableMap<String, Integer>();
rm.put("a", 1);
rm.put("b", 2);
rm.put(null, 9);
System.out.println("remove(\"a\") 返回旧值: " + rm.remove("a") + "，剩下: " + rm);
// => remove("a") 返回旧值: 1，剩下: {b=2, null=9}
System.out.println("remove(\"missing\") 返回: " + rm.remove("missing"));
// => remove("missing") 返回: null
System.out.println("remove(null) 返回旧值: " + rm.remove(null) + "，剩下: " + rm);
// => remove(null) 返回旧值: 9，剩下: {b=2}
FixedMap<String, Integer> fixedRemove = new FixedMap<String, Integer>();
fixedRemove.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
try {
    fixedRemove.remove("a");
} catch (UnsupportedOperationException e) {
    System.out.println("迭代器不支持 remove 时抛: " + e.getClass().getSimpleName());
// => 迭代器不支持 remove 时抛: UnsupportedOperationException
}
System.out.println("不存在的键不触发删除，不抛异常: " + fixedRemove.remove("z"));
// => 不存在的键不触发删除，不抛异常: null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#remove}}

## 参见

- {{Jref java.util.AbstractMap#get}} —— 只取值不删除
- {{Jref java.util.AbstractMap#clear}} —— 一次清空全部映射
- {{Jref java.util.AbstractMap#put}} —— 写入映射
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
