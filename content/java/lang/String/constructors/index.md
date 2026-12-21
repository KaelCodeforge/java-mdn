---
title: String(...)
compat: java.lang.String#constructors
---

# String(...)

```java
// 从字节数组（字节 → 字符，必须面对字符集问题）
public String(byte[] bytes)
public String(byte[] bytes, Charset charset)
public String(byte[] bytes, String charsetName) throws UnsupportedEncodingException
public String(byte[] bytes, int offset, int length)
public String(byte[] bytes, int offset, int length, Charset charset)
public String(byte[] bytes, int offset, int length, String charsetName) throws UnsupportedEncodingException
@Deprecated public String(byte[] ascii, int hibyte)
@Deprecated public String(byte[] ascii, int hibyte, int offset, int count)

// 从字符数组（不需要字符集）
public String(char[] value)
public String(char[] value, int offset, int count)
public String(int[] codePoints, int offset, int count)

// 拷贝已有内容
public String()
public String(String original)
public String(StringBuffer buffer)
public String(StringBuilder builder)
```

## 描述

`new String(...)` 一共有 15 个重载。它们不是 15 种语法，而是同一个语法按「输入从哪来」分成的四类：字节数组、字符数组、已有字符串或缓冲区，外加一个空串和一组码点。

大部分场景写字面量 `"abc"` 就够了；需要构造器，通常是因为手上拿的是字节或字符数组。

**字符集三选一**

字节数组重载的差别，一半在字符集怎么写：

| 写法 | 异常 | 用在什么时候 |
|---|---|---|
| 不写（默认字符集） | 无 | 只有字节确实由本机默认编码产出、且跨平台也无所谓时 |
| `Charset charset` | 无（`null` 抛 NPE） | **推荐**：字符集是常量，编译期查得到 |
| `String charsetName` | 受检 `UnsupportedEncodingException` | 字符集名字来自配置或协议、运行时才知道 |

默认字符集指 `Charset.defaultCharset()`，由 `file.encoding` 决定，而它通常来自系统 locale。所以同一份字节在不同机器上可能解出完全不同的字符串：UTF-8 下 `"中文"` 是 6 个字节，GBK 下是 4 个。

**区间参数是「起点 + 长度」**

带 `offset` / `length`（或 `count`）的重载取的都是 `[offset, offset + length)`，第二个参数是**长度**，不是结束下标：

| 调用 | 取到的范围 |
|---|---|
| `new String(bytes, 2, 3)` | 下标 2、3、4 三个字节 |
| `s.substring(2, 3)` | 下标 2 一个字符 |

越界一律抛 `IndexOutOfBoundsException`；数组或字符集为 `null` 抛 `NullPointerException`。

**解码不检查字符边界**

按字节切片时，如果切点落在一个多字节字符中间，解码器**不抛异常**，而是给出替换字符 `U+FFFD`。按字节偏移取数据时，偏移应当来自协议里「整字符」的边界，或者解码后检查有没有 `\uFFFD`。

### 从字节数组构造

**String(byte[])**

<span id="String-byte"></span>

```java
public String(byte[] bytes)
```

按默认字符集解码整个数组。

它省掉了字符集参数，代价是结果依赖运行环境——同一份字节在开发机和服务器上可能不同。跨机器传输的数据不要用它，改造方法见上一节的表。

**String(byte[], Charset)**

<span id="String-byte-Charset"></span>

```java
public String(byte[] bytes, Charset charset)
```

按指定字符集解码整个数组，没有受检异常。

`Charset` 不可变且线程安全，可以放进 `static final` 复用；常用字符集在 `StandardCharsets` 里有常量（`UTF_8`、`ISO_8859_1`、`US_ASCII`、`UTF_16`）。

**String(byte[], String)**

<span id="String-byte-String"></span>

```java
public String(byte[] bytes, String charsetName) throws UnsupportedEncodingException
```

和上一个完全一样，只是字符集用名字表达。名字在运行时才查表，所以要么抛受检异常、要么自己处理；名字大小写不敏感、支持别名（`"utf8"`、`"UTF-8"` 都行），写错抛 `UnsupportedEncodingException`。

字符集在循环里固定不变时，优先用上一个重载：`Charset` 对象查一次就够，不必每次重新解析名字。

**String(byte[], int, int)**

<span id="String-byte-int-int"></span>

```java
public String(byte[] bytes, int offset, int length)
```

解码数组的一段，字符集仍取默认值。

`length` 是字节个数而不是结束下标，容易和 `substring(begin, end)` 看混：同一组数字两个 API 取到的范围不一样，而 `length` 甚至不要求落在完整字符的边界上。

**String(byte[], int, int, Charset)**

<span id="String-byte-int-int-Charset"></span>

```java
public String(byte[] bytes, int offset, int length, Charset charset)
```

从字节流里「抠一段再解码」最可控的写法：范围自己定，字符集也自己定，没有受检异常。协议解析、读二进制文件、处理网络包帧都用它。

**String(byte[], int, int, String)**

<span id="String-byte-int-int-String"></span>

```java
public String(byte[] bytes, int offset, int length, String charsetName)
        throws UnsupportedEncodingException
```

四个字节重载里最「全」也最啰嗦的一个：既要算范围，又要用名字表达字符集，还要处理受检异常。参数顺序与 `Charset` 版本一致，字符集在最后。

**String(byte[], int hibyte)　（已废弃）**

<span id="String-byte-int"></span>

```java
@Deprecated
public String(byte[] ascii, int hibyte)
```

它不是编码转换，而是逐字节的**位拼接**：

```java
char c = (char) ((hibyte << 8) | (byteValue & 0xFF));
```

`hibyte` 提供高 8 位，字节无符号铺在低 8 位。这是早期做字符集转换的遗留接口，已废弃，用 `String(byte[], Charset)` 代替。

**String(byte[], int hibyte, int, int)　（已废弃）**

<span id="String-byte-int-int-int"></span>

```java
@Deprecated
public String(byte[] ascii, int hibyte, int offset, int count)
```

逐字节规则与上一个相同，只是多了 `offset` / `count` 选一段。注意 `hibyte` 排在**第二个**，与其它「区间 + 字符集」重载的参数顺序不一致。

### 从字符数组构造

字符已经在 UTF-16 代码单元这一层了，所以这一组**没有字符集参数**——字符集只存在于字节和字符之间。

**String(char[])**

<span id="String-char"></span>

```java
public String(char[] value)
```

整个数组拷贝成字符串，长度与数组一致。构造器会复制数组，之后改 `value` 不影响字符串，反过来也一样。

**String(char[], int, int)**

<span id="String-char-int-int"></span>

```java
public String(char[] value, int offset, int count)
```

取 `value[offset, offset + count)`。与字节版本一样，第二个参数是长度；既不同于 `substring` 的结束下标，也不同于 `String(char[])` 的整数组。

**String(int[], int, int)**

<span id="String-int-int-int"></span>

```java
public String(int[] codePoints, int offset, int count)
```

唯一以**码点**为单位、而不是以 UTF-16 代码单元为单位的构造器，适合处理 `codePointAt`、`codePoints()` 拿到的数据。增补字符（如 emoji）会被自动转成代理对，所以字符串的 `length()` 可能大于 `count`。

非法码点（大于 `0x10FFFF`，或落在 `0xD800`–`0xDFFF` 代理区）抛 `IllegalArgumentException`；孤立的代理码点不报错，但得到的字符串无法正常显示。

### 拷贝已有字符串或缓冲区

**String()**

<span id="String"></span>

```java
public String()
```

空串。和字面量 `""` 内容相同、身份不同：`new String() == ""` 为 `false`，`new String().intern() == ""` 为 `true`。实际代码里直接写 `""` 即可。

**String(String)**

<span id="String-String"></span>

```java
public String(String original)
```

内容一字不差，身份是新的：`equals` 为 `true`、`==` 为 `false`。唯一的正当理由是要一个不与原文共享身份的对象（做池化对比、演示可变性）；其余场合直接赋值即可。

**String(StringBuffer)**

<span id="String-StringBuffer"></span>

```java
public String(StringBuffer buffer)
```

它是**快照**，不是视图：构造结束后再 `append`、`setCharAt`、`delete`，字符串都不受影响。构造期间会对 `buffer` 加锁，所以拿到的一定是一致的内容。

**String(StringBuilder)**

<span id="String-StringBuilder"></span>

```java
public String(StringBuilder builder)
```

语义与 `StringBuffer` 版本一致，也是快照；区别是不加锁，单线程下略快。`StringBuilder.toString()` 结果相同，习惯上更常用后者。

## 参数

<dl class="api-list">
<dt><code>bytes</code></dt>
<dd>要解码的字节数组，不能为 <code>null</code>。</dd>
<dt><code>charset</code></dt>
<dd>解码用的字符集，不能为 <code>null</code>；常用值在 <code>StandardCharsets</code> 里有常量（<code>UTF_8</code>、<code>ISO_8859_1</code>、<code>US_ASCII</code>、<code>UTF_16</code>）。</dd>
<dt><code>charsetName</code></dt>
<dd>解码用的字符集名字，大小写不敏感、支持别名；不能为 <code>null</code>。</dd>
<dt><code>offset</code></dt>
<dd>起始下标（含）。字节数组版本以字节为单位，字符数组和码点数组版本以对应元素为单位。</dd>
<dt><code>length</code></dt>
<dd>要取的长度，不是结束下标；区间为 <code>[offset, offset + length)</code>。</dd>
<dt><code>ascii</code></dt>
<dd>已废弃的 <code>hibyte</code> 版本使用的字节数组，每个字节对应一个字符的低 8 位。</dd>
<dt><code>hibyte</code></dt>
<dd>已废弃的 <code>hibyte</code> 版本使用的高 8 位；结果字符为 <code>(char) ((hibyte &lt;&lt; 8) | (byteValue &amp; 0xFF))</code>。</dd>
<dt><code>count</code></dt>
<dd>要取的长度，不是结束下标；区间为 <code>[offset, offset + count)</code>。</dd>
<dt><code>value</code></dt>
<dd>要拷贝的字符数组，不能为 <code>null</code>；构造时会复制数组，之后修改数组不影响字符串。</dd>
<dt><code>codePoints</code></dt>
<dd>Unicode 码点数组，不能为 <code>null</code>；元素必须是合法码点。</dd>
<dt><code>original</code></dt>
<dd>要复制的字符串，不能为 <code>null</code>。</dd>
<dt><code>buffer</code></dt>
<dd>要拷贝内容的 <code>StringBuffer</code>，不能为 <code>null</code>；构造期间会锁住它。</dd>
<dt><code>builder</code></dt>
<dd>要拷贝内容的 <code>StringBuilder</code>，不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `charsetName` 不是受支持的字符集名字（`String(byte[], String)` / `String(byte[], int, int, String)`） | `UnsupportedEncodingException`（受检异常） |
| 任一数组、字符集或字符串参数为 `null`（如 `bytes`、`charset`、`charsetName`、`value`、`codePoints`、`original`、`buffer`、`builder`） | `NullPointerException` |
| `offset < 0`、`length < 0` 或 `offset + length > bytes.length` 等区间越界（字符数组、码点数组版本对应 `count`） | `StringIndexOutOfBoundsException`（`IndexOutOfBoundsException` 的子类） |
| `String(int[], int, int)` 的码点非法（大于 `0x10FFFF`，或落在 `0xD800`–`0xDFFF` 代理区） | `IllegalArgumentException` |

## 示例

**String(byte[])**

<!-- doctest java/lang/String/Constructors.java#default-charset -->
```java
System.out.println("默认字符集 = " + java.nio.charset.Charset.defaultCharset());
// => 默认字符集 = UTF-8
byte[] asciiBytes = { 'H', 'i' };
System.out.println("new String({H,i}) = " + new String(asciiBytes) + "，字节数 " + asciiBytes.length);
// => new String({H,i}) = Hi，字节数 2
byte[] chineseBytes = "中文".getBytes();
System.out.println("默认字符集往返 -> " + new String(chineseBytes) + "，字节数 " + chineseBytes.length);
// => 默认字符集往返 -> 中文，字节数 6
```
<!-- /doctest -->

**String(byte[], Charset)**

<!-- doctest java/lang/String/Constructors.java#charset-object -->
```java
byte[] utf8Bytes = "中文".getBytes(java.nio.charset.StandardCharsets.UTF_8);
System.out.println("UTF-8 字节数 = " + utf8Bytes.length);
// => UTF-8 字节数 = 6
String decodedByCharset = new String(utf8Bytes, java.nio.charset.StandardCharsets.UTF_8);
System.out.println("按 UTF-8 解码 = " + decodedByCharset + "，length() = " + decodedByCharset.length());
// => 按 UTF-8 解码 = 中文，length() = 2
String asLatin1 = new String(utf8Bytes, java.nio.charset.StandardCharsets.ISO_8859_1);
System.out.println("按 ISO-8859-1 解码 length() = " + asLatin1.length());
// => 按 ISO-8859-1 解码 length() = 6
```
<!-- /doctest -->

**String(byte[], String)**

<!-- doctest java/lang/String/Constructors.java#charset-name -->
```java
byte[] utf8NameBytes = "中文".getBytes(java.nio.charset.StandardCharsets.UTF_8);
try {
    String decodedByName = new String(utf8NameBytes, "UTF-8");
    System.out.println("new String(bytes, \"UTF-8\") = " + decodedByName + "，length() = " + decodedByName.length());
// => new String(bytes, "UTF-8") = 中文，length() = 2
    System.out.println("别名 \"utf8\" 也能认 = " + new String(utf8NameBytes, "utf8"));
// => 别名 "utf8" 也能认 = 中文
} catch (java.io.UnsupportedEncodingException e) {
    System.out.println("字符集名字不被支持：" + e.getMessage());
}
```
<!-- /doctest -->

<!-- doctest java/lang/String/Constructors.java#unsupported-name -->
```java
byte[] oneByte = { 65 };
try {
    new String(oneByte, "NO-SUCH-CHARSET");
} catch (java.io.UnsupportedEncodingException e) {
    System.out.println("未知的字符集名字 -> " + e.getClass().getSimpleName());
// => 未知的字符集名字 -> UnsupportedEncodingException
}
try {
    new String(oneByte, (String) null);
} catch (NullPointerException e) {
    System.out.println("名字传 null      -> " + e.getClass().getSimpleName());
// => 名字传 null      -> NullPointerException
}
```
<!-- /doctest -->

**String(byte[], int, int)**

<!-- doctest java/lang/String/Constructors.java#byte-offset-length -->
```java
byte[] helloBytes = { 'H', 'e', 'l', 'l', 'o' };
System.out.println("new String(bytes, 1, 3)           = " + new String(helloBytes, 1, 3));
// => new String(bytes, 1, 3)           = ell
System.out.println("new String(bytes, 1, 4)           = " + new String(helloBytes, 1, 4));
// => new String(bytes, 1, 4)           = ello
System.out.println("new String(bytes).substring(1, 4) = " + new String(helloBytes).substring(1, 4));
// => new String(bytes).substring(1, 4) = ell
```
<!-- /doctest -->

<!-- doctest java/lang/String/Constructors.java#byte-range-error -->
```java
byte[] helloBytesErr = { 'H', 'e', 'l', 'l', 'o' };
try {
    new String(helloBytesErr, 3, 3);
} catch (IndexOutOfBoundsException e) {
    System.out.println("offset + length 超出数组 -> " + e.getClass().getSimpleName());
// => offset + length 超出数组 -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

**String(byte[], int, int, Charset)**

<!-- doctest java/lang/String/Constructors.java#byte-offset-length-charset -->
```java
byte[] cnBytes = "中文测试".getBytes(java.nio.charset.StandardCharsets.UTF_8);
System.out.println("new String(bytes, 0, 3, UTF_8) = "
        + new String(cnBytes, 0, 3, java.nio.charset.StandardCharsets.UTF_8));
// => new String(bytes, 0, 3, UTF_8) = 中
System.out.println("new String(bytes, 3, 3, UTF_8) = "
        + new String(cnBytes, 3, 3, java.nio.charset.StandardCharsets.UTF_8));
// => new String(bytes, 3, 3, UTF_8) = 文
System.out.println(String.format("切在第 4 个字节处，第 2 个字符变成 U+%04X",
        (int) new String(cnBytes, 0, 4, java.nio.charset.StandardCharsets.UTF_8).charAt(1)));
// => 切在第 4 个字节处，第 2 个字符变成 U+FFFD
```
<!-- /doctest -->

**String(byte[], int, int, String)**

<!-- doctest java/lang/String/Constructors.java#byte-offset-length-name -->
```java
byte[] gbkBytes = "中文测试".getBytes(java.nio.charset.Charset.forName("GBK"));
System.out.println("GBK 字节数 = " + gbkBytes.length);
// => GBK 字节数 = 8
try {
    System.out.println("new String(gbk, 2, 2, \"GBK\") = " + new String(gbkBytes, 2, 2, "GBK"));
// => new String(gbk, 2, 2, "GBK") = 文
} catch (java.io.UnsupportedEncodingException e) {
    System.out.println("字符集名字不被支持：" + e.getMessage());
}
```
<!-- /doctest -->

**String(byte[], int hibyte)（已废弃）**

<!-- doctest java/lang/String/Constructors.java#hibyte-2arg -->
```java
byte[] asciiHibyte = { 'A', (byte) 0xFF };
String hibyteZero = new String(asciiHibyte, 0);
String hibyteOne = new String(asciiHibyte, 1);
System.out.println(String.format("hibyte = 0 -> U+%04X U+%04X",
        (int) hibyteZero.charAt(0), (int) hibyteZero.charAt(1)));
// => hibyte = 0 -> U+0041 U+00FF
System.out.println(String.format("hibyte = 1 -> U+%04X U+%04X",
        (int) hibyteOne.charAt(0), (int) hibyteOne.charAt(1)));
// => hibyte = 1 -> U+0141 U+01FF
```
<!-- /doctest -->

**String(byte[], int hibyte, int, int)（已废弃）**

<!-- doctest java/lang/String/Constructors.java#hibyte-4arg -->
```java
byte[] asciiHibyte4 = { 'A', 'B', (byte) 0xFF };
String picked = new String(asciiHibyte4, 1, 1, 2);
System.out.println(String.format("hibyte = 1, offset = 1, count = 2 -> U+%04X U+%04X",
        (int) picked.charAt(0), (int) picked.charAt(1)));
// => hibyte = 1, offset = 1, count = 2 -> U+0142 U+01FF
System.out.println("length() = " + picked.length());
// => length() = 2
try {
    new String(asciiHibyte4, 0, 1, 3);
} catch (IndexOutOfBoundsException e) {
    System.out.println("count 超出数组 -> " + e.getClass().getSimpleName());
// => count 超出数组 -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

**String(char[])**

<!-- doctest java/lang/String/Constructors.java#char-array -->
```java
char[] charsJava = { 'J', 'a', 'v', 'a' };
String fromChars = new String(charsJava);
charsJava[0] = 'X';
System.out.println("fromChars      = " + fromChars);
// => fromChars      = Java
System.out.println("改数组之后     = " + new String(charsJava));
// => 改数组之后     = Xava
System.out.println("字符串没被影响 = " + "Java".equals(fromChars));
// => 字符串没被影响 = true
```
<!-- /doctest -->

**String(char[], int, int)**

<!-- doctest java/lang/String/Constructors.java#char-offset-count -->
```java
char[] charsHello = { 'h', 'e', 'l', 'l', 'o' };
System.out.println("new String(chars, 2, 3) = " + new String(charsHello, 2, 3));
// => new String(chars, 2, 3) = llo
System.out.println("new String(chars).substring(2, 3) = " + new String(charsHello).substring(2, 3));
// => new String(chars).substring(2, 3) = l
```
<!-- /doctest -->

<!-- doctest java/lang/String/Constructors.java#char-range-error -->
```java
char[] charsHelloErr = { 'h', 'e', 'l', 'l', 'o' };
try {
    new String(charsHelloErr, 4, 3);
} catch (IndexOutOfBoundsException e) {
    System.out.println("offset + count 超出数组 -> " + e.getClass().getSimpleName());
// => offset + count 超出数组 -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

**String(int[], int, int)**

<!-- doctest java/lang/String/Constructors.java#code-points -->
```java
int[] codePoints = { 0x20BB7, 0x4E2D };
String fromCodePoints = new String(codePoints, 0, codePoints.length);
System.out.println("new String({U+20BB7, U+4E2D}, 0, 2) = " + fromCodePoints);
// => new String({U+20BB7, U+4E2D}, 0, 2) = 𠮷中
System.out.println("length() = " + fromCodePoints.length()
        + "，codePointCount() = " + fromCodePoints.codePointCount(0, fromCodePoints.length()));
// => length() = 3，codePointCount() = 2
System.out.println("new String(codePoints, 1, 1) = " + new String(codePoints, 1, 1));
// => new String(codePoints, 1, 1) = 中
```
<!-- /doctest -->

<!-- doctest java/lang/String/Constructors.java#invalid-code-point -->
```java
try {
    new String(new int[] { 0x110000 }, 0, 1);
} catch (IllegalArgumentException e) {
    System.out.println("0x110000 不是合法码点 -> " + e.getClass().getSimpleName());
// => 0x110000 不是合法码点 -> IllegalArgumentException
}
try {
    new String(new int[] { 65, 66 }, 1, 2);
} catch (IndexOutOfBoundsException e) {
    System.out.println("offset + count 超出数组 -> " + e.getClass().getSimpleName());
// => offset + count 超出数组 -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

**String()**

<!-- doctest java/lang/String/Constructors.java#no-arg -->
```java
String empty = new String();
System.out.println("length()   = " + empty.length());
// => length()   = 0
System.out.println("isEmpty()  = " + empty.isEmpty());
// => isEmpty()  = true
System.out.println("empty == \"\" -> " + (empty == ""));
// => empty == "" -> false
System.out.println("hashCode() = " + empty.hashCode());
// => hashCode() = 0
```
<!-- /doctest -->

**String(String)**

<!-- doctest java/lang/String/Constructors.java#copy-from-string -->
```java
String literal = "hello";
String copy = new String(literal);
System.out.println("copy.equals(literal)     -> " + copy.equals(literal));
// => copy.equals(literal)     -> true
System.out.println("copy == literal          -> " + (copy == literal));
// => copy == literal          -> false
System.out.println("copy.intern() == literal -> " + (copy.intern() == literal));
// => copy.intern() == literal -> true
```
<!-- /doctest -->

**String(StringBuffer)**

<!-- doctest java/lang/String/Constructors.java#from-stringbuffer -->
```java
StringBuffer buffer = new StringBuffer("abc");
String fromBuffer = new String(buffer);
buffer.append("def");
System.out.println("构造时的内容   = " + fromBuffer);
// => 构造时的内容   = abc
System.out.println("之后 buffer   = " + buffer);
// => 之后 buffer   = abcdef
System.out.println("字符串没跟着变 = " + "abc".equals(fromBuffer));
// => 字符串没跟着变 = true
```
<!-- /doctest -->

**String(StringBuilder)**

<!-- doctest java/lang/String/Constructors.java#from-stringbuilder -->
```java
StringBuilder builder = new StringBuilder("xyz");
String fromBuilder = new String(builder);
builder.reverse();
System.out.println("fromBuilder      = " + fromBuilder);
// => fromBuilder      = xyz
System.out.println("builder 反转之后 = " + builder);
// => builder 反转之后 = zyx
System.out.println("两者已经分家     = " + !fromBuilder.contentEquals(builder));
// => 两者已经分家     = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#String, java.lang.String#String-String, java.lang.String#String-StringBuffer, java.lang.String#String-StringBuilder, java.lang.String#String-byte, java.lang.String#String-byte-Charset, java.lang.String#String-byte-String, java.lang.String#String-byte-int, java.lang.String#String-byte-int-int, java.lang.String#String-byte-int-int-Charset, java.lang.String#String-byte-int-int-String, java.lang.String#String-byte-int-int-int, java.lang.String#String-char, java.lang.String#String-char-int-int, java.lang.String#String-int-int-int}}

## 参见

- {{Jref java.lang.String#getBytes}} —— 反向操作：字符串 → 字节数组
- {{Jref java.lang.String#CASE_INSENSITIVE_ORDER}} —— 按忽略大小写排序字符串
- {{Jref java.lang.String#valueOf-char}} —— 从字符数组或对象拿字符串的静态工厂
