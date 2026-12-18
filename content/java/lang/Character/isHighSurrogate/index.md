---
title: isHighSurrogate()
compat: java.lang.Character#isHighSurrogate
---

# isHighSurrogate()

```java
public static boolean isHighSurrogate(char character)
```

## 描述

判断给定的 `char` 是否是 Unicode 高代理项代码单元（high-surrogate code unit，也叫 leading-surrogate code unit）。这类值本身不代表字符，而是在 UTF-16 编码中与低代理项配对，用来表示增补字符。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的 <code>char</code> 值。</dd>
</dl>

## 返回值

`char` 值落在 `MIN_HIGH_SURROGATE`（`0xD800`）到 `MAX_HIGH_SURROGATE`（`0xDBFF`）之间（含两端）时返回 `true`，否则返回 `false`。返回布尔值，不修改或转换参数字符。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isHighSurrogate-basic -->
```java
char[] emoji = Character.toChars(0x1F600);
System.out.println("emoji 高半 isHighSurrogate -> " + Character.isHighSurrogate(emoji[0]));
// => emoji 高半 isHighSurrogate -> true
System.out.println("emoji 低半 isHighSurrogate -> " + Character.isHighSurrogate(emoji[1]));
// => emoji 低半 isHighSurrogate -> false
System.out.println("isHighSurrogate('a') -> " + Character.isHighSurrogate('a'));
// => isHighSurrogate('a') -> false
System.out.println("isHighSurrogate(0xD800) -> " + Character.isHighSurrogate((char) 0xD800));
// => isHighSurrogate(0xD800) -> true
System.out.println("isHighSurrogate(0xDBFF) -> " + Character.isHighSurrogate((char) 0xDBFF));
// => isHighSurrogate(0xDBFF) -> true
System.out.println("isHighSurrogate(0xDC00) -> " + Character.isHighSurrogate((char) 0xDC00));
// => isHighSurrogate(0xDC00) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isHighSurrogate}}

## 参见

- {{Jref java.lang.Character#isLowSurrogate}} —— 判断低代理项代码单元
- {{Jref java.lang.Character#isSurrogatePair}} —— 判断一对 `char` 是否构成有效代理对
- {{Jref java.lang.Character#isSurrogate}} —— 判断是否为任意代理项
- [`Character`](../index.md) —— 这个类型的全部成员
