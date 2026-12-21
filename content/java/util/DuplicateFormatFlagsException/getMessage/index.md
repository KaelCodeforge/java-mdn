---
title: getMessage()
compat: java.util.DuplicateFormatFlagsException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

返回这个异常的详细消息字符串（`Throwable.getMessage()` 的一般约定：返回该 `Throwable` 实例的详细消息字符串，按约定可能为 `null`）。对本类而言，它把构造时传入的标志集合格式化为 `Flags = '<flags>'`。

该方法重写了 `Throwable.getMessage()`，返回 `String.format("Flags = '%s'", flags)` 的结果，其中 `flags` 是创建异常时保存的标志集合。由于构造器拒绝 `null`，返回的消息不会是 `null`；即使标志集合是空字符串，也会得到 `Flags = ''`。

## 返回值

返回 `String`，内容为 `Flags = '` 加上标志集合再加上 `'`。例如标志集合为 `"-#"` 时返回 `Flags = '-#'`，标志集合为空字符串时返回 `Flags = ''`。每次调用返回内容相同的字符串，不做本地化。

## 示例

**不同标志集合对应的消息**

<!-- doctest java/util/DuplicateFormatFlagsException/DuplicateFormatFlagsExceptionJob092.java#getMessage-basic -->
```java
DuplicateFormatFlagsException e = new DuplicateFormatFlagsException("-#");
System.out.println(e.getMessage());
// => Flags = '-#'
DuplicateFormatFlagsException empty = new DuplicateFormatFlagsException("");
System.out.println(empty.getMessage());
// => Flags = ''
System.out.println("两次读取内容一致: " + e.getMessage().equals(e.getMessage()));
// => 两次读取内容一致: true
```
<!-- /doctest -->

**Formatter 抛出时打印的消息**

<!-- doctest java/util/DuplicateFormatFlagsException/DuplicateFormatFlagsExceptionJob092.java#getMessage-from-formatter -->
```java
try {
    String.format("%++d", 3);
} catch (DuplicateFormatFlagsException ex) {
    System.out.println("重复标志 '+' -> " + ex.getMessage());
// => 重复标志 '+' -> Flags = '+'
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.DuplicateFormatFlagsException#getMessage}}

## 参见

- {{Jref java.util.DuplicateFormatFlagsException#getFlags}}：读取原始标志集合
- {{Jref java.util.DuplicateFormatFlagsException#DuplicateFormatFlagsException}}：构造器
- [`DuplicateFormatFlagsException`](../index.md)：这个类型的全部成员
