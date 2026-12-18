---
title: iterator()
compat: java.util.List#iterator
---

# iterator()

```java
public abstract Iterator<E> iterator()
```

## 描述

`List` 的 **`iterator()`** 返回一个按列表顺序（从头到尾）遍历元素的迭代器。

迭代器支持 `remove()` 删除刚刚返回的元素，这是在遍历过程中删除元素的正确方式；直接用列表自身的 `add`/`remove` 修改结构通常会让迭代器失效。常见实现（如 `ArrayList`）是 fail-fast 的：迭代期间如果列表被结构性修改，下一次调用 `next()` 会抛 `ConcurrentModificationException`。需要双向遍历或就地替换元素时，改用 {{Jref java.util.List#listIterator}}。

## 返回值

返回 `Iterator<E>`，按列表的正确顺序（第一个元素到最后一个元素）逐个返回元素。每次调用都会返回一个新的迭代器。

## 示例

<!-- doctest java/util/List/ListMembersJob048.java#iterator-basic -->
```java
List<String> iterList = new ArrayList<String>(Arrays.asList("a", "b", "c", "d"));
Iterator<String> it = iterList.iterator();
StringBuilder seen = new StringBuilder();
while (it.hasNext()) {
    String cur = it.next();
    seen.append(cur);
    if ("b".equals(cur)) {
        it.remove();
    }
}
System.out.println("遍历顺序 -> " + seen);
// => 遍历顺序 -> abcd
System.out.println("迭代中用 it.remove() 删掉 b 后 -> " + iterList);
// => 迭代中用 it.remove() 删掉 b 后 -> [a, c, d]
List<String> linkedIter = new LinkedList<String>(Arrays.asList("x", "y"));
Iterator<String> lit = linkedIter.iterator();
lit.next();
lit.remove();
System.out.println("LinkedList 迭代器 remove() 后 -> " + linkedIter);
// => LinkedList 迭代器 remove() 后 -> [y]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#iterator}}

## 参见

- {{Jref java.util.List#listIterator}} —— 支持往回走以及插入、替换、删除的双向迭代器
- {{Jref java.util.List#spliterator}} —— 并行遍历用的 `Spliterator`
- {{Jref java.util.Collection#iterator}} —— 上层接口的 `iterator` 约定
- [`List`](../index.md) —— 这个类型的全部成员
