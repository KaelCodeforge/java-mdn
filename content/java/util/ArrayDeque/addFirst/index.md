---
title: addFirst()
compat: java.util.ArrayDeque#addFirst
---

# addFirst()

```java
public void addFirst(E element)
```

## 描述

`ArrayDeque` 的 **`addFirst`** 把指定元素插入双端队列的**前端（队头）**。它和 `push` 作用相同，是双端队列头部的插入操作；队列不允许 `null` 元素。

`ArrayDeque` 没有容量限制，所以 `addFirst` 不会因空间不足失败。要插到末尾用 `addLast`；如果按 `Deque` 接口的「容量受限队列」习惯，更推荐用 `offerFirst`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入队头的元素，不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `element` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#addFirst-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>();
deque.add("b");
deque.addFirst("a");
System.out.println("addFirst(a) 后 -> " + deque);
// => addFirst(a) 后 -> [a, b]
System.out.println("头部 -> " + deque.peekFirst());
// => 头部 -> a
try {
    deque.addFirst(null);
} catch (NullPointerException ex) {
    System.out.println("addFirst(null) -> " + ex.getClass().getName());
// => addFirst(null) -> java.lang.NullPointerException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#addFirst}}

## 参见

- {{Jref java.util.ArrayDeque#addLast}}：插入队尾
- {{Jref java.util.ArrayDeque#offerFirst}}：带返回值版本的队头插入
- {{Jref java.util.ArrayDeque#push}}：栈风格的入栈，等价于 `addFirst`
- [`ArrayDeque`](../index.md)：这个类型的全部成员
