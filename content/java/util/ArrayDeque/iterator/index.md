---
title: iterator()
compat: java.util.ArrayDeque#iterator
---

# iterator()

```java
public Iterator<E> iterator()
```

## 描述

`ArrayDeque` 的 **`iterator`** 返回一个按**正向**（从队头到队尾）遍历队列元素的迭代器。这个顺序与反复调用 `remove` 出队的顺序、以及反复调用 `pop` 出栈的顺序一致。

迭代器是**快速失败（fail-fast）**的：创建之后，只要队列在迭代器自身 `remove` 之外被以任何方式修改，迭代器通常会抛出 `ConcurrentModificationException`。快速失败只是尽力而为的 bug 检测手段，不应在程序中依赖它来保证正确性。

迭代器支持 `remove()`：它会从队列中删除上一次 `next()` 返回的那个元素。`ArrayDeque` 及其迭代器实现了 `Collection` 与 `Iterator` 的全部可选方法。

## 返回值

返回一个 `Iterator<E>`，从队头到队尾依次遍历队列元素；除迭代器自身的 `remove` 外不修改队列，也不返回元素副本。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#iterator-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
System.out.println("迭代顺序 -> " + toList(deque));
// => 迭代顺序 -> [a, b, c]
Iterator<String> it = deque.iterator();
while (it.hasNext()) {
    if ("b".equals(it.next())) {
        it.remove();
    }
}
System.out.println("iterator.remove 删除 b 后 -> " + deque);
// => iterator.remove 删除 b 后 -> [a, c]

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#iterator}}

## 参见

- {{Jref java.util.ArrayDeque#descendingIterator}}：从队尾到队头遍历
- {{Jref java.util.ArrayDeque#spliterator}}：可并行遍历的 `Spliterator`
- {{Jref java.util.ArrayDeque#remove}}：取出并移除队头
- [`ArrayDeque`](../index.md)：这个类型的全部成员
