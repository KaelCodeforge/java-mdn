---
title: addLast()
compat: java.util.ArrayDeque#addLast
---

# addLast()

```java
public void addLast(E element)
```

## 描述

`ArrayDeque` 的 **`addLast`** 把指定元素插入双端队列的**末尾（队尾）**，等价于 `add`。队列不允许 `null` 元素。

它没有返回值，与 `add` 的区别仅在于签名：`add` 返回 `boolean` 以符合 `Collection.add` 的约定，`addLast` 是 `Deque` 接口定义的 void 方法。队列没有容量上限，插入总会成功。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要追加到队尾的元素，不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `element` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#addLast-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>();
deque.addLast("a");
deque.addLast("b");
deque.addLast("c");
System.out.println("addLast 依次加入 -> " + deque);
// => addLast 依次加入 -> [a, b, c]
System.out.println("尾部 -> " + deque.peekLast());
// => 尾部 -> c
try {
    deque.addLast(null);
} catch (NullPointerException ex) {
    System.out.println("addLast(null) -> " + ex.getClass().getName());
// => addLast(null) -> java.lang.NullPointerException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#addLast}}

## 参见

- {{Jref java.util.ArrayDeque#add}}：等价的尾部插入方法，返回 `true`
- {{Jref java.util.ArrayDeque#addFirst}}：插入队头
- {{Jref java.util.ArrayDeque#offerLast}}：带返回值版本的队尾插入
- [`ArrayDeque`](../index.md)：这个类型的全部成员
