---
title: hasMoreTokens()
compat: java.util.StringTokenizer#hasMoreTokens
---

# hasMoreTokens()

```java
public boolean hasMoreTokens()
```

## 描述

`StringTokenizer.hasMoreTokens()` 判断分词器中是否还有可用的 token。

如果它返回 `true`，那么紧接着不带参数调用 `nextToken()` 一定能成功返回一个 token。

## 返回值

返回 `boolean`：当且仅当当前位置之后至少还有一个 token 时返回 `true`，否则返回 `false`。字符串为空或只含分隔符时，从一开始就返回 `false`。

## 示例

**起始、取出一个之后以及全部取完之后的状态**

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#hasMoreTokens-basic -->
```java
StringTokenizer hm = new StringTokenizer("   ");
System.out.println("只有分隔符: " + hm.hasMoreTokens());
// => 只有分隔符: false
StringTokenizer hm2 = new StringTokenizer("a");
System.out.println("有内容: " + hm2.hasMoreTokens());
// => 有内容: true
hm2.nextToken();
System.out.println("取完之后: " + hm2.hasMoreTokens());
// => 取完之后: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringTokenizer#hasMoreTokens}}

## 参见

- {{Jref java.util.StringTokenizer#nextToken}} —— 取出下一个 token
- {{Jref java.util.StringTokenizer#hasMoreElements}} —— 语义相同的 `Enumeration` 风格方法
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员
