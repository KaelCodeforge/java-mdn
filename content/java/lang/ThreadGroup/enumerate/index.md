---
title: enumerate()
compat: java.lang.ThreadGroup#enumerate
generated: true
---

# enumerate()

`ThreadGroup` 的 `enumerate` 是实例方法，接收 1 个参数，返回 `int`，共 4 个重载。

```java
public int enumerate(Thread[] list)
public int enumerate(Thread[] list, boolean recurse)
public int enumerate(ThreadGroup[] list)
public int enumerate(ThreadGroup[] list, boolean recurse)
```

> 规范原文：Copies into the specified array references to every active subgroup in this thread group and its subgroups. An invocation of this method behaves in exactly the same way as the invocation &lt;blockquote&gt; enumerate(list, true) &lt;/blockquote&gt;

> 其余重载：Copies into the specified array references to every active subgroup in this thread group. If recurse is true, this method recursively enumerates all subgroups of this thread group and references to every active thread group in these subgroups are also included. An application might use the activeGro…

> 其余重载：Copies into the specified array every active thread in this thread group and its subgroups. An invocation of this method behaves in exactly the same way as the invocation &lt;blockquote&gt; enumerate(list, true) &lt;/blockquote&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>list</code></dt>
<dd>an array into which to put the list of thread groups</dd>
<dt><code>recurse</code></dt>
<dd>if true, recursively enumerate all subgroups</dd>
</dl>

## 返回值

- the number of thread groups put into the array
- the number of threads put into the array

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if checkAccess determines that the current thread cannot access this t… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ThreadGroup#enumerate-Thread, java.lang.ThreadGroup#enumerate-Thread-boolean, java.lang.ThreadGroup#enumerate-ThreadGroup, java.lang.ThreadGroup#enumerate-ThreadGroup-boolean}}

## 参见

- {{Jref java.lang.ThreadGroup#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ThreadGroup#activeGroupCount}} —— 同类的方法，放在一起看更清楚
- [`ThreadGroup`](../index.md) —— 这个类型的全部成员