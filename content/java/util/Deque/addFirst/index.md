---
title: addFirst()
compat: java.util.Deque#addFirst
---

# addFirst()

```java
public abstract void addFirst(E element)
```

## 描述

`Deque` 的 **`addFirst`** 把指定元素插入双端队列的**头部（前端）**；只要不违反容量限制就立即加入，没有空间时抛 `IllegalStateException`。

它也是栈风格的入栈操作，与 {{Jref java.util.Deque#push}} 等价。对容量受限的双端队列，通常更推荐 {{Jref java.util.Deque#offerFirst}}，因为它在失败时只返回 `false`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入头部的元素；实现不允许 <code>null</code> 时不能传 <code>null</code>。</dd>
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

插到头部并确认新的队头：

<!-- doctest java/util/Deque/DequeJob041.java#addFirst-basic -->
```java
{
Deque<String> d = dequeOf("b", "c");
d.addFirst("a");
System.out.println("addFirst(a) 后 -> " + d);
// => addFirst(a) 后 -> [a, b, c]
System.out.println("头部 -> " + d.peekFirst());
// => 头部 -> a
try {
    d.addFirst(null);
} catch (NullPointerException ex) {
    System.out.println("addFirst(null) -> " + ex.getClass().getName());
// => addFirst(null) -> java.lang.NullPointerException
}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Deque#addFirst}}

## 参见

- {{Jref java.util.Deque#offerFirst}}：容量不足时返回 `false` 而不抛异常
- {{Jref java.util.Deque#addLast}}：加到尾部
- {{Jref java.util.Deque#push}}：等价的入栈操作
- [`Deque`](../index.md)：这个类型的全部成员
