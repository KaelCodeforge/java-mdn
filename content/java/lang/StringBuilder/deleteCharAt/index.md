---
title: deleteCharAt()
compat: java.lang.StringBuilder#deleteCharAt
generated: true
---

# deleteCharAt()

`StringBuilder` 的 `deleteCharAt` 是实例方法，接收 1 个参数，返回 `StringBuilder`。

```java
public StringBuilder deleteCharAt(int)
```

## 返回值

返回 `StringBuilder`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `StringIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StringBuilder#deleteCharAt}}

## 参见

- {{Jref java.lang.StringBuilder#append-CharSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StringBuilder#appendCodePoint}} —— 同类的方法，放在一起看更清楚
- [`StringBuilder`](../index.md) —— 这个类型的全部成员