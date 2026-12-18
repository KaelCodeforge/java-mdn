---
title: getInstance()
compat: java.lang.StackWalker#getInstance
generated: true
---

# getInstance()

`StackWalker` 的 `getInstance` 是静态方法，返回 `StackWalker`，共 4 个重载。

```java
public static StackWalker getInstance()
public static StackWalker getInstance(java.util.Set<java.lang.StackWalker.Option> options)
public static StackWalker getInstance(java.util.Set<java.lang.StackWalker.Option> options, int estimateDepth)
public static StackWalker getInstance(StackWalker.Option option)
```

> 规范原文：Returns a StackWalker instance. This StackWalker is configured to skip all frames and no reference is retained

> 其余重载：Returns a StackWalker instance with the given options specifying the stack frame information it can access. If the given options is empty, this StackWalker is configured to skip all frames and no reference is retained

> 其余重载：Returns a StackWalker instance with the given options specifying the stack frame information it can access. If the given options is empty, this StackWalker is configured to skip all frames and no reference is retained. The estimateDepth specifies the estimate number of stack frames this StackWalker…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>options</code></dt>
<dd>options</dd>
<dt><code>estimateDepth</code></dt>
<dd>Estimate number of stack frames to be traversed</dd>
<dt><code>option</code></dt>
<dd>option</dd>
</dl>

## 返回值

- a StackWalker configured to skip all frames and no reference is retained
- a StackWalker configured with the given options
- a StackWalker configured with the given option

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if estimateDepth &lt;= 0 | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StackWalker#getInstance, java.lang.StackWalker#getInstance-Set, java.lang.StackWalker#getInstance-Set-int, java.lang.StackWalker#getInstance-StackWalkerOption}}

## 参见

- {{Jref java.lang.StackWalker#forEach}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StackWalker#getCallerClass}} —— 同类的方法，放在一起看更清楚
- [`StackWalker`](../index.md) —— 这个类型的全部成员