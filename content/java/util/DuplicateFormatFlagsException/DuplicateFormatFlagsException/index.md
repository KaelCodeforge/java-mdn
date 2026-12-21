---
title: DuplicateFormatFlagsException(...)
compat: java.util.DuplicateFormatFlagsException#DuplicateFormatFlagsException
---

# DuplicateFormatFlagsException(...)

```java
public DuplicateFormatFlagsException(String string)
```

## 描述

构造一个 `DuplicateFormatFlagsException` 实例，用指定的字符串记录包含重复标志的格式标志集合。

`Formatter` 解析格式说明符的标志部分时，如果某个标志字符第二次出现，就会用该标志字符构造并抛出这个异常。构造器把传入的字符串直接保存下来，供 {{Jref java.util.DuplicateFormatFlagsException#getFlags}} 读取；{{Jref java.util.DuplicateFormatFlagsException#getMessage}} 则把它格式化为 `Flags = '<flags>'`。构造器不检查字符串内容，只拒绝 `null`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>包含重复标志的格式标志集合。由 <code>Formatter</code> 触发时，传进来的是重复的那个标志字符（例如 <code>"-"</code>、<code>"#"</code>、<code>"+"</code>）；直接构造时可以传任意非 <code>null</code> 字符串，它会被原样保存。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` | `NullPointerException` |

## 示例

**直接构造并读取标志与消息**

<!-- doctest java/util/DuplicateFormatFlagsException/DuplicateFormatFlagsExceptionJob092.java#DuplicateFormatFlagsException-constructor -->
```java
DuplicateFormatFlagsException e = new DuplicateFormatFlagsException("+-");
System.out.println("flags = " + e.getFlags());
// => flags = +-
System.out.println("message = " + e.getMessage());
// => message = Flags = '+-'
System.out.println("是 RuntimeException: " + (e instanceof RuntimeException));
// => 是 RuntimeException: true
```
<!-- /doctest -->

**传入 null 抛 NullPointerException**

<!-- doctest java/util/DuplicateFormatFlagsException/DuplicateFormatFlagsExceptionJob092.java#DuplicateFormatFlagsException-constructor-null -->
```java
try {
    new DuplicateFormatFlagsException(null);
} catch (NullPointerException e) {
    System.out.println("传入 null -> " + e.getClass().getSimpleName() + "，消息为 " + e.getMessage());
// => 传入 null -> NullPointerException，消息为 null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DuplicateFormatFlagsException#DuplicateFormatFlagsException}}

## 参见

- {{Jref java.util.DuplicateFormatFlagsException#getFlags}}：读取构造时传入的标志集合
- {{Jref java.util.DuplicateFormatFlagsException#getMessage}}：读取格式化后的异常消息
- [`DuplicateFormatFlagsException`](../index.md)：这个类型的全部成员
