---
title: MAX_SURROGATE
compat: java.lang.Character#MAX_SURROGATE
---

# MAX_SURROGATE

```java
public static final char MAX_SURROGATE
```

## 描述

UTF-16 编码中代理项码元（surrogate code unit）的最大值，常量 `\uDFFF`。代理项范围从 `MIN_SURROGATE`（`\uD800`）到 `MAX_SURROGATE`（`\uDFFF`），涵盖高代理项和低代理项两段。

## 字段值

类型 `char`，值为 `'\uDFFF'`（十进制 `57343`，`U+DFFF`）。它与 `MAX_LOW_SURROGATE` 的值相同，表示整个代理项范围的上界，而不是高代理项的上界。

## 示例

<!-- doctest java/lang/Character/CharacterFieldLimitExamples.java#max-surrogate-basic -->
```java
System.out.println("MAX_SURROGATE = " + (int) Character.MAX_SURROGATE);
// => MAX_SURROGATE = 57343
System.out.println(String.format("MAX_SURROGATE 十六进制 = U+%04X", (int) Character.MAX_SURROGATE));
// => MAX_SURROGATE 十六进制 = U+DFFF
System.out.println("MAX_SURROGATE == MAX_LOW_SURROGATE -> "
        + (Character.MAX_SURROGATE == Character.MAX_LOW_SURROGATE));
// => MAX_SURROGATE == MAX_LOW_SURROGATE -> true
System.out.println("isSurrogate(MAX_SURROGATE) -> " + Character.isSurrogate(Character.MAX_SURROGATE));
// => isSurrogate(MAX_SURROGATE) -> true
System.out.println("isSurrogate(MAX_SURROGATE + 1) -> "
        + Character.isSurrogate((char) (Character.MAX_SURROGATE + 1)));
// => isSurrogate(MAX_SURROGATE + 1) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MAX_SURROGATE}}

## 参见

- {{Jref java.lang.Character#MIN_SURROGATE}}：代理项码元的最小值
- {{Jref java.lang.Character#MAX_LOW_SURROGATE}}：低代理项的最大值，与它数值相同
- {{Jref java.lang.Character#isSurrogate}}：判断字符是否属于任意代理项
- [`Character`](../index.md)：这个类型的全部成员
