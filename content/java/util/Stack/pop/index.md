---
title: pop()
compat: java.util.Stack#pop
---

# pop()

```java
public E pop()
```

## 描述

`pop()` 移除栈顶的对象，并把该对象作为返回值返回。

栈顶就是底层 `Vector` 对象的最后一项；因此最后压入的元素最先被弹出（后进先出）。

## 返回值

返回 `E`，位于栈顶的对象（即底层 `Vector` 对象的最后一项），同时该对象从栈中被移除。栈为空时不返回，直接抛出 `EmptyStackException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 栈为空 | `EmptyStackException` |

## 示例

**正常弹出与空栈异常**

<!-- doctest java/util/Stack/StackJob083.java#pop-basic -->
```java
Stack<String> stack = new Stack<String>();
stack.push("甲");
stack.push("乙");
stack.push("丙");
System.out.println("pop 顺序: " + stack.pop() + ", " + stack.pop() + ", " + stack.pop());
// => pop 顺序: 丙, 乙, 甲
```
<!-- /doctest -->

<!-- doctest java/util/Stack/StackJob083.java#pop-empty -->
```java
Stack<String> stack = new Stack<String>();
try {
    stack.pop();
} catch (EmptyStackException e) {
    System.out.println("空栈 pop 抛: " + e.getClass().getSimpleName());
// => 空栈 pop 抛: EmptyStackException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Stack#pop}}

## 参见

- {{Jref java.util.Stack#peek}}：只查看栈顶而不移除
- {{Jref java.util.Stack#push}}：压入新的栈顶
- {{Jref java.util.Stack#empty}}：先判断是否为空可以避免异常
- [`Stack`](../index.md) —— 这个类型的全部成员
