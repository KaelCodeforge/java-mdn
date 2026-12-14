---
title: resume()
compat: java.lang.Thread#resume
generated: true
---

# resume()

`Thread` 的 `resume` 是实例方法，不接收参数。

```java
public void resume()
```

> 规范原文：Resumes a suspended thread. First, the checkAccess method of this thread is called with no arguments. This may result in throwing a SecurityException (in the current thread). If the thread is alive but suspended, it is resumed and is permitted to make progress in its execution

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#resume}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员