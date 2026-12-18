---
title: getCallerClass()
compat: java.lang.StackWalker#getCallerClass
generated: true
---

# getCallerClass()

`StackWalker` 的 `getCallerClass` 是实例方法，不接收参数，返回 `Class<?>`。

```java
public Class<?> getCallerClass()
```

> 规范原文：Gets the Class object of the caller who invoked the method that invoked getCallerClass. This method filters frames, java.lang.invoke.MethodHandle, and frames regardless of the SHOW_REFLECT_FRAMES and SHOW_HIDDEN_FRAMES options this StackWalker has been configured with. This method should be called when a caller frame is present. If it is called from the bottom most frame on the stack, IllegalCalle…

## 返回值

Class object of the caller's caller invoking this method

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this StackWalker is not configured with Option.RETAIN_CLASS_REFEREN… | `UnsupportedOperationException` |
| if there is no caller frame, i.e. when this getCallerClass method is c… | `IllegalCallerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StackWalker#getCallerClass}}

## 参见

- {{Jref java.lang.StackWalker#forEach}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StackWalker#getInstance}} —— 同类的方法，放在一起看更清楚
- [`StackWalker`](../index.md) —— 这个类型的全部成员