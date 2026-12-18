---
title: toString()
compat: java.util.StringJoiner#toString
---

# toString()

```java
public String toString()
```

## 描述

`StringJoiner.toString()` 返回当前值：由前缀、到目前为止添加的若干元素（以分隔符相隔）和后缀组成。

如果还没有添加任何元素，则返回 `prefix + suffix`，或者在调用过 {{Jref java.util.StringJoiner#setEmptyValue}} 的情况下返回设定的 `emptyValue`。

## 返回值

返回 `String`：这个 `StringJoiner` 当前的字符串表示。每次调用都会根据当前已添加的元素重新拼出结果。

## 示例

**有元素、无元素以及设定空值后的输出**

<!-- doctest java/util/StringJoiner/StringJoinerJob084.java#toString-basic -->
```java
StringJoiner out = new StringJoiner(" | ", "<", ">");
System.out.println("空: " + out);
// => 空: <>
out.add("x");
System.out.println("一个元素: " + out);
// => 一个元素: <x>
out.add("y").add("z");
System.out.println("三个元素: " + out);
// => 三个元素: <x | y | z>
StringJoiner withEmpty = new StringJoiner(", ");
withEmpty.setEmptyValue("(none)");
System.out.println("setEmptyValue 后: " + withEmpty);
// => setEmptyValue 后: (none)
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringJoiner#toString}}

## 参见

- {{Jref java.util.StringJoiner#add}} —— 添加元素
- {{Jref java.util.StringJoiner#length}} —— 直接取得该字符串的长度
- [`StringJoiner`](../index.md) —— 这个类型的全部成员
