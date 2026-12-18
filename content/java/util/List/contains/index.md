---
title: contains()
compat: java.util.List#contains
---

# contains()

```java
public abstract boolean contains(Object object)
```

## 描述

`List` 的 **`contains(Object)`** 判断列表中是否包含指定元素，包含时返回 `true`。

`contains` 按顺序扫描，通常是线性查找；对大型列表频繁调用时要注意性能，有大量成员资格查询需求时可以考虑换成 `HashSet` 之类的结构。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查是否存在于列表中的元素。</dd>
</dl>

## 返回值

返回 `boolean`。更正式地说，当且仅当列表中存在至少一个元素 `e` 满足 `(object == null ? e == null : object.equals(e))` 时返回 `true`。也就是说比较走的是元素的 `equals` 方法，`null` 则用引用相等判断；因此列表允许 `null` 时，`contains(null)` 返回该 `null` 是否存在。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定元素的类型与列表不兼容（可选，由实现决定是否检查） | `ClassCastException` |
| 指定元素为 `null`，而此列表不允许 `null` 元素（可选） | `NullPointerException` |

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#contains-basic -->
```java
List<String> containList = new ArrayList<String>(Arrays.asList("apple", "banana", "cherry"));
System.out.println("contains(\"banana\") -> " + containList.contains("banana"));
// => contains("banana") -> true
System.out.println("contains(\"grape\")  -> " + containList.contains("grape"));
// => contains("grape")  -> false
containList.add(null);
System.out.println("contains(null)（允许 null 的列表） -> " + containList.contains(null));
// => contains(null)（允许 null 的列表） -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#contains}}

## 参见

- {{Jref java.util.List#containsAll}} —— 判断另一个集合的元素是否全部包含
- {{Jref java.util.List#indexOf}} —— 返回首次出现的下标，找不到返回 `-1`
- [`List`](../index.md) —— 这个类型的全部成员
