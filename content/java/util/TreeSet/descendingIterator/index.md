---
title: descendingIterator()
compat: java.util.TreeSet#descendingIterator
---

# descendingIterator()

```java
public Iterator<E> descendingIterator()
```

## 描述

`TreeSet` 的 **`descendingIterator`** 返回一个按**降序**（从大到小）遍历集合元素的迭代器，效果等价于 `descendingSet().iterator()`。返回的是新的迭代器对象，不是集合本身；迭代器也支持 `remove()` 移除当前元素，且是 fail-fast 的：迭代器创建后若集合被修改（除了通过迭代器自己的 `remove`），继续迭代会抛 `ConcurrentModificationException`。

## 返回值

返回一个按降序访问集合元素的 `Iterator<E>`，首个 `next()` 给出集合中的最大元素。

## 示例

**降序迭代与迭代器移除**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#descendingIterator-basic -->
```java
TreeSet<Integer> descIterSet = new TreeSet<>();
descIterSet.addAll(Arrays.asList(1, 2, 3));
Iterator<Integer> it = descIterSet.descendingIterator();
StringBuilder order = new StringBuilder();
while (it.hasNext()) {
    order.append(it.next());
    if (it.hasNext()) {
        order.append(", ");
    }
}
System.out.println("降序迭代 -> " + order);
// => 降序迭代 -> 3, 2, 1
Iterator<Integer> removeIt = descIterSet.descendingIterator();
removeIt.next();
removeIt.remove();
System.out.println("用迭代器移除首个（最大）元素后 -> " + descIterSet);
// => 用迭代器移除首个（最大）元素后 -> [1, 2]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#descendingIterator}}

## 参见

- {{Jref java.util.TreeSet#iterator}} —— 升序迭代器
- {{Jref java.util.TreeSet#descendingSet}} —— 逆序视图，`descendingIterator()` 等价于它的 `iterator()`
- [`TreeSet`](../index.md) —— 这个类型的全部成员
