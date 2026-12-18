---
title: toChars()
compat: java.lang.Character#toChars
---

# toChars()

`Character` 的 **`toChars`** 把 Unicode 码点转成 UTF-16 表示：BMP（基本多文种平面）内的码点占 1 个 `char`，增补码点占一个由高代理和低代理组成的代理对（2 个 `char`）。

```java
public static char[] toChars(int codePoint)
public static int toChars(int codePoint, char[] destination, int destinationIndex)
```

第一个重载新建并返回 `char[]`；第二个重载把结果写入调用方提供的数组 `destination` 的 `destinationIndex` 处，并返回实际写入的 `char` 个数（BMP 返回 1，增补字符返回 2）。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>要转换的 Unicode 码点。</dd>
<dt><code>destination</code></dt>
<dd>用来存放该码点 UTF-16 表示的 <code>char</code> 数组。</dd>
<dt><code>destinationIndex</code></dt>
<dd>写入 <code>destination</code> 的起始下标。</dd>
</dl>

## 返回值

- `toChars(int)`：返回 `char[]`，内容是该码点的 UTF-16 表示；BMP 码点得到长度为 1 的数组，增补码点得到长度为 2 的代理对数组。
- `toChars(int, char[], int)`：返回写入的 `char` 个数。BMP 码点返回 1；增补码点返回 2（高代理写入 `destination[destinationIndex]`，低代理写入 `destination[destinationIndex + 1]`）。该重载总是写入调用方传入的同一个数组，不会新建数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `codePoint` 不是合法 Unicode 码点（小于 0 或大于 `0x10FFFF`） | `IllegalArgumentException` |
| `destination` 为 `null`（三参重载） | `NullPointerException` |
| `destinationIndex` 为负，或不小于 `destination.length` | `IndexOutOfBoundsException` |
| `destination` 从 `destinationIndex` 起放不下结果（放增补字符时只剩 1 个元素） | `IndexOutOfBoundsException` |

## 示例

## 示例

<!-- doctest java/lang/Character/CharacterJob005CodeUnits.java#toChars-basic -->
```java
char[] pair = Character.toChars(0x1F600);
System.out.println("toChars(0x1F600) 长度 -> " + pair.length);
// => toChars(0x1F600) 长度 -> 2
System.out.println("高代理 -> U+" + Integer.toHexString(pair[0]).toUpperCase()
        + "，低代理 -> U+" + Integer.toHexString(pair[1]).toUpperCase());
// => 高代理 -> U+D83D，低代理 -> U+DE00
char[] single = Character.toChars('A');
System.out.println("toChars('A') 长度 -> " + single.length + "，值 -> " + single[0]);
// => toChars('A') 长度 -> 1，值 -> A
char[] destination = new char[4];
int n1 = Character.toChars(0x1F600, destination, 0);
int n2 = Character.toChars('B', destination, 2);
System.out.println("写入代理对返回 -> " + n1 + "，写入 BMP 返回 -> " + n2);
// => 写入代理对返回 -> 2，写入 BMP 返回 -> 1
System.out.println("目标数组前 3 个 -> " + (int) destination[0] + ", "
        + (int) destination[1] + ", " + destination[2]);
// => 目标数组前 3 个 -> 55357, 56832, B
```
<!-- /doctest -->

## 示例

<!-- doctest java/lang/Character/CharacterJob005CodeUnits.java#toChars-invalid -->
```java
try {
    Character.toChars(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("toChars(-1) -> " + ex.getClass().getName());
// => toChars(-1) -> java.lang.IllegalArgumentException
}
try {
    Character.toChars(0x110000, new char[2], 0);
} catch (IllegalArgumentException ex) {
    System.out.println("toChars(0x110000, dst, 0) -> " + ex.getClass().getName());
// => toChars(0x110000, dst, 0) -> java.lang.IllegalArgumentException
}
try {
    Character.toChars(0x1F600, null, 0);
} catch (NullPointerException ex) {
    System.out.println("dst 为 null -> " + ex.getClass().getName());
// => dst 为 null -> java.lang.NullPointerException
}
try {
    Character.toChars(0x1F600, new char[1], 0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("dst 放不下代理对 -> " + ex.getClass().getName());
// => dst 放不下代理对 -> java.lang.ArrayIndexOutOfBoundsException
}
try {
    Character.toChars('A', new char[2], 2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("destinationIndex 越界 -> " + ex.getClass().getName());
// => destinationIndex 越界 -> java.lang.ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#toChars-int, java.lang.Character#toChars-int-char-int}}

## 参见

- {{Jref java.lang.Character#toCodePoint}} —— 反向操作：代理对还原成码点
- {{Jref java.lang.Character#charCount}} —— 码点需要几个 `char`
- {{Jref java.lang.Character#isValidCodePoint}} —— 先校验码点
- [`Character`](../index.md) —— 这个类型的全部成员
