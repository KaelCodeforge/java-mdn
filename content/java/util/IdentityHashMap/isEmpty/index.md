---
title: isEmpty()
compat: java.util.IdentityHashMap#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

判断这个 identity hash map 是否不包含任何键值映射。没有映射时返回 `true`，否则返回 `false`。

## 返回值

map 中没有任何键值映射时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#is-empty -->
```java
IdentityHashMap<String, String> emptyMap = new IdentityHashMap<String, String>();
System.out.println("新建 isEmpty: " + emptyMap.isEmpty());
// => 新建 isEmpty: true
emptyMap.put("k", "v");
System.out.println("放入后 isEmpty: " + emptyMap.isEmpty());
// => 放入后 isEmpty: false
emptyMap.clear();
System.out.println("清空后 isEmpty: " + emptyMap.isEmpty());
// => 清空后 isEmpty: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#isEmpty}}

## 参见

- {{Jref java.util.IdentityHashMap#size}}：映射数量
- {{Jref java.util.IdentityHashMap#clear}}：清空 map
- [`IdentityHashMap`](../index.md)：这个类的全部成员
