---
title: subList()
compat: java.util.List#subList
---

# subList()

```java
public abstract List<E> subList(int fromIndex, int toIndex)
```

## 描述

`List` 的 **`subList(int fromIndex, int toIndex)`** 返回当前列表从 `fromIndex`（含）到 `toIndex`（不含）这一段的**视图**。

视图与原列表共享底层存储：

- 通过视图做的**非结构性**修改（如 `set`、替换元素）会反映到原列表，反之亦然；
- 视图支持原列表所支持的全部可选操作（`set`、`add`、`remove`、`clear` 等），只要原列表支持；
- 典型用法是用它批量操作子区间，例如 `list.subList(from, to).clear();` 一行删除一段元素，比循环 `remove` 高效也更不容易写错下标。`Collections` 里的算法同样可以直接作用在 `subList` 视图上。

**重要限制**：如果原列表（也就是被视图支撑的列表）以任何方式被**结构性修改**（改变了长度，或者以会影响迭代的方式进行扰动），并且不是通过这个视图做的，那么视图的语义就变成未定义的（常见实现会在后续访问视图时抛 `ConcurrentModificationException`）。需要长期保存这段区间时，应拷贝一份新列表，而不是留着视图。

## 参数

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>子区间的低端下标，<strong>包含</strong>这个位置，合法范围 <code>0</code> 到 <code>size()</code>。</dd>
<dt><code>toIndex</code></dt>
<dd>子区间的高端下标，<strong>不包含</strong>这个位置，合法范围 <code>fromIndex</code> 到 <code>size()</code>。</dd>
</dl>

## 返回值

返回 `List<E>`：指定区间 `[fromIndex, toIndex)` 的视图，不是副本。`fromIndex` 与 `toIndex` 相等时返回一个空列表。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 端点下标不合法（`fromIndex < 0 || toIndex > size() || fromIndex > toIndex`） | `IndexOutOfBoundsException` |

实际实现可能对 `fromIndex > toIndex` 抛 `IllegalArgumentException`（`ArrayList` 即如此）；两者都是 `RuntimeException`，调用方若想统一兜底可以捕获 `RuntimeException`。

## 示例

**区间视图与原列表双向联动，以及用 clear 删除区间**

<!-- doctest java/util/List/ListMembersJob048.java#subList-basic -->
```java
List<String> subBase = new ArrayList<String>(Arrays.asList("a", "b", "c", "d", "e"));
List<String> sub = subBase.subList(1, 4);
System.out.println("subList(1, 4) 含头不含尾 -> " + sub);
// => subList(1, 4) 含头不含尾 -> [b, c, d]
sub.set(0, "B");
System.out.println("改视图 sub.set(0, \"B\") 原列表 -> " + subBase);
// => 改视图 sub.set(0, "B") 原列表 -> [a, B, c, d, e]
subBase.set(3, "D");
System.out.println("改原列表 set(3, \"D\") 视图 -> " + sub);
// => 改原列表 set(3, "D") 视图 -> [B, c, D]
sub.clear();
System.out.println("sub.clear() 删掉整个区间后原列表 -> " + subBase);
// => sub.clear() 删掉整个区间后原列表 -> [a, e]
```
<!-- /doctest -->

**空区间与非法端点**

<!-- doctest java/util/List/ListMembersJob048.java#subList-empty-and-errors -->
```java
List<String> subErr = new ArrayList<String>(Arrays.asList("a", "b", "c"));
System.out.println("subList(1, 1) 空区间 -> " + subErr.subList(1, 1));
// => subList(1, 1) 空区间 -> []
try {
    subErr.subList(-1, 2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("subList(-1, 2) -> " + ex.getClass().getSimpleName());
// => subList(-1, 2) -> IndexOutOfBoundsException
}
try {
    subErr.subList(0, 4);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("subList(0, 4) -> " + ex.getClass().getSimpleName());
// => subList(0, 4) -> IndexOutOfBoundsException
}
try {
    subErr.subList(2, 1);
} catch (RuntimeException ex) {
    System.out.println("subList(2, 1) -> " + ex.getClass().getSimpleName());
// => subList(2, 1) -> IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#subList}}

## 参见

- {{Jref java.util.List#clear}} —— 配合视图可一行清空一段区间
- {{Jref java.util.List#remove-int}} —— 按下标逐个删除
- {{Jref java.util.List#listIterator}} —— 用迭代器遍历一段区间
- [`List`](../index.md) —— 这个类型的全部成员
