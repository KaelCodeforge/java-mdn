---
title: loadLibrary()
compat: java.lang.System#loadLibrary
generated: true
---

# loadLibrary()

`System` 的 `loadLibrary` 是静态方法，接收 1 个参数。

```java
public static void loadLibrary(String libname)
```

> 规范原文：Loads the native library specified by the libname argument. The libname argument must not contain any platform specific prefix, file extension or path. If a native library called libname is statically linked with the VM, then the JNI_OnLoad_libname function exported by the library is invoked. See the JNI Specification for more details. Otherwise, the libname argument is loaded from a system librar…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>libname</code></dt>
<dd>the name of the library</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#loadLibrary}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员