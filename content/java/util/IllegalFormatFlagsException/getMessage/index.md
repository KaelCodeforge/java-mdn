---
title: getMessage()
compat: java.util.IllegalFormatFlagsException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

返回此异常的详细消息：把非法的标志集合按 `Flags = '<标志>'` 的格式拼成一个字符串。

官方 javadoc（继承自 `Throwable`）的通用约定是：返回此 throwable 的详细消息字符串；对应 `@return` 为「此 `Throwable` 实例的详细消息字符串」，并且**可能为 `null`**。本类重写了该方法，始终返回非 `null` 的详细消息。

实现等价于 `"Flags = '" + flags + "'"`，其中 `flags` 是构造时传入并由 `getFlags()` 返回的字符串。

## 返回值

返回非 `null` 的 `String`，格式为 `Flags = '<标志>'`，标志两侧各有一个单引号（`Throwable.getMessage()` 的通用约定是返回值可能为 `null`，本类的重写实现不会返回 `null`）。每次调用都会重新拼接消息；它只用于展示，不包含堆栈信息。

## 示例

<!-- doctest java/util/IllegalFormatFlagsException/IllegalFormatFlagsBasics.java#getMessage -->
```java
System.out.println(new IllegalFormatFlagsException("+ ").getMessage());
// => Flags = '+ '
System.out.println(new IllegalFormatFlagsException("-0").getMessage());
// => Flags = '-0'
try {
    String.format("%+ d", 1);
} catch (IllegalFormatFlagsException ex) {
    System.out.println("抛出时的 getMessage(): " + ex.getMessage());
// => 抛出时的 getMessage(): Flags = '+ '
}
```
<!-- /doctest -->

无论直接构造还是由 `String.format` 抛出，消息都是 `Flags = '<标志>'`；`%+ d` 的标志为 `+ `，所以消息是 `Flags = '+ '`。

## 版本兼容性

{{Compat java.util.IllegalFormatFlagsException#getMessage}}

## 参见

- {{Jref java.util.IllegalFormatFlagsException#getFlags}} —— 消息里的标志来源
- {{Jref java.util.IllegalFormatFlagsException#IllegalFormatFlagsException}} —— 构造异常并保存标志集合
- [`IllegalFormatFlagsException`](../index.md) —— 这个类型的全部成员
