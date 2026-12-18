---
title: retainAll()
compat: java.util.List#retainAll
---

# retainAll()

```java
public abstract boolean retainAll(java.util.Collection<?> collection)
```

## 描述

`List` 的 **`retainAll(Collection<?>)`** 只保留当前列表中那些也出现在指定集合里的元素，其余全部删除（也就是求交集）。留下的元素保持它们在原列表中的相对顺序。这是可选操作。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要保留的元素的集合；列表中满足 <code>collection.contains(e)</code> 的元素会被留下。</dd>
</dl>

## 返回值

返回 `boolean`：列表因这次调用发生了改变（至少删掉了一个元素）时返回 `true`，否则返回 `false`。

如果 `collection` 就是当前列表本身或包含其全部元素，列表内容不变，返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持 `retainAll` 操作 | `UnsupportedOperationException` |
| 列表中某个元素的类型与指定集合不兼容（可选） | `ClassCastException` |
| 指定集合为 `null`；或列表含有 `null` 而指定集合不允许 `null` 元素（可选） | `NullPointerException` |

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#retainAll-basic -->
```java
List<String> retainList = new ArrayList<String>(Arrays.asList("a", "b", "c", "d"));
boolean changedRetain = retainList.retainAll(Arrays.asList("d", "b"));
System.out.println("retainAll([d, b]) 返回 -> " + changedRetain + "，只留交集并保持原顺序 -> " + retainList);
// => retainAll([d, b]) 返回 -> true，只留交集并保持原顺序 -> [b, d]
boolean sameRetain = retainList.retainAll(Arrays.asList("b", "d"));
System.out.println("retainAll([b, d]) 结果不变，返回 -> " + sameRetain);
// => retainAll([b, d]) 结果不变，返回 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#retainAll}}

## 参见

- {{Jref java.util.List#removeAll}} —— 反过来，删掉在指定集合里出现过的元素
- {{Jref java.util.List#contains}} —— 判断单个元素是否在列表中
- {{Jref java.util.List#containsAll}} —— 判断是否包含指定集合的全部元素
- [`List`](../index.md) —— 这个类型的全部成员
