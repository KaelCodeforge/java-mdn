---
title: indexOf()
compat: java.util.List#indexOf
---

# indexOf()

```java
public abstract int indexOf(Object object)
```

## 描述

`List` 的 **`indexOf(Object)`** 从前往后查找指定元素，返回它第一次出现的下标；找不到返回 `-1`。

大多数实现做的是从头开始的线性扫描，耗时与列表长度成正比；如果要在列表中反复做成员查询，考虑改用 `HashSet`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要查找的元素。</dd>
</dl>

## 返回值

返回 `int`：指定元素第一次出现的下标（从 `0` 开始），列表不包含该元素时返回 `-1`。更正式地说，返回满足 `(object == null ? get(i) == null : object.equals(get(i)))` 的最小下标 `i`；没有这样的下标就返回 `-1`。比较用 `equals`，所以 `object` 为 `null` 时查找的是列表中的 `null` 元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素的类型与此列表不兼容（可选） | `ClassCastException` |
| 指定元素为 `null` 而列表不允许 `null` 元素（可选） | `NullPointerException` |

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#indexOf-basic -->
```java
List<String> indexList = new ArrayList<String>(Arrays.asList("a", "b", "a", "c"));
System.out.println("indexOf(\"a\") 第一次出现 -> " + indexList.indexOf("a"));
// => indexOf("a") 第一次出现 -> 0
System.out.println("indexOf(\"c\") -> " + indexList.indexOf("c"));
// => indexOf("c") -> 3
System.out.println("indexOf(\"z\") 不存在 -> " + indexList.indexOf("z"));
// => indexOf("z") 不存在 -> -1
indexList.add(null);
System.out.println("indexOf(null) -> " + indexList.indexOf(null));
// => indexOf(null) -> 4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#indexOf}}

## 参见

- {{Jref java.util.List#lastIndexOf}} —— 从后往前找最后一次出现的位置
- {{Jref java.util.List#contains}} —— 只关心存不存在，不关心位置
- {{Jref java.util.List#get}} —— 由下标取元素，与本方法方向相反
- [`List`](../index.md) —— 这个类型的全部成员
