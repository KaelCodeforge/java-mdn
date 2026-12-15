---
title: ThreadGroup(...)
compat: java.lang.ThreadGroup#constructors
generated: true
---

# ThreadGroup(...)

`ThreadGroup` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public ThreadGroup(String name)
public ThreadGroup(ThreadGroup parent, String name)
```

> 规范原文：Constructs a new thread group. The parent of this new group is the thread group of the currently running thread. The checkAccess method of the parent thread group is called with no arguments; this may result in a security exception

> 其余重载：Creates a new thread group. The parent of this new group is the specified thread group. The checkAccess method of the parent thread group is called with no arguments; this may result in a security exception

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>the name of the new thread group</dd>
<dt><code>parent</code></dt>
<dd>the parent thread group</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#ThreadGroup-String, java.lang.ThreadGroup#ThreadGroup-ThreadGroup-String}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员