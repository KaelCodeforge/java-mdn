---
title: VirtualMachineError(...)
compat: java.lang.VirtualMachineError#constructors
generated: true
---

# VirtualMachineError(...)

`VirtualMachineError` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public VirtualMachineError()
public VirtualMachineError(String message)
public VirtualMachineError(String message, Throwable cause)
public VirtualMachineError(Throwable cause)
```

> 规范原文：Thrown to indicate that the Java Virtual Machine is broken or has run out of resources necessary for it to continue operating

> 其余重载：Constructs a VirtualMachineError with the specified detail message

> 其余重载：Constructs a VirtualMachineError with the specified detail message and cause. Note that the detail message associated with cause is not automatically incorporated in this error's detail message

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>message</code></dt>
<dd>the detail message</dd>
<dt><code>cause</code></dt>
<dd>the cause (which is saved for later retrieval by the #getCause() method). (A null value is…</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.VirtualMachineError#VirtualMachineError, java.lang.VirtualMachineError#VirtualMachineError-String, java.lang.VirtualMachineError#VirtualMachineError-String-Throwable, java.lang.VirtualMachineError#VirtualMachineError-Throwable}}

## 参见

- [`VirtualMachineError`](../index.md) —— 这个类型的全部成员