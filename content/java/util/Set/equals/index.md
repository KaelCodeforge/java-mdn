---
title: equals()
compat: java.util.Set#equals
---

# equals()

```java
public abstract boolean equals(Object object)
```

## 描述

把指定对象与这个 set 比较是否相等。当且仅当指定对象也是一个 set、两个 set 大小相同、并且指定 set 的每个成员都包含在这个 set 中（等价地说，这个 set 的每个成员都包含在指定 set 中）时返回 `true`。这个定义保证了 `equals` 在 `Set` 接口的不同实现之间也能正确工作。

两个 set 是否相等只看「有哪些元素」，不看实现类，也不看迭代顺序：`HashSet`、`LinkedHashSet`、`TreeSet` 装同样的元素时彼此相等。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与此 set 比较相等性的对象。</dd>
</dl>

## 返回值

指定对象与这个 set 相等时返回 `true`；不是 `Set` 类型（例如 `List`）、元素不同或为 `null` 时返回 `false`。

## 示例

<!-- doctest java/util/Set/SetJob063.java#equals-basic -->
```java
Set<String> linked = new LinkedHashSet<String>(Arrays.asList("a", "b", "c"));
Set<String> sorted = new TreeSet<String>(Arrays.asList("c", "b", "a"));
Set<String> hashed = new HashSet<String>(Arrays.asList("b", "c", "a"));
System.out.println("LinkedHashSet 与 TreeSet equals -> " + linked.equals(sorted));
// => LinkedHashSet 与 TreeSet equals -> true
System.out.println("LinkedHashSet 与 HashSet equals -> " + linked.equals(hashed));
// => LinkedHashSet 与 HashSet equals -> true
System.out.println("元素个数不同 -> " + linked.equals(new TreeSet<String>(Arrays.asList("a", "b"))));
// => 元素个数不同 -> false
System.out.println("与 List 比 -> " + linked.equals(new ArrayList<String>(Arrays.asList("a", "b", "c"))));
// => 与 List 比 -> false
System.out.println("与 null 比 -> " + linked.equals(null));
// => 与 null 比 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#equals}}

## 参见

- {{Jref java.util.Set#hashCode}} —— 与 `equals` 配套：相等的 set 哈希值必须相同
- {{Jref java.util.Set#containsAll}} —— 「互相包含」就是集合相等
- [`Set`](../index.md) —— 这个接口的全部成员
