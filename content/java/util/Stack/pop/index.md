---
title: pop()
compat: java.util.Stack#pop
generated: true
---

# pop()

`Stack` 的 `pop` 是实例方法，不接收参数，返回 `E`。

```java
public E pop()
```

> 规范原文：Removes the object at the top of this stack and returns that object as the value of this function

## 返回值

The object at the top of this stack (the last item of the Vector object)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this stack is empty | `EmptyStackException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Stack#pop}}

## 参见

- {{Jref java.util.Stack#empty}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Stack#peek}} —— 同类的方法，放在一起看更清楚
- [`Stack`](../index.md) —— 这个类型的全部成员