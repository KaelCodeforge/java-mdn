---
title: getFlags()
compat: java.util.UnknownFormatFlagsException#getFlags
---

# getFlags()

```java
public String getFlags()
```

## 描述

返回包含未知标志的标志集合。

返回值就是构造时传入的标志字符串，原样保存、不解析也不拆分，例如 `?`、`!+`。由格式化器抛出时，它对应格式说明符里出现的那一组标志。

## 返回值

返回类型为 `String`，非 `null`。返回的是构造时传入的同一个字符串引用，不会被复制或改写。

## 示例

<!-- doctest java/util/UnknownFormatFlagsException/UnknownFormatFlagsBasics.java#getFlags -->
```java
String flagText = new String("?");
UnknownFormatFlagsException flagsEx = new UnknownFormatFlagsException(flagText);
System.out.println("getFlags(): [" + flagsEx.getFlags() + "]");
// => getFlags(): [?]
System.out.println("返回构造时传入的同一个字符串引用: " + (flagsEx.getFlags() == flagText));
// => 返回构造时传入的同一个字符串引用: true
UnknownFormatFlagsException multiEx = new UnknownFormatFlagsException("!+");
System.out.println("多个标志时原样返回: " + multiEx.getFlags());
// => 多个标志时原样返回: !+
```
<!-- /doctest -->

`getFlags()` 返回的是构造时传入的同一个字符串引用，多个标志也原样返回。

## 版本兼容性

{{Compat java.util.UnknownFormatFlagsException#getFlags}}

## 参见

- {{Jref java.util.UnknownFormatFlagsException#getMessage}} —— 消息中展示的标志来源
- {{Jref java.util.UnknownFormatFlagsException#UnknownFormatFlagsException}} —— 构造时传入标志
- [`UnknownFormatFlagsException`](../index.md) —— 这个类型的全部成员
