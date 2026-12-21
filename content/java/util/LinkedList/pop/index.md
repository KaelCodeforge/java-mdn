---
title: pop()
compat: java.util.LinkedList#pop
---

# pop()

```java
public E pop()
```

## 描述

从列表所表示的**栈**里弹出一个元素：移除并返回列表的第一个元素（也就是栈顶）。它等价于调用 `removeFirst()`。

配合 `push(E)` 可以把 `LinkedList` 当栈用：`push` 往头部放，`pop` 从头部取，后进先出。与 `poll()` / `pollFirst()` 不同，**空列表调用 `pop()` 会抛异常**，因为它遵循的是 `Deque` 对栈操作的约定：栈为空就是错误。

## 返回值

返回被移除的第一个元素，即列表前端、也就是这个列表所表示的栈的栈顶。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表为空（没有元素可弹出） | `NoSuchElementException` |

## 示例

<!-- doctest java/util/LinkedList/LinkedListJob31.java#pop-basic -->
```java
LinkedList<String> stack = new LinkedList<>();
stack.push("first");
stack.push("second");
System.out.println("栈内容（栈顶在前）= " + stack);
// => 栈内容（栈顶在前）= [second, first]
System.out.println("pop() = " + stack.pop());
// => pop() = second
System.out.println("pop() 之后 = " + stack);
// => pop() 之后 = [first]
```
<!-- /doctest -->

空栈时：

<!-- doctest java/util/LinkedList/LinkedListJob31.java#pop-empty -->
```java
LinkedList<String> emptyStack = new LinkedList<>();
try {
    emptyStack.pop();
} catch (NoSuchElementException e) {
    System.out.println("空栈 pop() -> " + e.getClass().getName());
// => 空栈 pop() -> java.util.NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#pop}}

## 参见

- {{Jref java.util.LinkedList#push}}：入栈，把元素放到列表头部
- {{Jref java.util.LinkedList#removeFirst}}：`pop()` 等价的内部实现
- {{Jref java.util.LinkedList#poll}}：空列表时返回 `null`，不抛异常
- [`LinkedList`](../index.md) —— 这个类型的全部成员
