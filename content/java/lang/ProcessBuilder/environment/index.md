---
title: environment()
compat: java.lang.ProcessBuilder#environment
generated: true
---

# environment()

`ProcessBuilder` 的 `environment` 是实例方法，不接收参数，返回 `Map<String, String>`。

```java
public Map<String, String> environment()
```

> 规范原文：Returns a string map view of this process builder's environment. Whenever a process builder is created, the environment is initialized to a copy of the current process environment (see System#getenv()). Subprocesses subsequently started by this object's #start() method will use this map as their environment. The returned object may be modified using ordinary Map operations. These modifications wil…

## 返回值

this process builder's environment

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a security manager exists and its checkPermission method doesn't al… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessBuilder#environment}}

## 参见

- {{Jref java.lang.ProcessBuilder#command}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessBuilder#directory}} —— 同类的方法，放在一起看更清楚
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员