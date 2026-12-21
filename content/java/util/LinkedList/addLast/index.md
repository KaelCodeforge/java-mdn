---
title: addLast()
compat: java.util.LinkedList#addLast
---

# addLast()

```java
public void addLast(E element)
```

## 描述

`LinkedList.addLast` 把指定元素追加到链表末尾，成为新的最后一个元素。它等价于 `add(E)`，同样是 `Deque` 接口的尾部添加方法：没有布尔返回值，无法添加时本应抛异常，而 `LinkedList` 允许重复元素和 `null`，所以总能加入。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要追加到链表末尾的元素，允许为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**在尾部追加元素**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#addLast -->
```java
LinkedList<String> back = new LinkedList<String>(Arrays.asList("甲", "乙"));
back.addLast("丙");
System.out.println("addLast(丙) 后: " + back);
// => addLast(丙) 后: [甲, 乙, 丙]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#addLast}}

## 参见

- {{Jref java.util.LinkedList#addFirst}}：在头部插入元素
- {{Jref java.util.LinkedList#offerLast}}：带布尔返回值的尾部追加
- {{Jref java.util.LinkedList#getLast}}：读取最后一个元素
- {{Jref java.util.LinkedList#add-T}}：同样追加到末尾的重载
- [`LinkedList`](../index.md)：这个类型的全部成员
