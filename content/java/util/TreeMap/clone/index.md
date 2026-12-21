---
title: clone()
compat: java.util.TreeMap#clone
---

# clone()

```java
public Object clone()
```

## 描述

`TreeMap` 的 **`clone`** 返回这个 `TreeMap` 实例的浅拷贝：映射结构（键值对应关系）被复制，但键和值对象本身不会被克隆。

## 返回值

返回这个映射的浅拷贝，声明类型是 `Object`，实际仍是 `TreeMap`。副本与原件是不同的映射对象，拥有独立的树结构，并保留原映射的比较器；修改副本中的映射关系不会影响原件。但副本与原件指向同一批键和值对象，若值本身是可变对象，通过副本拿到它并修改内容，原件也能看到变化。

## 示例

**副本独立但保留比较器**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#clone-basic -->
```java
TreeMap<String, Integer> cloneOrig = new TreeMap<>();
cloneOrig.put("a", 1);
cloneOrig.put("b", 2);
@SuppressWarnings("unchecked")
TreeMap<String, Integer> cloneCopy = (TreeMap<String, Integer>) cloneOrig.clone();
System.out.println("是不同对象 -> " + (cloneCopy != cloneOrig));
// => 是不同对象 -> true
System.out.println("内容相等 -> " + cloneCopy.equals(cloneOrig));
// => 内容相等 -> true
System.out.println("仍是 TreeMap -> " + (cloneCopy instanceof TreeMap));
// => 仍是 TreeMap -> true
cloneCopy.put("c", 3);
System.out.println("改副本后原 map -> " + cloneOrig);
// => 改副本后原 map -> {a=1, b=2}
System.out.println("副本 -> " + cloneCopy);
// => 副本 -> {a=1, b=2, c=3}
TreeMap<String, Integer> descOrig = new TreeMap<>(Collections.reverseOrder());
descOrig.put("a", 1);
descOrig.put("b", 2);
@SuppressWarnings("unchecked")
TreeMap<String, Integer> descClone = (TreeMap<String, Integer>) descOrig.clone();
System.out.println("副本保留比较器 -> " + (descClone.comparator() == descOrig.comparator()));
// => 副本保留比较器 -> true
System.out.println("副本顺序 -> " + descClone);
// => 副本顺序 -> {b=2, a=1}
```
<!-- /doctest -->

**键和值对象不被克隆**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#clone-shallow -->
```java
TreeMap<String, StringBuilder> shallowOrig = new TreeMap<>();
StringBuilder shared = new StringBuilder("hi");
shallowOrig.put("k", shared);
@SuppressWarnings("unchecked")
TreeMap<String, StringBuilder> shallowCopy = (TreeMap<String, StringBuilder>) shallowOrig.clone();
System.out.println("value 是同一个对象 -> " + (shallowCopy.get("k") == shared));
// => value 是同一个对象 -> true
shallowCopy.get("k").append("!");
System.out.println("通过副本改值对象，原 map 可见 -> " + shallowOrig.get("k"));
// => 通过副本改值对象，原 map 可见 -> hi!
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#clone}}

## 参见

- [TreeMap(...)](../constructors/) —— 构造时指定比较器或用源映射创建副本
- {{Jref java.util.TreeMap#put}} —— 修改副本中的映射
- [`TreeMap`](../index.md) —— 这个类型的全部成员
