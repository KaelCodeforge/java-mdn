---
title: size()
compat: java.util.IdentityHashMap#size
---

# size()

```java
public int size()
```

## 描述

返回这个 identity hash map 中键值映射的数量。键按引用相等，因此同一个对象引用重复 `put` 只会覆盖，不算两个映射；内容相等但引用不同的两个对象则算两个键。

## 返回值

返回 map 中键值映射的数量 `int`；空 map 返回 `0`。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#size -->
```java
IdentityHashMap<String, String> m = new IdentityHashMap<String, String>();
System.out.println("初始 size: " + m.size());
// => 初始 size: 0
String a = new String("a");
m.put(a, "1");
m.put(a, "2");
System.out.println("同引用覆盖后 size: " + m.size());
// => 同引用覆盖后 size: 1
m.put(new String("a"), "3");
System.out.println("放入相等但不同引用后 size: " + m.size());
// => 放入相等但不同引用后 size: 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#size}}

## 参见

- {{Jref java.util.IdentityHashMap#isEmpty}}：判断是否没有任何映射
- {{Jref java.util.IdentityHashMap#clear}}：清空全部映射
- [`IdentityHashMap`](../index.md)：这个类的全部成员
