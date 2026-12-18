---
title: clone()
compat: java.util.HashSet#clone
---

# clone()

```java
public Object clone()
```

## 描述

返回这个 `HashSet` 实例的浅拷贝：集合本身被复制，元素对象本身不会被克隆。

拷贝出来的新集合与原集合相互独立，往副本里增删元素不会影响原集合；但两个集合保存的是同一批元素引用，如果元素是可变的，修改元素内部状态会同时反映在两边。本方法重写了 `Object.clone`，不会抛出 `CloneNotSupportedException`。

## 返回值

返回 `Object`（实际类型是新的 `HashSet<E>`，使用时需要强制转换为 `HashSet`）：一个浅拷贝的新集合，内容与当前集合相同。

## 示例

<!-- doctest java/util/HashSet/HashSetJob072.java#clone -->
```java
HashSet<String> original = new HashSet<String>();
original.add("only");
@SuppressWarnings("unchecked")
HashSet<String> cloned = (HashSet<String>) original.clone();
System.out.println("是另一个对象: " + (cloned != original));
// => 是另一个对象: true
System.out.println("内容相等: " + cloned.equals(original));
// => 内容相等: true
System.out.println("元素本身没有被复制，是同一个实例: " + (cloned.iterator().next() == original.iterator().next()));
// => 元素本身没有被复制，是同一个实例: true
cloned.add("extra");
System.out.println("改副本不影响原集合: 原集合大小=" + original.size() + "，副本大小=" + cloned.size());
// => 改副本不影响原集合: 原集合大小=1，副本大小=2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashSet#clone}}

## 参见

- {{Jref java.util.HashSet#add}}：往副本里加入元素不影响原集合
- {{Jref java.util.HashSet#size}}：对比原集合与副本的大小
- [`HashSet`](../index.md)：这个类型的全部成员
