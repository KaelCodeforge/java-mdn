---
title: addFirst()
compat: java.util.LinkedList#addFirst
---

# addFirst()

```java
public void addFirst(E element)
```

## 描述

`LinkedList.addFirst` 把指定元素插入链表开头，成为新的第一个元素。它是 `Deque` 接口的尾部插入方法之一，与 `offerFirst` 不同，它没有失败返回值，而是在无法添加时抛异常；对 `LinkedList` 来说元素总能加入，因此总是正常返回。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入到链表开头的元素，允许为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**在头部插入元素**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#addFirst -->
```java
LinkedList<String> front = new LinkedList<String>(Arrays.asList("乙", "丙"));
front.addFirst("甲");
System.out.println("addFirst(甲) 后: " + front);
// => addFirst(甲) 后: [甲, 乙, 丙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#addFirst}}

## 参见

- {{Jref java.util.LinkedList#addLast}}：在尾部追加元素
- {{Jref java.util.LinkedList#offerFirst}}：带布尔返回值的头部插入
- {{Jref java.util.LinkedList#getFirst}}：读取第一个元素
- {{Jref java.util.LinkedList#add-int-T}}：按索引插入元素
- [`LinkedList`](../index.md)：这个类型的全部成员
