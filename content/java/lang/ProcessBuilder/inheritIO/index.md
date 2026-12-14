---
title: inheritIO()
compat: java.lang.ProcessBuilder#inheritIO
generated: true
---

# inheritIO()

`ProcessBuilder` 的 `inheritIO` 是实例方法，不接收参数，返回 `ProcessBuilder`。

```java
public ProcessBuilder inheritIO()
```

> 规范原文：Sets the source and destination for subprocess standard I/O to be the same as those of the current Java process. This is a convenience method. An invocation of the form &lt;pre&gt; pb.inheritIO() &lt;/pre&gt; behaves in exactly the same way as the invocation &lt;pre&gt; pb.redirectInput(Redirect.INHERIT) .redirectOutput(Redirect.INHERIT) .redirectError(Redirect.INHERIT) &lt;/pre&gt; This gives beh…

## 返回值

this process builder

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessBuilder#inheritIO}}

## 参见

- {{Jref java.lang.ProcessBuilder#command}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessBuilder#directory}} —— 同类的方法，放在一起看更清楚
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员