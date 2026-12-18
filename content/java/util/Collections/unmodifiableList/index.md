---
title: unmodifiableList()
compat: java.util.Collections#unmodifiableList
---

# unmodifiableList()

```java
public static List<T> unmodifiableList(java.util.List<? extends T> list)
```

## 描述

`Collections.unmodifiableList` 返回指定列表的**不可修改视图**。它让模块可以把内部列表以“只读”的方式交给调用方：查询操作直接读到底层列表，而任何修改视图的尝试，无论直接调用还是通过迭代器，都会抛 `UnsupportedOperationException`。

它是**视图**而不是副本：通过原始引用对底层列表做的修改，会反映在返回的列表上。需要彻底只读时，不要保留原列表的可变引用。

如果指定列表可序列化，返回的列表也可序列化；类似地，指定列表实现 `RandomAccess` 时，返回的列表也实现 `RandomAccess`，随机访问的性能特征得以保留。返回的列表会把 `equals`、`hashCode` 转交给底层列表。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>要为其返回不可修改视图的底层列表。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定列表的不可修改视图：与底层列表共享数据，读操作透传，`set`、`add`、`remove` 及 `subList` 视图上的写操作都抛 `UnsupportedOperationException`。它是新对象，不是原列表本身。

## 示例

**底层修改可见、视图禁止写入**

<!-- doctest java/util/Collections/CollectionsJob013.java#unmodifiableList-view -->
```java
List<String> backingUL = new ArrayList<>(Arrays.asList("a", "b"));
List<String> viewUL = Collections.unmodifiableList(backingUL);
backingUL.add("c");
System.out.println("view = " + viewUL);
// => view = [a, b, c]
System.out.println("view.get(2) = " + viewUL.get(2));
// => view.get(2) = c
try {
    viewUL.set(0, "z");
} catch (UnsupportedOperationException e) {
    System.out.println("set -> " + e.getClass().getSimpleName());
// => set -> UnsupportedOperationException
}
try {
    viewUL.add("d");
} catch (UnsupportedOperationException e) {
    System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
}
try {
    viewUL.remove(0);
} catch (UnsupportedOperationException e) {
    System.out.println("remove -> " + e.getClass().getSimpleName());
// => remove -> UnsupportedOperationException
}
try {
    viewUL.subList(0, 1).clear();
} catch (UnsupportedOperationException e) {
    System.out.println("subList.clear -> " + e.getClass().getSimpleName());
// => subList.clear -> UnsupportedOperationException
}
System.out.println("view.equals(backing) = " + viewUL.equals(backingUL));
// => view.equals(backing) = true
System.out.println("保留 RandomAccess = " + (viewUL instanceof RandomAccess));
// => 保留 RandomAccess = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#unmodifiableList}}

## 参见

- {{Jref java.util.Collections#unmodifiableCollection}}：不可修改集合视图
- {{Jref java.util.Collections#unmodifiableSet}}：不可修改集合视图
- {{Jref java.util.Collections#synchronizedList}}：同步列表视图，不限制修改
- [`Collections`](../index.md)：这个类型的全部成员
