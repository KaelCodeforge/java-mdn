---
title: isEmpty()
compat: java.util.Collection#isEmpty
---

# isEmpty()

```java
public abstract boolean isEmpty()
```

## 描述

判断这个集合是否不包含任何元素。空集合返回 `true`，只要有一个元素就返回 `false`。

## 返回值

集合中没有元素时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#isEmpty -->
```java
Collection<String> empty = new ArrayList<String>();
System.out.println("新建 isEmpty: " + empty.isEmpty());
// => 新建 isEmpty: true
empty.add("x");
System.out.println("放入元素后 isEmpty: " + empty.isEmpty());
// => 放入元素后 isEmpty: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#isEmpty}}

## 参见

- {{Jref java.util.Collection#size}}：元素个数，空集合为 `0`
- {{Jref java.util.Collection#clear}}：清空集合，调用后 `isEmpty` 为 `true`
- [`Collection`](../index.md)：这个接口的全部成员
