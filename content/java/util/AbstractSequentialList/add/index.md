---
title: add()
compat: java.util.AbstractSequentialList#add
---

# add()

```java
public void add(int index, E element)
```

## 描述

在列表的指定位置插入指定元素（可选操作）：原先位于该位置的元素（如果有）以及它之后的所有元素都向右移一位（下标各加 1）。

本实现先通过 `listIterator(index)` 取得指向该位置元素的列表迭代器，再用 `ListIterator.add` 插入指定元素。由于插入动作完全交给迭代器，如果子类返回的列表迭代器不支持 `add`，这个方法就会抛出 `UnsupportedOperationException`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要插入元素的位置，从 0 开始，合法范围是 <code>0</code> 到 <code>size()</code>（含 <code>size()</code>，表示追加到末尾）。</dd>
<dt><code>element</code></dt>
<dd>要插入的元素。列表实现可以限制元素类型或取值，也可以拒绝 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表迭代器不支持 `add` 操作（默认实现最后调用的是 `ListIterator.add`） | `UnsupportedOperationException` |
| 指定元素的类型不允许加入此列表 | `ClassCastException` |
| 指定元素为 `null` 且此列表不允许 `null` 元素 | `NullPointerException` |
| 元素的某个属性不允许加入此列表 | `IllegalArgumentException` |
| `index < 0` 或 `index > size()` | `IndexOutOfBoundsException` |

后四项来自 `List.add(int, E)` 的规范，属于可选异常，是否抛出取决于子类迭代器的实现。`IndexOutOfBoundsException` 通常由 `listIterator(index)` 越界时直接抛出；若迭代器抛出了 `NoSuchElementException`，本实现会把它转换为 `IndexOutOfBoundsException`（消息为 `Index: ` 加下标）。

## 示例

**正常插入与越界**

<!-- doctest java/util/AbstractSequentialList/AbstractSequentialListJob078.java#add-at -->
```java
SeqList<String> list = modifiable("甲", "丙");
list.add(1, "乙");
System.out.println("插入索引 1: " + list);
// => 插入索引 1: [甲, 乙, 丙]
list.add(list.size(), "丁");
System.out.println("在 size() 处插入: " + list);
// => 在 size() 处插入: [甲, 乙, 丙, 丁]
try {
    list.add(9, "越界");
} catch (IndexOutOfBoundsException e) {
    System.out.println("越界抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 越界抛: IndexOutOfBoundsException，消息: Index: 9, Size: 4
}
SeqList<String> fixed = readOnly("甲", "乙");
try {
    fixed.add(0, "丙");
} catch (UnsupportedOperationException e) {
    System.out.println("只读迭代器 add 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 只读迭代器 add 抛: UnsupportedOperationException，消息: 只读列表的迭代器不支持 add
}
System.out.println("只读列表内容不变: " + fixed);
// => 只读列表内容不变: [甲, 乙]
```
<!-- /doctest -->

**只读迭代器拒绝插入**

同一个 `add` 调用，在只读列表的迭代器上会走到 `UnsupportedOperationException`。列表内容保持不变。

## 版本兼容性

{{Compat java.util.AbstractSequentialList#add}}

## 参见

- {{Jref java.util.AbstractSequentialList#addAll}} ：一次插入整个集合
- {{Jref java.util.AbstractSequentialList#set}} ：替换指定位置的元素而不是插入
- {{Jref java.util.AbstractSequentialList#listIterator}} ：`add` 的默认实现所依赖的抽象方法
- [`AbstractSequentialList`](../index.md) ：这个类型的全部成员
