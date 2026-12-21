---
title: comparator()
compat: java.util.TreeMap#comparator
---

# comparator()

```java
public Comparator<? super K> comparator()
```

## 描述

`TreeMap` 的 **`comparator`** 返回用于给这个映射的键排序的比较器；如果映射使用的是键的自然顺序，则返回 `null`。

## 返回值

返回排序所用的比较器；自然顺序的映射返回 `null`。返回的是构造时传入的比较器对象本身（不是副本）；用 {{Jref java.util.TreeMap#descendingMap}} 得到的降序视图，其 `comparator()` 返回的是反向比较器。

## 示例

**自然顺序返回 null**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#comparator-natural -->
```java
TreeMap<String, Integer> naturalCmp = new TreeMap<>();
naturalCmp.put("a", 1);
System.out.println("自然顺序的 comparator() -> " + naturalCmp.comparator());
// => 自然顺序的 comparator() -> null
```
<!-- /doctest -->

**自定义比较器原样返回**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#comparator-custom -->
```java
Comparator<String> reverse = Collections.reverseOrder();
TreeMap<String, Integer> customCmp = new TreeMap<>(reverse);
customCmp.put("a", 1);
customCmp.put("b", 2);
System.out.println("原样返回传入的比较器 -> " + (customCmp.comparator() == reverse));
// => 原样返回传入的比较器 -> true
System.out.println("键顺序 -> " + customCmp.keySet());
// => 键顺序 -> [b, a]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#comparator}}

## 参见

- [TreeMap(...)](../constructors/) —— 构造时指定比较器或用源映射创建副本
- {{Jref java.util.TreeMap#descendingMap}} —— 降序视图使用反向比较器
- [`TreeMap`](../index.md) —— 这个类型的全部成员
