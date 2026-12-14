---
title: peek()
compat: java.util.Stack#peek
generated: true
---

# peek()

`Stack` 的 `peek` 是实例方法，不接收参数，返回 `E`。

```java
public E peek()
```

> 规范原文：Looks at the object at the top of this stack without removing it from the stack

## 返回值

the object at the top of this stack (the last item of the Vector object)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this stack is empty | `EmptyStackException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Stack#peek}}

## 参见

- {{Jref java.util.Stack#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Stack#pop}} —— 同类的方法，放在一起看更清楚
- [`Stack`](../index.md) —— 这个类型的全部成员