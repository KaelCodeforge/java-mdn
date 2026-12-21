---
title: iterator()
compat: java.util.TreeSet#iterator
---

# iterator()

```java
public Iterator<E> iterator()
```

## 描述

`TreeSet` 的 **`iterator`** 返回一个按**升序**（从小到大）遍历集合元素的迭代器。需要逆序时用 `descendingIterator`。返回的迭代器是 **fail-fast** 的：迭代器创建之后，如果集合被以任何方式修改（除了通过迭代器自己的 `remove`），迭代器会抛 `ConcurrentModificationException`，而不是在将来某个不确定的时刻给出不确定的结果。要注意 fail-fast 只是尽力检测，不能依赖它来保证正确性，它的用途是尽早发现 bug。

## 返回值

返回按升序遍历集合元素的 `Iterator<E>`，也支持 `remove()` 移除当前元素。

## 示例

**升序迭代、迭代器移除与 fail-fast**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#iterator-basic -->
```java
TreeSet<String> iterSet = new TreeSet<>();
iterSet.addAll(Arrays.asList("banana", "apple", "cherry"));
Iterator<String> iter = iterSet.iterator();
StringBuilder asc = new StringBuilder();
while (iter.hasNext()) {
    asc.append(iter.next());
    if (iter.hasNext()) {
        asc.append(", ");
    }
}
System.out.println("升序迭代 -> " + asc);
// => 升序迭代 -> apple, banana, cherry
Iterator<String> removeIter = iterSet.iterator();
removeIter.next();
removeIter.remove();
System.out.println("用迭代器移除首个元素后 -> " + iterSet);
// => 用迭代器移除首个元素后 -> [banana, cherry]
Iterator<String> failFast = iterSet.iterator();
iterSet.add("date");
try {
    failFast.next();
} catch (ConcurrentModificationException ex) {
    System.out.println("迭代期间修改集合 -> " + ex.getClass().getSimpleName());
// => 迭代期间修改集合 -> ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#iterator}}

## 参见

- {{Jref java.util.TreeSet#descendingIterator}} —— 降序迭代器
- {{Jref java.util.TreeSet#descendingSet}} —— 逆序视图
- [`TreeSet`](../index.md) —— 这个类型的全部成员
