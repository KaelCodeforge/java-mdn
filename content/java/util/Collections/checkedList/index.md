---
title: checkedList()
compat: java.util.Collections#checkedList
---

# checkedList()

```java
public static List<E> checkedList(java.util.List<E> list, Class<E> type)
```

## 描述

`Collections.checkedList` 返回指定列表的**动态类型安全视图**：任何插入错误类型元素的尝试（`add`、`set` 等）都会立刻抛 `ClassCastException`。用法和原理与 `checkedCollection` 相同，只是返回值保留了 `List` 接口，可以直接当列表使用。返回的是指定列表的动态类型安全**视图**（不是副本，也不等于原对象）：通过视图插入类型不符的元素会立刻抛 `ClassCastException`。只要生成视图时底层列表里没有类型错误的元素，并且之后都通过视图访问，就能保证底层列表不会混入错误类型的元素。视图与底层共享数据，通过底层做的修改在视图里同样可见。视图不把 `hashCode` / `equals` 委托给底层集合，而是使用 `Object` 的默认实现（为了保持 Set/List 的契约）。底层可序列化时视图也可序列化；`null` 被视为任意引用类型的合法值，底层允许插 `null` 时视图也允许。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>要包成类型安全视图的列表，不能为 <code>null</code>。</dd>
<dt><code>type</code></dt>
<dd>视图允许存放的元素类型，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `List<E>`：指定列表的动态类型安全视图。写入错误类型抛 `ClassCastException`；返回的是视图而非副本，与底层列表共享数据。

## 示例

**正确增改**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedList-basic -->
```java
List<String> list2 = new ArrayList<String>();
List<String> checkedList = Collections.checkedList(list2, String.class);
checkedList.add("x");
checkedList.add("y");
checkedList.set(0, "z");
System.out.println("checkedList -> " + checkedList);
// => checkedList -> [z, y]
```
<!-- /doctest -->

**set 与 add 错误类型**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedList-wrong-type -->
```java
List<String> backingList = new ArrayList<String>(Arrays.asList("x", "y"));
List rawList = (List) Collections.checkedList(backingList, String.class);
try {
    rawList.set(0, Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("set 错误类型 -> " + e.getClass().getSimpleName());
// => set 错误类型 -> ClassCastException
}
try {
    rawList.add(Integer.valueOf(2));
} catch (ClassCastException e) {
    System.out.println("add 错误类型 -> " + e.getClass().getSimpleName());
// => add 错误类型 -> ClassCastException
}
System.out.println("checkedList 仍为 -> " + backingList);
// => checkedList 仍为 -> [x, y]

// ---------- checkedMap ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#checkedList}}

## 参见

- {{Jref java.util.Collections#checkedCollection}}：类型安全视图的通用说明
- {{Jref java.util.Collections#unmodifiableList}}：只读列表

- [`Collections`](../index.md)
