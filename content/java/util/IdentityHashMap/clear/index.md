---
title: clear()
compat: java.util.IdentityHashMap#clear
---

# clear()

```java
public void clear()
```

## 描述

移除这个 map 中的所有键值映射。方法返回后 map 为空。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#clear -->
```java
IdentityHashMap<String, String> cl = new IdentityHashMap<String, String>();
cl.put(new String("a"), "1");
cl.put(new String("b"), "2");
cl.clear();
System.out.println("clear 后 size: " + cl.size() + ", isEmpty: " + cl.isEmpty());
// => clear 后 size: 0, isEmpty: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#clear}}

## 参见

- {{Jref java.util.IdentityHashMap#isEmpty}}：判断 map 是否为空
- {{Jref java.util.IdentityHashMap#remove}}：只删一个键的映射
- [`IdentityHashMap`](../index.md)：这个类的全部成员
