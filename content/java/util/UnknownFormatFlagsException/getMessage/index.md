---
title: getMessage()
compat: java.util.UnknownFormatFlagsException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

返回此 throwable 的详细消息字符串（本方法的 javadoc 继承自 `Throwable.getMessage`）。本类覆写为 `"Flags = " + flags`，即 `Flags = ` 后接标志字符串。

实现为 `"Flags = " + flags`，其中 `flags` 是构造时传入的标志字符串。例如标志 `!` 得到 `Flags = !`，标志 `!?` 得到 `Flags = !?`；标志是单个空格时，消息末尾会保留空白（`Flags =  `）。每次调用都会重新拼接一个字符串。

## 返回值

返回类型为 `String`。按 `Throwable.getMessage` 的一般约定，详细消息可能为 `null`；但本类总是返回非 `null` 的字符串，格式固定为 `Flags = <标志>`，标志字符串原样拼接，不加引号也不做转义。

## 示例

<!-- doctest java/util/UnknownFormatFlagsException/UnknownFormatFlagsBasics.java#getMessage -->
```java
System.out.println("new(\"!\").getMessage(): " + new UnknownFormatFlagsException("!").getMessage());
// => new("!").getMessage(): Flags = !
System.out.println("new(\"!?\").getMessage(): " + new UnknownFormatFlagsException("!?").getMessage());
// => new("!?").getMessage(): Flags = !?
System.out.println("消息格式固定为 Flags = <标志>: " + new UnknownFormatFlagsException("!").getMessage().equals("Flags = !"));
// => 消息格式固定为 Flags = <标志>: true
System.out.println("标志是空格时: [" + new UnknownFormatFlagsException(" ").getMessage() + "]");
// => 标志是空格时: [Flags =  ]
```
<!-- /doctest -->

消息模板固定，标志原样拼在 `Flags = ` 后面；标志为空格时，等号后一个空格再加标志本身的空格，放在方括号里可以看清末尾空白。

## 版本兼容性

{{Compat java.util.UnknownFormatFlagsException#getMessage}}

## 参见

- {{Jref java.util.UnknownFormatFlagsException#getFlags}} —— 消息里的标志来源
- {{Jref java.util.UnknownFormatFlagsException#UnknownFormatFlagsException}} —— 构造时传入标志
- [`UnknownFormatFlagsException`](../index.md) —— 这个类型的全部成员
