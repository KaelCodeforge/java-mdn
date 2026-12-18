---
title: charAt()
compat: java.lang.CharSequence#charAt
---

# charAt()

```java
public abstract char charAt(int index)
```

## 描述

返回本字符序列在指定下标处的 `char` 值。

下标像数组索引一样工作：序列的第一个 `char` 在 0 号位，下一个在 1 号位，依此类推。如果该下标处的 `char` 值是代理项（surrogate），就原样返回这个代理项的 `char` 值，不会把它和相邻的 `char` 组合成完整字符。要按码点取字符，见 {{Jref java.lang.CharSequence#codePoints}}。

`index` 为负数或不小于 `length()` 时抛出 `IndexOutOfBoundsException`。具体抛出的异常子类由实现决定，例如 `String` 抛出 `StringIndexOutOfBoundsException`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要返回的 <code>char</code> 值的下标，从 0 开始，合法范围是 <code>0</code> 到 <code>length() - 1</code>。</dd>
</dl>

## 返回值

返回下标 `index` 处的 `char` 值，类型为 `char`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index` 为负数，或不小于 `length()` | `IndexOutOfBoundsException` |

## 示例

<!-- doctest java/lang/CharSequence/CharSequenceJob081.java#charAt-basic -->
```java
CharSequence charAtCs = "hello";
System.out.println("charAt(0) -> " + charAtCs.charAt(0));
// => charAt(0) -> h
System.out.println("charAt(length() - 1) -> " + charAtCs.charAt(charAtCs.length() - 1));
// => charAt(length() - 1) -> o
System.out.println("charAt(1) 的 int 值 -> " + (int) charAtCs.charAt(1));
// => charAt(1) 的 int 值 -> 101
CharSequence charAtBuilder = new StringBuilder("中文");
System.out.println("StringBuilder charAt(0) -> " + charAtBuilder.charAt(0));
// => StringBuilder charAt(0) -> 中
CharSequence charAtSurrogate = "\uD83D\uDE00";
System.out.println("代理对 length() -> " + charAtSurrogate.length());
// => 代理对 length() -> 2
System.out.println("charAt(0) -> " + (int) charAtSurrogate.charAt(0) + "，charAt(1) -> " + (int) charAtSurrogate.charAt(1));
// => charAt(0) -> 55357，charAt(1) -> 56832
try {
    charAtCs.charAt(-1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("charAt(-1) -> " + ex.getClass().getName());
// => charAt(-1) -> java.lang.StringIndexOutOfBoundsException
}
try {
    charAtCs.charAt(charAtCs.length());
} catch (IndexOutOfBoundsException ex) {
    System.out.println("charAt(length()) -> " + ex.getClass().getName());
// => charAt(length()) -> java.lang.StringIndexOutOfBoundsException
}
try {
    new StringBuilder("x").charAt(5);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("StringBuilder 越界 -> " + ex.getClass().getName());
// => StringBuilder 越界 -> java.lang.StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.CharSequence#charAt}}

## 参见

- {{Jref java.lang.CharSequence#length}} —— 下标的上限来自它
- {{Jref java.lang.CharSequence#subSequence}} —— 一次取出一段子序列
- {{Jref java.lang.CharSequence#codePoints}} —— 按码点而不是代码单元访问
- [`CharSequence`](../index.md) —— 这个接口的全部成员
