---
title: offerLast()
compat: java.util.ArrayDeque#offerLast
---

# offerLast()

```java
public boolean offerLast(E element)
```

## 描述

`ArrayDeque` 的 **`offerLast`** 在容量允许的情况下立即把指定元素插入双端队列的末端（队尾），成功返回 `true`。它是 `Deque` 接口定义的队列风格队尾插入方法。

对于容量受限的队列，空间不足时 `offerLast` 返回 `false`，而 `addLast` 会抛 `IllegalStateException`；`ArrayDeque` 没有容量限制，所以只要元素非 `null` 就会插入成功并返回 `true`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入到队尾的元素，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：插入成功返回 `true`（按 `Deque.offerLast` 约定）；`ArrayDeque` 不限制容量，不会返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `element` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#offerLast-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>();
System.out.println("offerLast(a) -> " + deque.offerLast("a"));
// => offerLast(a) -> true
System.out.println("offerLast(b) -> " + deque.offerLast("b"));
// => offerLast(b) -> true
System.out.println("结果 -> " + deque);
// => 结果 -> [a, b]
try {
    deque.offerLast(null);
} catch (NullPointerException ex) {
    System.out.println("offerLast(null) -> " + ex.getClass().getName());
// => offerLast(null) -> java.lang.NullPointerException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#offerLast}}

## 参见

- {{Jref java.util.ArrayDeque#offerFirst}}：插入队头
- {{Jref java.util.ArrayDeque#offer}}：等价的尾部插入
- {{Jref java.util.ArrayDeque#addLast}}：不返回值的队尾插入
- [`ArrayDeque`](../index.md)：这个类型的全部成员
