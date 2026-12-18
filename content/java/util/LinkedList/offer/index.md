---
title: offer()
compat: java.util.LinkedList#offer
---

# offer()

```java
public boolean offer(E element)
```

## 描述

`LinkedList.offer` 把指定元素添加到链表的尾部（作为最后一个元素）。它是 `Queue` 接口的入队方法，与 `add(E)` 的区别在于失败时用返回值而不是异常表达；本类允许重复元素和 `null`，总是能添加成功。

在 `LinkedList` 中它等价于追加到末尾，实际上总是返回 `true`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要添加到链表尾部的元素，允许为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：按 `Queue.offer` 的约定，元素成功加入队列时返回 `true`；`LinkedList` 容量不受限，所以始终返回 `true`。

## 示例

**依次追加到尾部，返回 `true`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#offer -->
```java
LinkedList<String> queue = new LinkedList<String>();
System.out.println("offer(甲) 返回: " + queue.offer("甲") + "，内容: " + queue);
// => offer(甲) 返回: true，内容: [甲]
System.out.println("offer(乙) 返回: " + queue.offer("乙") + "，内容: " + queue);
// => offer(乙) 返回: true，内容: [甲, 乙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#offer}}

## 参见

- {{Jref java.util.LinkedList#offerFirst}}：在头部插入
- {{Jref java.util.LinkedList#offerLast}}：在尾部插入
- {{Jref java.util.LinkedList#addLast}}：同样追加到末尾的 <code>Deque</code> 方法
- {{Jref java.util.LinkedList#peek}}：查看队首而不移除
- [`LinkedList`](../index.md)：这个类型的全部成员
