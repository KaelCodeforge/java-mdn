---
title: destroyForcibly()
compat: java.lang.Process#destroyForcibly
generated: true
---

# destroyForcibly()

`Process` 的 `destroyForcibly` 是实例方法，不接收参数，返回 `Process`。

```java
public Process destroyForcibly()
```

> 规范原文：Kills the subprocess. The subprocess represented by this Process object is forcibly terminated. The default implementation of this method invokes #destroy and so may not forcibly terminate the process. Concrete implementations of this class are strongly encouraged to override this method with a compliant implementation. Invoking this method on Process objects returned by ProcessBuilder#start and R…

## 返回值

the Process object representing the subprocess to be forcibly destroyed

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Process#destroyForcibly}}

## 参见

- {{Jref java.lang.Process#destroy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Process#exitValue}} —— 同类的方法，放在一起看更清楚
- [`Process`](../index.md) —— 这个类型的全部成员