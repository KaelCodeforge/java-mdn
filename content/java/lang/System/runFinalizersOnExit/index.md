---
title: runFinalizersOnExit()
compat: java.lang.System#runFinalizersOnExit
generated: true
---

# runFinalizersOnExit()

`System` 的 `runFinalizersOnExit` 是静态方法，接收 1 个参数。

```java
public static void runFinalizersOnExit(boolean value)
```

> 规范原文：Enable or disable finalization on exit; doing so specifies that the finalizers of all objects that have finalizers that have not yet been automatically invoked are to be run before the Java runtime exits. By default, finalization on exit is disabled. If there is a security manager, its checkExit method is first called with 0 as its argument to ensure the exit is allowed. This could result in a Sec…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>indicating enabling or disabling of finalization</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a security manager exists and its checkExit method doesn't allow th… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#runFinalizersOnExit}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员