---
title: push()
compat: java.util.Stack#push
---

# push()

```java
public E push(E item)
```

## 描述

`push()` 把一个元素压入栈顶。它的效果与 `addElement(item)` 完全相同，并把传入的参数作为返回值。

## 参数

<dl class="api-list">
<dt><code>item</code></dt>
<dd>要压入此栈的元素。</dd>
</dl>

## 返回值

返回 `E`，就是传入的 `item` 参数本身（同一个对象引用），不是栈中其他元素。

## 示例

<!-- doctest java/util/Stack/StackJob083.java#push-basic -->
```java
Stack<String> stack = new Stack<String>();
String item = "甲";
String returned = stack.push(item);
System.out.println("push 返回原参数: " + (returned == item));
// => push 返回原参数: true
System.out.println("push 等同 addElement，首个元素: " + stack.firstElement());
// => push 等同 addElement，首个元素: 甲
stack.push("乙");
System.out.println("栈顶是后进元素: " + stack.peek());
// => 栈顶是后进元素: 乙
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Stack#push}}

## 参见

- {{Jref java.util.Stack#pop}}：移除并返回栈顶
- {{Jref java.util.Stack#peek}}：查看栈顶
- {{Jref java.util.Stack#search}}：查找元素距栈顶的距离
- [`Stack`](../index.md) —— 这个类型的全部成员
