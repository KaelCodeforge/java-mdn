---
title: IllformedLocaleException(...)
compat: java.util.IllformedLocaleException#constructors
---

# IllformedLocaleException(...)

```java
public IllformedLocaleException()
public IllformedLocaleException(String message)
public IllformedLocaleException(String message, int errorIndex)
```

## 描述

`IllformedLocaleException` 的三个构造器：无参构造、只给详细消息、以及同时给出详细消息与错误索引。无参和只带消息的构造器把错误索引置为 `-1`；带索引的构造器在索引非负时会把 ` [at index N]` 追加到消息末尾。

## 参数

<dl class="api-list">
<dt><code>message</code></dt>
<dd>异常的详细消息。使用带错误索引的构造器且索引非负时，消息末尾会自动追加 <code> [at index N]</code>；索引为负时消息保持原样。</dd>
<dt><code>errorIndex</code></dt>
<dd>从被解析值开头算起、到解析首次检测到错误处的近似偏移量，也就是 <code>getErrorIndex()</code> 会返回的值。负数表示错误索引不适用或未知。</dd>
</dl>

## 返回值

没有返回值。

## 示例

依次使用三个构造器，观察 `getMessage()` 的后缀拼接规则和 `getErrorIndex()` 的默认值。

<!-- doctest java/util/IllformedLocaleException/IllformedLocaleExceptionBasics.java#constructors-basic -->
```java
IllformedLocaleException noArg = new IllformedLocaleException();
System.out.println("无参 getMessage(): " + noArg.getMessage());
// => 无参 getMessage(): null
System.out.println("无参 getErrorIndex(): " + noArg.getErrorIndex());
// => 无参 getErrorIndex(): -1
IllformedLocaleException messageOnly = new IllformedLocaleException("语言标签不合法");
System.out.println("带消息 getMessage(): " + messageOnly.getMessage());
// => 带消息 getMessage(): 语言标签不合法
System.out.println("带消息 getErrorIndex(): " + messageOnly.getErrorIndex());
// => 带消息 getErrorIndex(): -1
IllformedLocaleException withIndex = new IllformedLocaleException("空子标签", 3);
System.out.println("带索引 getMessage(): " + withIndex.getMessage());
// => 带索引 getMessage(): 空子标签 [at index 3]
System.out.println("带索引 getErrorIndex(): " + withIndex.getErrorIndex());
// => 带索引 getErrorIndex(): 3
IllformedLocaleException negative = new IllformedLocaleException("索引未知", -1);
System.out.println("负索引 getMessage(): " + negative.getMessage());
// => 负索引 getMessage(): 索引未知
System.out.println("负索引 getErrorIndex(): " + negative.getErrorIndex());
// => 负索引 getErrorIndex(): -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IllformedLocaleException#IllformedLocaleException, java.util.IllformedLocaleException#IllformedLocaleException-String, java.util.IllformedLocaleException#IllformedLocaleException-String-int}}

## 参见

- {{Jref java.util.IllformedLocaleException#getErrorIndex}} —— 同类的方法，放在一起看更清楚
- [`IllformedLocaleException`](../index.md) —— 这个类型的全部成员
