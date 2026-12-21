---
title: pop()
compat: java.util.ArrayDeque#pop
---

# pop()

```java
public E pop()
```

## 描述

`ArrayDeque` 的 **`pop()`** 从本 deque 所表示的栈中弹出元素：移除并返回 deque 的第一个元素（队头），也就是栈顶。它等价于 `removeFirst()`，与 `push(E)` 互为对偶操作。

## 返回值

返回被移除的队头元素（即栈顶），类型为 `E`。返回的是 deque 中原来的对象引用，不是副本。deque 为空时抛 `NoSuchElementException`，不返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| deque 为空 | `NoSuchElementException` |

## 示例

**按后进先出弹出**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#pop-basic -->
```java
ArrayDeque<String> stack = new ArrayDeque<>();
stack.push("first");
stack.push("second");
stack.push("third");
System.out.println("push 顺序 first、second、third 后栈顶 -> " + stack.peek());
// => push 顺序 first、second、third 后栈顶 -> third
System.out.println("pop() -> " + stack.pop());
// => pop() -> third
System.out.println("再 pop() -> " + stack.pop());
// => 再 pop() -> second
System.out.println("剩余 -> " + stack);
// => 剩余 -> [first]
```
<!-- /doctest -->

**空 deque 上调用会抛异常**

<!-- doctest java/util/ArrayDeque/ArrayDequeJob035.java#pop-empty -->
```java
ArrayDeque<String> emptyStack = new ArrayDeque<>();
try {
    emptyStack.pop();
} catch (NoSuchElementException ex) {
    System.out.println("空 deque 上 pop() -> " + ex.getClass().getName());
// => 空 deque 上 pop() -> java.util.NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#pop}}

## 参见

- {{Jref java.util.ArrayDeque#push}}：把元素压到栈顶（队头）
- {{Jref java.util.ArrayDeque#removeFirst}}：`pop()` 等价的方法
- [`ArrayDeque`](../index.md)：这个类型的全部成员
