---
title: unmodifiableSet()
compat: java.util.Collections#unmodifiableSet
---

# unmodifiableSet()

```java
public static Set<T> unmodifiableSet(java.util.Set<? extends T> set)
```

## 描述

`Collections.unmodifiableSet` 返回指定集合（`Set`）的**不可修改视图**。它让模块可以把内部集合以“只读”的方式交给调用方：查询操作直接读到底层集合，而任何修改视图的尝试，无论直接调用还是通过迭代器，都会抛 `UnsupportedOperationException`。

它是**视图**而不是副本：通过原始引用对底层集合做的修改，会反映在返回的集合上。需要彻底只读时，不要保留原集合的可变引用。

返回的集合保留 `Set` 的相等性语义（`equals`、`hashCode` 转交给底层集合）。如果指定集合可序列化，返回的集合也可序列化。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>要为其返回不可修改视图的底层集合。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定集合的不可修改视图：与底层集合共享数据，读操作透传，`add`、`remove`、`clear` 及迭代器的 `remove` 都抛 `UnsupportedOperationException`。它是新对象，不是原集合本身。

## 示例

**底层修改可见、视图禁止写入**

<!-- doctest java/util/Collections/CollectionsJob013.java#unmodifiableSet-view -->
```java
Set<String> backingUS = new LinkedHashSet<>(Arrays.asList("a", "b"));
Set<String> viewUS = Collections.unmodifiableSet(backingUS);
backingUS.add("c");
System.out.println("view = " + viewUS);
// => view = [a, b, c]
System.out.println("view.contains(c) = " + viewUS.contains("c"));
// => view.contains(c) = true
try {
    viewUS.add("d");
} catch (UnsupportedOperationException e) {
    System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
}
try {
    viewUS.remove("a");
} catch (UnsupportedOperationException e) {
    System.out.println("remove -> " + e.getClass().getSimpleName());
// => remove -> UnsupportedOperationException
}
try {
    viewUS.iterator().remove();
} catch (UnsupportedOperationException e) {
    System.out.println("iterator.remove -> " + e.getClass().getSimpleName());
// => iterator.remove -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#unmodifiableSet}}

## 参见

- {{Jref java.util.Collections#unmodifiableSortedSet}}：不可修改有序集合视图
- {{Jref java.util.Collections#unmodifiableCollection}}：不可修改集合视图
- {{Jref java.util.Collections#synchronizedSet}}：同步集合视图，不限制修改
- [`Collections`](../index.md)：这个类型的全部成员
