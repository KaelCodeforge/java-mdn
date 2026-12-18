---
title: clone()
compat: java.util.IdentityHashMap#clone
---

# clone()

```java
public Object clone()
```

## 描述

返回这个 identity hash map 的浅拷贝：键和值对象本身不会被克隆，拷贝里的键值与原 map 引用相同。拷贝是一个独立的新 map，之后对两者的增删改互不影响。

## 返回值

返回这个 map 的浅拷贝，类型为 `Object`（实际是新的 `IdentityHashMap` 实例）。键和值只是复制引用，不复制对象；`(IdentityHashMap<K, V>) m.clone()` 可直接强转回泛型类型。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#clone -->
```java
String kk = new String("k");
IdentityHashMap<String, String> original = new IdentityHashMap<String, String>();
original.put(kk, "v");
@SuppressWarnings("unchecked")
IdentityHashMap<String, String> copy = (IdentityHashMap<String, String>) original.clone();
System.out.println("拷贝内容相同: " + copy.get(kk));
// => 拷贝内容相同: v
System.out.println("是另一个 map 对象: " + (copy != original));
// => 是另一个 map 对象: true
System.out.println("键引用未复制: " + (copy.keySet().iterator().next() == kk));
// => 键引用未复制: true
copy.put(kk, "changed");
System.out.println("修改拷贝不影响原 map: " + original.get(kk));
// => 修改拷贝不影响原 map: v
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#clone}}

## 参见

- {{Jref java.util.IdentityHashMap#IdentityHashMap}}：用已有 map 构造新 map
- {{Jref java.util.IdentityHashMap#entrySet}}：查看拷贝中的条目
- [`IdentityHashMap`](../index.md)：这个类的全部成员
