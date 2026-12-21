---
title: delimiter()
compat: java.util.Scanner#delimiter
---

# delimiter()

```java
public Pattern delimiter()
```

## 描述

`Scanner` 的 **`delimiter`** 返回扫描器当前用于匹配分隔符的 `Pattern`。

默认的分隔符符合 `Character.isWhitespace` 的空白字符；用 `useDelimiter` 可以换成别的模式，`reset` 会把分隔符恢复为默认的空白分隔符。`next`、`hasNext` 及其原始类型系列方法都会先跳过匹配该分隔符的输入，再取下一个 token。

## 返回值

返回当前的分隔符模式，类型是 `Pattern`；默认是匹配一串空白字符的模式。要拿到模式字符串可以调用返回值的 `pattern()`，例如默认模式为 `\p{javaWhitespace}+`。

## 示例

**默认分隔符与修改分隔符**

<!-- doctest java/util/Scanner/ScannerJob027.java#delimiter-basic -->
```java
Scanner delim = new Scanner("a,b,c");
System.out.println("默认分隔符: " + delim.delimiter().pattern());
// => 默认分隔符: \p{javaWhitespace}+
delim.useDelimiter(",");
System.out.println("修改后: " + delim.delimiter().pattern());
// => 修改后: ,
System.out.println("分隔后的 token: " + delim.next() + " / " + delim.next() + " / " + delim.next());
// => 分隔后的 token: a / b / c
delim.close();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#delimiter}}

## 参见

- {{Jref java.util.Scanner#useDelimiter}} —— 设置新的分隔符模式
- {{Jref java.util.Scanner#reset}} —— 恢复默认分隔符、进制与区域设置
- {{Jref java.util.Scanner#next}} —— 按分隔符切出下一个 token
- [`Scanner`](../index.md) —— 这个类型的全部成员
