---
title: listIterator()
compat: java.util.LinkedList#listIterator
---

# listIterator()

```java
public ListIterator<E> listIterator(int index)
```

## 描述

`LinkedList.listIterator` 返回一个从指定位置开始的列表迭代器，按正确顺序遍历链表元素，遵守 `List.listIterator(int)` 的通用约定。迭代器是 **fail-fast** 的：创建之后如果链表被结构性修改（任何增删元素的操作，除非是通过该迭代器自身的 `remove` 或 `add`），迭代器就会抛出 `ConcurrentModificationException`。这样在并发修改面前它快速而干净地失败，而不是在将来某个不确定的时刻表现出任意的非确定性行为。

初始时，第一次调用 `next()` 会返回下标为 `index` 的元素，第一次调用 `previous()` 会返回下标为 `index - 1` 的元素。迭代器支持双向移动（`next` / `previous`）、`set` 替换最近返回的元素、`add` 在当前位置前插入元素以及 `remove` 删除最近返回的元素。需要从头开始遍历时可以传入 `0`；只需要 `Iterator` 时也可以用 `listIterator()` 这个无参重载（来自父类）。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>第一次调用 <code>next()</code> 将返回的元素下标，合法范围是 <code>0</code> 到 <code>size()</code>（含两端）。</dd>
</dl>

## 返回值

返回 `ListIterator<E>`：从指定位置开始的列表迭代器，初始游标位于 `index` 之前、`index - 1` 之后；它是 fail-fast 的。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index > size()` | `IndexOutOfBoundsException`，消息形如 `Index: 3, Size: 2` |

## 示例

**从指定下标开始，使用 <code>next</code>、<code>previous</code>、<code>set</code>、<code>add</code>**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#listIterator-start -->
```java
LinkedList<String> iterList = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
ListIterator<String> li = iterList.listIterator(1);
System.out.println("从下标 1 开始 next(): " + li.next() + "，再 next(): " + li.next());
// => 从下标 1 开始 next(): 乙，再 next(): 丙
System.out.println("previous(): " + li.previous());
// => previous(): 丙
li.set("丙改");
System.out.println("set(丙改) 后: " + iterList);
// => set(丙改) 后: [甲, 乙, 丙改]
li.add("新");
System.out.println("add(新) 后: " + iterList + "，nextIndex=" + li.nextIndex());
// => add(新) 后: [甲, 乙, 新, 丙改]，nextIndex=3
```
<!-- /doctest -->

**迭代期间直接修改链表：继续迭代抛出 `ConcurrentModificationException`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#listIterator-failfast -->
```java
LinkedList<String> fast = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
ListIterator<String> failIt = fast.listIterator();
failIt.next();
fast.add("丁");
try {
    failIt.next();
} catch (ConcurrentModificationException e) {
    System.out.println("迭代期间结构修改: " + e.getClass().getSimpleName());
// => 迭代期间结构修改: ConcurrentModificationException
}
```
<!-- /doctest -->

**起始下标越界：抛出 `IndexOutOfBoundsException`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#listIterator-bounds -->
```java
LinkedList<String> two = new LinkedList<String>(Arrays.asList("甲", "乙"));
try {
    two.listIterator(3);
} catch (IndexOutOfBoundsException e) {
    System.out.println("listIterator(3) 越界: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => listIterator(3) 越界: IndexOutOfBoundsException，消息: Index: 3, Size: 2
}
try {
    two.listIterator(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("listIterator(-1) 越界: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => listIterator(-1) 越界: IndexOutOfBoundsException，消息: Index: -1, Size: 2
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#listIterator}}

## 参见

- {{Jref java.util.LinkedList#descendingIterator}}：从尾部向头部遍历的简单迭代器
- {{Jref java.util.LinkedList#get}}：按索引读取元素
- {{Jref java.util.LinkedList#add-int-T}}：按索引插入元素
- {{Jref java.util.LinkedList#set}}：替换指定位置的元素
- [`LinkedList`](../index.md)：这个类型的全部成员
