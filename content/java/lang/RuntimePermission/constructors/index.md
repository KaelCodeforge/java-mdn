---
title: RuntimePermission(...)
compat: java.lang.RuntimePermission#constructors
generated: true
---

# RuntimePermission(...)

`RuntimePermission` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public RuntimePermission(String name)
public RuntimePermission(String name, String actions)
```

> 规范原文：This class is for runtime permissions. A RuntimePermission contains a name (also referred to as a "target name") but no actions list; you either have the named permission or you don't. &lt;P&gt; The target name is the name of the runtime permission (see below). The naming convention follows the hierarchical property naming convention. Also, an asterisk may appear at the end of the name, following…

> 其余重载：Creates a new RuntimePermission object with the specified name. The name is the symbolic name of the RuntimePermission, and the actions String is currently unused and should be null

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>the name of the RuntimePermission</dd>
<dt><code>actions</code></dt>
<dd>should be null</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if name is null | `NullPointerException` |
| if name is empty | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.RuntimePermission#RuntimePermission-String, java.lang.RuntimePermission#RuntimePermission-String-String}}

## 参见

- [`RuntimePermission`](../index.md) —— 这个类型的全部成员