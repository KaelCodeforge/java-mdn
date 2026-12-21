---
title: lowSurrogate()
compat: java.lang.Character#lowSurrogate
---

# lowSurrogate()

```java
public static char lowSurrogate(int codePoint)
```

## 描述

`Character` 的 **`lowSurrogate`** 返回表示指定增补字符（Unicode 码点）的 UTF-16 代理对中的**尾代理**（低代理代码单元，trailing surrogate）。如果传入的不是增补字符（不是增补码点），返回的是一个未指定的 `char`。

若 `isSupplementaryCodePoint(x)` 为 `true`，则 `isLowSurrogate(lowSurrogate(x))` 以及 `toCodePoint(highSurrogate(x), lowSurrogate(x)) == x` 也一定成立。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>一个增补字符（Unicode 码点）。</dd>
</dl>

## 返回值

返回 `char`：在 UTF-16 编码中表示该字符的尾代理代码单元。本方法不抛异常；对非增补码点，返回的是一个未指定的 `char`，不要依赖其具体值。

## 版本兼容性

{{Compat java.lang.Character#lowSurrogate}}

## 参见

- {{Jref java.lang.Character#highSurrogate}} —— 取同一代理对的首代理
- {{Jref java.lang.Character#toCodePoint}} —— 把代理对还原成码点
- {{Jref java.lang.Character#isLowSurrogate}} —— 判断某个 `char` 是否低代理项
- {{Jref java.lang.Character#toChars}} —— 一次取出整个代理对
- [`Character`](../index.md) —— 这个类型的全部成员

## 示例

<!-- doctest java/lang/Character/CharacterJob005CodeUnits.java#lowSurrogate-basic -->
```java
char low = Character.lowSurrogate(0x1F600);
char high = Character.highSurrogate(0x1F600);
System.out.println("lowSurrogate(0x1F600) -> (int) " + (int) low + "，U+"
        + Integer.toHexString(low).toUpperCase());
// => lowSurrogate(0x1F600) -> (int) 56832，U+DE00
System.out.println("isLowSurrogate(low) -> " + Character.isLowSurrogate(low));
// => isLowSurrogate(low) -> true
System.out.println("highSurrogate(0x1F600) -> (int) " + (int) high + "，U+"
        + Integer.toHexString(high).toUpperCase());
// => highSurrogate(0x1F600) -> (int) 55357，U+D83D
System.out.println("toCodePoint(high, low) == 0x1F600 -> "
        + (Character.toCodePoint(high, low) == 0x1F600));
// => toCodePoint(high, low) == 0x1F600 -> true
char lowMin = Character.lowSurrogate(0x10000);
System.out.println("lowSurrogate(0x10000) -> U+" + Integer.toHexString(lowMin).toUpperCase());
// => lowSurrogate(0x10000) -> U+DC00
```
<!-- /doctest -->
