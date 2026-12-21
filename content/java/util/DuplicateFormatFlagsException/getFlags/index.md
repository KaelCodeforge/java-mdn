---
title: getFlags()
compat: java.util.DuplicateFormatFlagsException#getFlags
---

# getFlags()

```java
public String getFlags()
```

## 描述

返回包含重复标志的格式标志集合，即构造本异常时传入的字符串。

该字符串来自构造器的参数：当异常由 `Formatter` 抛出时，它是被检测到重复的那个标志字符；直接构造异常时，就是传给构造器的那个标志集合。构造器已经排除了 `null`，所以本方法不会返回 `null`。

## 返回值

返回 `String`，内容是构造异常时传入的标志集合，原样保存、不做改写。构造器把传入的字符串引用直接存入字段，因此返回的就是构造时传入的同一个字符串对象；例如用 `new DuplicateFormatFlagsException("-+")` 构造后，`getFlags()` 返回 `"-+"`。

## 示例

**读取构造时传入的标志字符串**

<!-- doctest java/util/DuplicateFormatFlagsException/DuplicateFormatFlagsExceptionJob092.java#getFlags-basic -->
```java
String raw = new String("-+");
DuplicateFormatFlagsException e = new DuplicateFormatFlagsException(raw);
String flags = e.getFlags();
System.out.println("getFlags() = " + flags);
// => getFlags() = -+
System.out.println("值与构造参数相同: " + flags.equals(raw));
// => 值与构造参数相同: true
System.out.println("返回的就是构造时传入的字符串对象: " + (flags == raw));
// => 返回的就是构造时传入的字符串对象: true
```
<!-- /doctest -->

**Formatter 抛出的异常里得到的是重复的标志字符**

<!-- doctest java/util/DuplicateFormatFlagsException/DuplicateFormatFlagsExceptionJob092.java#getFlags-from-formatter -->
```java
try {
    String.format("%00d", 5);
} catch (DuplicateFormatFlagsException ex) {
    System.out.println("重复标志 '0' -> getFlags() = " + ex.getFlags());
// => 重复标志 '0' -> getFlags() = 0
}
try {
    String.format("%##s", "x");
} catch (DuplicateFormatFlagsException ex) {
    System.out.println("重复标志 '#' -> getFlags() = " + ex.getFlags());
// => 重复标志 '#' -> getFlags() = #
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DuplicateFormatFlagsException#getFlags}}

## 参见

- {{Jref java.util.DuplicateFormatFlagsException#getMessage}}：把标志集合格式化为消息文本
- {{Jref java.util.DuplicateFormatFlagsException#DuplicateFormatFlagsException}}：构造器，保存标志集合
- [`DuplicateFormatFlagsException`](../index.md)：这个类型的全部成员
