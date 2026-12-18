---
title: isSupplementaryCodePoint()
compat: java.lang.Character#isSupplementaryCodePoint
---

# isSupplementaryCodePoint()

```java
public static boolean isSupplementaryCodePoint(int codePoint)
```

## 描述

判断给定的 Unicode 码点是否落在增补字符范围内，即 `0x10000`（`MIN_SUPPLEMENTARY_CODE_POINT`）到 `0x10FFFF`（`MAX_CODE_POINT`）之间。增补字符在 UTF-16 中需要一对代理项 `char` 表示，超出基本多文种平面。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

码点在 `MIN_SUPPLEMENTARY_CODE_POINT` 到 `MAX_CODE_POINT` 之间（含两端）时返回 `true`，否则返回 `false`；基本多文种平面内的码点（如 `0xFFFF`）以及越界值（负数、`0x110000`）都返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isSupplementaryCodePoint-basic -->
```java
System.out.println("isSupplementaryCodePoint(0xFFFF)  -> " + Character.isSupplementaryCodePoint(0xFFFF));
// => isSupplementaryCodePoint(0xFFFF)  -> false
System.out.println("isSupplementaryCodePoint(0x10000) -> " + Character.isSupplementaryCodePoint(0x10000));
// => isSupplementaryCodePoint(0x10000) -> true
System.out.println("isSupplementaryCodePoint(0x1F600) -> " + Character.isSupplementaryCodePoint(0x1F600));
// => isSupplementaryCodePoint(0x1F600) -> true
System.out.println("isSupplementaryCodePoint(0x10FFFF) -> " + Character.isSupplementaryCodePoint(0x10FFFF));
// => isSupplementaryCodePoint(0x10FFFF) -> true
System.out.println("isSupplementaryCodePoint(0x110000) -> " + Character.isSupplementaryCodePoint(0x110000));
// => isSupplementaryCodePoint(0x110000) -> false
System.out.println("isSupplementaryCodePoint(-1)      -> " + Character.isSupplementaryCodePoint(-1));
// => isSupplementaryCodePoint(-1)      -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isSupplementaryCodePoint}}

## 参见

- {{Jref java.lang.Character#isBmpCodePoint}} —— 判断是否在基本多文种平面内
- {{Jref java.lang.Character#isValidCodePoint}} —— 判断是否为合法 Unicode 码点
- {{Jref java.lang.Character#charCount}} —— 该码点需要几个 `char` 表示
- [`Character`](../index.md) —— 这个类型的全部成员
