---
title: offerFirst()
compat: java.util.ArrayDeque#offerFirst
---

# offerFirst()

```java
public boolean offerFirst(E element)
```

## 描述

`ArrayDeque` 的 **`offerFirst`** 在容量允许的情况下立即把指定元素插入双端队列的前端（队头），成功返回 `true`。它是 `Deque` 接口定义的队列风格队头插入方法。

对于有容量限制的双端队列，`offerFirst` 在空间不足时返回 `false`，比会抛 `IllegalStateException` 的 `addFirst` 更适合「可能插不进去」的场景；`ArrayDeque` 没有容量上限，因此它总是插入成功并返回 `true`。队列不允许 `null` 元素。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入到队头的元素，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：插入成功返回 `true`（按 `Deque.offerFirst` 约定）；`ArrayDeque` 不限制容量，不会出现返回 `false` 的情况。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `element` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#offerFirst-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>();
deque.offer("b");
System.out.println("offerFirst(a) -> " + deque.offerFirst("a"));
// => offerFirst(a) -> true
System.out.println("结果 -> " + deque);
// => 结果 -> [a, b]
try {
    deque.offerFirst(null);
} catch (NullPointerException ex) {
    System.out.println("offerFirst(null) -> " + ex.getClass().getName());
// => offerFirst(null) -> java.lang.NullPointerException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#offerFirst}}

## 参见

- {{Jref java.util.ArrayDeque#offerLast}}：插入队尾
- {{Jref java.util.ArrayDeque#offer}}：插入队尾，等价于 `offerLast`
- {{Jref java.util.ArrayDeque#addFirst}}：不返回值的队头插入
- [`ArrayDeque`](../index.md)：这个类型的全部成员
