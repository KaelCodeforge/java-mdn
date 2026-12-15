---
title: set()
compat: java.lang.ThreadLocal#set
generated: true
---

# set()

`ThreadLocal` 的 `set` 是实例方法，接收 1 个参数。

```java
public void set(T value)
```

> 规范原文：Sets the current thread's copy of this thread-local variable to the specified value. Most subclasses will have no need to override this method, relying solely on the #initialValue method to set the values of thread-locals

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>the value to be stored in the current thread's copy of this thread-local</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadLocal#set}}

## 参见

- {{Jref java.lang.ThreadLocal#get}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadLocal#remove}} —— 同类的方法，放在一起看更清楚
- [`ThreadLocal`](../index.md) —— 这个类型的全部成员