---
title: offerLast()
compat: java.util.Deque#offerLast
---

# offerLast()

```java
public abstract boolean offerLast(E element)
```

## 描述

`Deque` 的 **`offerLast`** 把指定元素插入双端队列的**尾部（末端）**，除非会违反容量限制。它是容量受限场景下 {{Jref java.util.Deque#addLast}} 的替代：插不进去时返回 `false` 而不是抛异常。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入尾部的元素；实现不允许 <code>null</code> 时不能传 <code>null</code>。</dd>
</dl>

## 返回值

元素成功加入双端队列返回 `true`，否则返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 元素的类型不允许加入这个双端队列 | `ClassCastException` |
| 元素为 `null` 且该实现不允许 `null` | `NullPointerException` |
| 元素的某个属性不允许加入 | `IllegalArgumentException` |

## 示例

插入尾部并返回 `true`：

<!-- doctest java/util/Deque/DequeJob041.java#offerLast-basic -->
```java
{
Deque<String> d = dequeOf("a");
System.out.println("offerLast(b) -> " + d.offerLast("b"));
// => offerLast(b) -> true
System.out.println("结果 -> " + d);
// => 结果 -> [a, b]
try {
    d.offerLast(null);
} catch (NullPointerException ex) {
    System.out.println("offerLast(null) -> " + ex.getClass().getName());
// => offerLast(null) -> java.lang.NullPointerException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#offerLast}}

## 参见

- {{Jref java.util.Deque#addLast}}：失败时抛 `IllegalStateException` 的版本
- {{Jref java.util.Deque#offerFirst}}：插到头部
- {{Jref java.util.Deque#offer}}：等价的方法，来自 `Queue` 接口
- [`Deque`](../index.md)：这个类型的全部成员
