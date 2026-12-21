---
title: descendingIterator()
compat: java.util.ArrayDeque#descendingIterator
---

# descendingIterator()

```java
public Iterator<E> descendingIterator()
```

## 描述

`ArrayDeque` 的 **`descendingIterator`** 返回一个按**逆序**（reverse sequential order，从队尾到队头）遍历队列元素的迭代器；正向遍历用 `iterator`。

迭代器返回的元素顺序正好与正向迭代器相反：第一次 `next()` 得到队尾元素，最后一次得到队头元素。它不复制元素，也不改变队列本身；在迭代期间通过迭代器之外的任何方式修改队列，迭代器会快速失败（`ConcurrentModificationException`），这种快速失败只用于发现 bug，不能依赖它保证正确性。

## 返回值

返回一个 `Iterator<E>`，从队尾到队头依次返回队列元素。每次调用都返回新的迭代器对象；它不修改原队列，也不返回元素副本。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#descendingIterator-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
List<String> reverse = new ArrayList<>();
Iterator<String> it = deque.descendingIterator();
while (it.hasNext()) {
    reverse.add(it.next());
}
System.out.println("正向 -> " + deque);
// => 正向 -> [a, b, c]
System.out.println("反向 -> " + reverse);
// => 反向 -> [c, b, a]

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#descendingIterator}}

## 参见

- {{Jref java.util.ArrayDeque#iterator}}：正向（队头到队尾）迭代器
- {{Jref java.util.ArrayDeque#pollLast}}：从队尾取出元素
- {{Jref java.util.ArrayDeque#peekLast}}：查看队尾元素
- [`ArrayDeque`](../index.md)：这个类型的全部成员
