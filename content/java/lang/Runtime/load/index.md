---
title: load()
compat: java.lang.Runtime#load
generated: true
---

# load()

`Runtime` 的 `load` 是实例方法，接收 1 个参数。

```java
public void load(String filename)
```

> 规范原文：Loads the native library specified by the filename argument. The filename argument must be an absolute path name. (for example Runtime.getRuntime().load("/home/avh/lib/libX11.so");). If the filename argument, when stripped of any platform-specific library prefix, path, and file extension, indicates a library whose name is, for example, L, and a native library called L is statically linked with the…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>filename</code></dt>
<dd>the file to load</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Runtime#load}}

## 参见

- {{Jref java.lang.Runtime#addShutdownHook}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Runtime#availableProcessors}} —— 同类的方法，放在一起看更清楚
- [`Runtime`](../index.md) —— 这个类型的全部成员