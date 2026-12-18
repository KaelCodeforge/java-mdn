---
title: highSurrogate()
compat: java.lang.Character#highSurrogate
---

# highSurrogate()

```java
public static char highSurrogate(int codePoint)
```

## 描述

`Character` 的 **`highSurrogate`** 方法返回 UTF-16 中表示指定增补字符的代理对的前导代理（高代理）代码单元。

如果 `isSupplementaryCodePoint(x)` 为 `true`，那么 `isHighSurrogate(highSurrogate(x))` 和 `toCodePoint(highSurrogate(x), lowSurrogate(x)) == x` 也一定成立。传入非增补字符时，返回的 `char` 是未指定的（不要依赖它的具体值），因此调用前应确认码点属于增补字符。方法不抛异常。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>增补字符（Unicode 码点）。</dd>
</dl>

## 返回值

返回 `char`，即该字符在 UTF-16 编码中代理对的高代理代码单元；对合法增补字符，结果落在高代理范围 `0xD800` 到 `0xDBFF` 内。返回值是基本类型，不涉及返回原对象。

## 示例

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#highSurrogate-basic -->
```java
char high = Character.highSurrogate(0x1F600);
char low = Character.lowSurrogate(0x1F600);
System.out.println("highSurrogate(0x1F600) -> " + (int) high
        + "（U+" + Integer.toHexString(high).toUpperCase() + "）");
// => highSurrogate(0x1F600) -> 55357（U+D83D）
System.out.println("lowSurrogate(0x1F600)  -> " + (int) low
        + "（U+" + Integer.toHexString(low).toUpperCase() + "）");
// => lowSurrogate(0x1F600)  -> 56832（U+DE00）
System.out.println("isHighSurrogate(high)  -> " + Character.isHighSurrogate(high));
// => isHighSurrogate(high)  -> true
System.out.println("toCodePoint(high, low) -> " + Character.toCodePoint(high, low)
        + "（U+" + Integer.toHexString(Character.toCodePoint(high, low)).toUpperCase() + "）");
// => toCodePoint(high, low) -> 128512（U+1F600）
System.out.println("highSurrogate(0x10000) -> U+"
        + Integer.toHexString(Character.highSurrogate(0x10000)).toUpperCase());
// => highSurrogate(0x10000) -> U+D800
System.out.println("highSurrogate(0x10FFFF) -> U+"
        + Integer.toHexString(Character.highSurrogate(0x10FFFF)).toUpperCase());
// => highSurrogate(0x10FFFF) -> U+DBFF
System.out.println("与 toChars 的首个 char 一致 -> "
        + (Character.highSurrogate(0x1F600) == Character.toChars(0x1F600)[0]));
// => 与 toChars 的首个 char 一致 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#highSurrogate}}

## 参见

- {{Jref java.lang.Character#lowSurrogate}} —— 取同一个增补字符的低代理
- {{Jref java.lang.Character#toCodePoint}} —— 把代理对还原成增补码点
- {{Jref java.lang.Character#isSupplementaryCodePoint}} —— 判断码点是否为增补字符
- {{Jref java.lang.Character#toChars}} —— 一次取得完整的代理对
- [`Character`](../index.md) —— 这个类型的全部成员
