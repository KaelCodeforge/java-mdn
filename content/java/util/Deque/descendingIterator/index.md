---
title: descendingIterator()
compat: java.util.Deque#descendingIterator
---

# descendingIterator()

```java
public abstract Iterator<E> descendingIterator()
```

## 描述

`Deque` 的 **`descendingIterator`** 返回一个按**逆序**遍历队列的迭代器：元素从尾部（最后一个）依次返回到头部（第一个）。

普通的 {{Jref java.util.Deque#iterator}} 是从头到尾；两者都不修改队列，只是观察方向相反。

## 返回值

返回一个 `Iterator<E>`，遍历顺序是从队尾到队头。迭代器只读地观察当前队列，不会移除元素；队列为空时 `hasNext()` 为 `false`。

## 示例

从尾到头遍历，并确认原队列不变：

<!-- doctest java/util/Deque/DequeJob041.java#descendingIterator-basic -->
```java
{
Deque<String> d = dequeOf("a", "b", "c");
StringBuilder sb = new StringBuilder();
Iterator<String> it = d.descendingIterator();
while (it.hasNext()) {
    if (sb.length() > 0) {
        sb.append(", ");
    }
    sb.append(it.next());
}
System.out.println("{a,b,c} descendingIterator -> " + sb + "（从尾到头）");
// => {a,b,c} descendingIterator -> c, b, a（从尾到头）
System.out.println("原双端队列不变 -> " + d);
// => 原双端队列不变 -> [a, b, c]
System.out.println("空双端队列 hasNext -> " + new ArrayDeque<String>().descendingIterator().hasNext());
// => 空双端队列 hasNext -> false
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#descendingIterator}}

## 参见

- {{Jref java.util.Deque#iterator}}：从头到尾的正向迭代器
- {{Jref java.util.Deque#pollLast}}：从尾部逐个取出元素
- [`Deque`](../index.md)：这个类型的全部成员
