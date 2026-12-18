---
title: peek()
compat: java.util.Stack#peek
---

# peek()

```java
public E peek()
```

## 描述

`peek()` 查看栈顶的对象，但**不把它从栈中移除**。

栈顶就是底层 `Vector` 对象的最后一项。

## 返回值

返回 `E`，位于栈顶的对象（即底层 `Vector` 对象的最后一项），栈的内容保持不变。栈为空时不返回，直接抛出 `EmptyStackException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 栈为空 | `EmptyStackException` |

## 示例

**正常查看与空栈异常**

<!-- doctest java/util/Stack/StackJob083.java#peek-basic -->
```java
Stack<String> stack = new Stack<String>();
stack.push("甲");
stack.push("乙");
System.out.println("peek 返回栈顶: " + stack.peek());
// => peek 返回栈顶: 乙
System.out.println("peek 不删除: " + stack);
// => peek 不删除: [甲, 乙]
stack.pop();
System.out.println("弹出一个后 peek: " + stack.peek());
// => 弹出一个后 peek: 甲
```
<!-- /doctest -->

<!-- doctest java/util/Stack/StackJob083.java#peek-empty -->
```java
Stack<String> stack = new Stack<String>();
try {
    stack.peek();
} catch (EmptyStackException e) {
    System.out.println("空栈 peek 抛: " + e.getClass().getSimpleName());
// => 空栈 peek 抛: EmptyStackException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Stack#peek}}

## 参见

- {{Jref java.util.Stack#pop}}：取出并移除栈顶
- {{Jref java.util.Stack#push}}：压入新的栈顶
- {{Jref java.util.Stack#empty}}：先判断是否为空可以避免异常
- [`Stack`](../index.md) —— 这个类型的全部成员
