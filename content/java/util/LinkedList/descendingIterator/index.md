---
title: descendingIterator()
compat: java.util.LinkedList#descendingIterator
---

# descendingIterator()

```java
public Iterator<E> descendingIterator()
```

## 描述

`LinkedList.descendingIterator` 返回一个按逆序访问链表的迭代器：元素按从尾到头的顺序返回，第一个 `next()` 拿到的是最后一个元素。它对应 `Deque` 接口的同名方法，方便把链表当作双端队列从尾部向头部遍历。

迭代器支持 `remove()`，移除的是最近一次 `next()`（或 `previous()`）返回的元素。与正向迭代器一样，它是 fail-fast 的：创建之后如果链表被结构性修改（除非通过迭代器自身的 `remove`），继续迭代会抛出 `ConcurrentModificationException`。需要双向移动或中途 `set`/`add` 时，可以改用 `listIterator(size())` 并配合 `previous()`。

## 返回值

返回 `Iterator<E>`：链表元素的逆序迭代器，按从最后一个到第一个的顺序返回元素，并支持 `remove()` 移除刚返回的元素。

## 示例

**逆序遍历，以及用迭代器的 <code>remove()</code> 弹出尾部元素**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#descendingIterator -->
```java
LinkedList<String> descList = new LinkedList<String>(Arrays.asList("甲", "乙", "丙"));
Iterator<String> it = descList.descendingIterator();
StringBuilder desc = new StringBuilder();
while (it.hasNext()) {
    if (desc.length() > 0) {
        desc.append(" -> ");
    }
    desc.append(it.next());
}
System.out.println("倒序迭代: " + desc);
// => 倒序迭代: 丙 -> 乙 -> 甲
Iterator<String> remover = descList.descendingIterator();
remover.next();
remover.remove();
System.out.println("用倒序迭代器移除第一个返回的尾部元素后: " + descList);
// => 用倒序迭代器移除第一个返回的尾部元素后: [甲, 乙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#descendingIterator}}

## 参见

- {{Jref java.util.LinkedList#listIterator}}：从指定位置开始的双向迭代器
- {{Jref java.util.LinkedList#getLast}}：读取最后一个元素
- {{Jref java.util.LinkedList#addLast}}：在尾部追加元素
- {{Jref java.util.LinkedList#peekLast}}：查看最后一个元素而不移除
- [`LinkedList`](../index.md)：这个类型的全部成员
