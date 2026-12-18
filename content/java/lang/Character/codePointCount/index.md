---
title: codePointCount()
compat: java.lang.Character#codePointCount
---

# codePointCount()

```java
public static int codePointCount(CharSequence sequence, int beginIndex, int endIndex)
public static int codePointCount(char[] array, int offset, int count)
```

## 描述

`Character` 的 **`codePointCount`** 方法统计指定范围里的 Unicode 码点个数：合法代理对算作 1 个码点，不成对的代理项也各自算 1 个码点。

- `codePointCount(CharSequence, int, int)`：统计半开区间 `[beginIndex, endIndex)`。
- `codePointCount(char[], int, int)`：统计子数组 `[offset, offset + count)`。

## 参数

<dl class="api-list">
<dt><code>sequence</code></dt>
<dd>要统计的字符序列（<code>CharSequence</code>，例如 <code>String</code>）。</dd>
<dt><code>beginIndex</code></dt>
<dd>范围中第一个 <code>char</code> 的下标（包含）。</dd>
<dt><code>endIndex</code></dt>
<dd>范围中最后一个 <code>char</code> 之后的下标（不包含）。范围内 <code>char</code> 的个数为 <code>endIndex - beginIndex</code>。</dd>
<dt><code>array</code></dt>
<dd>要统计的 <code>char</code> 数组。</dd>
<dt><code>offset</code></dt>
<dd>子数组第一个 <code>char</code> 的下标（包含）。</dd>
<dt><code>count</code></dt>
<dd>子数组的长度，以 <code>char</code> 为单位。</dd>
</dl>

## 返回值

返回 `int`，指定范围内的 Unicode 码点个数。返回值是基本类型，不涉及返回原对象。

- 范围内的合法代理对合并计为 1 个码点；不成对的代理项每个单独计 1。
- 范围为空（`beginIndex == endIndex` 或 `count == 0`）时返回 `0`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `sequence` 或 `array` 为 `null` | `NullPointerException` |
| 序列重载：`beginIndex < 0`，或 `endIndex > sequence.length()`，或 `beginIndex > endIndex` | `IndexOutOfBoundsException` |
| 数组重载：`offset < 0`，或 `count < 0`，或 `offset + count > array.length` | `IndexOutOfBoundsException` |

## 示例

**统计码点个数**

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#codePointCount-basic -->
```java
String text3 = "A\uD83D\uDE00B";
System.out.println("text3.length()                -> " + text3.length());
// => text3.length()                -> 4
System.out.println("codePointCount(text3, 0, 4)   -> " + Character.codePointCount(text3, 0, 4));
// => codePointCount(text3, 0, 4)   -> 3
System.out.println("codePointCount(text3, 0, 2)   -> " + Character.codePointCount(text3, 0, 2)
        + "（范围截断，高代理单独算一个）");
// => codePointCount(text3, 0, 2)   -> 2（范围截断，高代理单独算一个）
System.out.println("codePointCount(text3, 1, 3)   -> " + Character.codePointCount(text3, 1, 3)
        + "（完整代理对算一个）");
// => codePointCount(text3, 1, 3)   -> 1（完整代理对算一个）
System.out.println("codePointCount(text3, 1, 1)   -> " + Character.codePointCount(text3, 1, 1));
// => codePointCount(text3, 1, 1)   -> 0
char[] array3 = text3.toCharArray();
System.out.println("codePointCount(array3, 0, 4)  -> " + Character.codePointCount(array3, 0, 4));
// => codePointCount(array3, 0, 4)  -> 3
System.out.println("codePointCount(array3, 1, 2)  -> " + Character.codePointCount(array3, 1, 2));
// => codePointCount(array3, 1, 2)  -> 1
```
<!-- /doctest -->

**越界参数**

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#codePointCount-out-of-bounds -->
```java
try {
    Character.codePointCount("abc", 2, 1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("beginIndex 大于 endIndex -> " + ex.getClass().getName());
// => beginIndex 大于 endIndex -> java.lang.IndexOutOfBoundsException
}
try {
    Character.codePointCount("abc", 0, 4);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("endIndex 大于 length     -> " + ex.getClass().getName());
// => endIndex 大于 length     -> java.lang.IndexOutOfBoundsException
}
try {
    char[] arrayCount = {'a', 'b', 'c'};
    Character.codePointCount(arrayCount, 2, 2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("offset + count 超界      -> " + ex.getClass().getName());
// => offset + count 超界      -> java.lang.IndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#codePointCount-CharSequence-int-int, java.lang.Character#codePointCount-char-int-int}}

## 参见

- {{Jref java.lang.Character#codePointAt}} —— 按下标取码点
- {{Jref java.lang.Character#codePointBefore}} —— 取下标之前的码点
- {{Jref java.lang.Character#charCount}} —— 单个码点占几个 `char`
- {{Jref java.lang.Character#offsetByCodePoints}} —— 按码点数移动下标
- [`Character`](../index.md) —— 这个类型的全部成员
