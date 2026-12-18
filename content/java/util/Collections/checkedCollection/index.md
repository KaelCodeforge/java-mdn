---
title: checkedCollection()
compat: java.util.Collections#checkedCollection
---

# checkedCollection()

```java
public static Collection<E> checkedCollection(java.util.Collection<E> collection, Class<E> type)
```

## 描述

`Collections.checkedCollection` 返回指定集合的**动态类型安全视图**：每次往视图里插入元素都会检查类型，类型不符立刻抛 `ClassCastException`。泛型的编译期检查可能被未检查的强制转换绕过；当集合要传给第三方库、必须防止库代码插入错误类型，或者想定位「哪一步插入了错元素」时，用它给集合加上运行时校验。返回的是指定集合的动态类型安全**视图**（不是副本，也不等于原对象）：通过视图插入类型不符的元素会立刻抛 `ClassCastException`。只要生成视图时底层集合里没有类型错误的元素，并且之后都通过视图访问，就能保证底层集合不会混入错误类型的元素。视图与底层共享数据，通过底层做的修改在视图里同样可见。视图不把 `hashCode` / `equals` 委托给底层集合，而是使用 `Object` 的默认实现（为了保持 Set/List 的契约）。底层可序列化时视图也可序列化；`null` 被视为任意引用类型的合法值，底层允许插 `null` 时视图也允许。

泛型只提供编译期的静态检查，但未检查的强制转换能绕过它。另一种常见用途是**调试**：程序报 `ClassCastException` 时往往已经离插入错误元素很久，把 `new HashSet<>()` 临时改成 `Collections.checkedCollection(new HashSet<>(), String.class)`，再跑一次就能在插入的那一刻失败，直接指出源头。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要包成类型安全视图的集合，不能为 <code>null</code>。</dd>
<dt><code>type</code></dt>
<dd>视图允许存放的元素类型，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `Collection<E>`：指定集合的动态类型安全视图。视图不遮蔽底层集合的错误类型元素，只拦截新的写入；插入错误类型时抛 `ClassCastException`，底层集合本身不会被修改。

## 示例

**正确插入与 null**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedCollection-basic -->
```java
List<String> list = new ArrayList<String>();
Collection<String> checked = Collections.checkedCollection(list, String.class);
System.out.println("返回的是视图: " + (checked == list));
// => 返回的是视图: false
checked.add("a");
checked.add(null);
System.out.println("允许 null（底层 ArrayList 允许） -> " + checked);
// => 允许 null（底层 ArrayList 允许） -> [a, null]
list.add("b");
System.out.println("通过底层列表修改视图可见 -> " + checked);
// => 通过底层列表修改视图可见 -> [a, null, b]
```
<!-- /doctest -->

**插入错误类型**

<!-- doctest java/util/Collections/CollectionsMembers011.java#checkedCollection-wrong-type -->
```java
List<String> backing = new ArrayList<String>(Arrays.asList("a", "b"));
Collection raw = (Collection) Collections.checkedCollection(backing, String.class);
try {
    raw.add(Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("插入错误类型 -> " + e.getClass().getSimpleName());
// => 插入错误类型 -> ClassCastException
}
System.out.println("失败后内容不变 -> " + backing);
// => 失败后内容不变 -> [a, b]

// ---------- checkedList ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#checkedCollection}}

## 参见

- {{Jref java.util.Collections#checkedList}} / {{Jref java.util.Collections#checkedSet}} / {{Jref java.util.Collections#checkedQueue}}：更具体集合类型的版本
- {{Jref java.util.Collections#unmodifiableCollection}}：只读而不是类型检查

- [`Collections`](../index.md)
