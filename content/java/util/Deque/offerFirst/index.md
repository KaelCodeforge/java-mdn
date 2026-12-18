---
title: offerFirst()
compat: java.util.Deque#offerFirst
---

# offerFirst()

```java
public abstract boolean offerFirst(E element)
```

## 描述

`Deque` 的 **`offerFirst`** 把指定元素插入双端队列的**头部（前端）**，除非会违反容量限制。它适合容量受限的双端队列：插入失败时返回 `false`，而 {{Jref java.util.Deque#addFirst}} 只会靠抛异常来报告失败。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入头部的元素；实现不允许 <code>null</code> 时不能传 <code>null</code>。</dd>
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

插入头部并返回 `true`：

<!-- doctest java/util/Deque/DequeJob041.java#offerFirst-basic -->
```java
{
Deque<String> d = dequeOf("b");
System.out.println("offerFirst(a) -> " + d.offerFirst("a"));
// => offerFirst(a) -> true
System.out.println("结果 -> " + d);
// => 结果 -> [a, b]
System.out.println("offerFirst(c) -> " + d.offerFirst("c") + "，结果 -> " + d);
// => offerFirst(c) -> true，结果 -> [c, a, b]
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#offerFirst}}

## 参见

- {{Jref java.util.Deque#addFirst}}：失败时抛 `IllegalStateException` 的版本
- {{Jref java.util.Deque#offerLast}}：插到尾部
- {{Jref java.util.Deque#push}}：等价的入栈操作
- [`Deque`](../index.md)：这个类型的全部成员
