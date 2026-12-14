---
title: insert()
compat: java.lang.StringBuffer#insert
generated: true
---

# insert()

`StringBuffer` 的 `insert` 是实例方法，接收 2 个参数，返回 `StringBuffer`，共 12 个重载。

```java
public StringBuffer insert(int, CharSequence)
public StringBuffer insert(int, CharSequence, int, int)
public StringBuffer insert(int, Object)
public StringBuffer insert(int, String)
public StringBuffer insert(int, boolean)
public StringBuffer insert(int, char)
public StringBuffer insert(int, char[])
public StringBuffer insert(int, char[], int, int)
```

共 12 个重载，上面列的是前 8 个，其余形状同类。

## 返回值

返回 `StringBuffer`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |
| javadoc 只列了类型，没写条件 | `StringIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StringBuffer#insert-int-CharSequence, java.lang.StringBuffer#insert-int-CharSequence-int-int, java.lang.StringBuffer#insert-int-Object, java.lang.StringBuffer#insert-int-String, java.lang.StringBuffer#insert-int-boolean, java.lang.StringBuffer#insert-int-char, java.lang.StringBuffer#insert-int-char-2, java.lang.StringBuffer#insert-int-char-int-int, java.lang.StringBuffer#insert-int-double, java.lang.StringBuffer#insert-int-float, java.lang.StringBuffer#insert-int-int, java.lang.StringBuffer#insert-int-long}}

## 参见

- {{Jref java.lang.StringBuffer#append-CharSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StringBuffer#appendCodePoint}} —— 同类的方法，放在一起看更清楚
- [`StringBuffer`](../index.md) —— 这个类型的全部成员