---
title: empty()
compat: java.util.Stack#empty
---

# empty()

```java
public boolean empty()
```

## 描述

`empty()` 测试这个栈是否为空。

## 返回值

返回 `boolean`。当且仅当栈中不包含任何元素时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/Stack/StackJob083.java#empty-basic -->
```java
Stack<String> stack = new Stack<String>();
System.out.println("初始 empty(): " + stack.empty());
// => 初始 empty(): true
stack.push("甲");
System.out.println("push 后 empty(): " + stack.empty());
// => push 后 empty(): false
stack.pop();
System.out.println("pop 后 empty(): " + stack.empty());
// => pop 后 empty(): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Stack#empty}}

## 参见

- {{Jref java.util.Stack#peek}}：空栈上调用会抛出 `EmptyStackException`
- {{Jref java.util.Stack#pop}}：空栈上调用会抛出 `EmptyStackException`
- [`Stack`](../index.md) —— 这个类型的全部成员
