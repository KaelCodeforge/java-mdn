---
title: addLast()
compat: java.util.Deque#addLast
---

# addLast()

```java
public abstract void addLast(E element)
```

## 描述

`Deque` 的 **`addLast`** 把指定元素插入双端队列的**尾部（末端）**；如果当前空间足够就立即加入，否则抛 `IllegalStateException`。它与 {{Jref java.util.Deque#add}} 完全等价。

容量受限时优先用 {{Jref java.util.Deque#offerLast}}。要和队列语义对齐：`add` 加在尾部、从头部取，就是先进先出。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入尾部的元素；实现不允许 <code>null</code> 时不能传 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 因容量限制当前无法加入 | `IllegalStateException` |
| 元素的类型不允许加入这个双端队列 | `ClassCastException` |
| 元素为 `null` 且该实现不允许 `null` | `NullPointerException` |
| 元素的某个属性不允许加入 | `IllegalArgumentException` |

## 示例

依次加到尾部并读取队尾：

<!-- doctest java/util/Deque/DequeJob041.java#addLast-basic -->
```java
{
Deque<String> d = dequeOf("a");
d.addLast("b");
d.addLast("c");
System.out.println("addLast 之后 -> " + d);
// => addLast 之后 -> [a, b, c]
System.out.println("尾部 -> " + d.peekLast());
// => 尾部 -> c
try {
    d.addLast(null);
} catch (NullPointerException ex) {
    System.out.println("addLast(null) -> " + ex.getClass().getName());
// => addLast(null) -> java.lang.NullPointerException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#addLast}}

## 参见

- {{Jref java.util.Deque#add}}：等价的方法，来自 `Queue` 接口
- {{Jref java.util.Deque#offerLast}}：容量不足时返回 `false` 而不抛异常
- {{Jref java.util.Deque#addFirst}}：加到头部
- [`Deque`](../index.md)：这个类型的全部成员
