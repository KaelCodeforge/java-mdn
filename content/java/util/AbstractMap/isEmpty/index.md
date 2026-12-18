---
title: isEmpty()
compat: java.util.AbstractMap#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

判断 map 是否**不包含任何键值映射**。`AbstractMap` 的默认实现就是 `size() == 0`。

## 返回值

返回 `boolean`：map 不含任何映射时返回 `true`，否则返回 `false`。

## 示例

空 map 返回 `true`，加入一个条目后变为 `false`：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#isEmpty -->
```java
SimpleMap<String, Integer> empty = new SimpleMap<String, Integer>();
System.out.println("空 map isEmpty: " + empty.isEmpty());
// => 空 map isEmpty: true
empty.entries.add(new AbstractMap.SimpleEntry<String, Integer>("x", 1));
System.out.println("加一个元素后 isEmpty: " + empty.isEmpty());
// => 加一个元素后 isEmpty: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#isEmpty}}

## 参见

- {{Jref java.util.AbstractMap#size}} —— 返回具体的映射数量
- {{Jref java.util.AbstractMap#clear}} —— 清空 map
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
