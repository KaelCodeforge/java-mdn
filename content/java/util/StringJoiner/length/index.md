---
title: length()
compat: java.util.StringJoiner#length
---

# length()

```java
public int length()
```

## 描述

`StringJoiner.length()` 返回当前字符串表示的长度，等价于 `toString().length()`。

如果还没有调用过 `add`，返回的是空状态下字符串表示的长度，也就是 `prefix + suffix` 或 `emptyValue` 的长度。实际结果与 `toString()` 的长度一致。

## 返回值

返回 `int`：当前 `StringJoiner` 的字符串表示的长度。没有添加元素时，按 `prefix + suffix`（或 `emptyValue`）计算。

## 示例

**随添加元素增长，并与 `toString().length()` 一致**

<!-- doctest java/util/StringJoiner/StringJoinerJob084.java#length-basic -->
```java
StringJoiner sized = new StringJoiner("-", "[", "]");
System.out.println("空时 length()=" + sized.length() + "，toString()=\"" + sized + "\"");
// => 空时 length()=2，toString()="[]"
sized.add("alpha").add("beta");
System.out.println("添加后 length()=" + sized.length() + "，toString().length()=" + sized.toString().length());
// => 添加后 length()=12，toString().length()=12
System.out.println("两者相等 -> " + (sized.length() == sized.toString().length()));
// => 两者相等 -> true
StringJoiner ev = new StringJoiner(",", "{", "}");
ev.setEmptyValue("{}");
System.out.println("设了 emptyValue 的空 joiner length()=" + ev.length());
// => 设了 emptyValue 的空 joiner length()=2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringJoiner#length}}

## 参见

- {{Jref java.util.StringJoiner#toString}} —— 取得该长度所对应的字符串
- {{Jref java.util.StringJoiner#setEmptyValue}} —— 改变空状态下的长度计算依据
- [`StringJoiner`](../index.md) —— 这个类型的全部成员
