---
title: getErrorIndex()
compat: java.util.IllformedLocaleException#getErrorIndex
---

# getErrorIndex()

```java
public int getErrorIndex()
```

## 描述

返回错误被发现的位置索引：从被解析值的开头算起，到解析首次检测到错误处为止的近似偏移量。

## 返回值

返回错误索引，类型为 `int`。负数表示错误索引不适用或未知：无参构造器和只带消息的构造器都把它设为 `-1`，用带索引的构造器显式传入负数时也会原样返回该负数。用 `Locale.Builder` 解析不合法的语言标签时，抛出的异常会携带解析器检测到的位置。

## 示例

比较默认构造、手动指定索引以及 `Locale.Builder` 真实解析失败时返回的索引。

<!-- doctest java/util/IllformedLocaleException/IllformedLocaleExceptionBasics.java#getErrorIndex-basic -->
```java
System.out.println("默认构造的 getErrorIndex(): " + new IllformedLocaleException().getErrorIndex());
// => 默认构造的 getErrorIndex(): -1
System.out.println("手动指定的索引: " + new IllformedLocaleException("bad", 4).getErrorIndex());
// => 手动指定的索引: 4
try {
    new Locale.Builder().setLanguage("123");
} catch (IllformedLocaleException e) {
    System.out.println("Locale.Builder 报出的索引: " + e.getErrorIndex());
// => Locale.Builder 报出的索引: 0
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IllformedLocaleException#getErrorIndex}}

## 参见

- {{Jref java.util.IllformedLocaleException#IllformedLocaleException}} —— 同类的构造器，放在一起看更清楚
- [`IllformedLocaleException`](../index.md) —— 这个类型的全部成员
