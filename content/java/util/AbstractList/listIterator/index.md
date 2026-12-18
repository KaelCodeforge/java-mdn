---
title: listIterator()
compat: java.util.AbstractList#listIterator
---

# listIterator()

```java
public ListIterator<E> listIterator()
public ListIterator<E> listIterator(int index)
```

## 描述

`listIterator` 返回列表的列表迭代器，支持双向遍历、获取前后索引，以及通过迭代器执行 `set`、`add`、`remove`。无参重载等价于 `listIterator(0)`，从列表开头开始；带参重载把游标放在指定位置 `index` 之前，第一次 `next()` 返回下标为 `index` 的元素。

`AbstractList` 的默认实现返回一个在 `iterator()` 实现基础上扩展的 `ListIterator`，依赖底层列表的 `get(int)`、`set(int, E)`、`add(int, E)` 和 `remove(int)` 方法。因此：只读列表的列表迭代器在调用 `remove`、`set`、`add` 时会抛 `UnsupportedOperationException`；迭代期间若列表被结构性修改导致 `modCount` 不符，会抛 `ConcurrentModificationException`。

返回的迭代器允许移动到末尾之后或开头之前，但 `previous()` 在开头之前、`next()` 在末尾处调用时抛 `NoSuchElementException`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>第一次调用 <code>next()</code> 应返回的元素下标，合法范围是 <code>0</code> 到 <code>size()</code>（含 <code>size()</code>），仅带参重载接收此参数；无参重载等价于传入 <code>0</code>。</dd>
</dl>

## 返回值

返回 `ListIterator<E>`：新的列表迭代器。无参重载从索引 0 开始；带参重载从 `index` 开始（此时 `nextIndex()` 为 `index`，`previousIndex()` 为 `index - 1`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 带参重载的 `index < 0` 或 `index > size()` | `IndexOutOfBoundsException` |
| 列表不支持删除、替换或插入，迭代器调用 `remove` / `set` / `add` | `UnsupportedOperationException` |
| 遍历期间列表被结构性修改 | `ConcurrentModificationException` |
| 在起点之前调用 `previous()` 或在末尾调用 `next()` | `NoSuchElementException` |

## 示例

**无参重载：从索引 0 开始**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#listIterator-noarg -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
ListIterator<String> it = list.listIterator();
System.out.println("起始 nextIndex: " + it.nextIndex() + "，previousIndex: " + it.previousIndex());
// => 起始 nextIndex: 0，previousIndex: -1
System.out.println("next(): " + it.next());
// => next(): 甲
System.out.println("调用 next 后 nextIndex: " + it.nextIndex() + "，previousIndex: " + it.previousIndex());
// => 调用 next 后 nextIndex: 1，previousIndex: 0
System.out.println("previous(): " + it.previous());
// => previous(): 甲
System.out.println("回到起点后 hasPrevious: " + it.hasPrevious());
// => 回到起点后 hasPrevious: false
```
<!-- /doctest -->

**带参重载：从指定位置开始**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#listIterator-indexed -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
ListIterator<String> it = list.listIterator(2);
System.out.println("从索引 2 开始的 next: " + it.next());
// => 从索引 2 开始的 next: 丙
System.out.println("hasNext: " + it.hasNext());
// => hasNext: false
System.out.println("往回 previous: " + it.previous());
// => 往回 previous: 丙
System.out.println("previous 后 previousIndex: " + it.previousIndex());
// => previous 后 previousIndex: 1
ListIterator<String> atEnd = list.listIterator(list.size());
System.out.println("listIterator(size()) hasNext: " + atEnd.hasNext() + "，previous: " + atEnd.previous());
// => listIterator(size()) hasNext: false，previous: 丙
```
<!-- /doctest -->

**越界索引与边界遍历**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#listIterator-errors -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
try {
    list.listIterator(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("listIterator(-1) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => listIterator(-1) 抛: IndexOutOfBoundsException，消息: Index: -1, Size: 2
}
try {
    list.listIterator(3);
} catch (IndexOutOfBoundsException e) {
    System.out.println("listIterator(size() + 1) 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => listIterator(size() + 1) 抛: IndexOutOfBoundsException，消息: Index: 3, Size: 2
}
ListIterator<String> it = list.listIterator();
try {
    it.previous();
} catch (NoSuchElementException e) {
    System.out.println("起点处 previous 抛: " + e.getClass().getSimpleName());
// => 起点处 previous 抛: NoSuchElementException
}
```
<!-- /doctest -->

**通过迭代器修改列表，以及只读列表的限制**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#listIterator-modify -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
ListIterator<String> it = list.listIterator();
it.next();
it.set("甲改");
System.out.println("set 后: " + list);
// => set 后: [甲改, 乙, 丙]
it.add("新");
System.out.println("add 后: " + list + "，nextIndex: " + it.nextIndex());
// => add 后: [甲改, 新, 乙, 丙]，nextIndex: 2
it.next();
it.remove();
System.out.println("remove 后: " + list);
// => remove 后: [甲改, 新, 丙]
ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
ListIterator<String> ro = readOnly.listIterator();
ro.next();
try {
    ro.set("改");
} catch (UnsupportedOperationException e) {
    System.out.println("只读列表 listIterator.set 抛: " + e.getClass().getSimpleName());
// => 只读列表 listIterator.set 抛: UnsupportedOperationException
}
try {
    ro.add("新");
} catch (UnsupportedOperationException e) {
    System.out.println("只读列表 listIterator.add 抛: " + e.getClass().getSimpleName());
// => 只读列表 listIterator.add 抛: UnsupportedOperationException
}
try {
    ro.remove();
} catch (UnsupportedOperationException e) {
    System.out.println("只读列表 listIterator.remove 抛: " + e.getClass().getSimpleName());
// => 只读列表 listIterator.remove 抛: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#listIterator, java.util.AbstractList#listIterator-int}}

## 参见

- {{Jref java.util.AbstractList#iterator}}: 只能单向遍历的迭代器
- {{Jref java.util.AbstractList#set}}: 迭代器 `set` 所调用的方法
- {{Jref java.util.AbstractList#modCount}}: fail-fast 所依据的修改计数
- [`AbstractList`](../index.md): 这个类型的全部成员
