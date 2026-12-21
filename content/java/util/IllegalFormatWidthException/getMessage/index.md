---
title: getMessage()
compat: java.util.IllegalFormatWidthException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

返回此 throwable 的详细消息字符串（按 `Throwable` 的通用约定，该值可能为 `null`）。本类覆写为返回不合法的宽度值的十进制字符串。

实现等价于 `Integer.toString(w)`，其中 `w` 是构造时传入并由 `getWidth()` 返回的宽度值。

## 返回值

返回非 `null` 的 `String`，内容就是宽度值的十进制表示（与 `Integer.toString(getWidth())` 相同），负数带前导 `-`。每次调用都会重新生成消息字符串；它只用于展示，不包含堆栈信息。

## 示例

<!-- doctest java/util/IllegalFormatWidthException/IllegalFormatWidthBasics.java#getMessage -->
```java
System.out.println(new IllegalFormatWidthException(8).getMessage());
// => 8
System.out.println("消息就是十进制的宽度值: " + new IllegalFormatWidthException(25).getMessage().equals("25"));
// => 消息就是十进制的宽度值: true
try {
    String.format("%10n");
} catch (IllegalFormatWidthException ex) {
    System.out.println("抛出时的 getMessage(): " + ex.getMessage());
// => 抛出时的 getMessage(): 10
}
```
<!-- /doctest -->

直接构造与由 `String.format` 抛出时，消息都只是宽度数字本身，例如 `8`、`10`。

## 版本兼容性

{{Compat java.util.IllegalFormatWidthException#getMessage}}

## 参见

- {{Jref java.util.IllegalFormatWidthException#getWidth}} —— 消息里的宽度值来源
- {{Jref java.util.IllegalFormatWidthException#IllegalFormatWidthException}} —— 构造异常并保存宽度值
- [`IllegalFormatWidthException`](../index.md) —— 这个类型的全部成员
