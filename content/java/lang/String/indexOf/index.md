---
title: indexOf()
compat: java.lang.String#indexOf
---

# indexOf()

```java
// 按子串查找
public int indexOf(String string)
public int indexOf(String string, int fromIndex)
public int indexOf(String string, int beginIndex, int endIndex)

// 按字符查找（参数按 Unicode code point 解释）
public int indexOf(int character)
public int indexOf(int character, int fromIndex)
public int indexOf(int character, int beginIndex, int endIndex)
```

## 描述

`indexOf` 一共有 6 个重载，干的都是同一件事：在本字符串里找目标（一个字符，或一段子串）**第一次**出现的位置，找到返回下标，找不到返回 `-1`。

**找不到是 -1，不是异常**

6 个重载里，查找目标不存在一律平静地返回 `-1`：字符不存在、子串比本字符串长、`fromIndex` 越界（负数、等于或超过 `length()`），全都只是 `-1`，不抛异常。

唯一的例外是两个范围重载：**范围本身**非法（`beginIndex < 0`、`endIndex > length()`、`beginIndex > endIndex`）会抛 `StringIndexOutOfBoundsException`；范围合法但目标不在里面，仍然返回 `-1`。

**fromIndex 是起点下标，不是「跳过的次数」**

`fromIndex` 是**含头**的窗口左边界：从这一位开始往右找，该位本身参与匹配；返回值依然是整串里的绝对下标。越界的回退规则只有两条：

- 负数一律按 0 处理，等价于从头找；
- 不小于 `length()` 时没有可搜的位置，返回 `-1`——空子串是唯一例外，`"abc".indexOf("", 10)` 是 `3` 而不是 `-1`。

想找第二次、第三次出现，就用上一次的结果加一继续调：`int i = s.indexOf(c); while (i >= 0) { ... i = s.indexOf(c, i + 1); }`。

**fromIndex 是往右找的起点**

`fromIndex` 只对本方向有意义：它是允许命中的**最早**位置，搜索窗口是 `[fromIndex, length())`。要找最后一次出现（窗口朝反方向），见 {{Jref java.lang.String#lastIndexOf-String}}。

**空串的返回值**

空串在任何位置都算匹配，`indexOf("")` 取最左，返回 `0`；空串上找字符则永远返回 `-1`，因为没有下标可指。

**indexOf(int) 按码点找，返回代理对起点**

返回的下标一律是 UTF-16 **代码单元**下标。BMP 字符的「第几个字符」和「第几个代码单元」一致；增补字符（emoji、部分生僻字）占两个代码单元，`indexOf(int)` 不需要你先拆代理对——传完整 code point 就能找到，返回值是**高位代理**所在的下标，也就是这个字符真正开始的位置。反过来，`fromIndex` 落在代理对中间时，整个码点就找不到了。

**只认字面，不认正则**

`indexOf` 里的每个字符都是普通字符：`"axb".indexOf("a.b")` 是 `-1`，点号只匹配点号。按模式匹配不在它的能力范围内，那件事见 {{Jref java.lang.String#matches}}。

### 按子串查找

**String.indexOf(String)**

<span id="indexOf-String"></span>

```java
public int indexOf(String string)
```

朴素子串匹配：从下标 0 开始逐个位置尝试，把该位置起的字符与 `string` 一位一位比对，第一处全等就返回那个起始下标。整个过程不涉及正则，也没有任何预处理。

边界情况：`string` 为空串返回 `0`；比本字符串长返回 `-1`；为 `null` 抛 `NullPointerException`。下标按代码单元计，`"你好世界".indexOf("世界")` 是 `2`。

**String.indexOf(String, int)**

<span id="indexOf-String-int"></span>

```java
public int indexOf(String string, int fromIndex)
```

约束只加在**起点**上：匹配的第一个字符必须落在 `fromIndex` 或之后，但匹配本身可以一直延伸到字符串末尾。`"ababab".indexOf("bab", 1)` 就是 `1`——起点合规，尽管匹配覆盖了 `1..3`。

以 `"ababab"` 找 `"ab"` 为例：

| 调用 | 返回值 | 说明 |
|---|---|---|
| `indexOf("ab", 0)` | `0` | 第一处 |
| `indexOf("ab", 1)` | `2` | 跳过起点 0 |
| `indexOf("ab", 3)` | `4` | 起点 3 处是 `b`，不匹配 |
| `indexOf("ab", 6)` | `-1` | 起点等于长度，没有可放子串的位置 |
| `indexOf("ab", -2)` | `0` | 负起点按 0 处理 |

空串最特殊，它在任何位置（包括末尾之后）都算匹配：`"abc".indexOf("", 3)` 是 `3`，`"abc".indexOf("", 10)` 也是 `3` 而不是 `-1`。这是"起点越界返回 `-1`"的唯一例外；非空子串起点越界才是 `-1`。

**String.indexOf(String, int, int)**

<span id="indexOf-String-int-int"></span>

```java
public int indexOf(String string, int beginIndex, int endIndex)
```

它在 `[beginIndex, endIndex)` 这段范围里找子串，判断标准是**整个子串得放得下**：命中位置 `i` 满足 `beginIndex <= i` 且 `i + string.length() <= endIndex`。所以 `"abcabc".indexOf("abc", 1, 5)` 是 `-1`——从 1 到 5 只有 `"bcab"`，装不下 3 个字符；把 `endIndex` 放到 6 就得到 `3`。

空子串直接返回 `beginIndex`：`indexOf("", 2, 3)` 返回 `2`。范围非法抛 `StringIndexOutOfBoundsException`，消息形如 `Range [0, 7) out of bounds for length 6`。

与 {{Jref java.lang.String#indexOf-String-int}} 的差别是：那个重载只有左边界，命中可以一直延伸到串尾；这个重载要求整个子串落进 `[beginIndex, endIndex)`，放不下就返回 `-1`。

### 按字符查找

**String.indexOf(int)**

<span id="indexOf-int"></span>

```java
public int indexOf(int character)
```

参数写 `int` 是因为它在语义上是一个 Unicode code point。找不到的值（负数、`'z'` 不在串里）返回 `-1`，不抛异常；空串上永远 `-1`。

增补字符传完整码点即可命中，返回高位代理的下标；只传半个代理也能命中对应的代码单元：

```java
String s = "a\uD83D\uDE00b";   // a + U+1F600 + b
s.indexOf(0x1F600)   // 1：整个码点被找到，指向高位代理
s.indexOf(0xD83D)    // 1：只查高位代理也命中同一个位置
s.indexOf(0xDE00)    // 2：只查低位代理则指向第二个代码单元
```

**String.indexOf(int, int)**

<span id="indexOf-int-int"></span>

```java
public int indexOf(int character, int fromIndex)
```

`fromIndex` 是含头的窗口左边界，返回绝对下标。以 `"banana"` 查 `'a'` 为例：

| 调用 | 返回值 | 说明 |
|---|---|---|
| `indexOf('a', 0)` | `1` | 同单参数版本 |
| `indexOf('a', 2)` | `3` | 跳过 1 处的 `a` |
| `indexOf('a', 5)` | `5` | 恰好落在最后一处 |
| `indexOf('a', 6)` | `-1` | `6 == length()`，没有可搜的位置了 |
| `indexOf('a', -3)` | `1` | 负起点按 0 处理 |
| `indexOf('a', 99)` | `-1` | 越界不抛异常，直接 `-1` |

增补字符要传完整码点，且 `fromIndex` 不能落在代理对中间：`"a😀b".indexOf(0x1F600, 2)` 是 `-1`，因为从低位代理开始往后已经没有完整的代理对了。

**String.indexOf(int, int, int)**

<span id="indexOf-int-int-int"></span>

```java
public int indexOf(int character, int beginIndex, int endIndex)
```

范围左闭右开：`"abcabc".indexOf('c', 0, 2)` 是 `-1`（`[0, 2)` 里只有 `'a'`、`'b'`），换成 `indexOf('c', 0, 3)` 才得到 `2`。空区间（`beginIndex == endIndex`）不算越界，直接返回 `-1`。

`character` 是 code point，代理对必须**整个**落在范围内才算命中：`"a😀b"` 的 `indexOf(0x1F600, 0, 2)` 是 `-1`（范围只到高代理），`indexOf(0x1F600, 0, 3)` 才是 `1`。

范围非法抛 `StringIndexOutOfBoundsException`（`IndexOutOfBoundsException` 的子类），消息形如 `Range [-1, 3) out of bounds for length 6`。这一点与 {{Jref java.lang.String#indexOf-int-int}} 的"越界返回 `-1`"不同：那个重载只有左边界，越界只是找不到；这个重载把右边界检查收进了库里，范围本身不合法就直接报错。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要查找的子串，按字面匹配，不认正则。<code>null</code> 抛 <code>NullPointerException</code>。</dd>
<dt><code>character</code></dt>
<dd>要查找的字符，按 Unicode code point 解释：可以直接传 <code>'a'</code>，也可以传 <code>0x1F600</code> 这种增补平面码点。</dd>
<dt><code>fromIndex</code></dt>
<dd>搜索起点下标，<strong>含</strong>该位置。负数按 0 处理；不小于 <code>length()</code> 时返回 <code>-1</code>（空子串例外，返回 <code>length()</code>）。</dd>
<dt><code>beginIndex</code> / <code>endIndex</code></dt>
<dd>查找范围 <code>[beginIndex, endIndex)</code>，左闭右开，只有两个范围重载带这两个参数。范围本身非法时抛 <code>StringIndexOutOfBoundsException</code>，与 <code>fromIndex</code> 的「返回 <code>-1</code>」不同。</dd>
</dl>

## 返回值

两个重载组都返回目标第一次出现的下标：UTF-16 代码单元、从 0 开始计的**绝对下标**（不是相对 `fromIndex` 的偏移）；不出现返回 `-1`。按重载分：

- `indexOf(String)`、`indexOf(int)`：从头查找，返回第一次出现的下标；找不到返回 `-1`。`indexOf("")` 返回 `0`；在空字符串上查找字符返回 `-1`。
- `indexOf(String, int)`、`indexOf(int, int)`：从 `fromIndex`（含）开始查找，返回绝对下标；找不到返回 `-1`。`fromIndex` 为负按 0 处理；不小于 `length()` 时返回 `-1`，但空子串例外，返回 `length()`。
- `indexOf(String, int, int)`：只在 `[beginIndex, endIndex)` 内查找，返回命中子串的起点下标（要求 `beginIndex <= i` 且 `i + string.length() <= endIndex`）；空子串返回 `beginIndex`；找不到返回 `-1`。
- `indexOf(int, int, int)`：只在 `[beginIndex, endIndex)` 内查找，返回命中字符的下标（参数按 Unicode code point 解释，增补字符返回高位代理的下标，代理对必须整个落在范围内）；找不到或区间为空时返回 `-1`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 按子串查找的重载的 `string` 为 `null` | `NullPointerException` |
| `indexOf(String, int, int)` 的 `beginIndex < 0`、`endIndex > length()` 或 `beginIndex > endIndex` | `StringIndexOutOfBoundsException`（`IndexOutOfBoundsException` 的子类），消息形如 `Range [0, 7) out of bounds for length 6` |
| `indexOf(int, int, int)` 的 `beginIndex < 0`、`endIndex > length()` 或 `beginIndex > endIndex` | `StringIndexOutOfBoundsException`（`IndexOutOfBoundsException` 的子类），消息形如 `Range [-1, 3) out of bounds for length 6` |

## 示例

**String.indexOf(String)**

<!-- doctest java/lang/String/Search.java#indexOf-string -->
```java
String log = "GET /index.html 200 OK";
System.out.println("log.indexOf(\"/index\")     -> " + log.indexOf("/index"));
// => log.indexOf("/index")     -> 4
System.out.println("log.indexOf(\"POST\")       -> " + log.indexOf("POST"));
// => log.indexOf("POST")       -> -1
System.out.println("log.indexOf(\"OK\")         -> " + log.indexOf("OK"));
// => log.indexOf("OK")         -> 20
System.out.println("log.indexOf(\"\")           -> " + log.indexOf(""));
// => log.indexOf("")           -> 0
System.out.println("log.indexOf(log + log)   -> " + log.indexOf(log + log));
// => log.indexOf(log + log)   -> -1
System.out.println("\"\u4f60\u597d\u4e16\u754c\".indexOf(\"\u4e16\u754c\") -> " + "你好世界".indexOf("世界"));
// => "你好世界".indexOf("世界") -> 2
```
<!-- /doctest -->

<!-- doctest java/lang/String/Search.java#indexOf-no-regex -->
```java
String price = "price: $42.5";
System.out.println("price.indexOf(\"$\")    -> " + price.indexOf("$"));
// => price.indexOf("$")    -> 7
System.out.println("price.indexOf(正则 \"\\d+\") -> " + price.indexOf("\\d+"));
// => price.indexOf(正则 "\d+") -> -1
System.out.println("price.indexOf(\"42.5\")  -> " + price.indexOf("42.5"));
// => price.indexOf("42.5")  -> 8
System.out.println("\"axb\".indexOf(\"a.b\") -> " + "axb".indexOf("a.b"));
// => "axb".indexOf("a.b") -> -1
System.out.println("\"axb\".matches(\"a.b\") -> " + "axb".matches("a.b"));
// => "axb".matches("a.b") -> true
```
<!-- /doctest -->

**String.indexOf(String, int)**

<!-- doctest java/lang/String/Search.java#indexOf-string-from -->
```java
String s10 = "ababab";
System.out.println("ababab.indexOf(\"ab\", 0)  -> " + s10.indexOf("ab", 0));
// => ababab.indexOf("ab", 0)  -> 0
System.out.println("ababab.indexOf(\"ab\", 1)  -> " + s10.indexOf("ab", 1));
// => ababab.indexOf("ab", 1)  -> 2
System.out.println("ababab.indexOf(\"ab\", 3)  -> " + s10.indexOf("ab", 3));
// => ababab.indexOf("ab", 3)  -> 4
System.out.println("ababab.indexOf(\"ab\", 4)  -> " + s10.indexOf("ab", 4));
// => ababab.indexOf("ab", 4)  -> 4
System.out.println("ababab.indexOf(\"ab\", 6)  -> " + s10.indexOf("ab", 6));
// => ababab.indexOf("ab", 6)  -> -1
System.out.println("ababab.indexOf(\"ab\", -2) -> " + s10.indexOf("ab", -2));
// => ababab.indexOf("ab", -2) -> 0
```
<!-- /doctest -->

<!-- doctest java/lang/String/Search.java#indexOf-string-from-empty -->
```java
String s11 = "abc";
System.out.println("abc.indexOf(\"\", 0)   -> " + s11.indexOf("", 0));
// => abc.indexOf("", 0)   -> 0
System.out.println("abc.indexOf(\"\", 2)   -> " + s11.indexOf("", 2));
// => abc.indexOf("", 2)   -> 2
System.out.println("abc.indexOf(\"\", 3)   -> " + s11.indexOf("", 3));
// => abc.indexOf("", 3)   -> 3
System.out.println("abc.indexOf(\"\", 10)  -> " + s11.indexOf("", 10));
// => abc.indexOf("", 10)  -> 3
System.out.println("abc.indexOf(\"\", -4)  -> " + s11.indexOf("", -4));
// => abc.indexOf("", -4)  -> 0
System.out.println("abc.indexOf(\"c\", 10) -> " + s11.indexOf("c", 10));
// => abc.indexOf("c", 10) -> -1
```
<!-- /doctest -->

**String.indexOf(String, int, int)**

<!-- doctest java/lang/String/NewTextApi.java#indexOf-String-range -->
```java
String hay3 = "abcabc";
System.out.println("indexOf(\"abc\", 1, 6) -> " + hay3.indexOf("abc", 1, 6));
// => indexOf("abc", 1, 6) -> 3
System.out.println("indexOf(\"abc\", 1, 5) -> " + hay3.indexOf("abc", 1, 5) + "，整个子串得放得下");
// => indexOf("abc", 1, 5) -> -1，整个子串得放得下
System.out.println("indexOf(\"ca\", 0, 3)  -> " + hay3.indexOf("ca", 0, 3));
// => indexOf("ca", 0, 3)  -> -1
System.out.println("indexOf(\"ca\", 0, 4)  -> " + hay3.indexOf("ca", 0, 4));
// => indexOf("ca", 0, 4)  -> 2
System.out.println("空子串                -> " + hay3.indexOf("", 2, 3) + " 和 " + hay3.indexOf("", 6, 6));
// => 空子串                -> 2 和 6
```
<!-- /doctest -->

<!-- doctest java/lang/String/NewTextApi.java#indexOf-String-range-bounds -->
```java
String hay4 = "abcabc";
try {
    hay4.indexOf("a", 0, 7);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("endIndex 超长 -> " + e.getMessage());
// => endIndex 超长 -> Range [0, 7) out of bounds for length 6
}
try {
    hay4.indexOf((String) null, 0, 3);
} catch (NullPointerException e) {
    System.out.println("string 为 null   -> NullPointerException");
// => string 为 null   -> NullPointerException
}
System.out.println("只圈最后一个字符 -> " + hay4.indexOf("c", 5, 6));
// => 只圈最后一个字符 -> 5
```
<!-- /doctest -->

**String.indexOf(int)**

<!-- doctest java/lang/String/Search.java#indexOf-char -->
```java
String s6 = "banana";
System.out.println("banana.indexOf('a') -> " + s6.indexOf('a'));
// => banana.indexOf('a') -> 1
System.out.println("banana.indexOf('n') -> " + s6.indexOf('n'));
// => banana.indexOf('n') -> 2
System.out.println("banana.indexOf('z') -> " + s6.indexOf('z'));
// => banana.indexOf('z') -> -1
System.out.println("banana.indexOf('A') -> " + s6.indexOf('A'));
// => banana.indexOf('A') -> -1
System.out.println("banana.indexOf(-1)  -> " + s6.indexOf(-1));
// => banana.indexOf(-1)  -> -1
System.out.println("\"\".indexOf('a')     -> " + "".indexOf('a'));
// => "".indexOf('a')     -> -1
```
<!-- /doctest -->

<!-- doctest java/lang/String/Search.java#indexOf-supplementary -->
```java
String s7 = "a\uD83D\uDE00b";
System.out.println("s7 由 a + 代理对(U+1F600) + b 组成，length() -> " + s7.length());
// => s7 由 a + 代理对(U+1F600) + b 组成，length() -> 4
System.out.println("s7.indexOf(0x1F600) -> " + s7.indexOf(0x1F600));
// => s7.indexOf(0x1F600) -> 1
System.out.println("s7.indexOf(0xD83D)  -> " + s7.indexOf(0xD83D));
// => s7.indexOf(0xD83D)  -> 1
System.out.println("s7.indexOf(0xDE00)  -> " + s7.indexOf(0xDE00));
// => s7.indexOf(0xDE00)  -> 2
System.out.println("s7.indexOf(0x1F600, 2) -> " + s7.indexOf(0x1F600, 2));
// => s7.indexOf(0x1F600, 2) -> -1
System.out.println("s7.indexOf(0xDE00, 2)  -> " + s7.indexOf(0xDE00, 2));
// => s7.indexOf(0xDE00, 2)  -> 2
```
<!-- /doctest -->

**String.indexOf(int, int)**

<!-- doctest java/lang/String/Search.java#indexOf-char-from -->
```java
String s8 = "banana";
System.out.println("banana.indexOf('a', 0)  -> " + s8.indexOf('a', 0));
// => banana.indexOf('a', 0)  -> 1
System.out.println("banana.indexOf('a', 2)  -> " + s8.indexOf('a', 2));
// => banana.indexOf('a', 2)  -> 3
System.out.println("banana.indexOf('a', 5)  -> " + s8.indexOf('a', 5));
// => banana.indexOf('a', 5)  -> 5
System.out.println("banana.indexOf('a', 6)  -> " + s8.indexOf('a', 6));
// => banana.indexOf('a', 6)  -> -1
System.out.println("banana.indexOf('a', -3) -> " + s8.indexOf('a', -3));
// => banana.indexOf('a', -3) -> 1
System.out.println("banana.indexOf('a', 99) -> " + s8.indexOf('a', 99));
// => banana.indexOf('a', 99) -> -1
```
<!-- /doctest -->

<!-- doctest java/lang/String/Search.java#indexOf-char-from-supplementary -->
```java
String s9 = "a\uD83D\uDE00b";
System.out.println("s9.length() -> " + s9.length());
// => s9.length() -> 4
System.out.println("s9.indexOf(0x1F600, 0) -> " + s9.indexOf(0x1F600, 0));
// => s9.indexOf(0x1F600, 0) -> 1
System.out.println("s9.indexOf(0x1F600, 1) -> " + s9.indexOf(0x1F600, 1));
// => s9.indexOf(0x1F600, 1) -> 1
System.out.println("s9.indexOf(0x1F600, 2) -> " + s9.indexOf(0x1F600, 2));
// => s9.indexOf(0x1F600, 2) -> -1
System.out.println("s9.indexOf(0xDE00, 2)  -> " + s9.indexOf(0xDE00, 2));
// => s9.indexOf(0xDE00, 2)  -> 2
```
<!-- /doctest -->

**String.indexOf(int, int, int)**

<!-- doctest java/lang/String/NewTextApi.java#indexOf-int-range -->
```java
String hay = "abcabc";
System.out.println("indexOf('b', 2, 5) -> " + hay.indexOf('b', 2, 5));
// => indexOf('b', 2, 5) -> 4
System.out.println("indexOf('a', 1, 6) -> " + hay.indexOf('a', 1, 6));
// => indexOf('a', 1, 6) -> 3
System.out.println("indexOf('c', 0, 2) -> " + hay.indexOf('c', 0, 2) + "，右边界不参与匹配");
// => indexOf('c', 0, 2) -> -1，右边界不参与匹配
System.out.println("indexOf('c', 0, 3) -> " + hay.indexOf('c', 0, 3));
// => indexOf('c', 0, 3) -> 2
System.out.println("indexOf('z', 0, 6) -> " + hay.indexOf('z', 0, 6));
// => indexOf('z', 0, 6) -> -1
System.out.println("空区间 3..3        -> " + hay.indexOf('a', 3, 3));
// => 空区间 3..3        -> -1
String emoji = "a\uD83D\uDE00b";
System.out.println("代理对 [0,2) 与 [0,3) -> " + emoji.indexOf(0x1F600, 0, 2) + " / " + emoji.indexOf(0x1F600, 0, 3));
// => 代理对 [0,2) 与 [0,3) -> -1 / 1
```
<!-- /doctest -->

<!-- doctest java/lang/String/NewTextApi.java#indexOf-int-range-bounds -->
```java
try {
    "abcabc".indexOf('a', -1, 3);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("beginIndex < 0 -> " + e.getMessage());
// => beginIndex < 0 -> Range [-1, 3) out of bounds for length 6
}
try {
    "abcabc".indexOf('a', 0, 7);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("endIndex 超长  -> " + e.getMessage());
// => endIndex 超长  -> Range [0, 7) out of bounds for length 6
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#indexOf-String, java.lang.String#indexOf-String-int, java.lang.String#indexOf-String-int-int, java.lang.String#indexOf-int, java.lang.String#indexOf-int-int, java.lang.String#indexOf-int-int-int}}

## 参见

- {{Jref java.lang.String#lastIndexOf-String}} —— 反方向：找最后一次出现
- {{Jref java.lang.String#contains}} —— 只关心「有没有」，不需要下标
- {{Jref java.lang.String#matches}} —— 用正则判断整串是否匹配
- {{Jref java.lang.String#substring-int-int}} —— 先截出一段再查找，会新建对象
