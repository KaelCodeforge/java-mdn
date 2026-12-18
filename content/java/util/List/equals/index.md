---
title: equals()
compat: java.util.List#equals
---

# equals()

```java
public abstract boolean equals(Object object)
```

## 描述

`List` 的 **`equals(Object)`** 按顺序逐个比较元素，只有当另一个对象也是列表、两个列表长度相同且每个对应位置的元素都相等时才返回 `true`。

换句话说，**两个列表相等 = 元素相同且顺序相同**。顺序不同即使元素一样也不相等；不是 `List` 的对象（比如只含相同元素的 `Set`）一律不相等，返回 `false`；和 `null` 比较也返回 `false`。

这个定义保证了 `equals` 能在不同的 `List` 实现之间正确工作，例如 `ArrayList` 与 `LinkedList` 内容顺序相同时彼此相等。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与此列表比较相等性的对象。</dd>
</dl>

## 返回值

返回 `boolean`。更正式地说：当且仅当 `object` 也是一个 `List`、两个列表 `size()` 相同、且所有对应位置的元素对都相等时返回 `true`。两个元素 `e1` 与 `e2` 相等是指 `(e1 == null ? e2 == null : e1.equals(e2))`。

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#equals-basic -->
```java
List<String> eqA = new ArrayList<String>(Arrays.asList("x", "y"));
List<String> eqB = new LinkedList<String>(Arrays.asList("x", "y"));
List<String> eqC = new ArrayList<String>(Arrays.asList("y", "x"));
System.out.println("ArrayList 与 LinkedList 同元素同顺序 -> " + eqA.equals(eqB));
// => ArrayList 与 LinkedList 同元素同顺序 -> true
System.out.println("元素相同但顺序不同 -> " + eqA.equals(eqC));
// => 元素相同但顺序不同 -> false
System.out.println("与自身比较 -> " + eqA.equals(eqA));
// => 与自身比较 -> true
System.out.println("与 null 比较 -> " + eqA.equals(null));
// => 与 null 比较 -> false
System.out.println("与 Set 比较（不是 List） -> " + eqA.equals(new HashSet<String>(Arrays.asList("x", "y"))));
// => 与 Set 比较（不是 List） -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#equals}}

## 参见

- {{Jref java.util.List#hashCode}} —— 与 `equals` 配套的哈希计算，相等列表的哈希必相同
- {{Jref java.util.List#containsAll}} —— 比较的是元素是否包含，不看顺序与个数
- [`List`](../index.md) —— 这个类型的全部成员
