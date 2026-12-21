---
title: clear()
compat: java.util.WeakHashMap#clear
---

# clear()

```java
public void clear()
```

## 描述

移除 `WeakHashMap` 中的所有映射。调用返回后表为空（`size()` 为 0、`isEmpty()` 为 `true`），之前放入的键值关系全部失效。

实现上会清空底层表、把大小归零，并顺带清掉引用队列里已失效的弱引用条目。清空后之前拿到的 `keySet`、`values`、`entrySet` 视图仍然可用，只是它们反映的表内容也变成了空。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#clear -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put("乙", 2);
map.clear();
System.out.println("clear 后 size: " + map.size() + "，isEmpty: " + map.isEmpty() + "，get(甲): " + map.get("甲"));
// => clear 后 size: 0，isEmpty: true，get(甲): null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#clear}}

## 参见

- {{Jref java.util.WeakHashMap#isEmpty}}：判断表是否为空
- {{Jref java.util.WeakHashMap#remove}}：删除单个映射
- {{Jref java.util.WeakHashMap#size}}：查看映射数量
- [`WeakHashMap`](../index.md)：这个类型的全部成员
