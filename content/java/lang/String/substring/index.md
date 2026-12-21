---
title: substring()
compat: java.lang.String#substring
---

# substring()

```java
public String substring(int beginIndex)

public String substring(int beginIndex, int endIndex)
```

## 描述

`String.substring()` 有两个重载，按下标截取一段并返回新字符串。区间**左闭右开** `[beginIndex, endIndex)`；只给起点时，终点默认取 `length()`。下标单位是 UTF-16 码元（`char`），不是码点。

**左闭右开**

包含 `beginIndex`，不包含 `endIndex`。好处是一个减法就能算长度：`endIndex - beginIndex` 就是结果长度，不用 `+1`；也正因为如此，`substring(0, length())` 才能正好覆盖整串。空区间合法：`s.substring(2, 2)` 返回 `""`。

**`substring(n)` 就是 `substring(n, length())`**

两个重载共享同一套边界检查和同一个实现，单参数版等价于把终点写成 `length()`：

| 写法 | 区间 | 在 `"hello"` 上的结果 |
|---|---|---|
| `s.substring(2)` | `[2, 5)` | `"llo"` |
| `s.substring(2, s.length())` | `[2, 5)` | `"llo"` |
| `s.substring(0)` | `[0, 5)` | 原对象本身 |
| `s.subSequence(2, 5)` | `[2, 5)` | 内容相同，返回类型是 `CharSequence` |

**下标是 UTF-16 码元**

与 {{Jref java.lang.String#charAt}} 一致：`s.substring(n)` 相当于把 `charAt(n)` 一路拼到 `charAt(length() - 1)`。emoji 占两个码元，`endIndex` 落在代理对中间就会切出孤立码元——长度照算是 1，但它不是合法字符。按码点切得先换算下标（`codePointCount` / `offsetByCodePoints`，或自己判断 `Character.isHighSurrogate`）。

**越界抛 StringIndexOutOfBoundsException**

它是 `IndexOutOfBoundsException` 的子类，三类越界：`beginIndex < 0`、`endIndex > length()`、`beginIndex > endIndex`。`beginIndex == length()` 反而是合法的，返回 `""`；所以空串上只有 `substring(0)` 和 `substring(0, 0)` 能用。

异常消息不可靠：`"hello".substring(6)` 的消息是 `String index out of range: -1`，报的是内部算出来的长度差，排查时别只盯消息。

**什么时候直接返回原对象**

`substring(0)` 和 `substring(0, length())` 直接返回 `this`；其余情况都是新对象，且不共享底层字符数组——从 10 MB 的字符串里切 3 个字符，不会连带留住那 10 MB。

### String.substring(int beginIndex)

<span id="substring-int"></span>

```java
public String substring(int beginIndex)
```

从 `beginIndex` 截到末尾，结果长度是 `length() - beginIndex`。边界只需要记一条：`beginIndex == length()` 合法，返回空串；再大就抛异常。

### String.substring(int beginIndex, int endIndex)

<span id="substring-int-int"></span>

```java
public String substring(int beginIndex, int endIndex)
```

起止都给。比单参数版多两个约束：`endIndex` 不能超过 `length()`，`beginIndex` 不能大于 `endIndex`，违反都抛 `StringIndexOutOfBoundsException`。

## 参数

<dl class="api-list">
<dt><code>beginIndex</code></dt>
<dd>起始下标（含），从 0 开始；等于 <code>length()</code> 时返回空串，小于 0 或大于 <code>length()</code> 抛 <code>StringIndexOutOfBoundsException</code>。</dd>
<dt><code>endIndex</code></dt>
<dd>仅 <code>substring(int, int)</code> 有：结束下标（不含）；超过 <code>length()</code> 或小于 <code>beginIndex</code> 抛 <code>StringIndexOutOfBoundsException</code>。单参数版默认取 <code>length()</code>。</dd>
</dl>

## 返回值

截取出的字符串；区间正好覆盖整串（`0` 到 `length()`）时返回原对象本身。`beginIndex < 0`、`endIndex > length()` 或 `beginIndex > endIndex` 抛 `StringIndexOutOfBoundsException`。

## 示例

**两个重载的等价关系**

<!-- doctest java/lang/String/SliceReplace.java#substring-equivalent -->
```java
String z = "hello";
String tailByOneArg = z.substring(2);
String tailByTwoArgs = z.substring(2, z.length());
System.out.println("substring(2)           -> " + tailByOneArg);
// => substring(2)           -> llo
System.out.println("substring(2, length()) -> " + tailByTwoArgs);
// => substring(2, length()) -> llo
System.out.println("内容相同 -> " + tailByOneArg.equals(tailByTwoArgs));
// => 内容相同 -> true
System.out.println("但是两个对象 -> " + (tailByOneArg == tailByTwoArgs));
// => 但是两个对象 -> false
System.out.println("空区间 [2, 2) -> [" + z.substring(2, 2) + "]");
// => 空区间 [2, 2) -> []
```
<!-- /doctest -->

**单参数版**

<!-- doctest java/lang/String/SliceReplace.java#substring-basic -->
```java
String s = "hello";
System.out.println("s.substring(2)      -> " + s.substring(2));
// => s.substring(2)      -> llo
System.out.println("s.substring(5)      -> [" + s.substring(5) + "] 长度 " + s.substring(5).length());
// => s.substring(5)      -> [] 长度 0
System.out.println("s.substring(0) == s -> " + (s.substring(0) == s));
// => s.substring(0) == s -> true
System.out.println("s                  -> " + s);
// => s                  -> hello
```
<!-- /doctest -->

**单参数版越界**

<!-- doctest java/lang/String/SliceReplace.java#substring-bounds -->
```java
String t = "hello";
try {
    t.substring(6);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("substring(6)  -> " + e.getClass().getSimpleName());
// => substring(6)  -> StringIndexOutOfBoundsException
}
try {
    t.substring(-1);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("substring(-1) -> " + e.getClass().getSimpleName());
// => substring(-1) -> StringIndexOutOfBoundsException
}
System.out.println("\"\".substring(0) -> 长度 " + "".substring(0).length());
// => "".substring(0) -> 长度 0
```
<!-- /doctest -->

**双参数版**

<!-- doctest java/lang/String/SliceReplace.java#substring2-basic -->
```java
String u = "hello";
System.out.println("u.substring(1, 3) -> " + u.substring(1, 3) + "（含 1 不含 3）");
// => u.substring(1, 3) -> el（含 1 不含 3）
System.out.println("u.charAt(1) + u.charAt(2) -> " + u.charAt(1) + u.charAt(2));
// => u.charAt(1) + u.charAt(2) -> el
System.out.println("u.substring(2, 2) -> [" + u.substring(2, 2) + "]");
// => u.substring(2, 2) -> []
System.out.println("u.substring(0, 5) == u -> " + (u.substring(0, 5) == u));
// => u.substring(0, 5) == u -> true
```
<!-- /doctest -->

**双参数版越界**

<!-- doctest java/lang/String/SliceReplace.java#substring2-bounds -->
```java
String v = "hello";
try {
    v.substring(2, 1);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("substring(2, 1) -> " + e.getClass().getSimpleName());
// => substring(2, 1) -> StringIndexOutOfBoundsException
}
try {
    v.substring(1, 6);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("substring(1, 6) -> " + e.getClass().getSimpleName());
// => substring(1, 6) -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

**代理码元被切开**

<!-- doctest java/lang/String/SliceReplace.java#substring2-surrogate -->
```java
String emoji = "A\uD83D\uDE00B";
System.out.println("emoji.length() -> " + emoji.length());
// => emoji.length() -> 4
System.out.println("substring(1, 3).length() -> " + emoji.substring(1, 3).length());
// => substring(1, 3).length() -> 2
System.out.println("substring(1, 2).length() -> " + emoji.substring(1, 2).length());
// => substring(1, 2).length() -> 1
System.out.println("substring(1, 2) 落单的码元 -> " + (int) emoji.substring(1, 2).charAt(0));
// => substring(1, 2) 落单的码元 -> 55357
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#substring-int, java.lang.String#substring-int-int}}

## 参见

- {{Jref java.lang.String#subSequence}} —— 同参数、同语义，返回 `CharSequence`
- {{Jref java.lang.String#charAt}} —— 只取一个字符
- {{Jref java.lang.String#codePointAt}} —— 按码点取字符，处理代理对
- {{Jref java.lang.String#indexOf-String}} —— 先定位，再截取
