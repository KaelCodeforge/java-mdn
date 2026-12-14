---
title: insert()
compat: java.lang.StringBuilder#insert
generated: true
---

# insert()

`StringBuilder` 的 `insert` 是实例方法，接收 2 个参数，返回 `StringBuilder`，共 12 个重载。

```java
public StringBuilder insert(int, CharSequence)
public StringBuilder insert(int, CharSequence, int, int)
public StringBuilder insert(int, Object)
public StringBuilder insert(int, String)
public StringBuilder insert(int, boolean)
public StringBuilder insert(int, char)
public StringBuilder insert(int, char[])
public StringBuilder insert(int, char[], int, int)
```

共 12 个重载，上面列的是前 8 个，其余形状同类。

## 返回值

返回 `StringBuilder`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |
| javadoc 只列了类型，没写条件 | `StringIndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StringBuilder#insert-int-CharSequence, java.lang.StringBuilder#insert-int-CharSequence-int-int, java.lang.StringBuilder#insert-int-Object, java.lang.StringBuilder#insert-int-String, java.lang.StringBuilder#insert-int-boolean, java.lang.StringBuilder#insert-int-char, java.lang.StringBuilder#insert-int-char-2, java.lang.StringBuilder#insert-int-char-int-int, java.lang.StringBuilder#insert-int-double, java.lang.StringBuilder#insert-int-float, java.lang.StringBuilder#insert-int-int, java.lang.StringBuilder#insert-int-long}}

## 参见

- {{Jref java.lang.StringBuilder#append-CharSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StringBuilder#appendCodePoint}} —— 同类的方法，放在一起看更清楚
- [`StringBuilder`](../index.md) —— 这个类型的全部成员