---
title: MAX_LOW_SURROGATE
compat: java.lang.Character#MAX_LOW_SURROGATE
---

# MAX_LOW_SURROGATE

```java
public static final char MAX_LOW_SURROGATE
```

## 描述

UTF-16 编码中低代理项（low-surrogate code unit，也称尾随代理项 trailing-surrogate）的最大值，常量 `\uDFFF`。低代理项的范围是 `\uDC00` 到 `\uDFFF`，必须跟在一个高代理项之后组成代理对，才能表示增补字符。

## 字段值

类型 `char`，值为 `'\uDFFF'`（十进制 `57343`，`U+DFFF`）。它与 `MAX_HIGH_SURROGATE` 组成的一对可表示的最大码点正是 `MAX_CODE_POINT`（`U+10FFFF`）。

## 示例

<!-- doctest java/lang/Character/CharacterFieldLimitExamples.java#max-low-surrogate-basic -->
```java
System.out.println("MAX_LOW_SURROGATE = " + (int) Character.MAX_LOW_SURROGATE);
// => MAX_LOW_SURROGATE = 57343
System.out.println(String.format("MAX_LOW_SURROGATE 十六进制 = U+%04X", (int) Character.MAX_LOW_SURROGATE));
// => MAX_LOW_SURROGATE 十六进制 = U+DFFF
System.out.println("isLowSurrogate(MAX_LOW_SURROGATE) -> "
        + Character.isLowSurrogate(Character.MAX_LOW_SURROGATE));
// => isLowSurrogate(MAX_LOW_SURROGATE) -> true
System.out.println("isSurrogatePair(MAX_HIGH_SURROGATE, MAX_LOW_SURROGATE) -> "
        + Character.isSurrogatePair(Character.MAX_HIGH_SURROGATE, Character.MAX_LOW_SURROGATE));
// => isSurrogatePair(MAX_HIGH_SURROGATE, MAX_LOW_SURROGATE) -> true
System.out.println("这对代理拼出的码点 = "
        + String.format("U+%06X", Character.toCodePoint(Character.MAX_HIGH_SURROGATE, Character.MAX_LOW_SURROGATE)));
// => 这对代理拼出的码点 = U+10FFFF
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MAX_LOW_SURROGATE}}

## 参见

- {{Jref java.lang.Character#MIN_LOW_SURROGATE}}：低代理项的最小值
- {{Jref java.lang.Character#MAX_HIGH_SURROGATE}}：高代理项的最大值，和它配对
- {{Jref java.lang.Character#isLowSurrogate}}：判断字符是否属于低代理范围
- [`Character`](../index.md)：这个类型的全部成员
