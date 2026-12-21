---
title: unmodifiableCollection()
compat: java.util.Collections#unmodifiableCollection
---

# unmodifiableCollection()

```java
public static Collection<T> unmodifiableCollection(java.util.Collection<? extends T> collection)
```

## 描述

`Collections.unmodifiableCollection` 返回指定集合的**不可修改视图**。它让模块可以把内部集合以“只读”的方式交给调用方：视图上的查询操作会直接读到底层集合，而任何修改视图的尝试，无论直接调用还是通过迭代器，都会抛 `UnsupportedOperationException`。

它是**视图**而不是副本：通过原始引用对底层集合做的修改，会反映在返回的集合上；反之，视图禁止一切写入。要真正冻结一份数据，调用后就不要保留原集合的可变引用。

返回的集合**不**把 `hashCode` 和 `equals` 操作透传给底层集合，而是沿用 `Object` 的实现；这样做是为了在底层集合是 `Set` 或 `List` 时仍能保持这些操作的契约（需要集合语义的相等性时，应改用 `unmodifiableSet` 或 `unmodifiableList`）。如果指定集合可序列化，返回的集合也可序列化。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要为其返回不可修改视图的底层集合。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定集合的不可修改视图：它与底层集合共享数据，读操作透传到底层集合，写操作一律抛 `UnsupportedOperationException`。它是新对象，不是原集合本身。

## 示例

**底层修改可见、视图禁止写入**

<!-- doctest java/util/Collections/CollectionsJob013.java#unmodifiableCollection-view -->
```java
Collection<String> backingUC = new ArrayList<>(Arrays.asList("a", "b"));
Collection<String> viewUC = Collections.unmodifiableCollection(backingUC);
backingUC.add("c");
System.out.println("backing 变化对视图可见 = " + viewUC);
// => backing 变化对视图可见 = [a, b, c]
System.out.println("view.contains(b) = " + viewUC.contains("b"));
// => view.contains(b) = true
try {
    viewUC.add("d");
} catch (UnsupportedOperationException e) {
    System.out.println("add -> " + e.getClass().getSimpleName());
// => add -> UnsupportedOperationException
}
Iterator<String> itUC = viewUC.iterator();
itUC.next();
try {
    itUC.remove();
} catch (UnsupportedOperationException e) {
    System.out.println("iterator.remove -> " + e.getClass().getSimpleName());
// => iterator.remove -> UnsupportedOperationException
}
System.out.println("view.equals(backing) = " + viewUC.equals(backingUC));
// => view.equals(backing) = false
try {
    Collections.unmodifiableCollection(null);
} catch (NullPointerException e) {
    System.out.println("包装 null -> " + e.getClass().getSimpleName());
// => 包装 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#unmodifiableCollection}}

## 参见

- {{Jref java.util.Collections#unmodifiableList}}：不可修改列表视图
- {{Jref java.util.Collections#unmodifiableSet}}：不可修改集合视图
- {{Jref java.util.Collections#synchronizedCollection}}：同步视图，不限制修改
- [`Collections`](../index.md)：这个类型的全部成员
