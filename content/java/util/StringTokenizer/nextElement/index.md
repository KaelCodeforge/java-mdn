---
title: nextElement()
compat: java.util.StringTokenizer#nextElement
---

# nextElement()

```java
public Object nextElement()
```

## 描述

`StringTokenizer.nextElement()` 返回与 {{Jref java.util.StringTokenizer#nextToken}} 相同的值，只是声明的返回类型是 `Object` 而不是 `String`；它存在的目的是让本类实现 `Enumeration` 接口。

## 返回值

返回 `Object`：下一个 token，实际运行时是 `String` 实例。没有更多 token 时不返回，直接抛异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 已经没有更多 token | `NoSuchElementException` |

## 示例

**返回类型为 Object 的 String，以及耗尽后的异常**

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#nextElement-basic -->
```java
StringTokenizer ne = new StringTokenizer("x y");
Object first = ne.nextElement();
System.out.println("first=" + first + "，类型 String: " + (first instanceof String));
// => first=x，类型 String: true
ne.nextElement();
try {
    ne.nextElement();
} catch (NoSuchElementException e) {
    System.out.println("越界 -> " + e.getClass().getSimpleName());
// => 越界 -> NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringTokenizer#nextElement}}

## 参见

- {{Jref java.util.StringTokenizer#nextToken}} —— 行为相同、返回 `String` 的版本
- {{Jref java.util.StringTokenizer#hasMoreElements}} —— 与它配对的判断方法
- [`Enumeration`](../../Enumeration/index.md) —— 本方法实现的接口
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员
