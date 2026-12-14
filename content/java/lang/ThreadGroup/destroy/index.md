---
title: destroy()
compat: java.lang.ThreadGroup#destroy
generated: true
---

# destroy()

`ThreadGroup` 的 `destroy` 是实例方法，不接收参数。

```java
public void destroy()
```

> 规范原文：Destroys this thread group and all of its subgroups. This thread group must be empty, indicating that all threads that had been in this thread group have since stopped. First, the checkAccess method of this thread group is called with no arguments; this may result in a security exception

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#destroy}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员