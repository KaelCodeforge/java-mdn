---
title: offerFirst()
compat: java.util.LinkedList#offerFirst
---

# offerFirst()

```java
public boolean offerFirst(E element)
```

## 描述

`LinkedList.offerFirst` 把指定元素插入链表的最前面（作为第一个元素）。它是 `Deque` 接口的头部插入方法，与 `addFirst` 的区别在于失败时返回 `false`；`LinkedList` 容量不受限，总能插入成功。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入到链表头的元素，允许为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：按 `Deque.offerFirst` 的约定，插入成功时返回 `true`；`LinkedList` 不会因容量限制拒绝插入，所以始终返回 `true`。

## 示例

**在头部插入，返回 `true`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#offerFirst -->
```java
LinkedList<String> deque = new LinkedList<String>(Arrays.asList("乙", "丙"));
System.out.println("offerFirst(甲) 返回: " + deque.offerFirst("甲") + "，内容: " + deque);
// => offerFirst(甲) 返回: true，内容: [甲, 乙, 丙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#offerFirst}}

## 参见

- {{Jref java.util.LinkedList#offerLast}}：在尾部插入
- {{Jref java.util.LinkedList#offer}}：在尾部追加的队列风格方法
- {{Jref java.util.LinkedList#addFirst}}：失败时抛异常的头部插入
- {{Jref java.util.LinkedList#peekFirst}}：查看第一个元素而不移除
- [`LinkedList`](../index.md)：这个类型的全部成员
