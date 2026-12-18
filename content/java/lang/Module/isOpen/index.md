---
title: isOpen()
compat: java.lang.Module#isOpen
generated: true
---

# isOpen()

`Module` 的 `isOpen` 是实例方法，返回 `boolean`，共 2 个重载。

```java
public boolean isOpen(String pn)
public boolean isOpen(String pn, Module other)
```

> 规范原文：Returns true if this module has opened a package unconditionally. This method always returns true when invoked on an unnamed module. Additionally, it always returns true when invoked on an open module with a package in the module. This method does not check if the given module reads this module

> 其余重载：Returns true if this module has opened a package to at least the given module. This method returns true if invoked to test if a package in this module is open to itself. It returns true when invoked on an open module with a package in the module. It always returns true when invoked on an unnamed mod…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pn</code></dt>
<dd>The package name</dd>
<dt><code>other</code></dt>
<dd>The other module</dd>
</dl>

## 返回值

- true if this module has opened the package unconditionally
- true if this module has opened the package to at least the given module

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#isOpen-String, java.lang.Module#isOpen-String-Module}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员