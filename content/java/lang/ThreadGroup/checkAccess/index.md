---
title: checkAccess()
compat: java.lang.ThreadGroup#checkAccess
generated: true
---

# checkAccess()

`ThreadGroup` 的 `checkAccess` 是实例方法，不接收参数。

```java
public void checkAccess()
```

> 规范原文：Determines if the currently running thread has permission to modify this thread group. If there is a security manager, its checkAccess method is called with this thread group as its argument. This may result in throwing a SecurityException

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#checkAccess}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员