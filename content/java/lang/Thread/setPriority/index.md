---
title: setPriority()
compat: java.lang.Thread#setPriority
generated: true
---

# setPriority()

`Thread` 的 `setPriority` 是实例方法，接收 1 个参数。

```java
public void setPriority(int newPriority)
```

> 规范原文：Changes the priority of this thread. First the checkAccess method of this thread is called with no arguments. This may result in throwing a SecurityException. Otherwise, the priority of this thread is set to the smaller of the specified newPriority and the maximum permitted priority of the thread's thread group

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>newPriority</code></dt>
<dd>priority to set this thread to</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#setPriority}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员