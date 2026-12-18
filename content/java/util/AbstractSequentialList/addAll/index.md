---
title: addAll()
compat: java.util.AbstractSequentialList#addAll
---

# addAll()

```java
public boolean addAll(int index, java.util.Collection<? extends E> collection)
```

## 描述

把指定集合中的全部元素插入到本列表的指定位置（可选操作）：当前位置（如果有）及其后的元素向右移，下标增大。新元素按指定集合的迭代器返回的顺序出现在列表中。

本实现先取得 `collection` 的迭代器，以及本列表上指向 `index` 位置的列表迭代器（通过 `listIterator(index)`），然后逐个取出集合元素，用 `ListIterator.add` 插入，紧接着调用 `ListIterator.next` 跳过刚插入的元素。因此，如果 `listIterator` 返回的列表迭代器不支持 `add` 操作，本实现会抛出 `UnsupportedOperationException`。

如果操作进行期间修改了指定的集合，这个操作的行为是未定义的；当指定的集合就是本列表且非空时就会发生这种情况。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>插入位置，即指定集合的第一个元素将出现在本列表中的下标；从 0 开始，合法范围是 <code>0</code> 到 <code>size()</code>（含 <code>size()</code>，表示追加到末尾）。</dd>
<dt><code>collection</code></dt>
<dd>要插入本列表的集合，其中的元素按该集合迭代器的顺序逐个插入。</dd>
</dl>

## 返回值

返回 `boolean`：如果本列表因这次调用发生了改变就返回 `true`，否则返回 `false`。本实现在成功插入至少一个元素后返回 `true`；`collection` 为空时循环一次也不执行，返回 `false`，列表不变。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表迭代器不支持 `add` 操作（本实现的每个元素都走 `ListIterator.add`） | `UnsupportedOperationException` |
| 集合中某个元素的类型不允许加入此列表 | `ClassCastException` |
| 集合中包含 `null` 元素且此列表不允许 `null`，或者 `collection` 本身为 `null` | `NullPointerException` |
| 集合中某个元素的属性不允许加入此列表 | `IllegalArgumentException` |
| `index < 0` 或 `index > size()` | `IndexOutOfBoundsException` |

除 `UnsupportedOperationException` 与越界之外，其余异常来自 `List.addAll(int, Collection)` 规范中的可选部分，取决于子类迭代器的实现。迭代器抛出的 `NoSuchElementException` 会被本实现转换为 `IndexOutOfBoundsException`（消息为 `Index: ` 加下标）。

## 示例

**插入到指定位置、空集合与越界**

<!-- doctest java/util/AbstractSequentialList/AbstractSequentialListJob078.java#addAll-at -->
```java
SeqList<String> all = modifiable("甲", "丁");
boolean changed = all.addAll(1, Arrays.asList("乙", "丙"));
System.out.println("addAll 返回: " + changed + "，结果: " + all);
// => addAll 返回: true，结果: [甲, 乙, 丙, 丁]
System.out.println("空集合 addAll 返回: " + all.addAll(Collections.<String>emptyList()));
// => 空集合 addAll 返回: false
all.addAll(0, Collections.singletonList("头"));
System.out.println("插到开头: " + all);
// => 插到开头: [头, 甲, 乙, 丙, 丁]
try {
    all.addAll(99, Collections.singletonList("越界"));
} catch (IndexOutOfBoundsException e) {
    System.out.println("越界抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 越界抛: IndexOutOfBoundsException，消息: Index: 99, Size: 5
}
SeqList<String> fixedAll = readOnly("甲");
try {
    fixedAll.addAll(0, Collections.singletonList("乙"));
} catch (UnsupportedOperationException e) {
    System.out.println("只读迭代器 addAll 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 只读迭代器 addAll 抛: UnsupportedOperationException，消息: 只读列表的迭代器不支持 add
}
```
<!-- /doctest -->

**只读迭代器拒绝批量插入**

只读列表的 `listIterator` 包装出的迭代器在第一次 `add` 时抛出 `UnsupportedOperationException`，因此 `addAll(0, ...)` 直接失败。

## 版本兼容性

{{Compat java.util.AbstractSequentialList#addAll}}

## 参见

- {{Jref java.util.AbstractSequentialList#add}} ：一次只插入一个元素
- {{Jref java.util.AbstractSequentialList#listIterator}} ：`addAll` 所依赖的抽象方法
- [`AbstractSequentialList`](../index.md) ：这个类型的全部成员
