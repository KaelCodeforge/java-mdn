---
title: close()
compat: java.util.stream.BaseStream#close
generated: true
---

# close()

关闭流，顺带执行 onClose 注册过的动作

`BaseStream` 的 `close` 是实例方法，不接收参数。

```java
public abstract void close()
```

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.BaseStream#close}}

## 参见

- {{Jref java.util.stream.BaseStream#isParallel}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.BaseStream#iterator}} —— 同类的方法，放在一起看更清楚
- [`BaseStream`](../index.md) —— 这个类型的全部成员