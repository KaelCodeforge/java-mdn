---
title: iterator()
compat: java.util.AbstractList#iterator
---

# iterator()

```java
public Iterator<E> iterator()
```

## 描述

`iterator()` 按列表顺序返回遍历元素的迭代器。`AbstractList` 的默认实现返回一个简单的 `Iterator`，它依赖底层列表的 `size()`、`get(int)` 和 `remove(int)` 方法。这意味着子类只要实现 `get` 和 `size` 就自动拥有可用的迭代器；迭代器的 `remove()` 会调用列表的 `remove(int)`，若子类没有重写 `remove(int)`，调用 `remove()` 会抛 `UnsupportedOperationException`。

迭代器会在创建时记下 `modCount` 的值，若遍历过程中列表被结构性修改导致 `modCount` 变化，`next` 或 `remove` 会抛 `ConcurrentModificationException`，即 fail-fast 行为。在调用 `next()` 之前（或连续两次）调用 `remove()` 会抛 `IllegalStateException`。

## 返回值

返回 `Iterator<E>`：一个新的迭代器，从头开始按列表顺序返回元素。每次调用 `iterator()` 都返回相互独立的新迭代器，修改其中一个的游标不影响另一个。如果列表不支持删除，`remove()` 抛 `UnsupportedOperationException`。

## 示例

**遍历列表**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#iterator-basic -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
Iterator<String> it = list.iterator();
List<String> seen = new ArrayList<String>();
while (it.hasNext()) {
    seen.add(it.next());
}
System.out.println("依次 next: " + seen);
// => 依次 next: [甲, 乙, 丙]
System.out.println("遍历结束后 hasNext: " + it.hasNext());
// => 遍历结束后 hasNext: false
ArrayBacked<String> empty = new ArrayBacked<String>();
System.out.println("空列表 hasNext: " + empty.iterator().hasNext());
// => 空列表 hasNext: false
```
<!-- /doctest -->

**迭代器删除与只读列表**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#iterator-remove -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
Iterator<String> it = list.iterator();
String first = it.next();
it.remove();
System.out.println("移除 " + first + " 后: " + list);
// => 移除 甲 后: [乙, 丙]
ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
Iterator<String> ro = readOnly.iterator();
ro.next();
try {
    ro.remove();
} catch (UnsupportedOperationException e) {
    System.out.println("只读列表的迭代器 remove 抛: " + e.getClass().getSimpleName());
// => 只读列表的迭代器 remove 抛: UnsupportedOperationException
}
System.out.println("只读列表内容不变: " + readOnly);
// => 只读列表内容不变: [甲, 乙]
```
<!-- /doctest -->

**遍历期间修改列表**

<!-- doctest java/util/AbstractList/AbstractListJob060.java#iterator-cme -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙", "丙"));
Iterator<String> it = list.iterator();
System.out.println("第一个元素: " + it.next());
// => 第一个元素: 甲
list.add("丁");
try {
    it.next();
} catch (ConcurrentModificationException e) {
    System.out.println("迭代期间修改列表，next 抛: " + e.getClass().getSimpleName());
// => 迭代期间修改列表，next 抛: ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#iterator}}

## 参见

- {{Jref java.util.AbstractList#listIterator}}: 支持双向遍历和修改的迭代器
- {{Jref java.util.AbstractList#modCount}}: 迭代器 fail-fast 所依赖的计数
- {{Jref java.util.AbstractList#get}}: 默认迭代器读取元素的底层方法
- [`AbstractList`](../index.md): 这个类型的全部成员
