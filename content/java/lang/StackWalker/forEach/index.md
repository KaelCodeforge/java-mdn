---
title: forEach()
compat: java.lang.StackWalker#forEach
generated: true
---

# forEach()

`StackWalker` 的 `forEach` 是实例方法，接收 1 个参数。

```java
public void forEach(java.util.function.Consumer<? super java.lang.StackWalker.StackFrame> action)
```

> 规范原文：Performs the given action on each element of StackFrame stream of the current thread, traversing from the top frame of the stack, which is the method calling this forEach method. This method is equivalent to calling &lt;blockquote&gt; walk(s -&gt; { s.forEach(action); return null; );} &lt;/blockquote&gt;

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>action</code></dt>
<dd>an action to be performed on each StackFrame of the stack of the current thread</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StackWalker#forEach}}

## 参见

- {{Jref java.lang.StackWalker#getCallerClass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StackWalker#getInstance}} —— 同类的方法，放在一起看更清楚
- [`StackWalker`](../index.md) —— 这个类型的全部成员