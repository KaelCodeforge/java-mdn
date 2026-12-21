---
title: remove()
compat: java.util.AbstractSequentialList#remove
---

# remove()

```java
public E remove(int index)
```

## 描述

删除列表中指定位置的元素（可选操作）：其后的所有元素向左移一位（下标各减 1），并返回被删除的元素。

本实现先用 `listIterator(index)` 取得指向该位置元素的列表迭代器，再用 `ListIterator.next` 取出该元素，随后调用 `ListIterator.remove` 删除它并返回。如果列表迭代器没有实现 `remove` 操作，本实现会抛出 `UnsupportedOperationException`。

若迭代器在取元素时抛出 `NoSuchElementException`（例如 `index == size()`），本实现捕获它并改抛 `IndexOutOfBoundsException`，消息为 `Index: ` 加下标；若 `listIterator(index)` 自己发现越界，则直接抛出它的 `IndexOutOfBoundsException`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要删除元素的下标，从 0 开始，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
</dl>

## 返回值

返回原先位于下标 `index` 处的元素（类型 `E`），即被删除的那个元素引用本身。删除后列表长度减 1，后续元素下标各减 1。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表迭代器不支持 `remove` 操作（默认实现调用的是 `ListIterator.remove`） | `UnsupportedOperationException` |
| `index < 0` 或 `index >= size()` | `IndexOutOfBoundsException` |

## 示例

**删除中间元素、删除末尾元素与越界**

<!-- doctest java/util/AbstractSequentialList/AbstractSequentialListJob078.java#remove-at -->
```java
SeqList<String> rmList = modifiable("甲", "乙", "丙");
String removed = rmList.remove(1);
System.out.println("remove(1) 返回: " + removed + "，剩余: " + rmList);
// => remove(1) 返回: 乙，剩余: [甲, 丙]
removed = rmList.remove(rmList.size() - 1);
System.out.println("remove(size() - 1) 返回: " + removed + "，剩余: " + rmList);
// => remove(size() - 1) 返回: 丙，剩余: [甲]
try {
    rmList.remove(5);
} catch (IndexOutOfBoundsException e) {
    System.out.println("remove(5) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => remove(5) 抛: IndexOutOfBoundsException，消息: Index: 5, Size: 1
}
SeqList<String> fixedRemove = readOnly("甲", "乙");
try {
    fixedRemove.remove(0);
} catch (UnsupportedOperationException e) {
    System.out.println("只读迭代器 remove 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 只读迭代器 remove 抛: UnsupportedOperationException，消息: 只读列表的迭代器不支持 remove
}
System.out.println("只读列表内容不变: " + fixedRemove);
// => 只读列表内容不变: [甲, 乙]
```
<!-- /doctest -->

**只读迭代器拒绝删除**

只读列表的 `listIterator` 返回的迭代器在 `remove()` 时抛出 `UnsupportedOperationException`，因此即使 `index` 合法，`remove` 也会失败且列表不变。

## 版本兼容性

{{Compat java.util.AbstractSequentialList#remove}}

## 参见

- {{Jref java.util.AbstractSequentialList#add}} ：在指定位置插入元素
- {{Jref java.util.AbstractSequentialList#set}} ：替换而不是删除指定位置的元素
- {{Jref java.util.AbstractSequentialList#listIterator}} ：`remove` 的默认实现所依赖的抽象方法
- [`AbstractSequentialList`](../index.md) ：这个类型的全部成员
