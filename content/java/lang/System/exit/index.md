---
title: exit()
compat: java.lang.System#exit
generated: true
---

# exit()

`System` 的 `exit` 是静态方法，接收 1 个参数。

```java
public static void exit(int status)
```

> 规范原文：Terminates the currently running Java Virtual Machine. The argument serves as a status code; by convention, a nonzero status code indicates abnormal termination. This method calls the exit method in class Runtime. This method never returns normally. The call System.exit(n) is effectively equivalent to the call: &lt;blockquote&gt;&lt;pre&gt; Runtime.getRuntime().exit(n) &lt;/pre&gt;&lt;/blockquote&…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>status</code></dt>
<dd>exit status</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a security manager exists and its checkExit method doesn't allow ex… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#exit}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员