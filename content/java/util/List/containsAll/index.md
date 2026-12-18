---
title: containsAll()
compat: java.util.List#containsAll
---

# containsAll()

```java
public abstract boolean containsAll(java.util.Collection<?> collection)
```

## 描述

`List` 的 **`containsAll(Collection<?>)`** 判断当前列表是否包含指定集合中的**全部**元素。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要检查是否被当前列表全部包含的集合。</dd>
</dl>

## 返回值

返回 `boolean`：指定集合中的每个元素都能在列表中找到时返回 `true`。指定集合为空时返回 `true`（空集是任何集合的子集）。判断元素是否存在用的是 `equals`，逻辑与 {{Jref java.util.List#contains}} 一致，计数不考虑出现次数：只要包含即可。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定集合中一个或多个元素的类型与列表不兼容（可选，由实现决定是否检查） | `ClassCastException` |
| 指定集合本身为 `null`；或指定集合含有 `null` 而列表不允许 `null` 元素（可选） | `NullPointerException` |

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#containsAll-basic -->
```java
List<String> containAll = new ArrayList<String>(Arrays.asList("a", "b", "c"));
System.out.println("containsAll([a, c]) -> " + containAll.containsAll(Arrays.asList("a", "c")));
// => containsAll([a, c]) -> true
System.out.println("containsAll([a, d]) -> " + containAll.containsAll(Arrays.asList("a", "d")));
// => containsAll([a, d]) -> false
System.out.println("containsAll([])     -> " + containAll.containsAll(Collections.<String>emptyList()));
// => containsAll([])     -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#containsAll}}

## 参见

- {{Jref java.util.List#contains}} —— 判断单个元素是否存在
- {{Jref java.util.List#retainAll}} —— 只保留另一个集合里也有的元素
- {{Jref java.util.List#removeAll}} —— 删掉另一个集合里出现过元素
- [`List`](../index.md) —— 这个类型的全部成员
