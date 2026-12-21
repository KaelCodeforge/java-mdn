---
title: disjoint()
compat: java.util.Collections#disjoint
---

# disjoint()

```java
public static boolean disjoint(java.util.Collection<?> collection, java.util.Collection<?> otherCollection)
```

## 描述

`Collections.disjoint` 判断两个集合**是否有公共元素**：没有任何共同元素时返回 `true`，有至少一个共同元素时返回 `false`。实现上可以遍历其中一个集合并在另一个里做包含判断。

使用时要注意两点：

- 如果集合不遵守 `Collection` 的通用契约（例如自定义非标准相等判断的 `SortedSet`，或 `IdentityHashMap` 的键集合），两个集合必须使用相同的非标准相等判断，否则结果未定义。
- 如果集合对可容纳的元素有限制，某些操作可能抛异常；最稳妥的做法是保证两个集合里的元素对彼此都是合法元素。

允许把同一个集合同时传给两个参数，这时当且仅当该集合为空才返回 `true`。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>第一个集合，不能为 <code>null</code>。</dd>
<dt><code>otherCollection</code></dt>
<dd>第二个集合，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：两个集合没有共同元素时返回 `true`，否则返回 `false`。任一集合为空时都返回 `true`；把同一个集合传两次时，只有空集合才返回 `true`。

## 异常

| 情况 | 抛出 |
|---|---|
| 任一集合为 `null` | `NullPointerException` |
| 一个集合含有 `null` 元素，而另一个集合不允许 `null`（可选行为） | `NullPointerException` |
| 一个集合含有对另一个集合而言类型不合法的元素（可选行为） | `ClassCastException` |

## 示例

**普通集合**

<!-- doctest java/util/Collections/CollectionsMembers011.java#disjoint-basic -->
```java
System.out.println("[1,2,3] 与 [3,4] -> " + Collections.disjoint(Arrays.asList(1, 2, 3), Arrays.asList(3, 4)));
// => [1,2,3] 与 [3,4] -> false
System.out.println("[1,2,3] 与 [4,5] -> " + Collections.disjoint(Arrays.asList(1, 2, 3), Arrays.asList(4, 5)));
// => [1,2,3] 与 [4,5] -> true
System.out.println("空集合与 [1] -> " + Collections.disjoint(Collections.<Integer>emptyList(), Arrays.asList(1)));
// => 空集合与 [1] -> true
System.out.println("空集合与空集合 -> "
        + Collections.disjoint(Collections.<Integer>emptyList(), Collections.<Integer>emptyList()));
// => 空集合与空集合 -> true
System.out.println("[1,2] 与 [1,2] -> " + Collections.disjoint(Arrays.asList(1, 2), Arrays.asList(1, 2)));
// => [1,2] 与 [1,2] -> false
```
<!-- /doctest -->

**null 与同一个集合**

<!-- doctest java/util/Collections/CollectionsMembers011.java#disjoint-null -->
```java
List<Integer> nonEmpty = Arrays.asList(1);
try {
    Collections.disjoint(Collections.<Integer>emptyList(), null);
} catch (NullPointerException e) {
    System.out.println("其中一个是 null -> " + e.getClass().getSimpleName());
// => 其中一个是 null -> NullPointerException
}
System.out.println("同一非空集合 -> " + Collections.disjoint(nonEmpty, nonEmpty));
// => 同一非空集合 -> false
System.out.println("同一空集合 -> "
        + Collections.disjoint(Collections.<Integer>emptyList(), Collections.<Integer>emptyList()));
// => 同一空集合 -> true

// ---------- emptyEnumeration ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#disjoint}}

## 参见

- {{Jref java.util.Collections#addAll}}
- {{Jref java.util.Collections#frequency}}
- [`Collections`](../index.md)
