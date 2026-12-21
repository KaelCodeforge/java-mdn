---
title: hashCode()
compat: java.util.Collection#hashCode
---

# hashCode()

```java
public abstract int hashCode()
```

## 描述

返回当前集合的哈希码值。`Collection` 接口本身没有给 `Object.hashCode` 的通用约定附加新的规定，但任何重写了 `equals` 的类都必须同时重写 `hashCode`，以满足 `Object.hashCode` 的通用契约：特别地，`c1.equals(c2)` 意味着 `c1.hashCode() == c2.hashCode()`。

## 返回值

返回这个集合的哈希码值 `int`。具体算法由实现决定：`Set` 通常把元素的哈希值相加，`List` 则按顺序做进制累加，因此内容相同但类型不同的集合（比如同元素的 `List` 与 `Set`）不要求哈希值相等。

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#hash-code -->
```java
Collection<String> h1 = new HashSet<String>(Arrays.asList("x", "y"));
Collection<String> h2 = new LinkedHashSet<String>(Arrays.asList("y", "x"));
System.out.println("同内容的 Set hashCode 相等: " + (h1.hashCode() == h2.hashCode()));
// => 同内容的 Set hashCode 相等: true
System.out.println("空集合 hashCode: " + new HashSet<String>().hashCode());
// => 空集合 hashCode: 0
System.out.println("List 的 hashCode 按顺序累加: " + new ArrayList<String>(Arrays.asList("x", "y")).hashCode());
// => List 的 hashCode 按顺序累加: 4802
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#hashCode}}

## 参见

- {{Jref java.util.Collection#equals}}：判断集合内容是否相等
- [`Collection`](../index.md)：这个接口的成员总览
