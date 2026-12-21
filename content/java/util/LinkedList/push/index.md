---
title: push()
compat: java.util.LinkedList#push
---

# push()

```java
public void push(E element)
```

## 描述

把元素压入列表所表示的**栈**：也就是插入到列表的最前面。它等价于调用 `addFirst(element)`。

`push` 每次都在头部插入，所以最后 `push` 进去的元素位于列表开头，也是下一次 `pop()` 最先取出的元素。列表里没有容量上限，`push` 本身不会失败。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要压入栈的元素，会被插到列表的第一个位置。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#push-basic -->
```java
LinkedList<String> stack2 = new LinkedList<>();
stack2.push("bottom");
stack2.push("middle");
stack2.push("top");
System.out.println("push 之后（栈顶在前）= " + stack2);
// => push 之后（栈顶在前）= [top, middle, bottom]
System.out.println("栈顶 = " + stack2.peekFirst());
// => 栈顶 = top
System.out.println("pop() 取出 = " + stack2.pop());
// => pop() 取出 = top
System.out.println("pop() 之后 = " + stack2);
// => pop() 之后 = [middle, bottom]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#push}}

## 参见

- {{Jref java.util.LinkedList#pop}}：弹出栈顶
- {{Jref java.util.LinkedList#addFirst}}：`push()` 等价的插入操作
- {{Jref java.util.LinkedList#offerFirst}}：带布尔返回值的入队版本
- [`LinkedList`](../index.md) —— 这个类型的全部成员
