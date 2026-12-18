---
title: isBmpCodePoint()
compat: java.lang.Character#isBmpCodePoint
---

# isBmpCodePoint()

```java
public static boolean isBmpCodePoint(int codePoint)
```

## 描述

`Character` 的 **`isBmpCodePoint`** 方法判断指定码点是否位于基本多文种平面（BMP，Basic Multilingual Plane）内：在 BMP 内的码点可以用单个 `char` 表示。

BMP 外的增补字符在 UTF-16 里需要两个 `char` 表示，需要几个 `char` 可以用 `charCount` 查询。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>要检测的字符（Unicode 码点）。</dd>
</dl>

## 返回值

返回 `boolean`：码点在 `MIN_VALUE`（`0x0000`）到 `MAX_VALUE`（`0xFFFF`）之间（含两端）时返回 `true`，否则返回 `false`。负数、大于 `0xFFFF` 的码点（包括 `0x10000` 到 `0x10FFFF` 的增补字符以及超过 `0x10FFFF` 的非法值）都返回 `false`。返回值是基本类型，不涉及返回原对象。方法不抛异常。

## 示例

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#isBmpCodePoint-basic -->
```java
System.out.println("isBmpCodePoint('A')      -> " + Character.isBmpCodePoint('A'));
// => isBmpCodePoint('A')      -> true
System.out.println("isBmpCodePoint(0xFFFF)   -> " + Character.isBmpCodePoint(0xFFFF));
// => isBmpCodePoint(0xFFFF)   -> true
System.out.println("isBmpCodePoint(0x10000)  -> " + Character.isBmpCodePoint(0x10000));
// => isBmpCodePoint(0x10000)  -> false
System.out.println("isBmpCodePoint(0x1F600)  -> " + Character.isBmpCodePoint(0x1F600));
// => isBmpCodePoint(0x1F600)  -> false
System.out.println("isBmpCodePoint(0x10FFFF) -> " + Character.isBmpCodePoint(0x10FFFF));
// => isBmpCodePoint(0x10FFFF) -> false
System.out.println("isBmpCodePoint(-1)       -> " + Character.isBmpCodePoint(-1));
// => isBmpCodePoint(-1)       -> false
System.out.println("charCount(0x1F600)       -> " + Character.charCount(0x1F600)
        + "（BMP 之外需要两个 char）");
// => charCount(0x1F600)       -> 2（BMP 之外需要两个 char）
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isBmpCodePoint}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 单个码点占几个 `char`
- {{Jref java.lang.Character#isValidCodePoint}} —— 判断码点是否合法
- {{Jref java.lang.Character#isSupplementaryCodePoint}} —— 判断是否为增补字符
- {{Jref java.lang.Character#MIN_VALUE}} / {{Jref java.lang.Character#MAX_VALUE}} —— BMP 码点的上下界
- [`Character`](../index.md) —— 这个类型的全部成员
