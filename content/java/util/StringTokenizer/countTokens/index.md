---
title: countTokens()
compat: java.util.StringTokenizer#countTokens
---

# countTokens()

```java
public int countTokens()
```

## 描述

`StringTokenizer.countTokens()` 计算在当前分隔符集合下，还能连续调用多少次 `nextToken()` 而不产生异常。

这个方法只做统计，**不会推进当前位置**：调用前后分词器的状态不变，随后照常调用 `nextToken()` 会从原来的位置继续取 token。

## 返回值

返回 `int`：在当前分隔符集合下，从当前位置算起还剩余的 token 数量。全部取完后返回 `0`。

## 示例

**统计剩余数量，且不推进当前位置**

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#countTokens-basic -->
```java
StringTokenizer counter = new StringTokenizer("one two three");
System.out.println("初始 countTokens=" + counter.countTokens());
// => 初始 countTokens=3
System.out.println("nextToken=" + counter.nextToken());
// => nextToken=one
System.out.println("读取一个后 countTokens=" + counter.countTokens());
// => 读取一个后 countTokens=2
System.out.println("再读一个=" + counter.nextToken() + "，剩余=" + counter.countTokens());
// => 再读一个=two，剩余=1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringTokenizer#countTokens}}

## 参见

- {{Jref java.util.StringTokenizer#nextToken}} —— 取出下一个 token
- {{Jref java.util.StringTokenizer#hasMoreTokens}} —— 只判断是否至少还有一个 token
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员
