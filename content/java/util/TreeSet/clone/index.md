---
title: clone()
compat: java.util.TreeSet#clone
---

# clone()

```java
public Object clone()
```

## 描述

`TreeSet` 的 **`clone`** 返回这个 `TreeSet` 实例的浅拷贝：集合结构被复制，元素对象本身不会被克隆。

## 返回值

返回一个浅拷贝，声明类型是 `Object`，实际运行时仍是 `TreeSet`。副本与原件是不同的对象，拥有独立的树结构，并保留原集合的比较器；向副本添加或删除元素不会影响原件。但副本里的元素仍是原件中那些对象本身（引用相同），如果元素对象可变，通过副本修改元素内容，原件里看到的也会变化。

## 示例

**副本独立但保留比较器与元素引用**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#clone-basic -->
```java
TreeSet<String> cloneOrig = new TreeSet<>();
String keyA = new String("a");
cloneOrig.add(keyA);
cloneOrig.add("b");
@SuppressWarnings("unchecked")
TreeSet<String> cloneCopy = (TreeSet<String>) cloneOrig.clone();
System.out.println("是不同对象 -> " + (cloneCopy != cloneOrig));
// => 是不同对象 -> true
System.out.println("内容相等 -> " + cloneCopy.equals(cloneOrig));
// => 内容相等 -> true
System.out.println("仍是 TreeSet -> " + (cloneCopy instanceof TreeSet));
// => 仍是 TreeSet -> true
cloneCopy.add("c");
System.out.println("改副本后原集合 -> " + cloneOrig);
// => 改副本后原集合 -> [a, b]
System.out.println("副本 -> " + cloneCopy);
// => 副本 -> [a, b, c]
System.out.println("元素对象本身未克隆 -> " + (cloneCopy.first() == keyA));
// => 元素对象本身未克隆 -> true
TreeSet<String> descOrig = new TreeSet<>(Collections.reverseOrder());
descOrig.add("a");
descOrig.add("b");
@SuppressWarnings("unchecked")
TreeSet<String> descClone = (TreeSet<String>) descOrig.clone();
System.out.println("副本保留比较器 -> " + (descClone.comparator() == descOrig.comparator()));
// => 副本保留比较器 -> true
System.out.println("副本顺序 -> " + descClone);
// => 副本顺序 -> [b, a]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#clone}}

## 参见

- [TreeSet(...)](../constructors/) —— 构造时指定比较器或用已有集合创建副本
- {{Jref java.util.TreeSet#add}} —— 修改副本中的元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
