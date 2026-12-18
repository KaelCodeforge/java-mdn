---
title: isValidCodePoint()
compat: java.lang.Character#isValidCodePoint
---

# isValidCodePoint()

`Character` 的 **`isValidCodePoint`** 判断一个 `int` 是不是合法的 Unicode 码点值：落在 `MIN_CODE_POINT`（0）到 `MAX_CODE_POINT`（`0x10FFFF`）之间（含两端）即为合法。

```java
public static boolean isValidCodePoint(int codePoint)
```

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>要测试的 Unicode 码点。</dd>
</dl>

## 返回值

码点在 `0` 到 `0x10FFFF` 之间时返回 `true`，否则（负数或大于 `0x10FFFF`）返回 `false`。不抛异常。

这个范围是整个 Unicode 码点空间，包含代理码点 `0xD800` 到 `0xDFFF`；它们不能单独出现在 UTF-16 文本里，但作为「码点值」仍然是合法的。需要判断能否直接放进单个 `char`，见 {{Jref java.lang.Character#isBmpCodePoint}}。

## 示例

## 示例

<!-- doctest java/lang/Character/CharacterJob005CodeUnits.java#isValidCodePoint-basic -->
```java
System.out.println("isValidCodePoint(0) -> " + Character.isValidCodePoint(0));
// => isValidCodePoint(0) -> true
System.out.println("isValidCodePoint(0xD800) -> " + Character.isValidCodePoint(0xD800) + "（代理区也算合法码点）");
// => isValidCodePoint(0xD800) -> true（代理区也算合法码点）
System.out.println("isValidCodePoint(0x10FFFF) -> " + Character.isValidCodePoint(0x10FFFF));
// => isValidCodePoint(0x10FFFF) -> true
System.out.println("isValidCodePoint(0x110000) -> " + Character.isValidCodePoint(0x110000));
// => isValidCodePoint(0x110000) -> false
System.out.println("isValidCodePoint(-1) -> " + Character.isValidCodePoint(-1));
// => isValidCodePoint(-1) -> false
System.out.println("范围 [" + Character.MIN_CODE_POINT + ", " + Character.MAX_CODE_POINT + "]");
// => 范围 [0, 1114111]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isValidCodePoint}}

## 参见

- {{Jref java.lang.Character#isBmpCodePoint}} —— 能否放进单个 `char`
- {{Jref java.lang.Character#isSupplementaryCodePoint}} —— 是否为增补码点
- {{Jref java.lang.Character#toChars}} —— 把码点转成 UTF-16 表示
- [`Character`](../index.md) —— 这个类型的全部成员
