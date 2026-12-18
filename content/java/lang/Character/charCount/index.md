---
title: charCount()
compat: java.lang.Character#charCount
---

# charCount()

```java
public static int charCount(int codePoint)
```

## 描述

`Character` 的 **`charCount`** 方法返回表示指定码点需要多少个 `char`（UTF-16 代码单元）：增补字符需要 2 个，其余情况返回 1。

方法**不校验**传入值是不是合法 Unicode 码点：`charCount(-1)` 仍返回 `1`，`charCount(0x110000)` 仍返回 `2`。如果输入可能来自外部，应先用 {{Jref java.lang.Character#isValidCodePoint}} 校验。方法不抛异常。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>要检测的字符（Unicode 码点）。</dd>
</dl>

## 返回值

返回 `int`：

- 码点大于或等于 `0x10000`（增补字符范围）时返回 `2`。
- 其余情况返回 `1`。

## 示例

**BMP 内与 BMP 外的区别**

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#charCount-basic -->
```java
System.out.println("charCount('A')            -> " + Character.charCount('A'));
// => charCount('A')            -> 1
System.out.println("charCount(0xFFFF)         -> " + Character.charCount(0xFFFF));
// => charCount(0xFFFF)         -> 1
System.out.println("charCount(0x10000)        -> " + Character.charCount(0x10000));
// => charCount(0x10000)        -> 2
System.out.println("charCount(0x1F600)        -> " + Character.charCount(0x1F600));
// => charCount(0x1F600)        -> 2
System.out.println("isValidCodePoint(0x1F600) -> " + Character.isValidCodePoint(0x1F600));
// => isValidCodePoint(0x1F600) -> true
```
<!-- /doctest -->

**不做合法性校验**

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#charCount-no-validation -->
```java
System.out.println("charCount(-1)             -> " + Character.charCount(-1));
// => charCount(-1)             -> 1
System.out.println("isValidCodePoint(-1)      -> " + Character.isValidCodePoint(-1));
// => isValidCodePoint(-1)      -> false
System.out.println("charCount(0x110000)       -> " + Character.charCount(0x110000));
// => charCount(0x110000)       -> 2
System.out.println("isValidCodePoint(0x110000) -> " + Character.isValidCodePoint(0x110000));
// => isValidCodePoint(0x110000) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#charCount}}

## 参见

- {{Jref java.lang.Character#isValidCodePoint}} —— 判断码点是否落在合法范围
- {{Jref java.lang.Character#isSupplementaryCodePoint}} —— 判断是否为增补字符
- {{Jref java.lang.Character#isBmpCodePoint}} —— 判断是否在基本多文种平面内
- [`Character`](../index.md) —— 这个类型的全部成员
