---
title: offerLast()
compat: java.util.LinkedList#offerLast
---

# offerLast()

```java
public boolean offerLast(E element)
```

## 描述

`LinkedList.offerLast` 把指定元素插入链表的末尾（作为最后一个元素）。它是 `Deque` 接口的尾部插入方法，与 `addLast` 的区别在于失败时返回 `false`；`LinkedList` 容量不受限，总能插入成功。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入到链表尾部的元素，允许为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：按 `Deque.offerLast` 的约定，插入成功时返回 `true`；`LinkedList` 不会因容量限制拒绝插入，所以始终返回 `true`。

## 示例

**在尾部插入，返回 `true`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#offerLast -->
```java
LinkedList<String> deque2 = new LinkedList<String>(Arrays.asList("甲", "乙"));
System.out.println("offerLast(丙) 返回: " + deque2.offerLast("丙") + "，内容: " + deque2);
// => offerLast(丙) 返回: true，内容: [甲, 乙, 丙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#offerLast}}

## 参见

- {{Jref java.util.LinkedList#offerFirst}}：在头部插入
- {{Jref java.util.LinkedList#offer}}：同样添加到尾部的队列风格方法
- {{Jref java.util.LinkedList#addLast}}：失败时抛异常的尾部插入
- {{Jref java.util.LinkedList#peekLast}}：查看最后一个元素而不移除
- [`LinkedList`](../index.md)：这个类型的全部成员
