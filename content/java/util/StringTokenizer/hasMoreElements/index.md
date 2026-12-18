---
title: hasMoreElements()
compat: java.util.StringTokenizer#hasMoreElements
---

# hasMoreElements()

```java
public boolean hasMoreElements()
```

## 描述

`StringTokenizer.hasMoreElements()` 返回与 {{Jref java.util.StringTokenizer#hasMoreTokens}} 相同的值，它存在的目的是让本类能够实现 `Enumeration` 接口。

## 返回值

返回 `boolean`：还有 token 时为 `true`，否则为 `false`。结果与 `hasMoreTokens()` 完全一致。

## 示例

**与 `hasMoreTokens` 保持一致，配合 `nextElement` 遍历**

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#hasMoreElements-basic -->
```java
StringTokenizer elems = new StringTokenizer("red green");
System.out.println("初始 hasMoreElements=" + elems.hasMoreElements() + "，hasMoreTokens=" + elems.hasMoreTokens());
// => 初始 hasMoreElements=true，hasMoreTokens=true
System.out.println("取出=" + elems.nextElement());
// => 取出=red
System.out.println("还剩=" + elems.hasMoreElements());
// => 还剩=true
elems.nextElement();
System.out.println("取完后 hasMoreElements=" + elems.hasMoreElements());
// => 取完后 hasMoreElements=false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringTokenizer#hasMoreElements}}

## 参见

- {{Jref java.util.StringTokenizer#hasMoreTokens}} —— 语义相同的方法
- {{Jref java.util.StringTokenizer#nextElement}} —— 与它配对的取元素方法
- [`Enumeration`](../../Enumeration/index.md) —— 本方法实现的接口
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员
