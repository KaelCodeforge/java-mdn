---
title: Boolean(...)
compat: java.lang.Boolean#constructors
generated: true
---

# Boolean(...)

`Boolean` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public Boolean(String str)
public Boolean(boolean value)
```

> 规范原文：Allocates a Boolean object representing the value true if the string argument is not null and is equal, ignoring case, to the string "true". Otherwise, allocate a Boolean object representing the value false. Examples: new Boolean("True") produces a Boolean object that represents true.&lt;br&gt; new Boolean("yes") produces a Boolean object that represents false

> 其余重载：The value of the Boolean

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the string to be converted to a Boolean</dd>
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Boolean#Boolean-String, java.lang.Boolean#Boolean-boolean}}

## 参见

- {{Jref java.lang.Boolean#booleanValue}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Boolean#compare}} —— 同类的方法，放在一起看更清楚
- [`Boolean`](../index.md) —— 这个类型的全部成员