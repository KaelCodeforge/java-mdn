---
title: lastIndexOf()
compat: java.util.List#lastIndexOf
---

# lastIndexOf()

```java
public abstract int lastIndexOf(Object object)
```

## 描述

`List` 的 **`lastIndexOf(Object)`** 从后往前查找指定元素，返回它最后一次出现的下标；找不到返回 `-1`。

和 {{Jref java.util.List#indexOf}} 一样，多数实现做的是线性扫描，对大型列表频繁调用要留意性能。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要查找的元素。</dd>
</dl>

## 返回值

返回 `int`：指定元素最后一次出现的下标（从 `0` 开始），列表不包含该元素时返回 `-1`。更正式地说，返回满足 `(object == null ? get(i) == null : object.equals(get(i)))` 的最大下标 `i`；没有这样的下标就返回 `-1`。比较用 `equals`，`null` 用引用相等判断。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素的类型与此列表不兼容（可选） | `ClassCastException` |
| 指定元素为 `null` 而列表不允许 `null` 元素（可选） | `NullPointerException` |

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#lastIndexOf-basic -->
```java
List<String> lastList = new ArrayList<String>(Arrays.asList("a", "b", "a", "c"));
System.out.println("lastIndexOf(\"a\") 最后一次出现 -> " + lastList.lastIndexOf("a"));
// => lastIndexOf("a") 最后一次出现 -> 2
System.out.println("lastIndexOf(\"b\") -> " + lastList.lastIndexOf("b"));
// => lastIndexOf("b") -> 1
System.out.println("lastIndexOf(\"z\") 不存在 -> " + lastList.lastIndexOf("z"));
// => lastIndexOf("z") 不存在 -> -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#lastIndexOf}}

## 参见

- {{Jref java.util.List#indexOf}} —— 从前往后找第一次出现的位置
- {{Jref java.util.List#contains}} —— 判断元素是否存在
- [`List`](../index.md) —— 这个类型的全部成员
