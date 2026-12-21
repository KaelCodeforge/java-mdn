---
title: lastIndexOf()
compat: java.lang.String#lastIndexOf
---

# lastIndexOf()

```java
// 按子串查找
public int lastIndexOf(String string)
public int lastIndexOf(String string, int fromIndex)

// 按字符查找（参数按 Unicode code point 解释）
public int lastIndexOf(int character)
public int lastIndexOf(int character, int fromIndex)
```

## 描述

`lastIndexOf` 一共有 4 个重载，是 {{Jref java.lang.String#indexOf-String}} 的反方向版本：在本字符串里找目标（一个字符，或一段子串）**最后一次**出现的位置，找到返回下标，找不到返回 `-1`。

**找不到是 -1，不是异常**

4 个重载一律如此：目标不存在、子串比本字符串长、`fromIndex` 越界（正数过大或为负），全都只是 `-1`，不抛任何异常。

**fromIndex 的语义与回退**

`lastIndexOf` 的 `fromIndex` 是**一个下标**，不是「往左数几次」：它允许命中的是**最晚**位置，搜索窗口是闭区间 `[0, fromIndex]`（子串版本限制的是匹配起点，见 {{Jref java.lang.String#lastIndexOf-String-int}}）。

越界回退有两条：

- 负数**不**按 0 处理，而是没有任何可搜的位置，直接返回 `-1`；
- 大于上界时被**夹回**上界：字符版本的上界是 `length() - 1`，子串版本是 `length() - string.length()`——所以 `lastIndexOf('a', 99)` 等价于 `lastIndexOf('a')`，不报错也不返回 `-1`。

**空串的返回值**

空串在任何位置都算匹配，`lastIndexOf` 取最右：`"abc".lastIndexOf("")` 返回 `3`，即 `length()`。空串上找字符则永远 `-1`。

**只认字面，不认正则**

`lastIndexOf` 里的每个字符都是普通字符，不认正则；按模式找位置见 {{Jref java.lang.String#matches}}。

### 按子串查找

**String.lastIndexOf(String)**

<span id="lastIndexOf-String"></span>

```java
public int lastIndexOf(String string)
```

从右往左扫，返回最后一个能让子串「贴上去」的位置。等价于 `lastIndexOf(string, length())`——允许命中的最晚起点就是 `length() - string.length()`。

三个容易踩的边界：

- **空串返回 `length()`，不是 `0`**。空串在末尾也算匹配，而「最后一次」就是最靠右的那个位置。
- 子串比本字符串长返回 `-1`，不抛异常；`null` 抛 `NullPointerException`。
- 返回值是**起点**下标，不是终点。

常用于取最后一段路径、最后一个扩展名。取子串时别忘了起点要加上子串长度：`s.substring(s.lastIndexOf("/") + 1)`。

**String.lastIndexOf(String, int)**

<span id="lastIndexOf-String-int"></span>

```java
public int lastIndexOf(String string, int fromIndex)
```

`fromIndex` 限制的是**匹配的起点**，不是匹配的终点——匹配可以向右伸出 `fromIndex` 之外。所以别把它当成"在 `[0, fromIndex]` 里找完整匹配"：`"ababab".lastIndexOf("ba", 1)` 是 `1`，起点 1 合规，匹配覆盖 `1..2`。

以 `"ababab"` 找 `"ab"` 为例（长度 6，子串长 2，最晚起点是 4）：

| 调用 | 返回值 | 说明 |
|---|---|---|
| `lastIndexOf("ab")` | `4` | 起点上限被夹到 4 |
| `lastIndexOf("ab", 3)` | `2` | 4 超界，从 3 往回找 |
| `lastIndexOf("ab", 0)` | `0` | 只允许起点 0 |
| `lastIndexOf("ab", 99)` | `4` | 越界被夹到 `length() - string.length()` |
| `lastIndexOf("ab", -1)` | `-1` | 负起点直接 `-1` |

与无参版本的差别只在起点上限：无参版本等于 `lastIndexOf(string, length())`。**空串**最能体现这个差别——`"abc".lastIndexOf("")` 是 `3`，而 `"abc".lastIndexOf("", 0)` 是 `0`，空串匹配的位置完全由 `fromIndex` 决定（超过长度时又被夹回 `length()`）。

### 按字符查找

**String.lastIndexOf(int)**

<span id="lastIndexOf-int"></span>

```java
public int lastIndexOf(int character)
```

等价于 `lastIndexOf(character, length() - 1)`：默认允许命中的最大下标就是最后一个字符的位置。用 `"banana"` 对比两个方向：

| 调用 | 返回值 |
|---|---|
| `indexOf('a')` | `1` |
| `lastIndexOf('a')` | `5` |
| `lastIndexOf('n')` | `4` |
| `lastIndexOf('z')` | `-1` |

返回的仍然是 UTF-16 代码单元下标；增补字符（占两个代码单元）返回**高位代理**的下标，也就是整个码点的起点。

**String.lastIndexOf(int, int)**

<span id="lastIndexOf-int-int"></span>

```java
public int lastIndexOf(int character, int fromIndex)
```

搜索窗口是 `[0, fromIndex]`，`fromIndex` 越大搜得越宽；超过 `length() - 1` 时被夹到 `length() - 1`，效果与单参数版本相同。以 `"banana"` 查 `'a'` 为例：

| 调用 | 返回值 | 说明 |
|---|---|---|
| `lastIndexOf('a', 5)` | `5` | 等价于单参数版本 |
| `lastIndexOf('a', 4)` | `3` | 4 处的字符是 `n`，往回退 |
| `lastIndexOf('a', 1)` | `1` | 只在 `[0, 1]` 里找 |
| `lastIndexOf('a', 0)` | `-1` | 0 处是 `b` |
| `lastIndexOf('a', -1)` | `-1` | 负起点什么都不搜 |
| `lastIndexOf('a', 99)` | `5` | 越界被夹到 `length() - 1` |

增补字符同样按 code point 找、返回码点起点；`fromIndex` 落在代理对中间不影响往回找——从低位代理往左扫，码点起点仍然能被找到。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要查找的子串，按字面匹配，不认正则。<code>null</code> 抛 <code>NullPointerException</code>。</dd>
<dt><code>character</code></dt>
<dd>要查找的字符，按 Unicode code point 解释，可以直接传 <code>'a'</code>。不存在于本字符串中的值返回 <code>-1</code>，不抛异常。</dd>
<dt><code>fromIndex</code></dt>
<dd>搜索的<strong>起点下标</strong>——从这一位开始往回找，该位本身也算。方向与 <code>indexOf</code> 相反：它是允许命中的<strong>最晚</strong>位置（子串版本限制的是匹配的起点）。负数直接返回 <code>-1</code>；超过上界时被夹回上界而不是报错。</dd>
</dl>

## 返回值

两个重载组都返回目标最后一次出现的下标：UTF-16 代码单元、从 0 开始计的**绝对下标**（不是相对 `fromIndex` 的偏移）；不出现返回 `-1`。按重载分：

- `lastIndexOf(String)`、`lastIndexOf(int)`：返回最后一次出现的下标；找不到返回 `-1`。`lastIndexOf("")` 返回 `length()`；在空字符串上查找字符返回 `-1`。
- `lastIndexOf(String, int)`、`lastIndexOf(int, int)`：从 `fromIndex`（含）往回找，返回绝对下标；找不到返回 `-1`。负数 `fromIndex` 直接返回 `-1`；超过上界时被夹回上界（字符版本是 `length() - 1`，子串版本是 `length() - string.length()`）。子串版本限制的是匹配起点，空串返回 `fromIndex`（超过长度时夹回 `length()`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 按子串查找的重载的 `string` 为 `null` | `NullPointerException` |

## 示例

**String.lastIndexOf(String)**

<!-- doctest java/lang/String/Search.java#lastIndexOf-string -->
```java
String path = "/usr/local/bin/java";
System.out.println("path.indexOf(\"/\")        -> " + path.indexOf("/"));
// => path.indexOf("/")        -> 0
System.out.println("path.lastIndexOf(\"/\")    -> " + path.lastIndexOf("/"));
// => path.lastIndexOf("/")    -> 14
System.out.println("path.lastIndexOf(\"java\") -> " + path.lastIndexOf("java"));
// => path.lastIndexOf("java") -> 15
System.out.println("path.lastIndexOf(\"bin\")  -> " + path.lastIndexOf("bin"));
// => path.lastIndexOf("bin")  -> 11
System.out.println("path.lastIndexOf(\".\")    -> " + path.lastIndexOf("."));
// => path.lastIndexOf(".")    -> -1
System.out.println("path.lastIndexOf(\"java\") + 4 == path.length() -> " + (path.lastIndexOf("java") + 4 == path.length()));
// => path.lastIndexOf("java") + 4 == path.length() -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/Search.java#lastIndexOf-empty -->
```java
String s16 = "abc";
System.out.println("abc.lastIndexOf(\"\")     -> " + s16.lastIndexOf(""));
// => abc.lastIndexOf("")     -> 3
System.out.println("abc.lastIndexOf(\"\", 0)  -> " + s16.lastIndexOf("", 0));
// => abc.lastIndexOf("", 0)  -> 0
System.out.println("abc.lastIndexOf(\"\", 1)  -> " + s16.lastIndexOf("", 1));
// => abc.lastIndexOf("", 1)  -> 1
System.out.println("abc.lastIndexOf(\"\", 99) -> " + s16.lastIndexOf("", 99));
// => abc.lastIndexOf("", 99) -> 3
System.out.println("abc.lastIndexOf(\"\", -1) -> " + s16.lastIndexOf("", -1));
// => abc.lastIndexOf("", -1) -> -1
```
<!-- /doctest -->

**String.lastIndexOf(String, int)**

<!-- doctest java/lang/String/Search.java#lastIndexOf-string-from -->
```java
String s17 = "ababab";
System.out.println("ababab.lastIndexOf(\"ab\")    -> " + s17.lastIndexOf("ab"));
// => ababab.lastIndexOf("ab")    -> 4
System.out.println("ababab.lastIndexOf(\"ab\", 4) -> " + s17.lastIndexOf("ab", 4));
// => ababab.lastIndexOf("ab", 4) -> 4
System.out.println("ababab.lastIndexOf(\"ab\", 3) -> " + s17.lastIndexOf("ab", 3));
// => ababab.lastIndexOf("ab", 3) -> 2
System.out.println("ababab.lastIndexOf(\"ab\", 2) -> " + s17.lastIndexOf("ab", 2));
// => ababab.lastIndexOf("ab", 2) -> 2
System.out.println("ababab.lastIndexOf(\"ab\", 1) -> " + s17.lastIndexOf("ab", 1));
// => ababab.lastIndexOf("ab", 1) -> 0
System.out.println("ababab.lastIndexOf(\"ab\", 0) -> " + s17.lastIndexOf("ab", 0));
// => ababab.lastIndexOf("ab", 0) -> 0
```
<!-- /doctest -->

<!-- doctest java/lang/String/Search.java#lastIndexOf-string-from-edge -->
```java
String s18 = "ababab";
System.out.println("ababab.lastIndexOf(\"ba\", 1)  -> " + s18.lastIndexOf("ba", 1));
// => ababab.lastIndexOf("ba", 1)  -> 1
System.out.println("ababab.indexOf(\"ba\", 1)      -> " + s18.indexOf("ba", 1));
// => ababab.indexOf("ba", 1)      -> 1
System.out.println("ababab.lastIndexOf(\"ab\", 99) -> " + s18.lastIndexOf("ab", 99));
// => ababab.lastIndexOf("ab", 99) -> 4
System.out.println("ababab.lastIndexOf(\"ab\", -1) -> " + s18.lastIndexOf("ab", -1));
// => ababab.lastIndexOf("ab", -1) -> -1
System.out.println("ababab.lastIndexOf(\"abc\")     -> " + s18.lastIndexOf("abc"));
// => ababab.lastIndexOf("abc")     -> -1
System.out.println("ababab.lastIndexOf(\"\", 3)     -> " + s18.lastIndexOf("", 3));
// => ababab.lastIndexOf("", 3)     -> 3
```
<!-- /doctest -->

**String.lastIndexOf(int)**

<!-- doctest java/lang/String/Search.java#lastIndexOf-char -->
```java
String s12 = "banana";
System.out.println("banana.indexOf('a')     -> " + s12.indexOf('a'));
// => banana.indexOf('a')     -> 1
System.out.println("banana.lastIndexOf('a') -> " + s12.lastIndexOf('a'));
// => banana.lastIndexOf('a') -> 5
System.out.println("banana.lastIndexOf('n') -> " + s12.lastIndexOf('n'));
// => banana.lastIndexOf('n') -> 4
System.out.println("banana.lastIndexOf('z') -> " + s12.lastIndexOf('z'));
// => banana.lastIndexOf('z') -> -1
System.out.println("\"\".lastIndexOf('a')     -> " + "".lastIndexOf('a'));
// => "".lastIndexOf('a')     -> -1
```
<!-- /doctest -->

**String.lastIndexOf(int, int)**

<!-- doctest java/lang/String/Search.java#lastIndexOf-char-from -->
```java
String s13 = "banana";
System.out.println("banana.lastIndexOf('a', 5)  -> " + s13.lastIndexOf('a', 5));
// => banana.lastIndexOf('a', 5)  -> 5
System.out.println("banana.lastIndexOf('a', 4)  -> " + s13.lastIndexOf('a', 4));
// => banana.lastIndexOf('a', 4)  -> 3
System.out.println("banana.lastIndexOf('a', 1)  -> " + s13.lastIndexOf('a', 1));
// => banana.lastIndexOf('a', 1)  -> 1
System.out.println("banana.lastIndexOf('a', 0)  -> " + s13.lastIndexOf('a', 0));
// => banana.lastIndexOf('a', 0)  -> -1
System.out.println("banana.lastIndexOf('a', -1) -> " + s13.lastIndexOf('a', -1));
// => banana.lastIndexOf('a', -1) -> -1
```
<!-- /doctest -->

<!-- doctest java/lang/String/Search.java#lastIndexOf-char-from-edge -->
```java
String s14 = "banana";
System.out.println("banana.lastIndexOf('a', 99) -> " + s14.lastIndexOf('a', 99));
// => banana.lastIndexOf('a', 99) -> 5
System.out.println("banana.lastIndexOf('a', 6)  -> " + s14.lastIndexOf('a', 6));
// => banana.lastIndexOf('a', 6)  -> 5
System.out.println("banana.lastIndexOf('b', 0)  -> " + s14.lastIndexOf('b', 0));
// => banana.lastIndexOf('b', 0)  -> 0
String s15 = "a\uD83D\uDE00b";
System.out.println("s15.length() -> " + s15.length());
// => s15.length() -> 4
System.out.println("s15.lastIndexOf(0x1F600)    -> " + s15.lastIndexOf(0x1F600));
// => s15.lastIndexOf(0x1F600)    -> 1
System.out.println("s15.lastIndexOf(0x1F600, 0) -> " + s15.lastIndexOf(0x1F600, 0));
// => s15.lastIndexOf(0x1F600, 0) -> -1
System.out.println("s15.lastIndexOf(0x1F600, 2) -> " + s15.lastIndexOf(0x1F600, 2));
// => s15.lastIndexOf(0x1F600, 2) -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#lastIndexOf-String, java.lang.String#lastIndexOf-String-int, java.lang.String#lastIndexOf-int, java.lang.String#lastIndexOf-int-int}}

## 参见

- {{Jref java.lang.String#indexOf-String}} —— 正方向：找第一次出现
- {{Jref java.lang.String#endsWith}} —— 只判断后缀，不需要下标
- {{Jref java.lang.String#substring-int}} —— 用找到的下标切出尾部
- {{Jref java.lang.String#contains}} —— 只关心「有没有」，不需要下标
