---
title: iterator()
compat: java.util.Deque#iterator
---

# iterator()

```java
public abstract Iterator<E> iterator()
```

## 描述

`Deque` 的 **`iterator`** 按正确的顺序返回一个遍历双端队列元素的迭代器：元素从第一个（头部）依次返回到最后一个（尾部）。

它和 `Collection` / `Iterable` 约定的正序遍历一致，因此双端队列可以直接用于增强 `for` 循环。需要从尾到头遍历时用 {{Jref java.util.Deque#descendingIterator}}。

## 返回值

返回一个 `Iterator<E>`，按队头到队尾的顺序迭代；队列为空时 `hasNext()` 为 `false`。迭代器用于观察元素，不改变队列本身。

## 示例

用迭代器从头到尾遍历：

<!-- doctest java/util/Deque/DequeJob041.java#iterator-basic -->
```java
{
Deque<String> d = dequeOf("a", "b", "c");
StringBuilder sb = new StringBuilder();
for (String s : d) {
    if (sb.length() > 0) {
        sb.append(", ");
    }
    sb.append(s);
}
System.out.println("{a,b,c} iterator -> " + sb + "（从头到尾）");
// => {a,b,c} iterator -> a, b, c（从头到尾）
System.out.println("空双端队列 hasNext -> " + new ArrayDeque<String>().iterator().hasNext());
// => 空双端队列 hasNext -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#iterator}}

## 参见

- {{Jref java.util.Deque#descendingIterator}}：从尾到头的逆向迭代器
- {{Jref java.util.Deque#pollFirst}}：逐个从头部取出元素
- [`Deque`](../index.md)：这个类型的全部成员
