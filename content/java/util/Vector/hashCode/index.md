---
title: hashCode()
compat: java.util.Vector#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`Vector.hashCode()` 返回这个 `Vector` 的哈希码值。

它遵循 `List` 的通用约定，与 `equals` 保持一致：两个 `List` 如果内容相同、顺序相同，它们的哈希码就相同，与具体实现无关（所以 `Vector` 与内容相同的 `ArrayList` 哈希码也相同）。算法是按顺序把每个元素的哈希码累积进去，从初始值 1 开始，每一步 `hash = 31 * hash + (element == null ? 0 : element.hashCode())`。

## 返回值

返回 `int`：按元素内容和顺序算出的哈希码。空表的哈希码是 `1`；元素顺序不同或内容不同时哈希码通常不同，但不同内容也可能碰撞到同一个值。

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#hashCode -->
```java
Vector<String> ha = new Vector<String>(Arrays.asList("a", "b"));
Vector<String> hb = new Vector<String>(Arrays.asList("a", "b"));
List<String> hlist = new ArrayList<String>(Arrays.asList("a", "b"));
System.out.println("同内容同顺序 hashCode 相同: " + (ha.hashCode() == hb.hashCode()));
// => 同内容同顺序 hashCode 相同: true
System.out.println("和 ArrayList 同内容也相同: " + (ha.hashCode() == hlist.hashCode()));
// => 和 ArrayList 同内容也相同: true
System.out.println("空 Vector 的 hashCode: " + new Vector<String>().hashCode());
// => 空 Vector 的 hashCode: 1
System.out.println("[a, b] 的 hashCode: " + ha.hashCode());
// => [a, b] 的 hashCode: 4066
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#hashCode}}

## 参见

- {{Jref java.util.Vector#equals}} —— 与哈希码配套的相等性比较
- {{Jref java.util.Vector#contains}} —— 线性查找时逐元素比较
- [`Vector`](../index.md) —— 这个类型的全部成员
