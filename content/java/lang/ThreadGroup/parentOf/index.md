---
title: parentOf()
compat: java.lang.ThreadGroup#parentOf
generated: true
---

# parentOf()

`ThreadGroup` 的 `parentOf` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public final boolean parentOf(ThreadGroup group)
```

> 规范原文：Tests if this thread group is either the thread group argument or one of its ancestor thread groups

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>group</code></dt>
<dd>a thread group</dd>
</dl>

## 返回值

true if this thread group is the thread group argument or one of its ancestor thread groups; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#parentOf}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员