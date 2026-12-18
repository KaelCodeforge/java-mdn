---
title: clone()
compat: java.util.Hashtable#clone
---

# clone()

```java
public Object clone()
```

## 描述

`Hashtable` 的 **`clone()`** 方法创建此哈希表的浅拷贝：哈希表自身的结构（桶数组与条目链）全部复制，但键和值对象本身不会被克隆。这是一个相对昂贵的操作。

## 返回值

返回此哈希表的浅拷贝，运行时类型是 `Hashtable`，与 `Hashtable` 的泛型参数一致。它和原对象是两个不同的实例，修改副本的映射结构（例如向副本 `put` 新键或 `clear()`）不会影响原表；但键和值对象被两个表共享，修改共享的可变对象会在两边同时看到。

## 示例

**副本独立修改映射结构**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#clone-basic -->
```java
Hashtable<String, Integer> original = new Hashtable<String, Integer>();
original.put("a", 1);
original.put("b", 2);
@SuppressWarnings("unchecked")
Hashtable<String, Integer> copy = (Hashtable<String, Integer>) original.clone();
System.out.println("copy.equals(original) -> " + copy.equals(original));
// => copy.equals(original) -> true
System.out.println("copy 与 original 是不同对象 -> " + (copy != original));
// => copy 与 original 是不同对象 -> true
copy.put("c", 3);
System.out.println("copy 新增键后 original.size() -> " + original.size());
// => copy 新增键后 original.size() -> 2
System.out.println("copy.size() -> " + copy.size());
// => copy.size() -> 3
```
<!-- /doctest -->

**键值对象共享（浅拷贝）**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#clone-shallow -->
```java
Hashtable<String, StringBuilder> shallow = new Hashtable<String, StringBuilder>();
shallow.put("a", new StringBuilder("hello"));
@SuppressWarnings("unchecked")
Hashtable<String, StringBuilder> shallowCopy = (Hashtable<String, StringBuilder>) shallow.clone();
System.out.println("值是同一对象（浅拷贝） -> " + (shallow.get("a") == shallowCopy.get("a")));
// => 值是同一对象（浅拷贝） -> true
shallowCopy.get("a").append("!");
System.out.println("修改共享值后原表也看到变化 -> " + shallow.get("a"));
// => 修改共享值后原表也看到变化 -> hello!
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#clone}}

## 参见

- {{Jref java.util.Hashtable#equals}} —— 按映射内容比较两个表
- {{Jref java.util.Hashtable#putAll}} —— 复制另一张表的映射
- {{Jref java.util.Hashtable#clear}} —— 清空当前表
- [`Hashtable`](../index.md) —— 这个类型的全部成员
