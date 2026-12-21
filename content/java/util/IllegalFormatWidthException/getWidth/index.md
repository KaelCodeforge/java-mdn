---
title: getWidth()
compat: java.util.IllegalFormatWidthException#getWidth
---

# getWidth()

```java
public int getWidth()
```

## 描述

返回导致异常的宽度值。

返回值就是构造异常时传入的宽度值，类型为 `int`；由 `String.format` 抛出时，它是格式说明符里表示宽度的那个数字或解析后的结果，例如 `"%10n"` 得到 `10`，溢出宽度得到 `-2147483648`。

## 返回值

返回 `int`（基本类型，不是 `String`）；该值就是构造时保存的宽度，构造器不做校验，所以也可能是 `0` 或负数。不存在 `null`，也不涉及返回原对象身份的问题。

## 示例

<!-- doctest java/util/IllegalFormatWidthException/IllegalFormatWidthBasics.java#getWidth -->
```java
System.out.println("new(0).getWidth(): " + new IllegalFormatWidthException(0).getWidth());
// => new(0).getWidth(): 0
System.out.println("new(25).getWidth(): " + new IllegalFormatWidthException(25).getWidth());
// => new(25).getWidth(): 25
try {
    String.format("%10n");
} catch (IllegalFormatWidthException ex) {
    System.out.println("真实异常的 getWidth(): " + ex.getWidth());
// => 真实异常的 getWidth(): 10
}
```
<!-- /doctest -->

直接构造时原样返回传入的 `int`；真实异常中，`%10n` 的 `getWidth()` 返回 `10`。

## 版本兼容性

{{Compat java.util.IllegalFormatWidthException#getWidth}}

## 参见

- {{Jref java.util.IllegalFormatWidthException#IllegalFormatWidthException}} —— 宽度值的来源
- {{Jref java.util.IllegalFormatWidthException#getMessage}} —— 宽度值在诊断消息中的呈现
- [`IllegalFormatWidthException`](../index.md) —— 这个类型的全部成员
