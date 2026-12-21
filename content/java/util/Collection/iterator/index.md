---
title: iterator()
compat: java.util.Collection#iterator
---

# iterator()

```java
public abstract Iterator<E> iterator()
```

## 描述

返回一个遍历该集合元素的迭代器。对元素返回的顺序不作任何保证（unless this collection is an instance of some class that provides a guarantee，除非该集合所属的类另有保证）。

## 返回值

返回遍历这个集合元素的 `Iterator<E>`。迭代器自身提供了 `hasNext`、`next`、`remove`，边遍历边删除时应当调用迭代器的 `remove`，而不是直接改集合。

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#iterator -->
```java
Collection<String> letters = new ArrayList<String>(Arrays.asList("a", "b", "c"));
Iterator<String> it = letters.iterator();
while (it.hasNext()) {
    System.out.println("遍历到: " + it.next());
// => 遍历到: a
}
Iterator<String> it2 = letters.iterator();
it2.next();
it2.remove();
System.out.println("迭代器 remove 后: " + letters);
// => 遍历到: b
// => 遍历到: c
// => 迭代器 remove 后: [b, c]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#iterator}}

## 参见

- {{Jref java.util.Collection#remove}}：按值删除一个元素
- {{Jref java.util.Collection#stream}}：把集合转成流来遍历
- [`Collection`](../index.md)：这个接口的全部成员
