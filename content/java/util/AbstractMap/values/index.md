---
title: values()
compat: java.util.AbstractMap#values
---

# values()

```java
public Collection<V> values()
```

## 描述

返回 map 中所有**值的 `Collection` 视图**。和键集合一样，这个集合由 map 支撑（backed by）：map 的修改会反映到集合中，从集合里删除值也会删除对应的映射。

如果在迭代这个集合的过程中修改了 map（通过迭代器自身的 `remove` 操作除外），迭代的结果未定义。

这个集合支持删除元素，删除元素会从 map 中移除对应的映射；删除可以通过 `Iterator.remove`、`Collection.remove`、`removeAll`、`retainAll` 和 `clear` 操作完成。它不支持 `add` 或 `addAll` 操作。

`AbstractMap` 的默认实现返回一个继承 `AbstractCollection` 的匿名子类：它的迭代器包装了 `entrySet()` 的迭代器并逐个取 `getValue()`；`size` 委托给本 map 的 `size()`，`contains` 委托给 `containsValue()`，`clear` 委托给本 map 的 `clear()`。集合在**第一次调用时创建**并缓存，之后重复调用返回同一个实例；没有同步，多线程下不保证总是同一个。

## 返回值

返回 `Collection<V>`：值的集合视图，**不是**副本。与 `keySet()` 的区别：

- 不同键可以映射到相同的值，所以视图里可能有重复元素；
- 元素的顺序与 `entrySet()` 的迭代顺序一致；
- 从视图中删除元素会删除对应的**整条映射**（不只是值）；
- 不支持 `add` 和 `addAll`。

## 示例

展示值集合视图的内容（含重复值）、缓存身份，以及从视图中删除一个值会删除对应的映射：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#values -->
```java
ModifiableMap<String, Object> vs = new ModifiableMap<String, Object>();
vs.put("a", "甲");
vs.put("b", "乙");
vs.put("c", "甲");
java.util.Collection<Object> vals = vs.values();
System.out.println("values: " + vals + "，size: " + vals.size() + "，contains(\"甲\"): " + vals.contains("甲"));
// => values: [甲, 乙, 甲]，size: 3，contains("甲"): true
System.out.println("重复调用返回同一个缓存实例: " + (vals == vs.values()));
// => 重复调用返回同一个缓存实例: true
vals.remove("甲");
System.out.println("从 values 删除第一个 \"甲\" 后 map: " + vs);
// => 从 values 删除第一个 "甲" 后 map: {b=乙, c=甲}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#values}}

## 参见

- {{Jref java.util.AbstractMap#keySet}} —— 键的集合视图
- {{Jref java.util.AbstractMap#containsValue}} —— 值集合的 `contains` 委托给它的方法
- {{Jref java.util.AbstractMap#entrySet}} —— 键值对集合视图
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
