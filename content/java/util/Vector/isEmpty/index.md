---
title: isEmpty()
compat: java.util.Vector#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

判断这个 `Vector` 是否不包含任何元素，等价于 `size() == 0`。

## 返回值

返回 `boolean`。当且仅当这个向量没有元素（即 `size() == 0`）时返回 `true`，否则返回 `false`。空向量与容量为 0 是两回事：刚清空或从未添加元素的向量可能仍持有已分配的底层数组。

## 示例

<!-- doctest java/util/Vector/VectorOps.java#isEmpty-basic -->
```java
Vector<String> v2 = new Vector<>();
System.out.println("新建为空: " + v2.isEmpty());
// => 新建为空: true
v2.add("x");
System.out.println("加入元素后: " + v2.isEmpty());
// => 加入元素后: false
v2.removeAllElements();
System.out.println("清空后: " + v2.isEmpty());
// => 清空后: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#isEmpty}}

## 参见

- {{Jref java.util.Vector#size}} —— 返回元素个数
- {{Jref java.util.Vector#removeAllElements}} —— 清空所有元素
- [`Vector`](../index.md) —— 这个类型的全部成员
