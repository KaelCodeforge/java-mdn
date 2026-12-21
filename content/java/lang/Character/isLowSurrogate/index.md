---
title: isLowSurrogate()
compat: java.lang.Character#isLowSurrogate
---

# isLowSurrogate()

```java
public static boolean isLowSurrogate(char character)
```

## 描述

判断给定的 `char` 是否是 Unicode 低代理项代码单元（low-surrogate code unit，也叫 trailing-surrogate code unit）。这类值本身不代表字符，而是在 UTF-16 编码中与高代理项配对，用来表示增补字符。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的 <code>char</code> 值。</dd>
</dl>

## 返回值

`char` 值落在 `MIN_LOW_SURROGATE`（`0xDC00`）到 `MAX_LOW_SURROGATE`（`0xDFFF`）之间（含两端）时返回 `true`，否则返回 `false`。返回布尔值，不修改或转换参数字符。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isLowSurrogate-basic -->
```java
System.out.println("emoji 低半 isLowSurrogate -> " + Character.isLowSurrogate(emoji[1]));
// => emoji 低半 isLowSurrogate -> true
System.out.println("emoji 高半 isLowSurrogate -> " + Character.isLowSurrogate(emoji[0]));
// => emoji 高半 isLowSurrogate -> false
System.out.println("isLowSurrogate('a')  -> " + Character.isLowSurrogate('a'));
// => isLowSurrogate('a')  -> false
System.out.println("isLowSurrogate(0xDBFF) -> " + Character.isLowSurrogate((char) 0xDBFF));
// => isLowSurrogate(0xDBFF) -> false
System.out.println("isLowSurrogate(0xDC00) -> " + Character.isLowSurrogate((char) 0xDC00));
// => isLowSurrogate(0xDC00) -> true
System.out.println("isLowSurrogate(0xDFFF) -> " + Character.isLowSurrogate((char) 0xDFFF));
// => isLowSurrogate(0xDFFF) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isLowSurrogate}}

## 参见

- {{Jref java.lang.Character#isHighSurrogate}} —— 判断高代理项代码单元
- {{Jref java.lang.Character#isSurrogatePair}} —— 判断一对 `char` 是否构成有效代理对
- {{Jref java.lang.Character#isSurrogate}} —— 判断是否为任意代理项
- [`Character`](../index.md) —— 这个类型的全部成员
