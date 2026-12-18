---
title: codePointAt()
compat: java.lang.Character#codePointAt
---

# codePointAt()

```java
public static int codePointAt(CharSequence sequence, int index)
public static int codePointAt(char[] array, int index)
public static int codePointAt(char[] array, int index, int limit)
```

## 描述

`Character` 的 **`codePointAt`** 方法返回字符序列或 `char` 数组在指定下标处的 Unicode 码点：如果该下标是高代理且紧随其后（且在范围内）的是低代理，就把代理对合并成增补码点返回；否则直接返回该下标处的 `char` 值。

- `codePointAt(CharSequence, int)` 与 `codePointAt(char[], int)`：可读取到序列或数组末尾。
- `codePointAt(char[], int, int)`：可读取范围以 `limit` 为上限，`limit` 把数组后半段挡在代理对合并之外。

## 参数

<dl class="api-list">
<dt><code>sequence</code></dt>
<dd>要检查的字符序列（<code>CharSequence</code>，例如 <code>String</code>）。</dd>
<dt><code>index</code></dt>
<dd>要转换的代码单元在 <code>sequence</code> 或 <code>array</code> 中的下标，从 0 开始。</dd>
<dt><code>array</code></dt>
<dd>要检查的 <code>char</code> 数组。</dd>
<dt><code>limit</code></dt>
<dd>数组中可用元素的上界（不包含）：只能使用下标小于 <code>limit</code> 的数组元素。合并代理对时不会越过这个上界。</dd>
</dl>

## 返回值

返回 `int` 类型的 Unicode 码点。返回值是基本类型，不涉及返回原对象。

- 下标处的 `char` 在代理对中位于高代理位置、下一个下标小于长度（或三参重载的 `limit`）、且下一个 `char` 是低代理时，返回合并后的增补码点。
- 其他情况返回下标处 `char` 本身的无符号值：单独的高代理或低代理会原样返回，不会被拒绝。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `sequence` 或 `array` 为 `null` | `NullPointerException` |
| `index` 为负数或不小于 `sequence.length()` | `IndexOutOfBoundsException`（`String` 上实际抛 `StringIndexOutOfBoundsException`） |
| `index` 为负数或不小于 `array.length` | `IndexOutOfBoundsException`（实际抛 `ArrayIndexOutOfBoundsException`） |
| 三参重载：`index >= limit`，或 `limit < 0`，或 `limit > array.length` | `IndexOutOfBoundsException` |

## 示例

**合并代理对与单字符取值**

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#codePointAt-basic -->
```java
String text = "A\uD83D\uDE00B";
System.out.println("text.length()             -> " + text.length());
// => text.length()             -> 4
System.out.println("codePointAt(text, 0)      -> " + Character.codePointAt(text, 0) + "（'A'）");
// => codePointAt(text, 0)      -> 65（'A'）
System.out.println("codePointAt(text, 1)      -> " + Character.codePointAt(text, 1)
        + "（U+" + Integer.toHexString(Character.codePointAt(text, 1)).toUpperCase() + "）");
// => codePointAt(text, 1)      -> 128512（U+1F600）
System.out.println("codePointAt(text, 2)      -> " + Character.codePointAt(text, 2)
        + "（U+" + Integer.toHexString(Character.codePointAt(text, 2)).toUpperCase() + "，低代理单独返回）");
// => codePointAt(text, 2)      -> 56832（U+DE00，低代理单独返回）
System.out.println("codePointAt(text, 3)      -> " + Character.codePointAt(text, 3) + "（'B'）");
// => codePointAt(text, 3)      -> 66（'B'）
char[] array = text.toCharArray();
System.out.println("codePointAt(array, 1)     -> " + Character.codePointAt(array, 1));
// => codePointAt(array, 1)     -> 128512
System.out.println("codePointAt(array, 1, 2)  -> " + Character.codePointAt(array, 1, 2)
        + "（U+" + Integer.toHexString(Character.codePointAt(array, 1, 2)).toUpperCase()
        + "，limit 截断了代理对）");
// => codePointAt(array, 1, 2)  -> 55357（U+D83D，limit 截断了代理对）
```
<!-- /doctest -->

**越界与空数组引用**

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#codePointAt-out-of-bounds -->
```java
try {
    Character.codePointAt("AB", -1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("codePointAt(\"AB\", -1) -> " + ex.getClass().getName());
// => codePointAt("AB", -1) -> java.lang.StringIndexOutOfBoundsException
}
try {
    Character.codePointAt("AB", 2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("codePointAt(\"AB\", 2)  -> " + ex.getClass().getName());
// => codePointAt("AB", 2)  -> java.lang.StringIndexOutOfBoundsException
}
try {
    char[] arrayLimit = {'A', 'B'};
    Character.codePointAt(arrayLimit, 0, 3);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("limit 大于数组长度      -> " + ex.getClass().getName());
// => limit 大于数组长度      -> java.lang.IndexOutOfBoundsException
}
try {
    Character.codePointAt((CharSequence) null, 0);
} catch (NullPointerException ex) {
    System.out.println("sequence 为 null        -> " + ex.getClass().getName());
// => sequence 为 null        -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#codePointAt-CharSequence-int, java.lang.Character#codePointAt-char-int, java.lang.Character#codePointAt-char-int-int}}

## 参见

- {{Jref java.lang.Character#codePointBefore}} —— 取指定下标之前的码点
- {{Jref java.lang.Character#codePointCount}} —— 统计范围内的码点个数
- {{Jref java.lang.Character#toCodePoint}} —— 把代理对直接换算成增补码点
- {{Jref java.lang.Character#isHighSurrogate}} —— 判断是否为高代理
- [`Character`](../index.md) —— 这个类型的全部成员
