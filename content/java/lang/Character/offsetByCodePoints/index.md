---
title: offsetByCodePoints()
compat: java.lang.Character#offsetByCodePoints
---

# offsetByCodePoints()

`Character` 的 **`offsetByCodePoints`** 从给定下标出发，按**码点**（而不是 `char`）偏移 `codePointOffset` 个位置，返回偏移后的下标。范围中不成对的代理项各计作一个码点。

```java
public static int offsetByCodePoints(CharSequence sequence, int index, int codePointOffset)
public static int offsetByCodePoints(char[] array, int start, int count, int index, int codePointOffset)
```

有两个重载：一个处理任意 `CharSequence`（如 `String`），另一个处理 `char[]` 的一段子数组（由 `start` 和 `count` 指定）。

## 参数

<dl class="api-list">
<dt><code>sequence</code></dt>
<dd>字符序列。</dd>
<dt><code>index</code></dt>
<dd>起算的下标。</dd>
<dt><code>codePointOffset</code></dt>
<dd>要偏移的码点数，可正可负。</dd>
<dt><code>array</code></dt>
<dd>字符数组。</dd>
<dt><code>start</code></dt>
<dd>子数组第一个 <code>char</code> 的下标。</dd>
<dt><code>count</code></dt>
<dd>子数组的长度（以 <code>char</code> 计）。</dd>
</dl>

## 返回值

返回偏移后的下标（`int`，相对整个 `sequence` 或整个 `array` 的位置）。`codePointOffset` 为 0 时原样返回 `index`；负数表示向前数。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index > sequence.length()` | `IndexOutOfBoundsException` |
| 偏移超出序列两端 | `IndexOutOfBoundsException` |
| `sequence` 为 `null` | `NullPointerException` |
| `start < 0`、`count < 0`、`count > array.length - start` | `IndexOutOfBoundsException` |
| `index < start` 或 `index > start + count` | `IndexOutOfBoundsException` |
| 数组重载偏移超出子数组两端 | `IndexOutOfBoundsException` |

## 示例

## 示例

<!-- doctest java/lang/Character/CharacterJob005CodeUnits.java#offsetByCodePoints-basic -->
```java
String text = "A\uD83D\uDE00B";
System.out.println("text 长度（char 数） -> " + text.length());
// => text 长度（char 数） -> 4
System.out.println("offsetByCodePoints(text, 0, 1) -> " + Character.offsetByCodePoints(text, 0, 1));
// => offsetByCodePoints(text, 0, 1) -> 1
System.out.println("offsetByCodePoints(text, 0, 2) -> " + Character.offsetByCodePoints(text, 0, 2));
// => offsetByCodePoints(text, 0, 2) -> 3
System.out.println("offsetByCodePoints(text, 3, 1) -> " + Character.offsetByCodePoints(text, 3, 1));
// => offsetByCodePoints(text, 3, 1) -> 4
System.out.println("offsetByCodePoints(text, 4, -1) -> " + Character.offsetByCodePoints(text, 4, -1));
// => offsetByCodePoints(text, 4, -1) -> 3
System.out.println("offsetByCodePoints(text, 3, -1) -> " + Character.offsetByCodePoints(text, 3, -1));
// => offsetByCodePoints(text, 3, -1) -> 1
char[] array = {'X', 'A', '\uD83D', '\uDE00', 'B', 'Y'};
System.out.println("array: start=1,count=4,index=1,+1 -> "
        + Character.offsetByCodePoints(array, 1, 4, 1, 1));
// => array: start=1,count=4,index=1,+1 -> 2
System.out.println("array: start=1,count=4,index=1,+2 -> "
        + Character.offsetByCodePoints(array, 1, 4, 1, 2));
// => array: start=1,count=4,index=1,+2 -> 4
System.out.println("array: start=1,count=4,index=4,-1 -> "
        + Character.offsetByCodePoints(array, 1, 4, 4, -1));
// => array: start=1,count=4,index=4,-1 -> 2
```
<!-- /doctest -->

## 示例

<!-- doctest java/lang/Character/CharacterJob005CodeUnits.java#offsetByCodePoints-out-of-bounds -->
```java
String text2 = "A\uD83D\uDE00B";
try {
    Character.offsetByCodePoints(text2, -1, 1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index = -1 -> " + ex.getClass().getName());
// => index = -1 -> java.lang.IndexOutOfBoundsException
}
try {
    Character.offsetByCodePoints(text2, 0, 5);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("offset 超出末尾 -> " + ex.getClass().getName());
// => offset 超出末尾 -> java.lang.IndexOutOfBoundsException
}
try {
    char[] array2 = {'A', 'B'};
    Character.offsetByCodePoints(array2, 0, 1, 0, 2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("数组偏移超出子数组 -> " + ex.getClass().getName());
// => 数组偏移超出子数组 -> java.lang.IndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#offsetByCodePoints-CharSequence-int-int, java.lang.Character#offsetByCodePoints-char-int-int-int-int}}

## 参见

- {{Jref java.lang.Character#codePointCount}} —— 数一段范围里有多少个码点
- {{Jref java.lang.Character#toCodePoint}} —— 代理对转码点
- [`Character`](../index.md) —— 这个类型的全部成员
