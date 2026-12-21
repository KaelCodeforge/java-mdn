---
title: isEmpty()
compat: java.util.AbstractCollection#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

判断集合是否不包含任何元素。`AbstractCollection` 的实现直接复用 `size()`：返回 `size() == 0`。

因为它是用 `size()` 实现的，集合到底算不算空取决于子类的 `size()` 实现；子类如果知道自己怎么判空更省事，也可以重写它。

## 返回值

返回 `boolean`：集合不包含任何元素（`size()` 等于 0）时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#isEmpty-true-false -->
```java
SimpleList<String> list = new SimpleList<String>();
System.out.println("新建 isEmpty: " + list.isEmpty());
// => 新建 isEmpty: true
list.add("甲");
System.out.println("加一个后 isEmpty: " + list.isEmpty());
// => 加一个后 isEmpty: false
list.clear();
System.out.println("清空后 isEmpty: " + list.isEmpty());
// => 清空后 isEmpty: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#isEmpty}}

## 参见

- {{Jref java.util.AbstractCollection#size}}：`isEmpty` 默认实现所依赖的抽象方法
- {{Jref java.util.AbstractCollection#clear}}：清空集合
- [`AbstractCollection`](../index.md)：这个类型的全部成员
