---
title: MAX_HIGH_SURROGATE
compat: java.lang.Character#MAX_HIGH_SURROGATE
---

# MAX_HIGH_SURROGATE

```java
public static final char MAX_HIGH_SURROGATE
```

## 描述

UTF-16 编码中高代理项（high-surrogate code unit，也称前导代理项 leading-surrogate）的最大值，常量 `\uDBFF`。高代理项的范围是 `\uD800` 到 `\uDBFF`，紧跟在低代理项之前组成代理对。

## 字段值

类型 `char`，值为 `'\uDBFF'`（十进制 `56319`，`U+DBFF`）。`Character.isHighSurrogate` 用来判断某个 `char` 是否落在高代理范围内。

## 示例

<!-- doctest java/lang/Character/CharacterFieldLimitExamples.java#max-high-surrogate-basic -->
```java
System.out.println("MAX_HIGH_SURROGATE = " + (int) Character.MAX_HIGH_SURROGATE);
// => MAX_HIGH_SURROGATE = 56319
System.out.println(String.format("MAX_HIGH_SURROGATE 十六进制 = U+%04X", (int) Character.MAX_HIGH_SURROGATE));
// => MAX_HIGH_SURROGATE 十六进制 = U+DBFF
System.out.println("isHighSurrogate(MAX_HIGH_SURROGATE) -> "
        + Character.isHighSurrogate(Character.MAX_HIGH_SURROGATE));
// => isHighSurrogate(MAX_HIGH_SURROGATE) -> true
System.out.println("isSurrogate(MAX_HIGH_SURROGATE) -> "
        + Character.isSurrogate(Character.MAX_HIGH_SURROGATE));
// => isSurrogate(MAX_HIGH_SURROGATE) -> true
System.out.println("下一个 char 还是高代理吗 -> "
        + Character.isHighSurrogate((char) (Character.MAX_HIGH_SURROGATE + 1)));
// => 下一个 char 还是高代理吗 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#MAX_HIGH_SURROGATE}}

## 参见

- {{Jref java.lang.Character#MIN_HIGH_SURROGATE}}：高代理项的最小值
- {{Jref java.lang.Character#MAX_LOW_SURROGATE}}：低代理项的最大值，和它配对
- {{Jref java.lang.Character#isHighSurrogate}}：判断字符是否属于高代理范围
- [`Character`](../index.md)：这个类型的全部成员
