---
title: checkTopLevelWindow()
compat: java.lang.SecurityManager#checkTopLevelWindow
generated: true
---

# checkTopLevelWindow()

`SecurityManager` 的 `checkTopLevelWindow` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean checkTopLevelWindow(Object window)
```

> 规范原文：Returns false if the calling thread is not trusted to bring up the top-level window indicated by the window argument. In this case, the caller can still decide to show the window, but the window should include some sort of visual warning. If the method returns true, then the window can be shown without any special restrictions. See class Window for more information on trusted and untrusted windows…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>window</code></dt>
<dd>the new window that is being created</dd>
</dl>

## 返回值

true if the calling thread is trusted to put up top-level windows; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.SecurityManager#checkTopLevelWindow}}

## 参见

- {{Jref java.lang.SecurityManager#checkAccept}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.SecurityManager#checkAccess-Thread}} —— 同类的方法，放在一起看更清楚
- [`SecurityManager`](../index.md) —— 这个类型的全部成员