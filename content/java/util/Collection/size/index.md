---
title: size()
compat: java.util.Collection#size
---

# size()

```java
public abstract int size()
```

## 描述

返回这个集合里元素的个数。如果集合中的元素超过 `Integer.MAX_VALUE` 个，则返回 `Integer.MAX_VALUE`。

## 返回值

返回集合中元素的个数，类型为 `int`。重复的元素各自算一个，空集合返回 `0`。对元素数超过 `Integer.MAX_VALUE` 的超大集合，允许截断返回 `Integer.MAX_VALUE`。

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#size -->
```java
Collection<String> withDup = new ArrayList<String>(Arrays.asList("a", "b", "a"));
System.out.println("size 计入重复元素: " + withDup.size());
// => size 计入重复元素: 3
System.out.println("空集合 size: " + new ArrayList<String>().size());
// => 空集合 size: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#size}}

## 参见

- {{Jref java.util.Collection#isEmpty}}：判断集合是否没有任何元素
- {{Jref java.util.Collection#contains}}：判断某个元素在不在集合里
- [`Collection`](../index.md)：这个接口的全部成员
