---
title: enumerate()
compat: java.lang.Thread#enumerate
generated: true
---

# enumerate()

`Thread` 的 `enumerate` 是静态方法，接收 1 个参数，返回 `int`。

```java
public static int enumerate(Thread[] threadArray)
```

> 规范原文：Copies into the specified array every active thread in the current thread's thread group and its subgroups. This method simply invokes the java.lang.ThreadGroup#enumerate(Thread[]) method of the current thread's thread group. An application might use the activeCount method to get an estimate of how big the array should be, however if the array is too short to hold all the threads, the extra thread…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>threadArray</code></dt>
<dd>an array into which to put the list of threads</dd>
</dl>

## 返回值

the number of threads put into the array

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if java.lang.ThreadGroup#checkAccess determines that the current threa… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#enumerate}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员