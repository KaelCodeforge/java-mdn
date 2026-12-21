---
title: clone()
compat: java.util.LinkedList#clone
---

# clone()

```java
public Object clone()
```

## 描述

`LinkedList.clone` 返回这个链表的一层浅拷贝：得到一个内容相同、顺序相同的新 `LinkedList`，但元素对象本身不会被克隆。方法声明的返回类型是 `Object`，实际返回的是 `LinkedList<E>`，通常需要强制转换回所需的类型。

新链表与原链表是两个不同的对象，增删元素互不影响；但两边保存的是同一批元素引用，因此修改某个元素对象的内部状态，在原链表和副本里都会看到变化。常见的替代写法是 `new LinkedList<E>(list)`，效果同样是一层浅拷贝。

## 返回值

返回 `Object`，实际类型为 `LinkedList`：新链表对象与原对象不相等（引用不同），元素引用相同，顺序一致。克隆后往副本里添加或删除元素不会影响原链表。

## 示例

**浅拷贝：结构互相独立，元素对象是同一个**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#clone-shallow -->
```java
LinkedList<StringBuilder> original = new LinkedList<StringBuilder>();
StringBuilder word = new StringBuilder("可变");
original.add(word);
@SuppressWarnings("unchecked")
LinkedList<StringBuilder> copy = (LinkedList<StringBuilder>) original.clone();
System.out.println("clone 内容相等: " + copy.equals(original) + "，是同一个 LinkedList: " + (copy == original));
// => clone 内容相等: true，是同一个 LinkedList: false
word.append("!");
System.out.println("改元素内容 -> 原列表: " + original.getFirst() + "，副本: " + copy.getFirst());
// => 改元素内容 -> 原列表: 可变!，副本: 可变!
System.out.println("元素是同一个对象: " + (copy.getFirst() == original.getFirst()));
// => 元素是同一个对象: true
copy.add(new StringBuilder("新"));
System.out.println("往副本加元素后 -> 原列表 size=" + original.size() + "，副本 size=" + copy.size());
// => 往副本加元素后 -> 原列表 size=1，副本 size=2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#clone}}

## 参见

- {{Jref java.util.LinkedList#LinkedList-Collection}}：通过拷贝构造器得到同样效果的浅拷贝
- {{Jref java.util.LinkedList#addAll-Collection}}：把整条链表追加到另一条链表
- {{Jref java.util.LinkedList#size}}：返回元素个数
- [`LinkedList`](../index.md)：这个类型的全部成员
