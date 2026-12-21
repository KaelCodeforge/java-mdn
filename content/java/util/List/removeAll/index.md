---
title: removeAll()
compat: java.util.List#removeAll
---

# removeAll()

```java
public abstract boolean removeAll(java.util.Collection<?> collection)
```

## 描述

`List` 的 **`removeAll(Collection<?>)`** 删除当前列表中所有出现在指定集合里的元素（可选操作）。调用返回后，此列表与指定集合不再有共同元素。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要从此列表删除的元素的集合；列表中满足 <code>collection.contains(e)</code> 的元素都会被删掉。</dd>
</dl>

## 返回值

返回 `boolean`：列表因这次调用发生了改变（至少删掉了一个元素）时返回 `true`，否则返回 `false`。保留元素的相对顺序不变。这是可选操作。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持 `removeAll` 操作 | `UnsupportedOperationException` |
| 列表中某个元素的类型与指定集合不兼容（可选） | `ClassCastException` |
| 指定集合为 `null`；或列表含有 `null` 而指定集合不允许 `null` 元素（可选） | `NullPointerException` |

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#removeAll-basic -->
```java
List<String> removeAllList = new ArrayList<String>(Arrays.asList("a", "b", "c", "b", "d"));
boolean changedAll = removeAllList.removeAll(Arrays.asList("b", "d"));
System.out.println("removeAll([b, d]) 返回 -> " + changedAll + "，列表 -> " + removeAllList);
// => removeAll([b, d]) 返回 -> true，列表 -> [a, c]
boolean unchangedAll = removeAllList.removeAll(Arrays.asList("z"));
System.out.println("removeAll([z]) 没有可删的，返回 -> " + unchangedAll + "，列表 -> " + removeAllList);
// => removeAll([z]) 没有可删的，返回 -> false，列表 -> [a, c]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#removeAll}}

## 参见

- {{Jref java.util.List#retainAll}} —— 反过来，只保留在指定集合里也有的元素
- {{Jref java.util.List#remove-Object}} —— 删除单个元素
- {{Jref java.util.List#contains}} —— 判断元素是否在列表中
- [`List`](../index.md) —— 这个类型的全部成员
