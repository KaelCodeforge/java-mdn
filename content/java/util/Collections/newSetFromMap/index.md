---
title: newSetFromMap()
compat: java.util.Collections#newSetFromMap
---

# newSetFromMap()

```java
public static Set<E> newSetFromMap(java.util.Map<E, java.lang.Boolean> map)
```

## 描述

`Collections.newSetFromMap` 返回一个由指定映射支撑的 `Set`。返回的集合在顺序、并发行为和性能特性上与背后的映射一致。本质上，这个工厂方法为**任意** `Map` 实现提供对应的 `Set` 实现；如果某个映射已经有现成的对应集合实现（如 `HashMap` 与 `HashSet`、`TreeMap` 与 `TreeSet`），就无需调用它。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>作为背后存储的映射。调用时它必须是空的（集合把存在的键视为集合元素），并且调用之后不应再直接访问它。</dd>
</dl>

## 返回值

返回 `Set<E>`：由 `map` 支撑的集合视图，集合中每个元素对应映射中值为 `Boolean.TRUE` 的一个键。对返回集合的每次方法调用，恰好对应一次对背后映射或其 `keySet` 视图的调用，唯一的例外是 `addAll`：它实现为对背后映射的一系列 `put` 调用。集合不保存 `map` 的防御性拷贝，两者共享同一份数据。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `map` 不是空的 | `IllegalArgumentException` |

## 示例

**用 `LinkedHashMap` 支撑集合**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#newSetFromMap-basic -->
```java
{
    Map<String, Boolean> backing = new LinkedHashMap<String, Boolean>();
    Set<String> set = Collections.newSetFromMap(backing);
    System.out.println("add a -> " + set.add("a"));
// => add a -> true
    System.out.println("add a again -> " + set.add("a"));
// => add a again -> false
    set.add("b");
    System.out.println("set -> " + set + ", size -> " + set.size());
// => set -> [a, b], size -> 2
    System.out.println("backing map -> " + backing);
// => backing map -> {a=true, b=true}
    System.out.println("remove a -> " + set.remove("a") + ", contains a -> " + set.contains("a"));
// => remove a -> true, contains a -> false
}
```
<!-- /doctest -->

**映射非空**

<!-- doctest java/util/Collections/CollectionsJob012Examples.java#newSetFromMap-nonempty -->
```java
{
    Map<String, Boolean> backing = new HashMap<String, Boolean>();
    backing.put("x", Boolean.TRUE);
    try {
        Collections.newSetFromMap(backing);
    } catch (IllegalArgumentException e) {
        System.out.println("non-empty map -> " + e.getClass().getSimpleName());
// => non-empty map -> IllegalArgumentException
    }
}
```
<!-- /doctest -->

要让“映射必须为空、且之后不再直接访问”这两条约束自然成立，常见写法是把新建的空映射直接传进去并不保留它的引用，例如用 `WeakHashMap` 构造一个弱引用的集合：

```java
Set<Object> weakHashSet = Collections.newSetFromMap(new WeakHashMap<Object, Boolean>());
```

## 版本兼容性

{{Compat java.util.Collections#newSetFromMap}}

## 参见

- {{Jref java.util.Collections#singleton}}：单个元素的不可变集合
- {{Jref java.util.Collections#emptySet}}：空集合
- [`Collections`](../index.md)
