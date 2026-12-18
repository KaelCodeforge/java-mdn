---
title: checkedSet()
compat: java.util.Collections#checkedSet
---

# checkedSet()

```java
public static Set<E> checkedSet(java.util.Set<E> set, Class<E> type)
```

## 描述

`Collections.checkedSet` 返回指定 `Set` 的**动态类型安全视图**：任何插入错误类型元素的尝试都会立刻抛 `ClassCastException`。用法和原理与 `checkedCollection` 相同，只是返回值保留了 `Set` 接口。返回的是指定集合的动态类型安全**视图**（不是副本，也不等于原对象）：通过视图插入类型不符的元素会立刻抛 `ClassCastException`。只要生成视图时底层集合里没有类型错误的元素，并且之后都通过视图访问，就能保证底层集合不会混入错误类型的元素。视图与底层共享数据，通过底层做的修改在视图里同样可见。视图不把 `hashCode` / `equals` 委托给底层集合，而是使用 `Object` 的默认实现（为了保持 Set/List 的契约）。底层可序列化时视图也可序列化；`null` 被视为任意引用类型的合法值，底层允许插 `null` 时视图也允许。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>要包成类型安全视图的集合，不能为 <code>null</code>。</dd>
<dt><code>type</code></dt>
<dd>视图允许存放的元素类型，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `Set<E>`：指定集合的动态类型安全视图。写入错误类型抛 `ClassCastException`；视图与底层集合共享数据。

## 示例

**正确插入与去重**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedSet-basic -->
```java
Set<String> hashSet = new HashSet<String>();
Set<String> checkedSet = Collections.checkedSet(hashSet, String.class);
checkedSet.add("a");
checkedSet.add("a");
System.out.println("checkedSet -> " + checkedSet + "，size -> " + checkedSet.size());
// => checkedSet -> [a]，size -> 1
```
<!-- /doctest -->

**插入错误类型**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedSet-wrong-type -->
```java
Set<String> backingSet = new HashSet<String>(Arrays.asList("a"));
Set rawSet = (Set) Collections.checkedSet(backingSet, String.class);
try {
    rawSet.add(Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("插入错误类型 -> " + e.getClass().getSimpleName());
// => 插入错误类型 -> ClassCastException
}
System.out.println("checkedSet 仍为 -> " + rawSet);
// => checkedSet 仍为 -> [a]

// ---------- checkedSortedMap ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#checkedSet}}

## 参见

- {{Jref java.util.Collections#checkedCollection}}：类型安全视图的通用说明
- {{Jref java.util.Collections#checkedSortedSet}} / {{Jref java.util.Collections#checkedNavigableSet}}：有序集合版本

- [`Collections`](../index.md)
