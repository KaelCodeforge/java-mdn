---
title: codePointBefore()
compat: java.lang.Character#codePointBefore
---

# codePointBefore()

```java
public static int codePointBefore(CharSequence sequence, int index)
public static int codePointBefore(char[] array, int index)
public static int codePointBefore(char[] array, int index, int start)
```

## 描述

`Character` 的 **`codePointBefore`** 方法返回字符序列或 `char` 数组中紧挨在指定下标之前的 Unicode 码点：如果 `index - 1` 处是低代理、`index - 2` 处（未越过下界）是高代理，就把代理对合并成增补码点返回；否则返回 `index - 1` 处的 `char` 值。

## 参数

<dl class="api-list">
<dt><code>sequence</code></dt>
<dd>要检查的 <code>CharSequence</code> 实例（例如 <code>String</code>）。</dd>
<dt><code>index</code></dt>
<dd>下标边界：返回的是该下标<strong>之前</strong>的码点（取值时从 <code>index - 1</code> 开始往前看）。</dd>
<dt><code>array</code></dt>
<dd>要检查的 <code>char</code> 数组。</dd>
<dt><code>start</code></dt>
<dd>数组中可用元素的起始下标（包含）：合并代理对时不会越过 <code>start</code>。</dd>
</dl>

## 返回值

返回 `int` 类型的码点，即下标 `index` 之前那个字符的值。返回值是基本类型，不涉及返回原对象。

- 当 `index - 1` 处的 `char` 是低代理、`index - 2` 不小于下界（两参重载为 0，三参重载为 `start`）、且 `index - 2` 处是高代理时，返回合并后的增补码点。
- 其他情况返回 `index - 1` 处 `char` 的无符号值；单独的低代理原样返回。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `sequence` 或 `array` 为 `null` | `NullPointerException` |
| `index < 1` 或 `index > sequence.length()` | `IndexOutOfBoundsException`（`String` 上实际抛 `StringIndexOutOfBoundsException`） |
| `index < 1` 或 `index > array.length` | `IndexOutOfBoundsException`（实际抛 `ArrayIndexOutOfBoundsException`） |
| 三参重载：`index <= start`，或 `index > array.length`，或 `start < 0`，或 `start >= array.length` | `IndexOutOfBoundsException` |

## 示例

**从下标往前取码点**

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#codePointBefore-basic -->
```java
String text2 = "A\uD83D\uDE00B";
System.out.println("codePointBefore(text2, 1)    -> " + Character.codePointBefore(text2, 1) + "（'A'）");
// => codePointBefore(text2, 1)    -> 65（'A'）
System.out.println("codePointBefore(text2, 2)    -> " + Character.codePointBefore(text2, 2)
        + "（低代理单独返回）");
// => codePointBefore(text2, 2)    -> 55357（低代理单独返回）
System.out.println("codePointBefore(text2, 3)    -> " + Character.codePointBefore(text2, 3)
        + "（U+" + Integer.toHexString(Character.codePointBefore(text2, 3)).toUpperCase() + "）");
// => codePointBefore(text2, 3)    -> 128512（U+1F600）
System.out.println("codePointBefore(text2, 4)    -> " + Character.codePointBefore(text2, 4) + "（'B'）");
// => codePointBefore(text2, 4)    -> 66（'B'）
char[] array2 = text2.toCharArray();
System.out.println("codePointBefore(array2, 3)   -> " + Character.codePointBefore(array2, 3));
// => codePointBefore(array2, 3)   -> 128512
System.out.println("codePointBefore(array2, 3, 1) -> " + Character.codePointBefore(array2, 3, 1));
// => codePointBefore(array2, 3, 1) -> 128512
System.out.println("codePointBefore(array2, 3, 2) -> " + Character.codePointBefore(array2, 3, 2)
        + "（start 截断了代理对）");
// => codePointBefore(array2, 3, 2) -> 56832（start 截断了代理对）
```
<!-- /doctest -->

**越界与 start 边界**

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#codePointBefore-out-of-bounds -->
```java
try {
    Character.codePointBefore("AB", 0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("codePointBefore(\"AB\", 0) -> " + ex.getClass().getName());
// => codePointBefore("AB", 0) -> java.lang.StringIndexOutOfBoundsException
}
try {
    Character.codePointBefore("AB", 3);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index 大于 length         -> " + ex.getClass().getName());
// => index 大于 length         -> java.lang.StringIndexOutOfBoundsException
}
try {
    char[] arrayBefore = {'A', 'B'};
    Character.codePointBefore(arrayBefore, 1, 1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index 不大于 start        -> " + ex.getClass().getName());
// => index 不大于 start        -> java.lang.IndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#codePointBefore-CharSequence-int, java.lang.Character#codePointBefore-char-int, java.lang.Character#codePointBefore-char-int-int}}

## 参见

- {{Jref java.lang.Character#codePointAt}} —— 取指定下标处的码点
- {{Jref java.lang.Character#codePointCount}} —— 统计范围内的码点个数
- {{Jref java.lang.Character#highSurrogate}} —— 取增补字符的高代理
- {{Jref java.lang.Character#lowSurrogate}} —— 取增补字符的低代理
- [`Character`](../index.md) —— 这个类型的全部成员
