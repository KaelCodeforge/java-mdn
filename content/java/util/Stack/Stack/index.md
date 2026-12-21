---
title: Stack(...)
compat: java.util.Stack#Stack
---

# Stack(...)

```java
public Stack()
```

## 描述

`Stack()` 构造器创建一个空栈，刚创建时栈中不包含任何元素。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Stack/StackJob083.java#Stack-constructor -->
```java
Stack<String> stack = new Stack<String>();
System.out.println("新建 stack empty(): " + stack.empty());
// => 新建 stack empty(): true
System.out.println("新建 stack size(): " + stack.size());
// => 新建 stack size(): 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Stack#Stack}}

## 参见

- {{Jref java.util.Stack#empty}}：判断栈中是否还有元素
- {{Jref java.util.Stack#push}}：向空栈压入元素
- [`Stack`](../index.md) —— 这个类型的全部成员
