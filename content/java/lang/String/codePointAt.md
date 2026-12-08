---
title: String.codePointAt()
compat: java.lang.String#codePointAt
---

# String.codePointAt()

`String` 的 **`codePointAt(int)`** 方法返回指定下标处的 Unicode 码点（code point）。下标落在代理对开头时，它把两个代码单元合并成一个码点返回。

## 语法

```java
public int codePointAt(int index)
```

### 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>代码单元下标，合法范围 <code>0</code> 到 <code>length() - 1</code>。越界抛 <code>StringIndexOutOfBoundsException</code>（<code>IndexOutOfBoundsException</code> 的子类，JDK 文档按父类描述）。</dd>
</dl>

### 返回值

该位置的码点，类型 `int`，范围 `0` 到 `0x10FFFF`。若该位置的 `char` 是高代理且后一个 `char` 是低代理，返回合并后的完整码点（大于 `0xFFFF`）；否则返回这个 `char` 的数值。

## 描述

`char` 只有 16 位，BMP 之外的字符（emoji、部分生僻字）在 UTF-16 里存成两个代码单元：高代理（`0xD800`–`0xDBFF`）+ 低代理（`0xDC00`–`0xDFFF`）。`codePointAt` 就是负责把这种组合还原成一个码点的方法。和 {{Jref java.lang.String#charAt}} 的具体差别：

| 调用 | `"😀"`（U+1F600）上的结果 |
|---|---|
| `charAt(0)` | `55357`，即 `0xD83D`，只是一个高代理 |
| `charAt(1)` | `56832`，即 `0xDE00`，只是一个低代理 |
| `codePointAt(0)` | `128512`，即完整的 U+1F600 |
| `codePointAt(1)` | `56832`，低代理本身——**不是**一个合法码点 |

只有"高代理 + 低代理"才算完整字符，所以遍历要看串里有没有 BMP 之外的字符：只有 BMP 字符（纯中文、ASCII）时，`for (int i = 0; i < s.length(); i++) s.charAt(i)` 就够；可能有 emoji 或生僻字时按码点走，用 `i += Character.charCount(s.codePointAt(i))` 推进，或者直接用 {{Jref java.lang.String#codePoints}}。

## 示例

### BMP 内的字符：char 与码点数值相同

<!-- doctest java/lang/String/CharAccess.java#cp-at-basic -->
```java
String abc = "abc";
String chinese = "中文";
int cpA = abc.codePointAt(0);
int cpZhong = chinese.codePointAt(0);
System.out.println("abc.codePointAt(0)  -> " + cpA + " (U+" + Integer.toHexString(cpA).toUpperCase() + ")");
// => abc.codePointAt(0)  -> 97 (U+61)
System.out.println("中文.codePointAt(0) -> " + cpZhong + " (U+" + Integer.toHexString(cpZhong).toUpperCase() + ")");
// => 中文.codePointAt(0) -> 20013 (U+4E2D)
System.out.println("中文.charAt(0)      -> " + chinese.charAt(0) + "（BMP 内，char 值就是码点）");
// => 中文.charAt(0)      -> 中（BMP 内，char 值就是码点）
```
<!-- /doctest -->

### 下标 0 拿到完整 emoji，下标 1 只剩低代理

<!-- doctest java/lang/String/CharAccess.java#cp-at-surrogate -->
```java
String cpEmoji = "\uD83D\uDE00";
int first = cpEmoji.codePointAt(0);
int second = cpEmoji.codePointAt(1);
System.out.println("emoji = " + cpEmoji + "，length() -> " + cpEmoji.length());
// => emoji = 😀，length() -> 2
System.out.println("codePointAt(0) -> " + first + " (U+" + Integer.toHexString(first).toUpperCase() + ")，完整码点");
// => codePointAt(0) -> 128512 (U+1F600)，完整码点
System.out.println("codePointAt(1) -> " + second + " (U+" + Integer.toHexString(second).toUpperCase() + ")，只剩低代理");
// => codePointAt(1) -> 56832 (U+DE00)，只剩低代理
System.out.println("与 charAt(1) 相同 -> " + ((int) cpEmoji.charAt(1) == second));
// => 与 charAt(1) 相同 -> true
```
<!-- /doctest -->

### 合法下标范围与越界异常

<!-- doctest java/lang/String/CharAccess.java#cp-at-oob -->
```java
String hello = "hello";
System.out.println("length() -> " + hello.length() + "，codePointAt(length() - 1) -> " + hello.codePointAt(hello.length() - 1));
// => length() -> 5，codePointAt(length() - 1) -> 111
try {
    hello.codePointAt(hello.length());
} catch (IndexOutOfBoundsException ex) {
    System.out.println("codePointAt(length())     -> " + ex.getClass().getName());
// => codePointAt(length())     -> java.lang.StringIndexOutOfBoundsException
}
try {
    hello.codePointAt(-1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("codePointAt(-1)           -> " + ex.getClass().getName());
// => codePointAt(-1)           -> java.lang.StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#codePointAt}}

## 参见

- {{Jref java.lang.String#charAt}} —— 按代码单元取，不合并代理对
- {{Jref java.lang.String#codePointBefore}} —— 取指定下标**之前**的码点
- {{Jref java.lang.String#codePointCount}} —— 一段文本里有几个码点
- {{Jref java.lang.String#codePoints}} —— 把所有码点变成 `IntStream`
