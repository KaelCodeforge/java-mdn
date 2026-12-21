---
title: isEmpty()
compat: java.util.TreeSet#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

`TreeSet` 的 **`isEmpty`** 判断集合是否不含任何元素：不含时返回 `true`，否则返回 `false`。

## 返回值

集合不包含任何元素时返回 `true`，否则返回 `false`。它等价于 `size() == 0`，复杂度是常数时间。新建集合和刚被 `clear` 过的集合都返回 `true`。

## 示例

**空集合判断**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#isEmpty-basic -->
```java
TreeSet<String> emptyCheck = new TreeSet<>();
System.out.println("新建 isEmpty() -> " + emptyCheck.isEmpty());
// => 新建 isEmpty() -> true
emptyCheck.add("x");
System.out.println("加入元素后 -> " + emptyCheck.isEmpty());
// => 加入元素后 -> false
emptyCheck.clear();
System.out.println("清空后 -> " + emptyCheck.isEmpty());
// => 清空后 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#isEmpty}}

## 参见

- {{Jref java.util.TreeSet#size}} —— 元素个数
- {{Jref java.util.TreeSet#clear}} —— 清空集合
- [`TreeSet`](../index.md) —— 这个类型的全部成员
