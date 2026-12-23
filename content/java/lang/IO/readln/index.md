---
title: readln()
compat: java.lang.IO#readln
generated: true
---

# readln()

```java
public static String readln()
public static String readln(String prompt)
```

## 描述

从标准输入读一行文本；带提示的重载先打印提示再读

`IO` 的 `readln` 是静态方法，返回 `String`，共 2 个重载。

> 规范原文：Reads a single line of text from the standard input. One line is read from the decoded input as if by BufferedReader.readLine() and then the result is returned. If necessary, this method first sets up charset decoding, as described in above in the class specification

> 其余重载：Writes a prompt and then reads a line of input. Writes a prompt as if by calling print, and then reads a single line of text as if by calling readln. If necessary, this method first sets up charset decoding, as described in above in the class specification

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>prompt</code></dt>
<dd>the prompt string, may be null</dd>
</dl>

## 返回值

a string containing the line read from the standard input, not including any line separator characters. Returns null if an end of stream has been reached without having read any characters

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if an I/O error occurs | `IOError` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.IO#readln, java.lang.IO#readln-String}}

## 参见

- {{Jref java.lang.IO#print}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.IO#println}} —— 同类的方法，放在一起看更清楚
- [`IO`](../index.md) —— 这个类型的全部成员