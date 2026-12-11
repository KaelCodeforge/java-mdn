---
title: String
compat: java.lang.String
---

# String

**`String`** 表示字符序列，是 Java 里唯一的字符串类型：所有字符串字面量（如 `"abc"`）都是它的实例，并且它不可变——任何"修改"都会返回一个新对象。

## 描述

字符串是最常用的数据类型之一。日常操作无非是：取长度、拼接、查找子串、截取、比较。Java 把这些都做成了 `String` 的方法，代价是字符串不可变——每次修改都产生新对象，所以循环里拼接要用 `StringBuilder`。

### 创建字符串

字面量直接进字符串池；`new String(...)` 一定在堆上新建对象，绕开池：

<!-- doctest java/lang/String/StringBasics.java#literal-and-new -->
```java
String s1 = "hello";
String s2 = new String("hello");
System.out.println("字面量      : " + s1);
// => 字面量      : hello
System.out.println("new String  : " + s2);
// => new String  : hello
System.out.println("s1 == s2    : " + (s1 == s2));
// => s1 == s2    : false
System.out.println("s1.equals(s2): " + s1.equals(s2));
// => s1.equals(s2): true
System.out.println("s2.intern() == s1: " + (s2.intern() == s1));
// => s2.intern() == s1: true
```
<!-- /doctest -->

### 字符串不可变

`concat`、`replace`、`substring`、`toUpperCase` 都不修改原对象，忘记接返回值是最常见的 bug：

<!-- doctest java/lang/String/StringBasics.java#immutable -->
```java
String a = "abc";
String b = a.concat("def");
a.replace('a', 'z');
System.out.println("a = " + a);
// => a = abc
System.out.println("b = " + b);
// => b = abcdef
System.out.println("a.replace 的返回值 = " + a.replace('a', 'z'));
// => a.replace 的返回值 = zbc
System.out.println("调用之后 a 还是 = " + a);
// => 调用之后 a 还是 = abc
```
<!-- /doctest -->

### 字符串池

字面量和编译期可确定的拼接结果共享池里的对象；运行时拼出来的新串可以通过 `intern()` 回到池里：

<!-- doctest java/lang/String/StringBasics.java#pool -->
```java
String x = "java";
String y = "ja" + "va";
String z = "ja";
String w = z + "va";
System.out.println("y == x（编译期常量折叠）: " + (y == x));
// => y == x（编译期常量折叠）: true
System.out.println("w == x（运行时拼接）    : " + (w == x));
// => w == x（运行时拼接）    : false
System.out.println("w.intern() == x         : " + (w.intern() == x));
// => w.intern() == x         : true
```
<!-- /doctest -->

### UTF-16、代码单元与代码点

`String` 内部按下标访问的最小单位是 UTF-16 代码单元（`char`，16 位）。BMP 之外的字符（emoji、部分生僻字）一个字符占**两个**代码单元，于是 `length()` 会比"肉眼字符数"大。按字符处理要用 `codePointCount()` / `codePoints()`：

<!-- doctest java/lang/String/StringBasics.java#unicode-length -->
```java
String emoji = "\uD83D\uDE04";
System.out.println("emoji = " + emoji);
// => emoji = 😄
System.out.println("length()（代码单元）    = " + emoji.length());
// => length()（代码单元）    = 2
System.out.println("codePointCount（代码点） = " + emoji.codePointCount(0, emoji.length()));
// => codePointCount（代码点） = 1
String rare = "\uD842\uDFB7野家";
System.out.println("rare = " + rare + "，length() = " + rare.length());
// => rare = 𠮷野家，length() = 4
rare.codePoints().forEach(cp -> System.out.println("  代码点 U+" + Integer.toHexString(cp).toUpperCase()));
// =>   代码点 U+20BB7
// =>   代码点 U+91CE
// =>   代码点 U+5BB6
```
<!-- /doctest -->

### 比较字符串

内容比较一律 `equals`，排序用 `compareTo`，忽略大小写用 `equalsIgnoreCase`；`==` 比的是引用地址：

<!-- doctest java/lang/String/StringBasics.java#compare -->
```java
String m = "apple";
String n = "banana";
System.out.println("compareTo(banana)      = " + m.compareTo(n));
// => compareTo(banana)      = -1
System.out.println("equals(banana)         = " + m.equals(n));
// => equals(banana)         = false
System.out.println("equalsIgnoreCase(APPLE) = " + m.equalsIgnoreCase("APPLE"));
// => equalsIgnoreCase(APPLE) = true
```
<!-- /doctest -->

{{Members java.lang.String}}

## 构造函数 {#group-constructors}

### String(...) {#constructors}

`new String(...)` 一共有 15 个重载。它们不是 15 种语法，而是同一个语法按「输入从哪来」分成的四类：字节数组、字符数组、已有字符串或缓冲区，外加一个空串和一组码点。

大部分场景写字面量 `"abc"` 就够了；需要构造器，通常是因为手上拿的是字节或字符数组。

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

**字符集三选一**

字节数组重载的差别，一半在字符集怎么写：

| 写法 | 异常 | 用在什么时候 |
|---|---|---|
| 不写（默认字符集） | 无 | 只有字节确实由本机默认编码产出、且跨平台也无所谓时 |
| `Charset charset` | 无（`null` 抛 NPE） | **推荐**：字符集是常量，编译期查得到 |
| `String charsetName` | 受检 `UnsupportedEncodingException` | 字符集名字来自配置或协议、运行时才知道 |

默认字符集指 `Charset.defaultCharset()`，JDK 8 里由 `file.encoding` 决定，而它通常来自系统 locale。所以同一份字节在不同机器上可能解出完全不同的字符串：UTF-8 下 `"中文"` 是 6 个字节，GBK 下是 4 个。

**区间参数是「起点 + 长度」**

带 `offset` / `length`（或 `count`）的重载取的都是 `[offset, offset + length)`，第二个参数是**长度**，不是结束下标：

| 调用 | 取到的范围 |
|---|---|
| `new String(bytes, 2, 3)` | 下标 2、3、4 三个字节 |
| `s.substring(2, 3)` | 下标 2 一个字符 |

越界一律抛 `IndexOutOfBoundsException`；数组或字符集为 `null` 抛 `NullPointerException`。

**解码不检查字符边界**

按字节切片时，如果切点落在一个多字节字符中间，解码器**不抛异常**，而是给出替换字符 `U+FFFD`。按字节偏移取数据时，偏移应当来自协议里"整字符"的边界，或者解码后检查有没有 `\uFFFD`。

#### 从字节数组构造

**String(byte[])**

<span id="String-byte"></span>

```java
public String(byte[] bytes)
```

按默认字符集解码整个数组。

它省掉了字符集参数，代价是结果依赖运行环境——同一份字节在开发机和服务器上可能不同。跨机器传输的数据不要用它，改造方法见上一节的表。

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

<span id="String-byte-Charset"></span>

```java
public String(byte[] bytes, Charset charset)
```

按指定字符集解码整个数组，没有受检异常。

`Charset` 不可变且线程安全，可以放进 `static final` 复用；常用字符集在 `StandardCharsets` 里有常量（`UTF_8`、`ISO_8859_1`、`US_ASCII`、`UTF_16`）。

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

<span id="String-byte-String"></span>

```java
public String(byte[] bytes, String charsetName) throws UnsupportedEncodingException
```

和上一个完全一样，只是字符集用名字表达。名字在运行时才查表，所以要么抛受检异常、要么自己处理；名字大小写不敏感、支持别名（`"utf8"`、`"UTF-8"` 都行），写错抛 `UnsupportedEncodingException`。

字符集在循环里固定不变时，优先用上一个重载：`Charset` 对象查一次就够，不必每次重新解析名字。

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

<span id="String-byte-int-int"></span>

```java
public String(byte[] bytes, int offset, int length)
```

解码数组的一段，字符集仍取默认值。

`length` 是字节个数而不是结束下标，容易和 `substring(begin, end)` 看混：同一组数字两个 API 取到的范围不一样，而 `length` 甚至不要求落在完整字符的边界上。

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

<span id="String-byte-int-int-Charset"></span>

```java
public String(byte[] bytes, int offset, int length, Charset charset)
```

从字节流里"抠一段再解码"最可控的写法：范围自己定，字符集也自己定，没有受检异常。协议解析、读二进制文件、处理网络包帧都用它。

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

<span id="String-byte-int-int-String"></span>

```java
public String(byte[] bytes, int offset, int length, String charsetName)
        throws UnsupportedEncodingException
```

四个字节重载里最"全"也最啰嗦的一个：既要算范围，又要用名字表达字符集，还要处理受检异常。参数顺序与 `Charset` 版本一致，字符集在最后。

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

`hibyte` 提供高 8 位，字节无符号铺在低 8 位。这是 JDK 1.0 时代做字符集转换的遗留接口，JDK 1.1 起废弃，用 `String(byte[], Charset)` 代替。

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

**String(byte[], int hibyte, int, int)　（已废弃）**

<span id="String-byte-int-int-int"></span>

```java
@Deprecated
public String(byte[] ascii, int hibyte, int offset, int count)
```

逐字节规则与上一个相同，只是多了 `offset` / `count` 选一段。注意 `hibyte` 排在**第二个**，与其它「区间 + 字符集」重载的参数顺序不一致。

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

#### 从字符数组构造

字符已经在 UTF-16 代码单元这一层了，所以这一组**没有字符集参数**——字符集只存在于字节和字符之间。

**String(char[])**

<span id="String-char"></span>

```java
public String(char[] value)
```

整个数组拷贝成字符串，长度与数组一致。构造器会复制数组，之后改 `value` 不影响字符串，反过来也一样。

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

<span id="String-char-int-int"></span>

```java
public String(char[] value, int offset, int count)
```

取 `value[offset, offset + count)`。与字节版本一样，第二个参数是长度；既不同于 `substring` 的结束下标，也不同于 `String(char[])` 的整数组。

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

<span id="String-int-int-int"></span>

```java
public String(int[] codePoints, int offset, int count)
```

唯一以**码点**为单位、而不是以 UTF-16 代码单元为单位的构造器，适合处理 `codePointAt`、`codePoints()` 拿到的数据。增补字符（如 emoji）会被自动转成代理对，所以字符串的 `length()` 可能大于 `count`。

非法码点（大于 `0x10FFFF`，或落在 `0xD800`–`0xDFFF` 代理区）抛 `IllegalArgumentException`；孤立的代理码点不报错，但得到的字符串无法正常显示。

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

#### 拷贝已有字符串或缓冲区

**String()**

<span id="String"></span>

```java
public String()
```

空串。和字面量 `""` 内容相同、身份不同：`new String() == ""` 为 `false`，`new String().intern() == ""` 为 `true`。实际代码里直接写 `""` 即可。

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

<span id="String-String"></span>

```java
public String(String original)
```

内容一字不差，身份是新的：`equals` 为 `true`、`==` 为 `false`。唯一的正当理由是要一个不与原文共享身份的对象（做池化对比、演示可变性）；其余场合直接赋值即可。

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

<span id="String-StringBuffer"></span>

```java
public String(StringBuffer buffer)
```

它是**快照**，不是视图：构造结束后再 `append`、`setCharAt`、`delete`，字符串都不受影响。构造期间会对 `buffer` 加锁，所以拿到的一定是一致的内容。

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

<span id="String-StringBuilder"></span>

```java
public String(StringBuilder builder)
```

语义与 `StringBuffer` 版本一致，也是快照；区别是不加锁，单线程下略快。`StringBuilder.toString()` 结果相同，习惯上更常用后者。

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

**参见**

- {{Jref java.lang.String#getBytes}} —— 反向操作：字符串 → 字节数组
- {{Jref java.lang.String#CASE_INSENSITIVE_ORDER}} —— 按忽略大小写排序字符串
- {{Jref java.lang.String#valueOf-char}} —— 从字符数组或对象拿字符串的静态工厂

## 字段 {#group-fields}

### CASE_INSENSITIVE_ORDER {#CASE_INSENSITIVE_ORDER}

`String` 的 **`CASE_INSENSITIVE_ORDER`** 字段是一个**不区分大小写**的 `Comparator<String>`，比较规则等价于 {{Jref java.lang.String#compareToIgnoreCase}}。

```java
public static final Comparator<String> CASE_INSENSITIVE_ORDER
```

**字段值：全 JVM 唯一的那个比较器**

字段的值是一个 `Comparator<String>` 实例，JVM 里只有这一个，可以直接传给排序和有序集合。它无状态，所以线程安全；读取字段不抛异常、也不新建对象。

**`compare(a, b)` 的返回值：只保证符号**

`compare(a, b)` 等价于 `a.compareToIgnoreCase(b)`：逐字符把两边都转成大写（`Character.toUpperCase`）再比码点，因此 `"apple"` 和 `"APPLE"` 比较结果是 `0`。返回值只表达三者的顺序关系——前面为负数、相等为 `0`、后面为正数，**具体数值没有约定**（实现上返回的是码点差值，不要依赖这个值），所以只能判 `> 0` / `== 0` / `< 0`，不能当距离或下标用。

它不考虑 locale，也不忽略重音：`compare("a", "á")` 不是 `0`，要按语言习惯排序用 `java.text.Collator`，见下。

最重要的性质是**与 `equals` 不一致**（inconsistent with equals）：两个字符串 `compare` 为 `0`，`equals` 却可能是 `false`。后果很具体：

- 排序、分组、忽略大小写的去重：正确且高效。
- 当 `TreeMap` / `TreeSet` 的比较器：`"apple"` 和 `"APPLE"` 会被当成**同一个键**，后写入的值覆盖前一个。这通常不是想要的，用之前先想清楚。
- 判断两个字符串是否"相等"：仍然用 {{Jref java.lang.String#equalsIgnoreCase}}，别用 `compare(...) == 0` 代替。

常见用法：`Arrays.sort(words, String.CASE_INSENSITIVE_ORDER)`、`Collections.sort(list, ...)`、`stream.sorted(String.CASE_INSENSITIVE_ORDER)`、`new TreeMap<>(String.CASE_INSENSITIVE_ORDER)`。`Arrays.sort(Object[])` 是稳定排序，`compare` 为 `0` 的元素保留输入顺序。它**不处理 `null`**：`compare(null, "a")` 抛 `NullPointerException`，要让 `null` 排在前面得包一层 `Comparator.nullsFirst(...)`。

和 `Collator` 的取舍：

| | `CASE_INSENSITIVE_ORDER` | `Collator` |
|---|---|---|
| 判定依据 | 逐字符大写后比码点 | 语言相关的排序规则（重音、变音、连字） |
| locale | 无关，行为固定 | 由实例的 locale 决定 |
| 强度可调 | 不能 | `setStrength`：`PRIMARY` 时 `"a"` 与 `"á"` 相等 |
| 速度 | 快，适合大集合 | 慢一些，适合面向用户的排序 |

**示例**

**数组排序**

<!-- doctest java/lang/String/Constructors.java#sort-ignore-case -->
```java
String[] words = { "banana", "Apple", "cherry", "apple" };
java.util.Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);
System.out.println(java.util.Arrays.toString(words));
// => [Apple, apple, banana, cherry]
System.out.println("compare(apple, APPLE) = " + String.CASE_INSENSITIVE_ORDER.compare("apple", "APPLE"));
// => compare(apple, APPLE) = 0
```
<!-- /doctest -->

**用作 TreeMap 的比较器**

<!-- doctest java/lang/String/Constructors.java#tree-map -->
```java
java.util.TreeMap<String, Integer> map = new java.util.TreeMap<>(String.CASE_INSENSITIVE_ORDER);
map.put("apple", 1);
map.put("APPLE", 2);
map.put("Banana", 3);
System.out.println("size = " + map.size());
// => size = 2
System.out.println("内容 = " + map);
// => 内容 = {apple=2, Banana=3}
```
<!-- /doctest -->

**与 Collator 的差别**

`Collator` 调到 `PRIMARY` 会把 `a` 和 `á` 视为相等，`CASE_INSENSITIVE_ORDER` 不会：

<!-- doctest java/lang/String/Constructors.java#collator-vs-ci -->
```java
java.text.Collator collator = java.text.Collator.getInstance(java.util.Locale.ENGLISH);
collator.setStrength(java.text.Collator.PRIMARY);
System.out.println("Collator(PRIMARY) compare(a, á)        = " + collator.compare("a", "\u00E1") + "（视为相等）");
// => Collator(PRIMARY) compare(a, á)        = 0（视为相等）
System.out.println("CASE_INSENSITIVE_ORDER compare(a, á)   = "
        + Integer.signum(String.CASE_INSENSITIVE_ORDER.compare("a", "\u00E1"))
        + "（只保证符号：a 排在前）");
// => CASE_INSENSITIVE_ORDER compare(a, á)   = -1（只保证符号：a 排在前）
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#compareToIgnoreCase}} —— 字段背后的比较语义
- {{Jref java.lang.String#equalsIgnoreCase}} —— 判等用这个，不用比较器
- {{Jref java.lang.String#compareTo}} —— 区分大小写的比较

## 实例方法 {#group-methods}

### charAt() {#charAt}

`String` 的 **`charAt(int)`** 方法返回指定下标处的单个 `char`，下标从 0 开始，上限是 `length() - 1`。

```java
public char charAt(int index)
```

**参数**

<dl class="api-list">
<dt><code>index</code></dt>
<dd>下标，从 0 开始，合法范围 <code>0</code> 到 <code>length() - 1</code>。</dd>
</dl>

**返回值**

该下标处的 UTF-16 代码单元，类型是 `char`（16 位无符号）。`index` 为负数或不小于 `length()` 时抛 `StringIndexOutOfBoundsException`。

`charAt` 按**代码单元**取字符，返回 `char` 而不是 `String`，所以能直接和字符字面量比较，比如 `s.charAt(0) == 'h'`。它的边界和相邻方法的差别值得记一下：

| 情况 | `charAt` 的行为 |
|---|---|
| `index < 0` 或 `index >= length()` | 抛 `StringIndexOutOfBoundsException`，它是 `IndexOutOfBoundsException` 的子类 |
| 空串 `""` 上取任何下标 | 一定抛异常，因为没有合法下标 |
| BMP 之外的字符（emoji、部分生僻字） | 只能取到"半个字符"：高代理或低代理，单个 `char` 无法表示 |

最后一条是本方法最容易踩的坑。`"😀"` 的 `length()` 是 2，`charAt(0)` 和 `charAt(1)` 分别拿到代理对的两半，两个 `char` 拼起来才是完整的字符。要按"字符"访问，用 {{Jref java.lang.String#codePointAt}}，它会把代理对合并成一个码点。

另外两个常见混淆：{{Jref java.lang.String#indexOf-int}} 是"找字符，找不到返回 `-1`"，不抛异常；`substring(i, i + 1)` 得到的是 `String`，`charAt(i)` 得到的是 `char`，后者更轻量。

**示例**

**取指定下标的字符**

<!-- doctest java/lang/String/CharAccess.java#charAt-basic -->
```java
String s = "hello";
String zh = "中文";
System.out.println("s.charAt(0)   -> " + s.charAt(0));
// => s.charAt(0)   -> h
System.out.println("s.charAt(4)   -> " + s.charAt(4) + "（最后一个，下标 length() - 1）");
// => s.charAt(4)   -> o（最后一个，下标 length() - 1）
System.out.println("zh.charAt(1)  -> " + zh.charAt(1) + "，int 值 -> " + (int) zh.charAt(1));
// => zh.charAt(1)  -> 文，int 值 -> 25991
```
<!-- /doctest -->

**代理对字符只能取到半个**

<!-- doctest java/lang/String/CharAccess.java#charAt-surrogate -->
```java
String surro = "\uD83D\uDE00";
char hi = surro.charAt(0);
char lo = surro.charAt(1);
System.out.println("surro.length() -> " + surro.length());
// => surro.length() -> 2
System.out.println("charAt(0) -> " + (int) hi + " (U+" + Integer.toHexString(hi).toUpperCase() + ")，高代理");
// => charAt(0) -> 55357 (U+D83D)，高代理
System.out.println("charAt(1) -> " + (int) lo + " (U+" + Integer.toHexString(lo).toUpperCase() + ")，低代理");
// => charAt(1) -> 56832 (U+DE00)，低代理
System.out.println("两个 char 拼回来 -> " + new String(new char[] {hi, lo}));
// => 两个 char 拼回来 -> 😀
```
<!-- /doctest -->

**越界抛 StringIndexOutOfBoundsException**

<!-- doctest java/lang/String/CharAccess.java#charAt-out-of-bounds -->
```java
String str = "hello";
try {
    str.charAt(-1);
} catch (StringIndexOutOfBoundsException ex) {
    System.out.println("charAt(-1)        -> " + ex.getClass().getName());
// => charAt(-1)        -> java.lang.StringIndexOutOfBoundsException
    System.out.println("是 IndexOutOfBoundsException 子类 -> " + (ex instanceof IndexOutOfBoundsException));
// => 是 IndexOutOfBoundsException 子类 -> true
}
try {
    str.charAt(str.length());
} catch (IndexOutOfBoundsException ex) {
    System.out.println("charAt(length())  -> " + ex.getClass().getName());
// => charAt(length())  -> java.lang.StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#codePointAt}} —— 按码点取字符，自动合并代理对
- {{Jref java.lang.String#length}} —— 下标的上限来自它
- {{Jref java.lang.String#toCharArray}} —— 一次取出全部 `char`

### chars() {#chars}

`String` 的 **`chars()`** 方法把字符串的 UTF-16 **代码单元**变成一个 `IntStream`，每个元素是一个 `char` 的数值（`0`–`0xFFFF`）。

```java
public IntStream chars()
```

**返回值**

`java.util.stream.IntStream`，元素个数等于 `length()`。无参数，不抛异常；流是延迟计算的，只有在终端操作（`count`、`toArray`、`forEach`、`collect`……）时才真正遍历。

`chars()` 是流式版的 {{Jref java.lang.String#charAt}}：把逐个下标取值改成一次拿到整串。因为元素是 `char`，所以它给的仍是**代码单元**，BMP 之外的字符会被拆成两半：

| 字符串 | `chars()` 的元素 |
|---|---|
| `"abc"` | `97, 98, 99` |
| `"a😀"` | `97, 55357, 56832`（高代理 + 低代理） |
| `""` | 空流 |

想要真正的字符（码点）用 {{Jref java.lang.String#codePoints}}，它在内部会把代理对合并。判断依据很简单：结果里出现 `0xD800`–`0xDFFF` 区间的数，就说明有字符被拆开了。

使用上有三件事要记住：

- **流只能消费一次**。`IntStream` 和别的 `Stream` 一样，遍历过就废了，需要再遍历时重新调 `s.chars()`（每次调用返回新的流，开销很小）。
- **返回的是 `IntStream`**（`java.util.stream.IntStream`），不是 `Stream<Character>`。要转成对象流得用 `mapToObj`，比如 `s.chars().mapToObj(c -> (char) c)`。
- **打印要看清楚**。`System.out.println(s.chars())` 打印的是流对象的 `toString`（如 `java.util.stream.IntStream@...`），想看到内容得先收集：`.boxed().collect(Collectors.toList())` 或 `Arrays.toString(s.chars().toArray())`。

Java 8 起才有这个方法，Java 8 项目可以直接用；不需要流的场景下，普通 `for` 循环加 `charAt` 更快也更省内存。

**示例**

**拿到代码单元序列**

<!-- doctest java/lang/String/CharAccess.java#chars-basic -->
```java
System.out.println("\"abc\".chars()  -> " + java.util.Arrays.toString("abc".chars().toArray()));
// => "abc".chars()  -> [97, 98, 99]
System.out.println("\"abc\".chars().count() -> " + "abc".chars().count());
// => "abc".chars().count() -> 3
System.out.println("\"中文\".chars() -> " + java.util.Arrays.toString("中文".chars().toArray()));
// => "中文".chars() -> [20013, 25991]
System.out.println("\"\".chars().count()    -> " + "".chars().count());
// => "".chars().count()    -> 0
System.out.println("boxed().collect() -> " + "abc".chars().boxed().collect(java.util.stream.Collectors.toList()));
// => boxed().collect() -> [97, 98, 99]
```
<!-- /doctest -->

**与 codePoints() 对比：emoji 被拆成两个元素**

<!-- doctest java/lang/String/CharAccess.java#chars-vs-codepoints -->
```java
String mixed2 = "a\uD83D\uDE00";
System.out.println("mixed.length() -> " + mixed2.length());
// => mixed.length() -> 3
System.out.println("chars()      -> " + java.util.Arrays.toString(mixed2.chars().toArray()));
// => chars()      -> [97, 55357, 56832]
System.out.println("codePoints() -> " + java.util.Arrays.toString(mixed2.codePoints().toArray()));
// => codePoints() -> [97, 128512]
System.out.println("chars() 给出 55357（高代理），codePoints() 才给出 128512");
// => chars() 给出 55357（高代理），codePoints() 才给出 128512
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#codePoints}} —— 按码点出流，自动合并代理对
- {{Jref java.lang.String#charAt}} —— 按下标取单个代码单元
- {{Jref java.lang.String#length}} —— 代码单元个数，等于 `chars().count()`
- {{Jref java.lang.String#toCharArray}} —— 想要数组而不是流时用它

### codePointAt() {#codePointAt}

`String` 的 **`codePointAt(int)`** 方法返回指定下标处的 Unicode 码点（code point）。下标落在代理对开头时，它把两个代码单元合并成一个码点返回。

```java
public int codePointAt(int index)
```

**参数**

<dl class="api-list">
<dt><code>index</code></dt>
<dd>代码单元下标，合法范围 <code>0</code> 到 <code>length() - 1</code>。越界抛 <code>StringIndexOutOfBoundsException</code>（<code>IndexOutOfBoundsException</code> 的子类，JDK 文档按父类描述）。</dd>
</dl>

**返回值**

该位置的码点，类型 `int`，范围 `0` 到 `0x10FFFF`。若该位置的 `char` 是高代理且后一个 `char` 是低代理，返回合并后的完整码点（大于 `0xFFFF`）；否则返回这个 `char` 的数值。

`char` 只有 16 位，BMP 之外的字符（emoji、部分生僻字）在 UTF-16 里存成两个代码单元：高代理（`0xD800`–`0xDBFF`）+ 低代理（`0xDC00`–`0xDFFF`）。`codePointAt` 就是负责把这种组合还原成一个码点的方法。和 {{Jref java.lang.String#charAt}} 的具体差别：

| 调用 | `"😀"`（U+1F600）上的结果 |
|---|---|
| `charAt(0)` | `55357`，即 `0xD83D`，只是一个高代理 |
| `charAt(1)` | `56832`，即 `0xDE00`，只是一个低代理 |
| `codePointAt(0)` | `128512`，即完整的 U+1F600 |
| `codePointAt(1)` | `56832`，低代理本身——**不是**一个合法码点 |

只有"高代理 + 低代理"才算完整字符，所以遍历要看串里有没有 BMP 之外的字符：只有 BMP 字符（纯中文、ASCII）时，`for (int i = 0; i < s.length(); i++) s.charAt(i)` 就够；可能有 emoji 或生僻字时按码点走，用 `i += Character.charCount(s.codePointAt(i))` 推进，或者直接用 {{Jref java.lang.String#codePoints}}。

**示例**

**BMP 内的字符：char 与码点数值相同**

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

**下标 0 拿到完整 emoji，下标 1 只剩低代理**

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

**合法下标范围与越界异常**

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

**参见**

- {{Jref java.lang.String#charAt}} —— 按代码单元取，不合并代理对
- {{Jref java.lang.String#codePointBefore}} —— 取指定下标**之前**的码点
- {{Jref java.lang.String#codePointCount}} —— 一段文本里有几个码点
- {{Jref java.lang.String#codePoints}} —— 把所有码点变成 `IntStream`

### codePointBefore() {#codePointBefore}

`String` 的 **`codePointBefore(int)`** 方法返回指定下标**之前**那个字符的 Unicode 码点。下标指向字符的"后面"，所以最小合法值是 `1` 而不是 `0`。

```java
public int codePointBefore(int index)
```

**参数**

<dl class="api-list">
<dt><code>index</code></dt>
<dd>代码单元下标，合法范围 <code>1</code> 到 <code>length()</code>。它表示"光标位置"，返回的是光标左边那个字符。传 <code>0</code> 或大于 <code>length()</code> 抛 <code>StringIndexOutOfBoundsException</code>。</dd>
</dl>

**返回值**

`index - 1` 处字符的码点。若 `index - 1` 是低代理、`index - 2` 是高代理，返回合并后的完整码点；否则返回该 `char` 的数值。

`codePointBefore` 是 {{Jref java.lang.String#codePointAt}} 的反向版本：`codePointAt` 从下标往后看，`codePointBefore` 从下标往前看。区别不只是方向，**合法范围也不同**：

| 方法 | 合法下标 | 边界含义 |
|---|---|---|
| `codePointAt(i)` | `0 .. length() - 1` | 下标指向字符本身 |
| `codePointBefore(i)` | `1 .. length()` | 下标指向字符之后 |

所以 `s.codePointBefore(s.length())` 是取最后一个字符，这种方式很常用；而 `s.codePointBefore(0)` 一定抛异常，因为 `0` 之前没有字符。

代理对的判定是"回头看"：如果 `index - 1` 是低代理并且 `index - 2` 是高代理，两个代码单元合成一个码点返回；否则只返回 `index - 1` 那一个 `char`。于是 `"a😀"` 上 `codePointBefore(3)` 得到完整的 U+1F600，而 `codePointBefore(2)` 只得到高代理 `0xD83D`——半截不是合法码点。

逆序遍历整个字符串就是 `for (int i = s.length(); i > 0; i -= Character.charCount(s.codePointBefore(i)))`。

顺带提醒：`String` 没有 `codePointBefore` 对应的"从末尾数第 n 个"方法，要拿某个码点下标用 {{Jref java.lang.String#offsetByCodePoints}}。

**示例**

**取下标之前的字符**

<!-- doctest java/lang/String/CharAccess.java#cp-before-basic -->
```java
String word = "abc";
System.out.println("word.codePointBefore(1) -> " + word.codePointBefore(1) + "（下标 1 之前是 'a'）");
// => word.codePointBefore(1) -> 97（下标 1 之前是 'a'）
System.out.println("word.codePointBefore(3) -> " + word.codePointBefore(3) + "（下标 3 之前是 'c'）");
// => word.codePointBefore(3) -> 99（下标 3 之前是 'c'）
try {
    word.codePointBefore(0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("codePointBefore(0)      -> " + ex.getClass().getName());
// => codePointBefore(0)      -> java.lang.StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

**代理对：从右往左看也能合并**

<!-- doctest java/lang/String/CharAccess.java#cp-before-surrogate -->
```java
String pair = "a\uD83D\uDE00";
int before3 = pair.codePointBefore(3);
int before2 = pair.codePointBefore(2);
System.out.println("pair = " + pair + "，length() -> " + pair.length());
// => pair = a😀，length() -> 3
System.out.println("codePointBefore(3) -> " + before3 + " (U+" + Integer.toHexString(before3).toUpperCase() + ")，完整 emoji");
// => codePointBefore(3) -> 128512 (U+1F600)，完整 emoji
System.out.println("codePointBefore(2) -> " + before2 + " (U+" + Integer.toHexString(before2).toUpperCase() + ")，只有高代理");
// => codePointBefore(2) -> 55357 (U+D83D)，只有高代理
System.out.println("codePointBefore(1) -> " + pair.codePointBefore(1) + "（'a'）");
// => codePointBefore(1) -> 97（'a'）
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#codePointAt}} —— 正向取码点，合法范围是 `0 .. length() - 1`
- {{Jref java.lang.String#codePointCount}} —— 一段文本里有几个码点
- {{Jref java.lang.String#offsetByCodePoints}} —— 按码点偏移换算下标
- {{Jref java.lang.String#charAt}} —— 按代码单元取，`charAt(length() - 1)` 是最后一个代码单元

### codePointCount() {#codePointCount}

`String` 的 **`codePointCount(int, int)`** 方法数出一个下标区间里有几个 Unicode 码点，也就是"肉眼看到几个字符"。

```java
public int codePointCount(int beginIndex, int endIndex)
```

**参数**

<dl class="api-list">
<dt><code>beginIndex</code></dt>
<dd>起始下标，包含。不能为负。</dd>
<dt><code>endIndex</code></dt>
<dd>结束下标，<strong>不包含</strong>。不能大于 <code>length()</code>，也不能小于 <code>beginIndex</code>。</dd>
</dl>

**返回值**

区间 `[beginIndex, endIndex)` 内的码点个数，类型 `int`。参数越界或 `beginIndex > endIndex` 时抛 `IndexOutOfBoundsException`。

统计区间用左闭右开，和 {{Jref java.lang.String#substring-int-int}} 一致：`codePointCount(1, 3)` 数的正是 `substring(1, 3)` 那两个代码单元里的字符。

它和 {{Jref java.lang.String#length}} 的差别只在代理对：每个代理对占 2 个代码单元、1 个码点，所以 `codePointCount(0, s.length())` 才是字符数。`"hello"` 两者相等（都是 5），`"😀"` 是 `2` 对 `1`，`"a😀b"` 是 `4` 对 `3`。

几个边界值得实测记住：

- **空区间返回 0**：`codePointCount(2, 2)` 是 `0`，不抛异常。
- **区间切在代理对中间，两半各算 1 个**。`"a😀b"` 的 `codePointCount(1, 2)` 只覆盖高代理、`codePointCount(2, 3)` 只覆盖低代理，两次都返回 `1`——它数的是"区间里有多少个码点"，不是"完整的字符"。
- **抛的是父类异常**：参数非法时抛 `IndexOutOfBoundsException`，而不是 `StringIndexOutOfBoundsException`（`substring` 这类按单下标工作的方法抛的是后者）。
- **开销是 O(n)**。别在循环里反复调用它来计算长度，提前算一次存起来。

Java 8 里也可以用 {{Jref java.lang.String#codePoints}} 数全串：`s.codePoints().count()` 结果是 `long`，语义与 `codePointCount(0, s.length())` 相同，但要多创建一个流对象。

**示例**

**代码单元数 vs 码点数**

<!-- doctest java/lang/String/CharAccess.java#cp-count-basic -->
```java
String onlyAscii = "hello";
String onlyEmoji = "\uD83D\uDE00";
String mixed = "a" + onlyEmoji + "b";
System.out.println("hello -> length " + onlyAscii.length() + "，codePointCount " + onlyAscii.codePointCount(0, onlyAscii.length()));
// => hello -> length 5，codePointCount 5
System.out.println("emoji -> length " + onlyEmoji.length() + "，codePointCount " + onlyEmoji.codePointCount(0, onlyEmoji.length()));
// => emoji -> length 2，codePointCount 1
System.out.println("a😀b  -> length " + mixed.length() + "，codePointCount " + mixed.codePointCount(0, mixed.length()));
// => a😀b  -> length 4，codePointCount 3
```
<!-- /doctest -->

**区间计数与边界情况**

<!-- doctest java/lang/String/CharAccess.java#cp-count-range -->
```java
String range = "a\uD83D\uDE00b";
System.out.println("length() -> " + range.length() + "，codePointCount(0, 4) -> " + range.codePointCount(0, range.length()));
// => length() -> 4，codePointCount(0, 4) -> 3
System.out.println("codePointCount(1, 3) -> " + range.codePointCount(1, 3) + "（只数中间的 emoji）");
// => codePointCount(1, 3) -> 1（只数中间的 emoji）
System.out.println("codePointCount(1, 2) -> " + range.codePointCount(1, 2) + "（只覆盖高代理的一半）");
// => codePointCount(1, 2) -> 1（只覆盖高代理的一半）
System.out.println("codePointCount(2, 3) -> " + range.codePointCount(2, 3) + "（只覆盖低代理的一半）");
// => codePointCount(2, 3) -> 1（只覆盖低代理的一半）
System.out.println("codePointCount(2, 2) -> " + range.codePointCount(2, 2) + "（空区间）");
// => codePointCount(2, 2) -> 0（空区间）
try {
    range.codePointCount(2, 1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("codePointCount(2, 1) -> " + ex.getClass().getName());
// => codePointCount(2, 1) -> java.lang.IndexOutOfBoundsException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#length}} —— 代码单元个数，通常大于等于码点数
- {{Jref java.lang.String#codePoints}} —— 把码点变成流，可 `count()` 或逐个处理
- {{Jref java.lang.String#offsetByCodePoints}} —— 已知码点偏移，换算成代码单元下标
- {{Jref java.lang.String#substring-int-int}} —— 同样左闭右开的区间方法

### codePoints() {#codePoints}

`String` 的 **`codePoints()`** 方法把字符串的 Unicode 码点变成一个 `IntStream`，每个元素是一个完整的字符（可能是 `0x10000` 以上的值）。

```java
public IntStream codePoints()
```

**返回值**

`java.util.stream.IntStream`，元素个数等于 `codePointCount(0, length())`。无参数，不抛异常；流延迟计算，只能消费一次。

`codePoints()` 是处理"字符"而不是"代码单元"的流式入口：代理对在流里只出现一次，值就是完整码点。同一个 emoji 在三个 API 上的表现：

| 调用 | `"a😀"` |
|---|---|
| `length()` | `3` |
| `chars()` | `97, 55357, 56832` |
| `codePoints()` | `97, 128512` |

常见用法：

- 计数：`s.codePoints().count()`，得到 `long`，等价于 {{Jref java.lang.String#codePointCount}}。
- 过滤 / 处理单个字符：`s.codePoints().filter(cp -> cp > 0x7F).forEach(...)`。
- 转回字符串：把码点塞回 `int[]`，再用 `new String(cps, 0, cps.length)`；单个码点用 `new String(Character.toChars(cp))` 或先 `mapToObj` 再收集。
- 转成集合：`s.codePoints().boxed().collect(Collectors.toList())`，`collect` 需要 `import java.util.stream.Collectors`。

注意它同样是**延迟、单次**的流；`System.out.println(s.codePoints())` 只会打印流的对象标识，看不到内容。Java 8 项目可以直接用，但纯遍历场景下普通的 `for` + `codePointAt` 循环更轻量。

**示例**

**逐个打印码点**

<!-- doctest java/lang/String/CharAccess.java#code-points-basic -->
```java
String cpSource = "a\uD83D\uDE00中";
System.out.println("cpSource = " + cpSource + "，length() -> " + cpSource.length());
// => cpSource = a😀中，length() -> 4
System.out.println("codePoints().count() -> " + cpSource.codePoints().count());
// => codePoints().count() -> 3
System.out.println("BMP 之外的码点个数   -> " + cpSource.codePoints().filter(cp -> cp > 0xFFFF).count());
// => BMP 之外的码点个数   -> 1
cpSource.codePoints().mapToObj(cp -> "U+" + Integer.toHexString(cp).toUpperCase()).forEach(cp -> System.out.println("码点 " + cp));
// => 码点 U+61
// => 码点 U+1F600
// => 码点 U+4E2D
```
<!-- /doctest -->

**码点数组能还原成原字符串**

<!-- doctest java/lang/String/CharAccess.java#code-points-back-to-string -->
```java
String pair2 = "\uD83D\uDE00\uD842\uDFB7";
int[] cps = pair2.codePoints().toArray();
String rebuilt = new String(cps, 0, cps.length);
System.out.println("pair.length() -> " + pair2.length() + "，码点数 -> " + cps.length);
// => pair.length() -> 4，码点数 -> 2
System.out.println("码点 -> " + java.util.Arrays.toString(cps));
// => 码点 -> [128512, 134071]
System.out.println("按码点重建 -> " + rebuilt + "，与原文 equals -> " + rebuilt.equals(pair2));
// => 按码点重建 -> 😀𠮷，与原文 equals -> true
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#chars}} —— 按代码单元出流，代理对会被拆成两半
- {{Jref java.lang.String#codePointCount}} —— 不用建流就能数码点个数
- {{Jref java.lang.String#codePointAt}} —— 按下标取单个码点
- {{Jref java.lang.String#String-int-int-int}} —— 用 `int[]` 码点数组构造字符串

### compareTo() {#compareTo}

`String` 的 **`compareTo()`** 方法按**字典序**比较两个字符串，返回一个整数：负数表示本字符串排在参数前面，`0` 表示相同，正数表示排在后面。它是 `Comparable<String>` 接口的实现，排序、`TreeMap`、`TreeSet` 都靠它定序。

```java
public int compareTo(String anotherString)
```

**参数**

<dl class="api-list">
<dt><code>anotherString</code></dt>
<dd>与此字符串比较的另一个字符串。不能为 <code>null</code>，传 <code>null</code> 抛 <code>NullPointerException</code>。</dd>
</dl>

**返回值**

`0` 表示两个字符串内容相同；负数表示本字符串字典序在前，正数在后。**返回值不是 `-1` / `1`**，而是首个不同字符的 `char` 差值——`"apple".compareTo("apricot")` 返回 `-2`（`'p' - 'r'`），`"apple".compareTo("Apple")` 返回 `32`。

比较过程：从下标 `0` 开始逐位比 UTF-16 code unit，找到第一个不同的位置 `k` 就返回 `this.charAt(k) - anotherString.charAt(k)`；一路比完都相同，就返回两个字符串的长度差 `length() - anotherString.length()`，所以 `"app".compareTo("apple")` 是 `-2`。

由此得到几条实用结论：

- **只关心符号，别关心具体数值**。判断大小用 `compareTo(x) < 0`、`> 0`，不要写 `== -1`。
- **前缀相同的字符串按长度定序**，短的在前；空串比任何非空串都小。
- **和 `equals` 的关系**：对 `String` 来说 `compareTo(other) == 0` 与 `equals(other)` 完全等价——两者都要求逐字符一致。但 `Comparable` 契约只是"强烈建议"保持这个一致，并不强制：`new BigDecimal("1.0").compareTo(new BigDecimal("1.00"))` 是 `0`，而 `equals` 是 `false`，所以把它们放进 `TreeSet` 只会剩下一个。
- **它是 code unit 序，不是语言序**。`'Z'`（90）排在 `'a'`（97）前面，中文按 Unicode 码点排而不是拼音。要按语言习惯排序（忽略重音、按拼音/字母表），用 `java.text.Collator`。

`compareTo` 与 `equals` 都是最坏 O(n) 的逐位比较，性能上不存在谁明显更快，决定用哪个的是语义：要相等性用 `equals`，要先后顺序才用 `compareTo`。

**示例**

**返回值是首处差异的真实差值**

<!-- doctest java/lang/String/Compare.java#ct-basic -->
```java
System.out.println("\"apple\".compareTo(\"apricot\") -> " + "apple".compareTo("apricot"));
// => "apple".compareTo("apricot") -> -2
System.out.println("首处不同的字符：'p'(" + (int) 'p' + ") - 'r'(" + (int) 'r' + ") -> " + ('p' - 'r'));
// => 首处不同的字符：'p'(112) - 'r'(114) -> -2
System.out.println("\"apple\".compareTo(\"apple\") -> " + "apple".compareTo("apple"));
// => "apple".compareTo("apple") -> 0
System.out.println("\"apple\".compareTo(\"Apple\") -> " + "apple".compareTo("Apple"));
// => "apple".compareTo("Apple") -> 32
```
<!-- /doctest -->

**前缀相同时返回长度差**

<!-- doctest java/lang/String/Compare.java#ct-prefix -->
```java
System.out.println("\"app\".compareTo(\"apple\") -> " + "app".compareTo("apple"));
// => "app".compareTo("apple") -> -2
System.out.println("\"apple\".compareTo(\"app\") -> " + "apple".compareTo("app"));
// => "apple".compareTo("app") -> 2
System.out.println("\"\".compareTo(\"a\") -> " + "".compareTo("a"));
// => "".compareTo("a") -> -1
```
<!-- /doctest -->

**与 equals 的关系**

<!-- doctest java/lang/String/Compare.java#ct-zero-equals -->
```java
String a = "hello";
String b = "hel" + "lo";
System.out.println("a.compareTo(b) == 0 -> " + (a.compareTo(b) == 0));
// => a.compareTo(b) == 0 -> true
System.out.println("a.equals(b) -> " + a.equals(b));
// => a.equals(b) -> true
System.out.println("a.compareTo(\"Hello\") -> " + a.compareTo("Hello"));
// => a.compareTo("Hello") -> 32
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#equals}} —— 只问相等，不问大小
- {{Jref java.lang.String#compareToIgnoreCase}} —— 忽略大小写定序
- {{Jref java.lang.String#CASE_INSENSITIVE_ORDER}} —— 现成的不区分大小写 `Comparator`

### compareToIgnoreCase() {#compareToIgnoreCase}

`String` 的 **`compareToIgnoreCase()`** 方法按字典序比较两个字符串，但**先把字符折叠成同一大小写再比**，所以 `"apple"` 与 `"APPLE"` 视为相同（返回 `0`）。

```java
public int compareToIgnoreCase(String str)
```

**参数**

<dl class="api-list">
<dt><code>str</code></dt>
<dd>与此字符串比较的另一个字符串。不能为 <code>null</code>，传 <code>null</code> 抛 <code>NullPointerException</code>。</dd>
</dl>

**返回值**

折叠大小写后完全一致返回 `0`；否则返回首个差异位置上两个**折叠后**字符的差值，正负含义与 {{Jref java.lang.String#compareTo}} 相同（负数表示本字符串在前）。因此它的绝对值同样可能不是 `1`。

做法是逐位折叠比较：对每一对字符先取 `Character.toUpperCase`，不等再取 `Character.toLowerCase`，全部相等则视为相同；一旦不一致就返回差值。

折叠规则来自 `Character`，**不读默认 `Locale`**：`"I".compareToIgnoreCase("i")` 在任何 JVM 上都是 `0`。同理，它也不做归一化——全角 `Ａ` 与 `a`、`é` 与 `e` 依然不同。

几个要点：

- 返回值的具体数值不要依赖。它是"折叠后字符"的差，方向可能和 `compareTo` 完全相反：`"a".compareTo("B")` 是 `31`，`"a".compareToIgnoreCase("B")` 是 `-1`（`'A' - 'B'`）。
- 只关心符号：`compareToIgnoreCase(x) < 0`。
- 与 `equalsIgnoreCase` 的关系：`compareToIgnoreCase(x) == 0` 与 `equalsIgnoreCase(x)` 一致，前者多了大小关系。
- 与 `Collator` 的区别：它只折叠大小写，不处理重音、变体、语言习惯（比如德语 `ß` 与 `ss`、中文拼音序）。需要语言相关排序时用 `java.text.Collator`，并把 strength 设成 `PRIMARY` 之类。
- 静态字段 {{Jref java.lang.String#CASE_INSENSITIVE_ORDER}} 就是基于这个语义的 `Comparator<String>`，给 `TreeMap`、`Collections.sort` 直接复用。

**示例**

**基本行为**

<!-- doctest java/lang/String/Compare.java#ctic-basic -->
```java
System.out.println("\"apple\".compareToIgnoreCase(\"APRICOT\") -> " + "apple".compareToIgnoreCase("APRICOT"));
// => "apple".compareToIgnoreCase("APRICOT") -> -2
System.out.println("\"APPLE\".compareToIgnoreCase(\"apple\") -> " + "APPLE".compareToIgnoreCase("apple"));
// => "APPLE".compareToIgnoreCase("apple") -> 0
System.out.println("\"a\".compareToIgnoreCase(\"B\") -> " + "a".compareToIgnoreCase("B"));
// => "a".compareToIgnoreCase("B") -> -1
```
<!-- /doctest -->

**与 compareTo 对比**

<!-- doctest java/lang/String/Compare.java#ctic-vs-compareto -->
```java
System.out.println("\"apple\".compareTo(\"Apple\") -> " + "apple".compareTo("Apple"));
// => "apple".compareTo("Apple") -> 32
System.out.println("\"apple\".compareToIgnoreCase(\"Apple\") -> " + "apple".compareToIgnoreCase("Apple"));
// => "apple".compareToIgnoreCase("Apple") -> 0
System.out.println("\"APPLE\".compareTo(\"apple\") -> " + "APPLE".compareTo("apple"));
// => "APPLE".compareTo("apple") -> -32
System.out.println("\"APPLE\".compareToIgnoreCase(\"apple\") -> " + "APPLE".compareToIgnoreCase("apple"));
// => "APPLE".compareToIgnoreCase("apple") -> 0
```
<!-- /doctest -->

**不受默认 Locale 影响**

<!-- doctest java/lang/String/Compare.java#ctic-locale -->
```java
Locale tr2 = new Locale("tr");
System.out.println("\"I\".compareToIgnoreCase(\"i\") -> " + "I".compareToIgnoreCase("i"));
// => "I".compareToIgnoreCase("i") -> 0
System.out.println("土耳其语 \"I\".toLowerCase(tr2) 的码点 -> U+" + Integer.toHexString("I".toLowerCase(tr2).charAt(0)));
// => 土耳其语 "I".toLowerCase(tr2) 的码点 -> U+131
System.out.println("\"I\".toLowerCase(tr2).compareTo(\"i\".toLowerCase(tr2)) -> " + "I".toLowerCase(tr2).compareTo("i".toLowerCase(tr2)));
// => "I".toLowerCase(tr2).compareTo("i".toLowerCase(tr2)) -> 200
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#compareTo}} —— 区分大小写的字典序比较
- {{Jref java.lang.String#equalsIgnoreCase}} —— 只问相等，忽略大小写
- {{Jref java.lang.String#CASE_INSENSITIVE_ORDER}} —— 同一语义的现成比较器

### concat() {#concat}

`String` 的 **`concat(String str)`** 方法把参数字符串接到本字符串末尾，返回结果。原字符串不变，返回值是拼接后的新串（少数情况返回原对象，见下）。

```java
public String concat(String str)
```

**参数**

<dl class="api-list">
<dt><code>str</code></dt>
<dd>要接到末尾的字符串。不能为 <code>null</code>，传 <code>null</code> 抛 <code>NullPointerException</code>；类型必须是 <code>String</code>，<code>StringBuilder</code> 之类得先 <code>toString()</code>。</dd>
</dl>

**返回值**

`this + str` 的内容。参数是空串时**返回原对象本身**（`s.concat("") == s` 为 `true`），不新建对象；否则一定是一个新对象。

`concat` 只做一件事：把两段字符拼起来。新串长度是 `length() + str.length()`，内部新开一个字符数组装两份内容。

和 `+` 的关系值得单独记，因为两者的**引用关系**不同：

| 表达式 | 结果内容 | 与新对象的关系 |
|---|---|---|
| `s.concat(t)` | `st` | 每次调用产生新对象（除非 `t` 为空串） |
| `s + t` | `st` | 编译成 `StringBuilder` 拼接，也是新对象 |
| `s + t` 且两者都是编译期常量 | `st` | 常量折叠，直接取字符串池里的对象 |

所以 `s.concat(t) == s + t` 是 `false`——内容一样，对象不同。要比内容永远用 `equals`。想理解 `==` 的结果，看的是「有没有走字符串池」，不是「内容是否相同」。

几个实用结论：

- **`null` 的处理不一样**。`s.concat(null)` 抛 `NullPointerException`，而 `s + null` 得到 `"snull"`（`+` 会把 `null` 转成字符串 `"null"`）。参数可能为空时，`+` 更省事。
- **循环里不要用**。每次调用都要分配「当前长度 + 新长度」的数组并复制，n 次拼接累计是 O(n²) 的复制量。拼多段用 `StringBuilder`，或者一次性的 {{Jref java.lang.String#join-CharSequence-CharSequence}}。
- **只接受 `String`**。想要"拼任意对象"的效果，先 `String.valueOf(obj)`，注意 `null` 会变成 `"null"`。

**示例**

**拼接与引用关系**

<!-- doctest java/lang/String/SliceReplace.java#concat-basic -->
```java
String a = "ab";
String b = "cd";
System.out.println("a.concat(b) -> " + a.concat(b));
// => a.concat(b) -> abcd
System.out.println("a.concat(b) == (a + b) -> " + (a.concat(b) == (a + b)));
// => a.concat(b) == (a + b) -> false
System.out.println("a.concat(b).equals(a + b) -> " + a.concat(b).equals(a + b));
// => a.concat(b).equals(a + b) -> true
System.out.println("a.concat(\"\") == a -> " + (a.concat("") == a));
// => a.concat("") == a -> true
System.out.println("a -> " + a + "（原字符串不变）");
// => a -> ab（原字符串不变）
```
<!-- /doctest -->

**参数为 null**

<!-- doctest java/lang/String/SliceReplace.java#concat-null -->
```java
String p = "ab";
try {
    p.concat(null);
} catch (NullPointerException e) {
    System.out.println("p.concat(null) -> NullPointerException");
// => p.concat(null) -> NullPointerException
}
System.out.println("p + null -> " + (p + null));
// => p + null -> abnull
System.out.println("p.concat(new StringBuilder(\"cd\").toString()) -> " + p.concat(new StringBuilder("cd").toString()));
// => p.concat(new StringBuilder("cd").toString()) -> abcd
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#join-CharSequence-CharSequence}} —— 用分隔符拼多个元素
- {{Jref java.lang.String#equals}} —— 比较内容，而不是 `==`
- {{Jref java.lang.String#substring-int}} —— 反方向：从串里切一段

### contains() {#contains}

`String` 的 **`contains()`** 方法判断本字符串里有没有指定的字符序列，有就返回 `true`。它是"能不能找到"的布尔版本，内部就是 `indexOf(s.toString()) >= 0`。

```java
public boolean contains(CharSequence s)
```

**参数**

<dl class="api-list">
<dt><code>s</code></dt>
<dd>要查找的字符序列。类型是 <code>CharSequence</code>，<code>String</code>、<code>StringBuilder</code>、<code>StringBuffer</code>、<code>CharBuffer</code> 都能直接传；传 <code>null</code> 抛 <code>NullPointerException</code>。</dd>
</dl>

**返回值**

找到返回 `true`，找不到返回 `false`。找不到不是异常——只有参数为 `null` 时才抛 `NullPointerException`。

`contains` 做的事和 {{Jref java.lang.String#indexOf-String}} 完全一样，只是把"下标"压成了"布尔"：JDK 里的实现就是 `return indexOf(s.toString()) > -1;`。需要知道命中位置时用 `indexOf`，只想知道"有没有"时用 `contains`，意图更清楚。

几个容易忽略的点：

- **空串永远被包含**。`"abc".contains("")` 是 `true`，因为空串在每个位置都算匹配。
- **区分大小写**，不做任何归一化。`"Hello".contains("hello")` 是 `false`；要忽略大小写得两边先 `toLowerCase()`，或者改用带 `Pattern.CASE_INSENSITIVE` 的正则。
- **参数是 `CharSequence` 而不是 `String`**，这是它和 `indexOf(String)` 唯一的签名差异，好处是能直接传 `StringBuilder`，不必先 `toString()`。
- **字面匹配，不认正则**。`"axb".contains("a.b")` 是 `false`——点号就只是一个点。要正则用 {{Jref java.lang.String#matches}}。

**示例**

**基本用法、大小写与空串**

<!-- doctest java/lang/String/Search.java#contains-basic -->
```java
String s = "hello world";
System.out.println("s.contains(\"world\")  -> " + s.contains("world"));
// => s.contains("world")  -> true
System.out.println("s.contains(\"World\")  -> " + s.contains("World"));
// => s.contains("World")  -> false
System.out.println("s.contains(\"\")       -> " + s.contains(""));
// => s.contains("")       -> true
System.out.println("s.contains(\"hello world!\") -> " + s.contains("hello world!"));
// => s.contains("hello world!") -> false
System.out.println("s.contains(new StringBuilder(\"lo w\")) -> " + s.contains(new StringBuilder("lo w")));
// => s.contains(new StringBuilder("lo w")) -> true
System.out.println("等价写法 s.indexOf(\"world\") >= 0 -> " + (s.indexOf("world") >= 0));
// => 等价写法 s.indexOf("world") >= 0 -> true
```
<!-- /doctest -->

**参数为 null**

<!-- doctest java/lang/String/Search.java#contains-null -->
```java
String s2 = "hello";
try {
    s2.contains(null);
} catch (NullPointerException e) {
    System.out.println("s2.contains(null) -> NullPointerException");
// => s2.contains(null) -> NullPointerException
}
System.out.println("s2.contains(\"\")  -> " + s2.contains(""));
// => s2.contains("")  -> true
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#indexOf-String}} —— 同一个查找，返回下标而不是布尔
- {{Jref java.lang.String#startsWith-String}} / {{Jref java.lang.String#endsWith}} —— 只查首尾
- {{Jref java.lang.String#matches}} —— 用正则判断整串是否匹配

### contentEquals() {#contentEquals}

`String` 的 **`contentEquals()`** 方法把本字符串与另一个字符序列（`String`、`StringBuilder`、`StringBuffer`、任何 `CharSequence`）的**内容**逐字符比较，返回是否完全相同，共有两个重载。

```java
public boolean contentEquals(CharSequence cs)
public boolean contentEquals(StringBuffer sb)
```

**返回值**：`boolean`：内容完全相同为 `true`。`cs` 为 `null` 抛 `NullPointerException`（不论声明成 `String` 还是 `StringBuilder`，参数为 null 都直接崩）。

`equals` 只能比 `String`：`"abc".equals(stringBuilder)` 永远是 `false`，因为参数不是 `String`。`contentEquals` 补的正是这个缺口——它只看字符内容，不看对方是什么类。

两个重载共有的行为：

- 长度相同且每个 `char` 都相同返回 `true`，否则 `false`。参数是可变对象时，结果反映的是**调用那一刻**的内容。
- 传 `null` 抛 `NullPointerException`，两个重载都一样。
- 比较单位是 UTF-16 `char`，与 `equals` 一致：不做归一化，`"é"`（单码点）与 `"é"`（`e` + 组合音标）不相等，emoji 按两个 `char` 比。

JDK 8 里 `String.contentEquals(StringBuffer)` 的实现就是一行 `return contentEquals((CharSequence) sb);`——加不加锁其实按**实参类型**分路，而不是按重载分路：

| 实参类型 | 做法 | 是否加锁 |
|---|---|---|
| `String` | 直接委托 `equals` | 不需要 |
| `StringBuffer` | `synchronized (cs)` 后比内部的 `char[]` | 是，锁住该 buffer |
| `StringBuilder` | 直接比内部的 `char[]` | 否 |
| 其他 `CharSequence` | 先比 `length()`，再逐个 `charAt` | 否 |

所以无论调哪个重载，`StringBuilder` 都不加锁；多线程共享 `StringBuilder` 本身就是错的，需要一致快照时自己加锁或先 `toString()`。

**String.contentEquals(CharSequence)**

<span id="contentEquals-CharSequence"></span>

```java
public boolean contentEquals(CharSequence cs)
```

接受任意 `CharSequence` 实现，是最通用的版本。`StringBuilder`、`CharBuffer` 等都走它；如上表所示，这条路径不对 `StringBuilder` 加锁——如果别的线程正在改这个对象，逐字符读可能读到「一半旧一半新」的混合状态，比较结果没有意义。

<!-- doctest java/lang/String/Compare.java#ce-cs-basic -->
```java
StringBuilder sb = new StringBuilder("abc");
System.out.println("\"abc\".contentEquals(sb) -> " + "abc".contentEquals(sb));
// => "abc".contentEquals(sb) -> true
sb.append("d");
System.out.println("append(\"d\") 之后 \"abc\".contentEquals(sb) -> " + "abc".contentEquals(sb));
// => append("d") 之后 "abc".contentEquals(sb) -> false
System.out.println("此时 \"abcd\".contentEquals(sb) -> " + "abcd".contentEquals(sb));
// => 此时 "abcd".contentEquals(sb) -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/Compare.java#ce-cs-vs-equals -->
```java
StringBuilder sb2 = new StringBuilder("abc");
System.out.println("\"abc\".contentEquals(sb) -> " + "abc".contentEquals(sb2));
// => "abc".contentEquals(sb) -> true
System.out.println("\"abc\".equals(sb) -> " + "abc".equals(sb2));
// => "abc".equals(sb) -> false
System.out.println("\"abc\".contentEquals(\"abc\") -> " + "abc".contentEquals("abc"));
// => "abc".contentEquals("abc") -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/Compare.java#ce-cs-null -->
```java
try {
    "abc".contentEquals((CharSequence) null);
} catch (NullPointerException e) {
    System.out.println("contentEquals((CharSequence) null) -> " + e.getClass().getSimpleName());
// => contentEquals((CharSequence) null) -> NullPointerException
}
System.out.println("\"abc\".contentEquals(\"\") -> " + "abc".contentEquals(""));
// => "abc".contentEquals("") -> false
System.out.println("\"\".contentEquals(\"\") -> " + "".contentEquals(""));
// => "".contentEquals("") -> true
```
<!-- /doctest -->

**String.contentEquals(StringBuffer)**

<span id="contentEquals-StringBuffer"></span>

```java
public boolean contentEquals(StringBuffer sb)
```

专为 `StringBuffer` 保留的重载。`StringBuffer` 同时也是 `CharSequence`，两个重载都会对它同步读取、拿到一致的内容快照；把参数声明成具体类型，意义在重载解析和表达意图——也避免在 API 里传 `null` 时纠结选哪个重载（两个都会抛 `NullPointerException`）。

同步的细节：

- 读取过程在 `sb` 上加锁，期间其他线程对这个 buffer 的 `append` / `insert` / `setLength` 会等待，不会出现「前半段旧、后半段新」的撕裂状态。
- 反过来，如果这个 buffer 是热点共享对象，比较也会短暂阻塞其他写线程。
- 锁只覆盖比较过程。`contentEquals` 返回之后，`sb` 完全可能已经被改掉——需要「比较 + 后续操作」整体一致的话，锁要自己在外面加。

与 `sb.toString().equals(s)` 的区别：`toString()` 会复制一份字符数组（多一次 O(n) 的内存分配），`contentEquals` 直接读 `StringBuffer` 内部的字符数组，不复制。要拿「当时的快照」留着以后用，仍然得 `toString()`。

<!-- doctest java/lang/String/Compare.java#ce-sb-basic -->
```java
StringBuffer buf = new StringBuffer("abc");
System.out.println("\"abc\".contentEquals(buf) -> " + "abc".contentEquals(buf));
// => "abc".contentEquals(buf) -> true
buf.append("d");
System.out.println("append(\"d\") 之后 \"abc\" -> " + "abc".contentEquals(buf));
// => append("d") 之后 "abc" -> false
System.out.println("此时 \"abcd\" -> " + "abcd".contentEquals(buf));
// => 此时 "abcd" -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/Compare.java#ce-sb-sync -->
```java
StringBuffer shared = new StringBuffer("abc");
Thread writer = new Thread(() -> shared.append("d"));
writer.start();
try {
    writer.join();
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
}
System.out.println("子线程 append 之后的 buffer -> " + shared);
// => 子线程 append 之后的 buffer -> abcd
System.out.println("\"abcd\".contentEquals(buf) -> " + "abcd".contentEquals(shared));
// => "abcd".contentEquals(buf) -> true
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#equals}} —— 只接受 `String` 的相等比较
- {{Jref java.lang.String#contains}} —— 判断是否包含某个字符序列，不要求整串相同
- {{Jref java.lang.String#String-StringBuffer}} —— 构造器版本：`new String(buffer)` 复制一份内容快照

### copyValueOf() {#copyValueOf}

`String` 的 **`copyValueOf()`** 有两个重载，都用字符数组（或数组中的一段）构造字符串。它和 `valueOf(char[])`、`valueOf(char[], int, int)` 是同一份行为，名字是 JDK 1.0 留下的，至今没有废弃标记。

新代码直接写 {{Jref java.lang.String#valueOf-char}}；这一页说明两个名字为什么都在，以及 `copy` 到底指什么。

```java
public static String copyValueOf(char[] data)
public static String copyValueOf(char[] data, int offset, int count)
```

**返回值**：新字符串，内容等于字符数组（或指定区间）的字符；行为与 `valueOf(char[])` 完全一致，空数组返回 `""`，数组为 `null` 抛 `NullPointerException`。

**和 valueOf 是同一份行为**

JDK 8 里这两个方法的实现就是转发给构造器：

```java
public static String copyValueOf(char[] data) {
    return new String(data);
}

public static String copyValueOf(char[] data, int offset, int count) {
    return new String(data, offset, count);
}
```

所以 `copyValueOf(data, 1, 3)` 与 `valueOf(data, 1, 3)` 内容逐字符相同、异常条件也相同。方法没有 `@Deprecated`，两个名字都能放心用。

**名字里的 copy 不构成区别**

`valueOf(char[])` 同样复制数组，不存在"一个拷贝、一个不拷贝"的版本。`copy` 强调的是**拷贝语义**：返回值和数组不共享内存，调用之后改数组不影响结果。这一点两者一致，选哪个只看可读性。

- 新代码写 `valueOf`：字短，也不会让人误会存在非拷贝版本。
- 见到别人的代码写 `copyValueOf` 不必改造，行为一致，可以混用。
- 它还在的唯一理由是向后兼容：JDK 1.0 的公开 API，删掉会破坏已有字节码。

**共同的参数规则**

| 参数 | 规则 |
|---|---|
| `data` | 不能为 `null`（抛 `NullPointerException`），空数组合法 |
| `offset` | 起点下标（含），从 0 开始，不能为负 |
| `count` | **长度**，不是结束下标；区间是 `[offset, offset + count)` |

`offset < 0`、`count < 0`、`offset + count > data.length` 抛 `StringIndexOutOfBoundsException`（`IndexOutOfBoundsException` 的子类）。`count` 为 0 返回空串而不是 `null`。

#### 从字符数组构造

**String.copyValueOf(char[])**

<span id="copyValueOf-char"></span>

```java
public static String copyValueOf(char[] data)
```

整个数组拷贝成字符串，长度等于 `data.length`。三个等价写法：`copyValueOf(data)`、`valueOf(data)`、`new String(data)`。

<!-- doctest java/lang/String/StaticFactory.java#copyValueOf-basic -->
```java
char[] data4 = "hello".toCharArray();
String copied = String.copyValueOf(data4);
data4[0] = 'Y';
System.out.println("copyValueOf(data) -> " + copied);
// => copyValueOf(data) -> hello
System.out.println("改数组后          -> " + copied);
// => 改数组后          -> hello
System.out.println("与 valueOf 等价   -> " + copied.equals(String.valueOf("hello".toCharArray())));
// => 与 valueOf 等价   -> true
```
<!-- /doctest -->

**String.copyValueOf(char[], int, int)**

<span id="copyValueOf-char-int-int"></span>

```java
public static String copyValueOf(char[] data, int offset, int count)
```

取数组的一段，`count` 是长度。和 `substring(begin, end)` 的"起点 + 终点"相反，写惯了 `substring` 容易多拿一个字符——而且只要不越界就不会报错。

<!-- doctest java/lang/String/StaticFactory.java#copyValueOf-range -->
```java
char[] data5 = "hello".toCharArray();
System.out.println("copyValueOf(data,1,3) -> " + String.copyValueOf(data5, 1, 3));
// => copyValueOf(data,1,3) -> ell
System.out.println("valueOf(data,1,3)     -> " + String.valueOf(data5, 1, 3));
// => valueOf(data,1,3)     -> ell
try {
    String.copyValueOf(data5, 0, 6);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("count 越界 -> StringIndexOutOfBoundsException");
// => count 越界 -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#valueOf-char}} —— 完全等价的现行写法
- {{Jref java.lang.String#valueOf-char-int-int}} —— 取数组一段的现行写法
- {{Jref java.lang.String#String-char-int-int}} —— 构造器写法 `new String(char[], int, int)`

### describeConstable() {#describeConstable}

`String` 的 **`describeConstable()`** 返回一个装着本字符串的 `Optional<String>`。字符串本来就是可以被加载的常量，所以它的"常量描述"就是它自己。

```java
public Optional<String> describeConstable()
```

**返回值**

`Optional` 里的值就是接收者本身：`isPresent()` 恒为 `true`，`get()` 拿到的和原字符串是同一个对象引用。不会返回空 `Optional`，也不抛异常。

Java 12 起才有这个方法，Java 8 里没有它。

它是 `Constable` / `ConstantDesc` 这套常量 API 的一半：`describeConstable()` 回答"这个值能不能用常量描述、描述是什么"，{{Jref java.lang.String#resolveConstantDesc}} 回答"把描述解析成实际值"。`String` 在字节码里对应 `CONSTANT_String`，是天然的可加载常量，所以描述符不需要包装、也不需要查找，直接就是 `this`。

普通业务代码几乎用不到它。会碰到它的场景基本只有三类：写字节码生成/修改工具、处理 `invokedynamic` 与动态常量（condy）、自己实现 `Constable`。日常的字符串拼接、比较、拆分完全不需要。

顺带一提：本方法返回 `Optional` 而不是直接返回 `String`，是为了让"不可描述成常量"的类型（比如任意对象）能合法地返回 `Optional.empty()`，`String` 只是永远走有值那一支。

**示例**

**返回的 Optional 里就是自己**

<!-- doctest java/lang/String/NewTextApi.java#describeConstable-basic -->
```java
String literal = "abc";
System.out.println("describeConstable() -> " + literal.describeConstable());
// => describeConstable() -> Optional[abc]
System.out.println("isPresent()         -> " + literal.describeConstable().isPresent());
// => isPresent()         -> true
System.out.println("里面就是同一个对象  -> " + (literal.describeConstable().get() == literal));
// => 里面就是同一个对象  -> true
System.out.println("空串也一样          -> " + "".describeConstable());
// => 空串也一样          -> Optional[]
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#resolveConstantDesc}} —— 反方向：把描述解析成值
- {{Jref java.lang.String#intern}} —— 字符串池，跟"常量"沾边的另一个机制
- {{Jref java.lang.String#toString}} —— 拿回自身，日常真正会用到的那个

### endsWith() {#endsWith}

`String` 的 **`endsWith()`** 方法判断本字符串是否以指定后缀**结尾**，区分大小写。

```java
public boolean endsWith(String suffix)
```

**参数**

<dl class="api-list">
<dt><code>suffix</code></dt>
<dd>要检查的后缀。空串 <code>""</code> 永远返回 <code>true</code>；<code>null</code> 抛 <code>NullPointerException</code>。</dd>
</dl>

**返回值**

本字符串以 `suffix` 结尾返回 `true`，否则 `false`。后缀比本字符串长只是返回 `false`，不抛异常。

JDK 里 `endsWith` 的实现只有一行：`return startsWith(suffix, value.length - suffix.length);`。所以它等价于一次 {{Jref java.lang.String#startsWith-String-int}} 调用，`toffset` 取 `length() - suffix.length()`。这个等价关系把边界情况都解释清楚了：

| 情况 | 结果 | 原因 |
|---|---|---|
| 空串后缀 | `true` | `toffset == length()`，空串在任何位置都算匹配 |
| 后缀比本串长 | `false` | `toffset` 算出来是负数，`startsWith` 对负偏移直接返回 `false` |
| 后缀为 `null` | 抛 `NullPointerException` | 先求 `suffix.length()` 就炸了 |

后缀必须贴着字符串末尾，不是"最后一个完整单词"：`"report.final.pdf".endsWith("report")` 是 `false`。按扩展名判断时也别忘了点号，`endsWith("pdf")` 会把 `"notpdf"` 也算命中。它不忽略大小写：`"IMG.JPG".endsWith(".jpg")` 是 `false`，需要先把两边 `toLowerCase()`。

**示例**

**判断文件扩展名**

<!-- doctest java/lang/String/Search.java#endsWith-basic -->
```java
String file = "report.final.pdf";
System.out.println("file.endsWith(\".pdf\")   -> " + file.endsWith(".pdf"));
// => file.endsWith(".pdf")   -> true
System.out.println("file.endsWith(\".docx\")  -> " + file.endsWith(".docx"));
// => file.endsWith(".docx")  -> false
System.out.println("file.endsWith(\"report\") -> " + file.endsWith("report"));
// => file.endsWith("report") -> false
System.out.println("file.endsWith(\"\")       -> " + file.endsWith(""));
// => file.endsWith("")       -> true
System.out.println("file.endsWith(file)     -> " + file.endsWith(file));
// => file.endsWith(file)     -> true
```
<!-- /doctest -->

**与 startsWith 的等价关系**

<!-- doctest java/lang/String/Search.java#endsWith-vs-startswith -->
```java
String s5 = "hello world";
String suffix = "world";
int offset = s5.length() - suffix.length();
System.out.println("s5.endsWith(\"world\")            -> " + s5.endsWith(suffix));
// => s5.endsWith("world")            -> true
System.out.println("s5.startsWith(\"world\", " + offset + ")        -> " + s5.startsWith(suffix, offset));
// => s5.startsWith("world", 6)        -> true
System.out.println("s5.startsWith(\"world\")          -> " + s5.startsWith(suffix));
// => s5.startsWith("world")          -> false
System.out.println("\"abc\".endsWith(\"abcd\")         -> " + "abc".endsWith("abcd"));
// => "abc".endsWith("abcd")         -> false
System.out.println("\"abc\".startsWith(\"abcd\")       -> " + "abc".startsWith("abcd"));
// => "abc".startsWith("abcd")       -> false
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#startsWith-String}} —— 判断开头
- {{Jref java.lang.String#startsWith-String-int}} —— `endsWith` 内部调用的就是它
- {{Jref java.lang.String#lastIndexOf-String}} —— 需要结尾那一段的下标时用它
- {{Jref java.lang.String#contains}} —— 判断"出现在任意位置"

### equals() {#equals}

`String` 的 **`equals()`** 方法比较本字符串与指定对象的**内容**是否完全相同：大小写敏感，逐字符一致才返回 `true`。

```java
public boolean equals(Object anObject)
```

**参数**

<dl class="api-list">
<dt><code>anObject</code></dt>
<dd>与本字符串比较的对象。可以为 <code>null</code>，也可以是任意类型——不是 <code>String</code> 一律返回 <code>false</code>。</dd>
</dl>

**返回值**

内容完全相同返回 `true`，否则返回 `false`。方法不抛任何异常，任何参数都能安全传入。

`equals` 与 `==` 是两件事：`==` 比较引用地址，两个内容一样的字符串只要不是同一个对象就是 `false`；`equals` 比较字符序列。**字符串比较永远用 `equals`**，唯一例外是你确实想问"是不是同一个对象"（比如判断有没有走字符串池）。

几个容易踩的点：

- **大小写敏感**。`"abc".equals("ABC")` 是 `false`，忽略大小写用 {{Jref java.lang.String#equalsIgnoreCase}}。
- **参数类型是 `Object`**。可以拿任意对象来比，非字符串不会抛 `ClassCastException`，直接 `false`。
- **不要用 `equals` 排序**。需要比大小（放进 `TreeMap`、排序）用 {{Jref java.lang.String#compareTo}}，它返回差值而不是布尔。
- **和 `hashCode` 的契约**。重写 `equals` 就必须重写 `hashCode`，`String` 是标准示范：内容相同的两个实例哈希值一定相同，所以能安全地当 `HashMap` 的键。

**示例**

**基本比较，以及和 == 的区别**

<!-- doctest java/lang/String/Equals.java#basic -->
```java
String a = "hello";
String b = "hel" + "lo";
System.out.println("a == b            -> " + (a == b));
// => a == b            -> true
System.out.println("a.equals(b)       -> " + a.equals(b));
// => a.equals(b)       -> true
System.out.println("a.equals(\"HELLO\") -> " + a.equals("HELLO"));
// => a.equals("HELLO") -> false
```
<!-- /doctest -->

**与非字符串对象比较**

<!-- doctest java/lang/String/Equals.java#not-a-string -->
```java
String c = new StringBuilder("hel").append("lo").toString();
System.out.println("c == a            -> " + (c == a));
// => c == a            -> false
System.out.println("c.equals(a)       -> " + c.equals(a));
// => c.equals(a)       -> true
```
<!-- /doctest -->

**参数为 null**

<!-- doctest java/lang/String/Equals.java#null -->
```java
System.out.println("a.equals(null)    -> " + a.equals(null));
// => a.equals(null)    -> false
System.out.println("Objects.equals(null, \"x\") -> " + java.util.Objects.equals(null, "x"));
// => Objects.equals(null, "x") -> false
```
<!-- /doctest -->

**与 equalsIgnoreCase 对比**

<!-- doctest java/lang/String/Equals.java#ignore-case -->
```java
System.out.println("\"Hello\".equalsIgnoreCase(\"HELLO\") -> "
        + "Hello".equalsIgnoreCase("HELLO"));
// => "Hello".equalsIgnoreCase("HELLO") -> true
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#equalsIgnoreCase}} —— 不区分大小写的版本
- {{Jref java.lang.String#compareTo}} —— 排序、比较大小
- {{Jref java.lang.String#hashCode}} —— 与 `equals` 配套的哈希
- {{Jref java.lang.String#intern}} —— 想用 `==` 比较时的前提

### equalsIgnoreCase() {#equalsIgnoreCase}

`String` 的 **`equalsIgnoreCase()`** 方法按**忽略大小写**的方式比较两个字符串：长度相同、且每一对字符经大小写折叠后相同，才返回 `true`。

```java
public boolean equalsIgnoreCase(String anotherString)
```

**参数**

<dl class="api-list">
<dt><code>anotherString</code></dt>
<dd>与此字符串比较的另一个字符串。可以传 <code>null</code>，不会抛异常，直接返回 <code>false</code>。</dd>
</dl>

**返回值**

忽略大小写后内容相同返回 `true`，否则返回 `false`。长度不同、参数为 `null`、字符折叠后仍不同（全角字母、emoji 等）都返回 `false`。

判定规则只有三步：

1. 两个引用相同（`this == anotherString`）时直接 `true`；
2. `length()` 不同直接 `false`——它只按 `char` 逐位比较，不做任何跨字符边界的处理；
3. 逐位比较：先比 `Character.toUpperCase(c)`，仍不等再比 `Character.toLowerCase(c)`，还不等就 `false`。

折叠用的是 `Character` 里**与区域设置无关**的规则，所以结果不受默认 `Locale` 影响：`"I".equalsIgnoreCase("i")` 在任何 JVM 上都是 `true`。

这正是它和 `toLowerCase().equals()` 的分水岭。`toLowerCase()` 走默认 `Locale` 的规则，土耳其语区域里 `I` 的小写是 `ı`（U+0131），于是 `"I".toLowerCase().equals("i".toLowerCase())` 会变成 `false`，而 `equalsIgnoreCase` 依然 `true`。要按某个语言的大小写规则比较，显式用 `toLowerCase(Locale)`；要按语言的排序和重音规则比较，用 `java.text.Collator`。

它也不做任何归一化：全角 `Ａ` 与 `a`、`é` 与 `e`、`😀` 与 `😁` 全部算不同，字符折不出来就返回 `false`。

**示例**

**基本比较**

<!-- doctest java/lang/String/Compare.java#eic-basic -->
```java
System.out.println("\"Hello\".equalsIgnoreCase(\"HELLO\") -> " + "Hello".equalsIgnoreCase("HELLO"));
// => "Hello".equalsIgnoreCase("HELLO") -> true
System.out.println("\"Hello\".equalsIgnoreCase(\"hello!\") -> " + "Hello".equalsIgnoreCase("hello!"));
// => "Hello".equalsIgnoreCase("hello!") -> false
System.out.println("\"Hello\".equalsIgnoreCase(null) -> " + "Hello".equalsIgnoreCase(null));
// => "Hello".equalsIgnoreCase(null) -> false
```
<!-- /doctest -->

**与 toLowerCase 比较的差异**

<!-- doctest java/lang/String/Compare.java#eic-locale -->
```java
Locale tr = new Locale("tr");
System.out.println("\"I\".equalsIgnoreCase(\"i\") -> " + "I".equalsIgnoreCase("i"));
// => "I".equalsIgnoreCase("i") -> true
System.out.println("土耳其语 \"I\".toLowerCase(tr) 的码点 -> U+" + Integer.toHexString("I".toLowerCase(tr).charAt(0)));
// => 土耳其语 "I".toLowerCase(tr) 的码点 -> U+131
System.out.println("\"I\".toLowerCase(tr).equals(\"i\".toLowerCase(tr)) -> " + "I".toLowerCase(tr).equals("i".toLowerCase(tr)));
// => "I".toLowerCase(tr).equals("i".toLowerCase(tr)) -> false
System.out.println("英文 Locale 下同样两个字符 -> " + "I".toLowerCase(Locale.ENGLISH).equals("i".toLowerCase(Locale.ENGLISH)));
// => 英文 Locale 下同样两个字符 -> true
```
<!-- /doctest -->

**折叠不出来的字符**

<!-- doctest java/lang/String/Compare.java#eic-rules -->
```java
System.out.println("长度不同：\"abc\" 与 \"ab\" -> " + "abc".equalsIgnoreCase("ab"));
// => 长度不同："abc" 与 "ab" -> false
System.out.println("全角字母：\"Ａbc\" 与 \"abc\" -> " + "\uFF21bc".equalsIgnoreCase("abc"));
// => 全角字母："Ａbc" 与 "abc" -> false
System.out.println("代理对：😀 与 😁 -> " + "\uD83D\uDE00".equalsIgnoreCase("\uD83D\uDE01"));
// => 代理对：😀 与 😁 -> false
System.out.println("代理对：😀 与 😀 -> " + "\uD83D\uDE00".equalsIgnoreCase("\uD83D\uDE00"));
// => 代理对：😀 与 😀 -> true
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#equals}} —— 大小写敏感的版本
- {{Jref java.lang.String#compareToIgnoreCase}} —— 忽略大小写地比较大小
- {{Jref java.lang.String#regionMatches-boolean-int-String-int-int}} —— 只比较其中一段
- {{Jref java.lang.String#toLowerCase-Locale}} —— 依赖区域设置的大小写转换

### format() {#format}

`String` 的 **`format()`** 按格式串把参数拼成一个新字符串。两个重载只差一件事：`Locale` 是显式传，还是干脆不给——而不给和给 `null` 又是两种不同的行为。

```java
public static String format(String format, Object... args)
public static String format(Locale l, String format, Object... args)
```

**返回值**：拼好的新字符串；格式串里没有说明符时就是它本身的内容。`format` 参数为 `null` 抛 `NullPointerException`，格式串非法抛 `IllegalFormatException`（实际抛的是它的子类，如 `UnknownFormatConversionException`）。

**格式说明符的写法**

完整形式是 `%[argument_index$][flags][width][.precision]conversion`。常用的部分：

| 说明符 | 含义 | 例子 |
|---|---|---|
| `%s` / `%S` | 字符串（参数的 `toString()`） | `format("%s", "ab")` → `ab` |
| `%d` | 十进制整数 | `format("%05d", 42)` → `00042` |
| `%,d` | 带千分位的整数 | `format("%,d", 1234567)` → `1,234,567` |
| `%f` / `%.2f` | 定点小数、精度 | `format("%.2f", 3.145)` → `3.15` |
| `%x` / `%X` | 十六进制 | `format("%X", 255)` → `FF` |
| `%n` | 平台行分隔符 | macOS / Linux 是 `\n`，Windows 是 `\r\n` |
| `%%` | 一个字面 `%` | `format("100%%")` → `100%` |

对齐靠 `width` 加旗标：`%6s` 右对齐补空格，`%-6s` 左对齐，`%08.2f` 总宽 8 位、小数 2 位、补零。`%1$s` 是按位置引用参数，可以让同一个参数被用多次。

**出错一律抛非受检异常**

| 情况 | 异常 |
|---|---|
| 类型不匹配（`%d` 收到 `String`） | `IllegalFormatConversionException` |
| 说明符比参数多 | `MissingFormatArgumentException` |
| 不认识的转换符（`%q`、结尾孤零零一个 `%`） | `UnknownFormatConversionException` |
| `format` 为 `null` | `NullPointerException` |
| 参数为 `null` | 不抛：`%s`、`%d`、`%f` 输出 `null`，`%b` 输出 `false` |
| 参数比说明符多 | 静默忽略 |

这些都是 `java.util.IllegalFormatException` 的子类。格式串来自配置文件或用户输入时，catch 父类才不会漏。

**Locale 决定数字与日期怎么写**

| 格式串 | 参数 | `Locale.US` | `Locale.GERMANY` |
|---|---|---|---|
| `%,.2f` | `1234567.891` | `1,234,567.89` | `1.234.567,89` |
| `%1$tB` | 2024-03-05 | `March` | `März` |

差异只来自分组符、小数点符号、月份与星期名，`%s`、`%x` 这类不看区域。两个细节：`Locale.FRANCE` 的整数分组符是不换行空格 `U+00A0`，肉眼和普通空格没区别但 `equals` 会失败；日期时间说明符（`%tF`、`%tc`……）还额外受 JVM 默认时区影响。

**三种 Locale 状态要分清**

| 写法 | 实际用的 Locale |
|---|---|
| `format(fmt, args)` | `Locale.getDefault()`，跟着机器走 |
| `format(Locale.US, fmt, args)` | 你给的那个，与机器无关 |
| `format((Locale) null, fmt, args)` | **不做本地化**，实测与 `Locale.ROOT` 一致，不跟随默认 |

第三行是最容易搞错的一条：`null` 不等于"用默认 Locale"。javadoc 的原话是 *no localization is applied*，示例里把默认 Locale 改成 `Locale.GERMANY` 再对比，`null` 的结果依然是 `1,234.50` 而不是 `1.234,50`。

另外，`null` 必须转型：`String.format(null, "%s", "x")` **编译不过**，两个重载都匹配，报"对 format 的引用不明确"。

**输出要稳定的地方一律显式传 `Locale`**：协议报文、CSV、文件名、日志解析、单元测试断言。`Locale.ROOT` 或 `Locale.US` 都行，关键是别依赖机器；只给人看的控制台提示可以跟随默认。

**Java 8 里没有实例方法 formatted()**

`"%s-%s".formatted("a", "b")` 是 JDK 15 才加的。Java 8 里只能 `String.format(...)`；如果只是拼接、不需要宽度精度，用 `+` 或 `StringBuilder` 更快。

#### 使用默认 Locale 的版本

**String.format(String, Object...)**

<span id="format-String-Object"></span>

```java
public static String format(String format, Object... args)
```

用 `Locale.getDefault()`。机器换个区域设置，千分位、小数点、月份名都跟着变，所以它不适合产出要跨机器比对的字符串。`format` 不能为 `null`（抛 `NullPointerException`），`args` 可以多给。

<!-- doctest java/lang/String/StaticFactory.java#format-basic -->
```java
System.out.println("占位符      -> " + String.format("%s 有 %d 个苹果", "张三", 3));
// => 占位符      -> 张三 有 3 个苹果
System.out.println("宽度/对齐   -> [" + String.format("%6s|%-6s|", "ab", "ab") + "]");
// => 宽度/对齐   -> [    ab|ab    |]
System.out.println("补零/千分位 -> " + String.format("%05d %,.2f", 42, 1234567.891));
// => 补零/千分位 -> 00042 1,234,567.89
System.out.println("十六进制    -> " + String.format("%x %X", 255, 255));
// => 十六进制    -> ff FF
System.out.println("%n 的字节   -> " + Arrays.toString(String.format("a%nb").getBytes()));
// => %n 的字节   -> [97, 10, 98]
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#format-errors -->
```java
try { String.format("%d", "abc"); } catch (IllegalFormatConversionException e) {
    System.out.println("%d 收到 String -> IllegalFormatConversionException");
// => %d 收到 String -> IllegalFormatConversionException
}
try { String.format("%d"); } catch (MissingFormatArgumentException e) {
    System.out.println("占位符没参数  -> MissingFormatArgumentException");
// => 占位符没参数  -> MissingFormatArgumentException
}
try { String.format("100%"); } catch (UnknownFormatConversionException e) {
    System.out.println("结尾单个 %    -> UnknownFormatConversionException");
// => 结尾单个 %    -> UnknownFormatConversionException
}
System.out.println("多余参数被忽略 -> " + String.format("%s", "a", "b"));
// => 多余参数被忽略 -> a
```
<!-- /doctest -->

#### 指定 Locale 的版本

**String.format(Locale, String, Object...)**

<span id="format-Locale-String-Object"></span>

```java
public static String format(Locale l, String format, Object... args)
```

参数顺序是 `Locale` 在前、格式串在后。要跨机器稳定就传 `Locale.ROOT` 或 `Locale.US`；`l` 传 `(Locale) null` 得到的是"不做本地化"的结果，不是默认 Locale 的结果。

<!-- doctest java/lang/String/StaticFactory.java#format-locale -->
```java
double amount = 1234567.891;
System.out.println("US      -> " + String.format(Locale.US, "%,.2f", amount));
// => US      -> 1,234,567.89
System.out.println("GERMANY -> " + String.format(Locale.GERMANY, "%,.2f", amount));
// => GERMANY -> 1.234.567,89
Date day = new GregorianCalendar(2024, Calendar.MARCH, 5).getTime();
System.out.println("US 月份 -> " + String.format(Locale.US, "%1$tB %1$td", day));
// => US 月份 -> March 05
System.out.println("DE 月份 -> " + String.format(Locale.GERMANY, "%1$tB %1$td", day));
// => DE 月份 -> März 05
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#format-locale-null -->
```java
System.out.println("Locale 为 null -> " + String.format((Locale) null, "%s-%s", "a", "b"));
// => Locale 为 null -> a-b
Locale saved = Locale.getDefault();
Locale.setDefault(Locale.GERMANY);
System.out.println("默认 Locale    -> " + String.format("%,.2f", 1234.5));
// => 默认 Locale    -> 1.234,50
System.out.println("Locale 传 null -> " + String.format((Locale) null, "%,.2f", 1234.5));
// => Locale 传 null -> 1,234.50
System.out.println("Locale.ROOT    -> " + String.format(Locale.ROOT, "%,.2f", 1234.5));
// => Locale.ROOT    -> 1,234.50
Locale.setDefault(saved);
System.out.println("索引参数       -> " + String.format("%1$s-%1$s-%2$s", "a", "b"));
// => 索引参数       -> a-a-b
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#formatted}} —— JDK 15 的实例方法，Java 8 里没有
- {{Jref java.lang.String#valueOf-Object}} —— 只要"最短的正确表示"、不要格式控制时用它
- {{Jref java.lang.String#toUpperCase-Locale}} —— 大小写转换同样受 `Locale` 影响
- {{Jref java.lang.String#join-CharSequence-CharSequence}} —— 纯拼接不需要格式串，它更直接

### formatted() {#formatted}

`String` 的 **`formatted(Object... args)`** 把本字符串当格式串，用给定参数填占位符，返回新字符串。它与 `String.format(this, args)` 完全等价。

```java
public String formatted(Object... args)
```

**参数**

<dl class="api-list">
<dt><code>args</code></dt>
<dd>依次对应格式串里说明符的参数，可以是任意对象（基本类型自动装箱）。个数可以少于或多于实际需要。</dd>
</dl>

**返回值**

格式化后的新字符串。格式串里没有说明符时内容原样返回；空格式串返回 `""`。

Java 15 起才有这个方法，Java 8 里没有它——那时写 `String.format("%s 有 %d 个", name, n)`。

它只是把 `String.format` 的参数顺序换了个位置：接收者成了格式串。好处是模板可以先存进变量或常量，再在链上填值：

| 写法 | 起始版本 | 说明 |
|---|---|---|
| `"%s-%d".formatted("a", 1)` | Java 15 | 实例方法 |
| `String.format("%s-%d", "a", 1)` | Java 1.5 | 静态方法，输出完全相同 |

格式说明符的语法、宽度对齐、`%n`、`%%` 这些细节与 {{Jref java.lang.String#format-String-Object}} 一模一样，用默认 `Locale`，所以千分位和小数点跟着机器区域设置走。

异常也一致，都是 `IllegalFormatException` 的非受检子类：类型不匹配（`%d` 收到 `String`）抛 `IllegalFormatConversionException`，说明符比参数多抛 `MissingFormatArgumentException`，不认识的转换符抛 `UnknownFormatConversionException`。参数为 `null` 不抛异常，`%s` 直接输出 `null`；多给的参数被静默忽略。

**示例**

**填占位符**

<!-- doctest java/lang/String/NewTextApi.java#formatted-basic -->
```java
String tpl = "%s 有 %d 个";
System.out.println(tpl.formatted("abc", 3));
// => abc 有 3 个
System.out.println("%-6s| 左对齐".formatted("abc"));
// => abc   | 左对齐
System.out.println("%05.2f 也能用 -> " + "%05.2f".formatted(3.14159));
// => %05.2f 也能用 -> 03.14
System.out.println("没有占位符也能调".formatted());
// => 没有占位符也能调
```
<!-- /doctest -->

**与 String.format 等价，以及格式化异常**

<!-- doctest java/lang/String/NewTextApi.java#formatted-vs-format -->
```java
String template = "%s-%d";
System.out.println("formatted -> " + template.formatted("x", 7));
// => formatted -> x-7
System.out.println("format    -> " + String.format(template, "x", 7));
// => format    -> x-7
System.out.println("两者相等  -> " + template.formatted("x", 7).equals(String.format(template, "x", 7)));
// => 两者相等  -> true
try {
    "%d".formatted("x");
} catch (IllegalFormatConversionException e) {
    System.out.println("%d 收到 String -> IllegalFormatConversionException");
// => %d 收到 String -> IllegalFormatConversionException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#format-String-Object}} —— 静态版，默认 `Locale`
- {{Jref java.lang.String#format-Locale-String-Object}} —— 显式指定 `Locale`，输出稳定
- {{Jref java.lang.String#transform}} —— 另一个为了链式写法加的方法

### getBytes() {#getBytes}

`String` 的 **`getBytes()`** 以字节数组的形式返回字符串的编码结果。前三个重载的差别只在「用哪个字符集」；第四个是 JDK 1.1 之前的老接口，已废弃，而且根本不是编码。

```java
public byte[] getBytes()
public byte[] getBytes(Charset charset)
public byte[] getBytes(String charsetName) throws UnsupportedEncodingException

@Deprecated
public void getBytes(int srcBegin, int srcEnd, byte[] dst, int dstBegin)
```

**字符集三选一**

| 写法 | 异常 | 什么时候用 |
|---|---|---|
| 不写（默认字符集） | 无 | 只有字节的生产者也用同一个默认编码、且跨机器无所谓时 |
| `Charset charset` | 无（`null` 抛 `NullPointerException`） | **推荐**：字符集是常量，编译期查得到 |
| `String charsetName` | 受检 `UnsupportedEncodingException` | 字符集名字来自配置或协议、运行时才知道 |

`Charset` 不可变、线程安全，常用值在 `StandardCharsets` 里有常量（`UTF_8`、`ISO_8859_1`、`US_ASCII`、`UTF_16`），适合放进 `static final` 复用，不必每次 `Charset.forName`。

**默认字符集不能假设**

`getBytes()` 等价于 `getBytes(Charset.defaultCharset())`。JDK 8 里默认字符集由 `file.encoding` 决定，而它通常来自操作系统 locale：同一份代码在简体中文 Windows 上常常是 GBK，在多数 Linux / 容器里是 UTF-8。JDK 18 起默认固定为 UTF-8（JEP 400），但 Java 8 代码不能假设这一点。

所以**落盘、进网络、跨进程之前一律显式指定字符集**，否则同样的字符串在不同机器上会得到不同长度、不同内容的字节数组。

**编解码必须成对**

`getBytes` 和 `new String(bytes, charset)` 要用同一个字符集。用错了不会报错，只会得到乱码：一个汉字在 UTF-8 里占 3 个字节，拿这 3 个字节按 GBK 读就变成 `涓枃` 这类字符。反过来解码见 {{Jref java.lang.String#String-byte-Charset}}。

**字节数不是字符数**

| 字符串 | `length()` | UTF-8 | GBK | UTF-16 |
|---|---|---|---|---|
| `"中"` | 1 | 3 | 2 | 4（带 BOM） |
| `"a😄b"` | 4 | 6 | 3 | 10（带 BOM） |

两个容易被绊到的地方：emoji 是代理对，`length()` 只算 2 个代码单元，UTF-8 却要 4 个字节；`UTF_16` 编码会额外加 2 字节 BOM，要无 BOM 用 `UTF_16LE` / `UTF_16BE`。另外 `"a😄b"` 在 GBK 下只有 3 个字节，不是因为省了空间，而是 emoji 装不下、被替换成了一个 `?`——见下一节。

**装不下的字符会丢**

`US_ASCII`、`ISO_8859_1` 装不下中文，每个不可映射的字符变成 `0x3F`（`?`），解码回来也救不回去。要事先判断能否无损，用 `charset.newEncoder().canEncode(s)`——注意不是无参的 `charset.canEncode()`，那个只回答"这个字符集支不支持编码"。

**与 getChars、toCharArray 的分工**

`getBytes` 处理的是**字节**，中间必然经过一次字符集转换；{{Jref java.lang.String#getChars}} 和 {{Jref java.lang.String#toCharArray}} 处理的是**字符**（UTF-16 代码单元），长度等于 `length()`，不涉及字符集。要字节用前者，要字符用后者。

#### 编码为字节数组

**String.getBytes()**

<span id="getBytes"></span>

```java
public byte[] getBytes()
```

按默认字符集编码整个字符串，返回新数组；空串返回长度为 0 的数组（不是 `null`），方法不抛受检异常。默认值的来源与风险见通用规则里的「默认字符集不能假设」。

<!-- doctest java/lang/String/StaticFactory.java#getBytes-default -->
```java
String s = "中文abc";
byte[] bytes = s.getBytes();
System.out.println("平台默认字符集 -> " + Charset.defaultCharset());
// => 平台默认字符集 -> UTF-8
System.out.println("s.length()     -> " + s.length());
// => s.length()     -> 5
System.out.println("字节数         -> " + bytes.length);
// => 字节数         -> 9
System.out.println("字节内容       -> " + Arrays.toString(bytes));
// => 字节内容       -> [-28, -72, -83, -26, -106, -121, 97, 98, 99]
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#getBytes-default-roundtrip -->
```java
byte[] raw = "中文abc".getBytes();
System.out.println("解码回来       -> " + new String(raw));
// => 解码回来       -> 中文abc
System.out.println("用 UTF-8 解码  -> " + new String(raw, StandardCharsets.UTF_8));
// => 用 UTF-8 解码  -> 中文abc
System.out.println("用 GBK 解码    -> " + new String(raw, Charset.forName("GBK")));
// => 用 GBK 解码    -> 涓枃abc
```
<!-- /doctest -->

**String.getBytes(Charset charset)**

<span id="getBytes-Charset"></span>

```java
public byte[] getBytes(Charset charset)
```

这一族里最该用的重载：字符集是 `Charset` 对象，编译期可查，没有受检异常，也不会随运行环境漂移。`charset` 为 `null` 抛 `NullPointerException`；字符集名字拼错时错误在 `Charset.forName` 那一步就暴露，抛的是非受检的 `UnsupportedCharsetException` / `IllegalCharsetNameException`。

<!-- doctest java/lang/String/StaticFactory.java#getBytes-charset -->
```java
String emoji = "a\uD83D\uDE04b";
byte[] utf8 = emoji.getBytes(StandardCharsets.UTF_8);
System.out.println("s.length()           -> " + emoji.length());
// => s.length()           -> 4
System.out.println("UTF-8 字节数         -> " + utf8.length);
// => UTF-8 字节数         -> 6
System.out.println("UTF-8 字节           -> " + Arrays.toString(utf8));
// => UTF-8 字节           -> [97, -16, -97, -104, -124, 98]
System.out.println("new String(...,UTF8) -> " + new String(utf8, StandardCharsets.UTF_8));
// => new String(...,UTF8) -> a😄b
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#getBytes-charset-compare -->
```java
String cn = "中文";
System.out.println("UTF-8 字节数 -> " + cn.getBytes(StandardCharsets.UTF_8).length);
// => UTF-8 字节数 -> 6
System.out.println("GBK 字节数   -> " + cn.getBytes(Charset.forName("GBK")).length);
// => GBK 字节数   -> 4
System.out.println("ISO-8859-1   -> " + Arrays.toString(cn.getBytes(StandardCharsets.ISO_8859_1)));
// => ISO-8859-1   -> [63, 63]
try {
    cn.getBytes((Charset) null);
} catch (NullPointerException e) {
    System.out.println("charset 为 null -> NullPointerException");
// => charset 为 null -> NullPointerException
}
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#getBytes-charset-lossy -->
```java
System.out.println("UTF-16 带 BOM   -> " + Arrays.toString("a".getBytes(StandardCharsets.UTF_16)));
// => UTF-16 带 BOM   -> [-2, -1, 0, 97]
System.out.println("UTF-16LE 无 BOM -> " + Arrays.toString("a".getBytes(StandardCharsets.UTF_16LE)));
// => UTF-16LE 无 BOM -> [97, 0]
System.out.println("ISO-8859-1 能编码「中」-> " + StandardCharsets.ISO_8859_1.newEncoder().canEncode("\u4e2d"));
// => ISO-8859-1 能编码「中」-> false
byte[] lossy = "中".getBytes(StandardCharsets.ISO_8859_1);
System.out.println("「中」的字节    -> " + Arrays.toString(lossy));
// => 「中」的字节    -> [63]
System.out.println("解回来         -> " + new String(lossy, StandardCharsets.ISO_8859_1));
// => 解回来         -> ?
```
<!-- /doctest -->

**String.getBytes(String charsetName)**

<span id="getBytes-String"></span>

```java
public byte[] getBytes(String charsetName) throws UnsupportedEncodingException
```

编码结果与 `getBytes(Charset.forName(charsetName))` 一样，区别只在错误处理：这里是**受检异常**，每个调用点都要 `try/catch` 或往外抛。名字大小写不敏感、支持别名（`"utf8"`、`"UTF-8"` 都行）；名字未注册或不合法都抛 `UnsupportedEncodingException`，`getMessage()` 就是你传进去的名字；`charsetName` 为 `null` 抛的是 `NullPointerException`。

字符集名字固定不变时优先用 `Charset` 版本：名字只解析一次，也不必写 `try/catch`。这个重载留给配置驱动的场景。

<!-- doctest java/lang/String/StaticFactory.java#getBytes-name -->
```java
try {
    System.out.println("UTF-8 -> " + Arrays.toString("中文abc".getBytes("UTF-8")));
// => UTF-8 -> [-28, -72, -83, -26, -106, -121, 97, 98, 99]
    System.out.println("GBK   -> " + Arrays.toString("中文abc".getBytes("GBK")));
// => GBK   -> [-42, -48, -50, -60, 97, 98, 99]
    "中文abc".getBytes("NOT-A-CHARSET");
} catch (UnsupportedEncodingException e) {
    System.out.println("未知字符集名 -> UnsupportedEncodingException: " + e.getMessage());
// => 未知字符集名 -> UnsupportedEncodingException: NOT-A-CHARSET
}
```
<!-- /doctest -->

#### 已废弃的按字符截断版本

**String.getBytes(int, int, byte[], int)　（已废弃）**

<span id="getBytes-int-int-byte-int"></span>

```java
@Deprecated
public void getBytes(int srcBegin, int srcEnd, byte[] dst, int dstBegin)
```

它做的事是逐字符截断后写进目标数组：

```java
dst[dstBegin + i] = (byte) charAt(srcBegin + i);
```

也就是只留每个 `char` 的低 8 位。这**不是编码**：`中` 是 `U+4E2D`，只剩 `0x2D`，高 8 位的信息直接丢了，所以任何非 ASCII 字符都无法正确表示。JDK 1.1 起就用 `getBytes()` 系列取代了它。

区间参数与其它重载不同：`srcBegin` / `srcEnd` 是**字符下标**（起点 + 终点，左闭右开），而每个字符恰好写 1 个字节，所以 `dst` 至少要空出 `srcEnd - srcBegin` 个位置。

异常：`srcBegin`、`srcEnd` 越界或 `srcBegin > srcEnd` 抛 `StringIndexOutOfBoundsException`；`dst` 为 `null` 抛 `NullPointerException`；`dst` 空间不够抛 `ArrayIndexOutOfBoundsException`。

同样的活现在这么写：`s.substring(srcBegin, srcEnd).getBytes(StandardCharsets.US_ASCII)`——意图清楚，不必解释位截断。

<!-- doctest java/lang/String/StaticFactory.java#getBytes-legacy -->
```java
byte[] dst = new byte[6];
"hello".getBytes(0, 3, dst, 1);
System.out.println("dst            -> " + Arrays.toString(dst));
// => dst            -> [0, 104, 101, 108, 0, 0]
byte[] one = new byte[2];
"\u4e2d".getBytes(0, 1, one, 0);
System.out.println("'中' 被截断成  -> " + Arrays.toString(one));
// => '中' 被截断成  -> [45, 0]
try {
    "hello".getBytes(0, 3, new byte[1], 0);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("dst 太短       -> ArrayIndexOutOfBoundsException");
// => dst 太短       -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#String-byte-Charset}} —— 反方向：按指定字符集把字节数组解成字符串
- {{Jref java.lang.String#toCharArray}} —— 要字符不要字节时用它
- {{Jref java.lang.String#getChars}} —— 把字符搬进已有的 `char[]`

### getChars() {#getChars}

`String` 的 **`getChars()`** 方法把字符串中的一段字符复制到调用方提供的 `char` 数组里，不用为整串分配数组。

```java
public void getChars(int srcBegin, int srcEnd, char[] dst, int dstBegin)
```

**参数**

<dl class="api-list">
<dt><code>srcBegin</code></dt>
<dd>源字符串起始下标（含），从 0 开始。</dd>
<dt><code>srcEnd</code></dt>
<dd>源字符串结束下标（不含），最大值 <code>length()</code>。区间是左闭右开的 <code>[srcBegin, srcEnd)</code>。</dd>
<dt><code>dst</code></dt>
<dd>目标字符数组，不能为 <code>null</code>；已有内容会被覆盖，不会被清空。</dd>
<dt><code>dstBegin</code></dt>
<dd>写入 <code>dst</code> 的起始下标；必须满足 <code>dstBegin + (srcEnd - srcBegin) &lt;= dst.length</code>。</dd>
</dl>

**返回值**

无返回值（`void`），结果写在 `dst` 里。复制的元素个数恒为 `srcEnd - srcBegin`。

`getChars` 按 UTF-16 代码单元逐个搬，不做任何编码转换，也不修改字符串本身（`String` 不可变）。下标和 `length()` 是同一套单位：代理对（emoji、生僻字）占两个元素，从中间切开会得到半个代理对。

异常分两类：源端越界（`srcBegin < 0`、`srcEnd > length()`、`srcBegin > srcEnd`）抛 `StringIndexOutOfBoundsException`；目标端放不下（空间不够或 `dstBegin < 0`）抛 `ArrayIndexOutOfBoundsException`。

与相近方法的区别：

| 方法 | 取多少 | 是否新建数组 | 典型场景 |
|---|---|---|---|
| `getChars(...)` | 指定区间 | 否，复用调用方数组 | 循环里反复用同一块缓冲区 |
| {{Jref java.lang.String#toCharArray}} | 整串 | 是 | 一次性拿到全部字符 |
| {{Jref java.lang.String#charAt}} | 单个 | 否 | 只取一两个字符 |

**示例**

**拷到数组开头与指定偏移**

第二段先把 `pad` 填成 `_`，再把 `s[1..3)` 写到 `pad[2..4)`，未覆盖的位置保持原值：

<!-- doctest java/lang/String/StaticFactory.java#getChars-basic -->
```java
String s3 = "中文abc";
char[] copy = new char[s3.length()];
s3.getChars(0, s3.length(), copy, 0);
System.out.println("全量复制     -> " + Arrays.toString(copy));
// => 全量复制     -> [中, 文, a, b, c]
char[] pad = new char[5];
Arrays.fill(pad, '_');
s3.getChars(1, 3, pad, 2);
System.out.println("dstBegin=2   -> " + Arrays.toString(pad));
// => dstBegin=2   -> [_, _, 文, a, _]
```
<!-- /doctest -->

**越界异常**

<!-- doctest java/lang/String/StaticFactory.java#getChars-bounds -->
```java
String s4 = "hello";
char[] ok = new char[5];
try { s4.getChars(0, 3, new char[2], 0); } catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("dst 太短     -> ArrayIndexOutOfBoundsException");
// => dst 太短     -> ArrayIndexOutOfBoundsException
}
try { s4.getChars(-1, 3, ok, 0); } catch (StringIndexOutOfBoundsException e) {
    System.out.println("srcBegin<0   -> StringIndexOutOfBoundsException");
// => srcBegin<0   -> StringIndexOutOfBoundsException
}
try { s4.getChars(0, 99, ok, 0); } catch (StringIndexOutOfBoundsException e) {
    System.out.println("srcEnd 越界  -> StringIndexOutOfBoundsException");
// => srcEnd 越界  -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#toCharArray}} —— 复制整串，返回新数组
- {{Jref java.lang.String#String-char-int-int}} —— 反方向：从数组区间构造字符串

### hashCode() {#hashCode}

`String` 的 **`hashCode()`** 方法按固定公式把字符串内容折算成一个 `int` 哈希值，供 `HashMap`、`HashSet` 这类哈希容器使用。

```java
public int hashCode()
```

**返回值**

内容对应的哈希值，类型 `int`（可能为负）。空串返回 `0`；方法不抛异常。

`String` 覆写了 `Object.hashCode()`，并且把算法写进了规范，公式是：

```
h = s[0] * 31^(n-1) + s[1] * 31^(n-2) + ... + s[n-1]
```

等价于从左到右的霍纳（Horner）写法，实际实现就是这么一次遍历：`h = 31 * h + s.charAt(i)`，`int` 溢出时按补码回绕。

**为什么是 31**：31 是奇素数。乘以偶数在模 2³² 下会丢高位，所以选奇数；31 又满足 `31 * h == (h << 5) - h`，早期 JVM 上只要一条移位加一条减法，比通用乘法便宜。经验上 31 在小写英文单词上的碰撞率也很低，是 `Effective Java` 里推荐的值。

几个必须知道的点：

- **和 `equals` 的契约**：`equals` 为 `true` 的两个字符串，`hashCode()` 必须相同；反过来不成立——`"Aa"` 和 `"BB"` 的哈希都是 2112，但内容不同，这叫哈希碰撞，容器会再比一次 `equals`。
- **哈希值稳定**：公式是规范的一部分，同内容的字符串在任何 JDK、任何进程里哈希都一样（`Object.hashCode()` 才依赖对象地址）。所以可以把它写进测试断言，但不能当加密散列或唯一 ID 用。
- **空串是 0**，这一点让"空串"和"null"在哈希容器里表现不同（`null` 的哈希也是 0，但两者不 `equals`）。

**示例**

**真实哈希值，以及公式手算**

<!-- doctest java/lang/String/CharAccess.java#hash-basic -->
```java
System.out.println("\"\".hashCode()      -> " + "".hashCode());
// => "".hashCode()      -> 0
System.out.println("\"a\".hashCode()     -> " + "a".hashCode());
// => "a".hashCode()     -> 97
System.out.println("\"abc\".hashCode()   -> " + "abc".hashCode());
// => "abc".hashCode()   -> 96354
System.out.println("\"hello\".hashCode() -> " + "hello".hashCode());
// => "hello".hashCode() -> 99162322
int manual = ('a' * 31 + 'b') * 31 + 'c';
System.out.println("按公式手算 \"abc\"  -> " + manual);
// => 按公式手算 "abc"  -> 96354
```
<!-- /doctest -->

**equals 相同则 hashCode 必然相同**

<!-- doctest java/lang/String/CharAccess.java#hash-contract -->
```java
String a = "hello";
String b = "hel" + "lo";
String c = "Hello";
System.out.println("a.equals(b)  -> " + a.equals(b));
// => a.equals(b)  -> true
System.out.println("a.hashCode() -> " + a.hashCode());
// => a.hashCode() -> 99162322
System.out.println("b.hashCode() -> " + b.hashCode());
// => b.hashCode() -> 99162322
System.out.println("c.hashCode() -> " + c.hashCode() + "（大小写不同，哈希也不同）");
// => c.hashCode() -> 69609650（大小写不同，哈希也不同）
```
<!-- /doctest -->

**31 的来历与哈希碰撞**

<!-- doctest java/lang/String/CharAccess.java#hash-31 -->
```java
System.out.println("\"Aa\".hashCode()   -> " + "Aa".hashCode());
// => "Aa".hashCode()   -> 2112
System.out.println("\"BB\".hashCode()   -> " + "BB".hashCode());
// => "BB".hashCode()   -> 2112
System.out.println("内容不同、哈希相同 -> " + "Aa".equals("BB") + " / " + ("Aa".hashCode() == "BB".hashCode()));
// => 内容不同、哈希相同 -> false / true
int times32 = "Aa".hashCode() << 5;
System.out.println("h << 5 再减 h     -> " + (times32 - "Aa".hashCode()) + "（即 h * 31）");
// => h << 5 再减 h     -> 65472（即 h * 31）
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#equals}} —— 与 `hashCode` 配套的契约
- {{Jref java.lang.String#compareTo}} —— 排序用的字典序比较
- {{Jref java.lang.String#equalsIgnoreCase}} —— 忽略大小写的比较，注意它和哈希不等价

### indent() {#indent}

`String` 的 **`indent(int)`** 方法按给定数量调整每一行的缩进，并把行尾统一成 `\n`。

```java
public String indent(int n)
```

**参数**

<dl class="api-list">
<dt><code>n</code></dt>
<dd>缩进调整量。正数在行首补 <code>n</code> 个空格；负数删掉每行行首最多 <code>-n</code> 个空白字符；<code>0</code> 只统一行尾。</dd>
</dl>

**返回值**

调整后的新字符串。非空输入的结果**一定**以 `\n` 结尾；输入是空串时返回 `""`。

Java 12 起才有这个方法，Java 8 里没有它。实现上先把字符串按 `lines()` 拆行（`\n`、`\r\n`、`\r` 都算），逐行处理后再用 `\n` 拼接、补一个结尾换行：

| `n` | 对每一行做什么 |
|---|---|
| `n > 0` | 行首插入 `n` 个空格。只有空白的行也照样插，所以原本有 3 个空格的行会变成 `3 + n` 个 |
| `n < 0` | 从行首删掉最多 `-n` 个空白字符，不够就全删；tab 算 1 个字符，不按显示列展开；行尾空白不动 |
| `n == 0` | 行内容完全不动，只把 `\r\n`、`\r` 统一成 `\n`，并在末尾补齐换行 |

几个容易踩的点：

- **一定补结尾换行**。`"a".indent(0)` 得到 `"a\n"`；`"a\n\n"` 处理完还是 `"a\n\n"`，因为结尾那个空行不会被额外切成两行。
- **不删行尾空白**。想顺手清掉 trailing space，先 {{Jref java.lang.String#stripTrailing}} 或在处理完后自己 `strip`。
- **空串进、空串出**。`"".indent(2)` 是 `""`，不会变成 `"\n"`；`Integer.MIN_VALUE` 是特例（`-n` 溢出），实现改成对每行 `stripLeading()`。

与 {{Jref java.lang.String#stripIndent}} 的区别：`indent` 用你给的固定数量，`stripIndent` 自己算出最小公共缩进。前者适合"再多缩两格"，后者适合"把一整块文本的缩进抹平"。

**示例**

**正数：每行补空格，空白行也补**

<!-- doctest java/lang/String/NewTextApi.java#indent-positive -->
```java
String block = "Hello\n  World\n\n  Last";
System.out.println("原串      -> " + block.replace(" ", "·").replace("\n", "\\n"));
// => 原串      -> Hello\n··World\n\n··Last
System.out.println("indent(2) -> " + block.indent(2).replace(" ", "·").replace("\n", "\\n"));
// => indent(2) -> ··Hello\n····World\n··\n····Last\n
System.out.println("长度 " + block.length() + " -> " + block.indent(2).length());
// => 长度 21 -> 30
System.out.println("末尾补了换行 -> " + block.indent(2).endsWith("\n"));
// => 末尾补了换行 -> true
```
<!-- /doctest -->

**负数：每行删掉前导空白（tab 算 1 个）**

<!-- doctest java/lang/String/NewTextApi.java#indent-negative -->
```java
String block2 = "Hello\n  World\n    Last";
System.out.println("indent(-1) -> " + block2.indent(-1).replace(" ", "·").replace("\n", "\\n"));
// => indent(-1) -> Hello\n·World\n···Last\n
System.out.println("indent(-2) -> " + block2.indent(-2).replace(" ", "·").replace("\n", "\\n"));
// => indent(-2) -> Hello\nWorld\n··Last\n
System.out.println("indent(-9) -> " + block2.indent(-9).replace(" ", "·").replace("\n", "\\n"));
// => indent(-9) -> Hello\nWorld\nLast\n
String tabbed = "\t\tabc";
System.out.println("tab 只算 1 个 -> [" + tabbed.indent(-1).replace("\t", "\\t").replace("\n", "\\n") + "]");
// => tab 只算 1 个 -> [\tabc\n]
```
<!-- /doctest -->

**0：只统一行尾换行**

<!-- doctest java/lang/String/NewTextApi.java#indent-zero -->
```java
String mixed = "a\r\nb\rc";
System.out.println("indent(0) -> " + mixed.indent(0).replace("\r", "\\r").replace("\n", "\\n"));
// => indent(0) -> a\nb\nc\n
String lead = "  x";
System.out.println("前导空格保留 -> [" + lead.indent(0).replace(" ", "·").replace("\n", "\\n") + "]");
// => 前导空格保留 -> [··x\n]
System.out.println("空字符串长度 -> " + "".indent(2).length());
// => 空字符串长度 -> 0
System.out.println("空行也补空格 -> [" + "a\n\nb".indent(1).replace(" ", "·").replace("\n", "\\n") + "]");
// => 空行也补空格 -> [·a\n·\n·b\n]
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#stripIndent}} —— 按算出来的公共缩进去缩进
- {{Jref java.lang.String#lines}} —— `indent` 内部就是按它拆行
- {{Jref java.lang.String#stripLeading}} —— 只去行首空白，不碰行尾

### indexOf() {#indexOf}

`indexOf` 一共有 6 个重载，干的都是同一件事：在本字符串里找目标（一个字符，或一段子串）**第一次**出现的位置，找到返回下标，找不到返回 `-1`。

```java
// 按子串查找
public int indexOf(String str)
public int indexOf(String str, int fromIndex)
public int indexOf(String str, int beginIndex, int endIndex)   // Java 21

// 按字符查找（参数按 Unicode code point 解释）
public int indexOf(int ch)
public int indexOf(int ch, int fromIndex)
public int indexOf(int ch, int beginIndex, int endIndex)   // Java 21
```

**参数**

<dl class="api-list">
<dt><code>str</code></dt>
<dd>要查找的子串，按字面匹配，不认正则。<code>null</code> 抛 <code>NullPointerException</code>。</dd>
<dt><code>ch</code></dt>
<dd>要查找的字符，按 Unicode code point 解释：可以直接传 <code>'a'</code>，也可以传 <code>0x1F600</code> 这种增补平面码点。</dd>
<dt><code>fromIndex</code></dt>
<dd>搜索起点下标，<strong>含</strong>该位置。负数按 0 处理；不小于 <code>length()</code> 时返回 <code>-1</code>（空子串例外，返回 <code>length()</code>）。</dd>
<dt><code>beginIndex</code> / <code>endIndex</code></dt>
<dd>查找范围 <code>[beginIndex, endIndex)</code>，左闭右开，是 Java 21 两个新重载独有的参数。范围本身非法时抛 <code>StringIndexOutOfBoundsException</code>，与 <code>fromIndex</code> 的"返回 <code>-1</code>"不同。</dd>
</dl>

**返回值**

目标第一次出现的下标：UTF-16 代码单位、从 0 开始计的**绝对下标**（不是相对 `fromIndex` 的偏移）；不出现返回 `-1`。

**找不到是 -1，不是异常**

6 个重载里，查找目标不存在一律平静地返回 `-1`：字符不存在、子串比本字符串长、`fromIndex` 越界（负数、等于或超过 `length()`），全都只是 `-1`。这是它和 {{Jref java.lang.String#charAt}} 最大的区别——`charAt` 越界会抛 `IndexOutOfBoundsException`，`indexOf` 不会。

唯一的例外是 Java 21 的两个范围重载：**范围本身**非法（`beginIndex < 0`、`endIndex > length()`、`beginIndex > endIndex`）会抛 `StringIndexOutOfBoundsException`；范围合法但目标不在里面，仍然返回 `-1`。

**fromIndex 是起点下标，不是"跳过的次数"**

`fromIndex` 是**含头**的窗口左边界：从这一位开始往右找，该位本身参与匹配；返回值依然是整串里的绝对下标。越界的回退规则只有两条：

- 负数一律按 0 处理，等价于从头找；
- 不小于 `length()` 时没有可搜的位置，返回 `-1`——空子串是唯一例外，`"abc".indexOf("", 10)` 是 `3` 而不是 `-1`。

想找第二次、第三次出现，就用上一次的结果加一继续调：`int i = s.indexOf(c); while (i >= 0) { ... i = s.indexOf(c, i + 1); }`。

**和 lastIndexOf 方向相反**

`indexOf` 从起点往**右**扫，`lastIndexOf` 从起点往**左**扫，两边的 `fromIndex` 语义正好相反：这边的 `fromIndex` 是最早允许的起点，那边是最晚允许的位置。同一个 `fromIndex = 4`，`"banana".indexOf('a', 4)` 是 `5`（从 4 往右找到 5），`"banana".lastIndexOf('a', 4)` 是 `3`（从 4 往左找到 3）。这是最容易记混的一对，详见 {{Jref java.lang.String#lastIndexOf-String}}。

**空串的返回值不对称**

空串在任何位置都算匹配，所以取哪个位置由方向决定：`indexOf("")` 返回 `0`（最左），`"abc".lastIndexOf("")` 返回 `3`（最右，等于 `length()`）。注意两者**不对称**。另外空串上找字符永远返回 `-1`，因为没有下标可指。

**indexOf(int) 按码点找，返回代理对起点**

返回的下标一律是 UTF-16 **代码单元**下标。BMP 字符的"第几个字符"和"第几个代码单元"一致；增补字符（emoji、部分生僻字）占两个代码单元，`indexOf(int)` 不需要你先拆代理对——传完整 code point 就能找到，返回值是**高位代理**所在的下标，也就是这个字符真正开始的位置。反过来，`fromIndex` 落在代理对中间时，整个码点就找不到了。

**只认字面，不认正则**

`indexOf` 里的每个字符都是普通字符：`"axb".indexOf("a.b")` 是 `-1`，点号只匹配点号；而 `"axb".matches("a.b")` 是 `true`，因为 {{Jref java.lang.String#matches}} 用的是正则。想用正则找位置，得走 `Pattern.compile(regex).matcher(s).find()` 再取 `start()`。

#### 按子串查找

**String.indexOf(String)**

<span id="indexOf-String"></span>

```java
public int indexOf(String str)
```

朴素子串匹配：从下标 0 开始逐个位置尝试，把该位置起的字符与 `str` 一位一位比对，第一处全等就返回那个起始下标。整个过程不涉及正则，也没有任何预处理。

边界情况：`str` 为空串返回 `0`；比本字符串长返回 `-1`；为 `null` 抛 `NullPointerException`。下标按代码单元计，`"你好世界".indexOf("世界")` 是 `2`。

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

<span id="indexOf-String-int"></span>

```java
public int indexOf(String str, int fromIndex)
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

<span id="indexOf-String-int-int"></span>

```java
public int indexOf(String str, int beginIndex, int endIndex)
```

Java 21 起才有这个重载，Java 8 里没有它。它在 `[beginIndex, endIndex)` 这段范围里找子串，判断标准是**整个子串得放得下**：命中位置 `i` 满足 `beginIndex <= i` 且 `i + str.length() <= endIndex`。所以 `"abcabc".indexOf("abc", 1, 5)` 是 `-1`——从 1 到 5 只有 `"bcab"`，装不下 3 个字符；把 `endIndex` 放到 6 就得到 `3`。

空子串直接返回 `beginIndex`：`indexOf("", 2, 3)` 返回 `2`。范围非法抛 `StringIndexOutOfBoundsException`，消息形如 `Range [0, 7) out of bounds for length 6`。

与 {{Jref java.lang.String#indexOf-String-int}} 的差别：那个重载没有右边界，要写"只在这一段里找"得拿到结果后再判一次 `i + str.length() > endIndex`，很容易漏；这个重载把边界检查放进库里，子串不允许横跨 `endIndex`。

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
    System.out.println("str 为 null   -> NullPointerException");
// => str 为 null   -> NullPointerException
}
System.out.println("只圈最后一个字符 -> " + hay4.indexOf("c", 5, 6));
// => 只圈最后一个字符 -> 5
```
<!-- /doctest -->

#### 按字符查找

**String.indexOf(int)**

<span id="indexOf-int"></span>

```java
public int indexOf(int ch)
```

参数写 `int` 是因为它在语义上是一个 Unicode code point。找不到的值（负数、`'z'` 不在串里）返回 `-1`，不抛异常；空串上永远 `-1`。

增补字符传完整码点即可命中，返回高位代理的下标；只传半个代理也能命中对应的代码单元：

```java
String s = "a\uD83D\uDE00b";   // a + U+1F600 + b
s.indexOf(0x1F600)   // 1：整个码点被找到，指向高位代理
s.indexOf(0xD83D)    // 1：只查高位代理也命中同一个位置
s.indexOf(0xDE00)    // 2：只查低位代理则指向第二个代码单元
```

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

<span id="indexOf-int-int"></span>

```java
public int indexOf(int ch, int fromIndex)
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

<span id="indexOf-int-int-int"></span>

```java
public int indexOf(int ch, int beginIndex, int endIndex)
```

Java 21 起才有这个重载，Java 8 里没有它。范围左闭右开：`"abcabc".indexOf('c', 0, 2)` 是 `-1`（`[0, 2)` 里只有 `'a'`、`'b'`），换成 `indexOf('c', 0, 3)` 才得到 `2`。空区间（`beginIndex == endIndex`）不算越界，直接返回 `-1`。

`ch` 是 code point，代理对必须**整个**落在范围内才算命中：`"a😀b"` 的 `indexOf(0x1F600, 0, 2)` 是 `-1`（范围只到高代理），`indexOf(0x1F600, 0, 3)` 才是 `1`。

范围非法抛 `StringIndexOutOfBoundsException`（`IndexOutOfBoundsException` 的子类），消息形如 `Range [-1, 3) out of bounds for length 6`——这一点与 {{Jref java.lang.String#indexOf-int-int}} 的"越界返回 `-1`"截然不同。那个重载只有左边界，要限定右边界得自己补一句：`int i = s.indexOf(ch, from); return (i < 0 || i >= end) ? -1 : i;`，写成 `i > end` 就会把落在 `endIndex` 上的命中误判成有效；这个重载把边界检查收进了库里。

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

**参见**

- {{Jref java.lang.String#lastIndexOf-String}} —— 反方向：找最后一次出现
- {{Jref java.lang.String#contains}} —— 只关心"有没有"，不需要下标
- {{Jref java.lang.String#matches}} —— 用正则判断整串是否匹配
- {{Jref java.lang.String#substring-int-int}} —— 先截出一段再查找，会新建对象

### intern() {#intern}

`String` 的 **`intern()`** 方法返回字符串池中与当前内容相等的那个实例：池里已有就返回它，没有就把当前字符串放进去再返回。

```java
public native String intern()
```

**返回值**

字符串池中的规范实例。返回值与本字符串**内容**一定相等（`intern().equals(this)` 恒为 `true`），但**引用**不一定相同：池里原本就有一份时，返回的是那一份。

字符串池（string pool，HotSpot 里叫 `StringTable`）存放字符串的"规范实例"。两种东西会自动进池：**字面量**（`"hello"`）和**编译期常量表达式**（`"hel" + "lo"` 这种能折叠成常量的拼接）。运行时算出来的字符串（`变量 + "lo"`、`readLine()` 读进来的、`new String("x")` 造出来的）默认**不在**池里。

`intern()` 就是"把这份内容换成池里的那一份"：

- 池里已有内容相同的字符串 → 返回池里那个引用，参数对象本身不进池；
- 池里没有 → 把当前对象放进池并返回它自己。

因此 `intern() == 字面量` 成立，`new String("x").intern() == "x"` 也成立，于是可以用 `==` 比较——这正是 `intern()` 最常见的用途：把大量重复的字符串规范成同一份，既省内存又能用 `==` 快速比较。

代价也要算清楚：

- 每次 `intern()` 都要在池里做一次哈希查找，池里没有还要插入。数量大时会成为瓶颈，桶数可以用 `-XX:StringTableSize` 调整（不同 JDK 版本的默认值不一样）。
- `intern()` 是 `native` 方法，调用有 JNI 开销；普通业务里 `equals` 完全够用。

版本背景：Java 7 起字符串池从永久代搬到了**堆**，Java 8 已经移除永久代（改用 Metaspace），所以池里的对象和其它堆对象一起参与垃圾回收——但某个条目何时被回收属于 JVM 实现细节，不要拿 `intern()` 当内存管理手段。

**示例**

**字面量、new 与 intern**

<!-- doctest java/lang/String/Compare.java#intern-basic -->
```java
String lit1 = "hello";
String lit2 = "hello";
String made = new String("hello");
System.out.println("字面量 == 字面量 -> " + (lit1 == lit2));
// => 字面量 == 字面量 -> true
System.out.println("new String == 字面量 -> " + (made == lit1));
// => new String == 字面量 -> false
System.out.println("made.intern() == 字面量 -> " + (made.intern() == lit1));
// => made.intern() == 字面量 -> true
```
<!-- /doctest -->

**运行时拼接不进池**

<!-- doctest java/lang/String/Compare.java#intern-computed -->
```java
String head = "hel";
String runtime = head + "lo";
String folded = "hel" + "lo";
System.out.println("运行时拼接 == 字面量 -> " + (runtime == "hello"));
// => 运行时拼接 == 字面量 -> false
System.out.println("编译期常量折叠 == 字面量 -> " + (folded == "hello"));
// => 编译期常量折叠 == 字面量 -> true
System.out.println("runtime.intern() == 字面量 -> " + (runtime.intern() == "hello"));
// => runtime.intern() == 字面量 -> true
```
<!-- /doctest -->

**intern 之后用 == 比较**

<!-- doctest java/lang/String/Compare.java#intern-identity -->
```java
String x = new String("dup").intern();
String y = new String("dup").intern();
System.out.println("两次 intern 是同一对象 -> " + (x == y));
// => 两次 intern 是同一对象 -> true
System.out.println("x 就是池里的那个 -> " + (x == "dup"));
// => x 就是池里的那个 -> true
System.out.println("new 出来的对象不在池里 -> " + (new String("dup") == "dup"));
// => new 出来的对象不在池里 -> false
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#equals}} —— 不用池也能比内容
- {{Jref java.lang.String#String-String}} —— `new String(s)` 一定新建对象、绕开池
- {{Jref java.lang.String#compareTo}} —— 需要大小关系时的比较方式

### isBlank() {#isBlank}

`String` 的 **`isBlank()`** 方法判断字符串是否为空，或**只包含空白字符**。空白按 `Character.isWhitespace()` 判定。Java 11 加入。

```java
public boolean isBlank()
```

**返回值**

字符串为空（`""`）或每个字符都是 `Character.isWhitespace()` 认可的空白时返回 `true`；只要有一个非空白字符就返回 `false`。

`isBlank()` 回答的问题是"**有没有实际内容**"，比 {{Jref java.lang.String#isEmpty}} 更贴近校验场景：

| 字符串 | `isEmpty()` | `isBlank()` |
|---|---|---|
| `""` | `true` | `true` |
| `"  "`（只有空格） | `false` | `true` |
| `" a "` | `false` | `false` |

判定用 `Character.isWhitespace()`，和 {{Jref java.lang.String#strip}} 同一套口径：`\t`、`\n`、全角空格 `U+3000` 都算空白；**NBSP `U+00A0` 不算**——`"\u00A0".isBlank()` 是 `false`，"肉眼看着是空白"和"算法认的空白"不是一回事。完整判定表见 [strip() 页](#strip)。

接收器为 `null` 时抛 `NullPointerException`——它是个实例方法，`null` 上调不了。校验外部输入（HTTP 参数、表单字段）时先判 `null`：

```java
if (id == null || id.isBlank()) { /* 没填 */ }
```

Java 8 里没有这个方法，近似写法是 `s.trim().isEmpty()`，但注意 `trim()` 只删码点 `<= U+0020` 的字符，全角空格开头的串会被漏判为"非空白"（更接近的等价是 `s.chars().allMatch(Character::isWhitespace)`）。

**示例**

**blank 与 empty 的区别**

<!-- doctest java/lang/String/CaseWhitespace.java#isblank-vs-empty -->
```java
String spaces = "  ";
System.out.println("\"  \".isBlank() -> " + spaces.isBlank() + "，isEmpty() -> " + spaces.isEmpty());
// => "  ".isBlank() -> true，isEmpty() -> false
String empty = "";
System.out.println("\"\".isBlank() -> " + empty.isBlank() + "，isEmpty() -> " + empty.isEmpty());
// => "".isBlank() -> true，isEmpty() -> true
String text = " a ";
System.out.println("\" a \".isBlank() -> " + text.isBlank());
// => " a ".isBlank() -> false
```
<!-- /doctest -->

**判定边界：NBSP 不算空白**

<!-- doctest java/lang/String/CaseWhitespace.java#isblank-range -->
```java
System.out.println("\"\\u3000\".isBlank() -> " + "\u3000".isBlank());
// => "\u3000".isBlank() -> true
System.out.println("\"\\u00A0\".isBlank() -> " + "\u00A0".isBlank() + "（NBSP 不算空白）");
// => "\u00A0".isBlank() -> false（NBSP 不算空白）
System.out.println("混合 \" \\t\\n \".isBlank() -> " + " \t\n ".isBlank());
// => 混合 " \t\n ".isBlank() -> true
```
<!-- /doctest -->

**null 抛 NPE**

<!-- doctest java/lang/String/CaseWhitespace.java#isblank-null -->
```java
try {
    String nul = null;
    System.out.println("null.isBlank() -> " + nul.isBlank());
// => null.isBlank() -> NullPointerException
} catch (NullPointerException e) {
    System.out.println("null.isBlank() -> NullPointerException");
}

// ---------- toLowerCase ----------
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#isEmpty}} —— 只看长度是否为 0
- {{Jref java.lang.String#strip}} —— 删掉首尾空白，判定口径相同
- {{Jref java.lang.String#trim}} —— Java 1.0 的去空白方法
- {{Jref java.lang.String#chars}} —— Java 8 手写 isBlank 等价逻辑的原料

### isEmpty() {#isEmpty}

`String` 的 **`isEmpty()`** 方法判断字符串是不是空串：当且仅当长度为 0 时返回 `true`。

```java
public boolean isEmpty()
```

**返回值**

长度为 0 返回 `true`，否则返回 `false`。语义严格等于 `length() == 0`；无参数，不抛异常。

这是最省事的"有没有内容"判空方式，比 `s.length() == 0` 更表意，性能一样（都是一次长度比较）。Java 6 才加入 `String`，在此之前只能写 `length() == 0`——在 Java 8 项目里可以放心用。

几处容易混的地方：

- **空串不等于空白串**。`""` 是空串，`" "`、`"\t\n"` 不是，`isEmpty()` 对它们返回 `false`。要判断"是不是全空白"，Java 8 里写 `s.trim().isEmpty()`；`isBlank()` 是 Java 11 才有的方法，Java 8 里没有。
- **不能对 `null` 调用**。"没传值"和"传了空串"是两件事，`s == null` 要先判，否则 `isEmpty()` 会抛 `NullPointerException`。常见写法是 `s == null || s.isEmpty()`。
- **返回值是布尔，不是长度**。想知道具体长度用 {{Jref java.lang.String#length}}。
- **`String.isEmpty()` 与集合的 `isEmpty()` 同名同义**，但二者没有继承关系，只是约定一致。

**示例**

**空串、空白串与普通字符串**

<!-- doctest java/lang/String/CharAccess.java#isEmpty-basic -->
```java
String e = "";
String space = " ";
String zero = "0";
System.out.println("\"\".isEmpty()  -> " + e.isEmpty());
// => "".isEmpty()  -> true
System.out.println("\" \".isEmpty() -> " + space.isEmpty());
// => " ".isEmpty() -> false
System.out.println("\"0\".isEmpty() -> " + zero.isEmpty());
// => "0".isEmpty() -> false
System.out.println("\"\".length() == 0 -> " + (e.length() == 0) + "（两者等价）");
// => "".length() == 0 -> true（两者等价）
```
<!-- /doctest -->

**空白串不是空串**

<!-- doctest java/lang/String/CharAccess.java#isEmpty-blank -->
```java
String blank = " \t\n";
System.out.println("空白串.isEmpty()   -> " + blank.isEmpty());
// => 空白串.isEmpty()   -> false
System.out.println("空白串.length()    -> " + blank.length());
// => 空白串.length()    -> 3
System.out.println("trim().isEmpty()   -> " + blank.trim().isEmpty());
// => trim().isEmpty()   -> true
System.out.println("空白串.equals(\"\")  -> " + blank.equals("") + "（也不是空串）");
// => 空白串.equals("")  -> false（也不是空串）
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#length}} —— 返回代码单元个数，`isEmpty()` 等价于它为 0
- {{Jref java.lang.String#trim}} —— 去掉首尾空白后再判空
- {{Jref java.lang.String#isBlank}} —— 直接判断"是否全空白"，Java 8 里没有它

### join() {#join}

`String` 的 **`join()`** 用一个分隔符把若干元素连成一串，是 Java 8 新增的静态方法。两个重载只差元素从哪来：可变参数，还是 `Iterable`（`List`、`Set`、队列）。

它解决的是"拼接时最后一个元素后面不要多一个分隔符"这个老问题，替掉手写 `StringBuilder` 加 `if (first)` 的模板代码。

```java
public static String join(CharSequence delimiter, CharSequence... elements)
public static String join(CharSequence delimiter, Iterable<? extends CharSequence> elements)
```

**返回值**：用 `delimiter` 连起来的新字符串（每次调用都新建）：没有元素时返回空串 `""`，只有一个元素时内容等于那个元素；`null` 元素输出文本 `"null"`。

**分隔符只插在元素之间**

首尾不会出现分隔符。只给分隔符、一个元素都不给时返回 `""`；只有一个元素时结果就是那个元素的内容（但是新对象，`join("-", s) == s` 为 `false`）。

空串是**元素**，不是"没有元素"，所以会产生连续分隔符：`join("-", "a", "", "b")` → `a--b`。

**null 元素变成字符串 `"null"`**

不会被跳过，也不会丢分隔符：`join(",", "a", null, "b")` → `a,null,b`。想跳过 null 得先过滤（流式处理用 `filter(Objects::nonNull)`）。

分隔符本身和元素集合都不能为 `null`，两者都抛 `NullPointerException`；空集合不抛，返回 `""`。

**元素顺序由容器决定**

数组按下标、`List` 按插入顺序、`TreeSet` 按比较器，`HashSet` 的顺序**不保证**。要稳定输出用 `LinkedHashSet`、`TreeSet` 或 `List`，别依赖 `HashSet` 的迭代顺序。

**只收 CharSequence，不收基本类型**

元素类型必须是 `CharSequence`（`String`、`StringBuilder`、`StringBuffer`……）。`String.join(",", 1, 2)` 编译不过，报的是 varargs 不匹配：装箱也救不了，`Integer` 不是 `CharSequence`。先转字符串：`map(String::valueOf)`，或者逐个 `String.valueOf(...)`。

`Iterable<? extends CharSequence>` 的通配符是有用的：`List<StringBuilder>`、`List<StringBuffer>` 都能直接传进去。

**和 StringJoiner、Collectors.joining 的关系**

`String.join` 内部就是 `StringJoiner`。流式数据用不上它（`Stream` 不是 `Iterable`），改用 `Collectors.joining(分隔符)`，结果一样；手上已经有一个 `List` 时 `String.join` 更直接，不必多建一次中间集合。

元素只有两三个时，`a + "," + b` 更短，也不必绕一层方法调用。

#### 可变参数版本

**String.join(CharSequence, CharSequence...)**

<span id="join-CharSequence-CharSequence"></span>

```java
public static String join(CharSequence delimiter, CharSequence... elements)
```

把 `elements` 逐个连起来，中间插 `delimiter`。可以直接传若干字符串，也可以传一个 `String[]`（可变参数就是数组）。

<!-- doctest java/lang/String/StaticFactory.java#join-varargs -->
```java
System.out.println("三个元素   -> " + String.join("-", "a", "b", "c"));
// => 三个元素   -> a-b-c
System.out.println("传数组     -> " + String.join("-", new String[]{"a", "b"}));
// => 传数组     -> a-b
System.out.println("空分隔符   -> " + String.join("", "a", "b"));
// => 空分隔符   -> ab
System.out.println("含 null    -> " + String.join(",", "a", null, "b"));
// => 含 null    -> a,null,b
System.out.println("没有元素   -> [" + String.join(",") + "]");
// => 没有元素   -> []
try {
    String.join(null, "a", "b");
} catch (NullPointerException e) {
    System.out.println("分隔符 null -> NullPointerException");
// => 分隔符 null -> NullPointerException
}
```
<!-- /doctest -->

#### Iterable 版本

**String.join(CharSequence, Iterable<? extends CharSequence>)**

<span id="join-CharSequence-Iterable"></span>

```java
public static String join(CharSequence delimiter, Iterable<? extends CharSequence> elements)
```

拼接行为与上一个完全相同，只是参数形态不同：收 `Iterable`，所以能直接传 `List`、`Set`、`Deque`，不必先 `toArray()`。方法只遍历一次，不预先复制集合。

<!-- doctest java/lang/String/StaticFactory.java#join-iterable -->
```java
List<String> names = Arrays.asList("a", "b", "c");
System.out.println("List      -> " + String.join(", ", names));
// => List      -> a, b, c
System.out.println("空集合    -> [" + String.join(", ", Collections.<String>emptyList()) + "]");
// => 空集合    -> []
System.out.println("含 null   -> " + String.join("|", Arrays.asList("x", null)));
// => 含 null   -> x|null
Set<String> ordered = new LinkedHashSet<>(Arrays.asList("a", "b"));
System.out.println("Set       -> " + String.join("+", ordered));
// => Set       -> a+b
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#join-iterable-null -->
```java
try {
    String.join(",", (Iterable<CharSequence>) null);
} catch (NullPointerException e) {
    System.out.println("elements 为 null -> NullPointerException");
// => elements 为 null -> NullPointerException
}
List<StringBuilder> builders = new ArrayList<>();
builders.add(new StringBuilder("x"));
builders.add(new StringBuilder("y"));
System.out.println("元素是 StringBuilder -> " + String.join("-", builders));
// => 元素是 StringBuilder -> x-y
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#split-String}} —— 反方向：按正则把一个字符串切成数组
- {{Jref java.lang.String#format-String-Object}} —— 需要宽度、精度或占位符顺序时用它
- {{Jref java.lang.String#concat}} —— 两个字符串直接相接

### lastIndexOf() {#lastIndexOf}

`lastIndexOf` 一共有 4 个重载，是 {{Jref java.lang.String#indexOf-String}} 的反方向版本：在本字符串里找目标（一个字符，或一段子串）**最后一次**出现的位置，找到返回下标，找不到返回 `-1`。

```java
// 按子串查找
public int lastIndexOf(String str)
public int lastIndexOf(String str, int fromIndex)

// 按字符查找（参数按 Unicode code point 解释）
public int lastIndexOf(int ch)
public int lastIndexOf(int ch, int fromIndex)
```

**参数**

<dl class="api-list">
<dt><code>str</code></dt>
<dd>要查找的子串，按字面匹配，不认正则。<code>null</code> 抛 <code>NullPointerException</code>。</dd>
<dt><code>ch</code></dt>
<dd>要查找的字符，按 Unicode code point 解释，可以直接传 <code>'a'</code>。不存在于本字符串中的值返回 <code>-1</code>，不抛异常。</dd>
<dt><code>fromIndex</code></dt>
<dd>搜索的<strong>起点下标</strong>——从这一位开始往回找，该位本身也算。方向与 <code>indexOf</code> 相反：它是允许命中的<strong>最晚</strong>位置（子串版本限制的是匹配的起点）。负数直接返回 <code>-1</code>；超过上界时被夹回上界而不是报错。</dd>
</dl>

**返回值**

目标最后一次出现的下标：UTF-16 代码单位、从 0 开始计的**绝对下标**（不是相对 `fromIndex` 的偏移）；不出现返回 `-1`。

**找不到是 -1，不是异常**

4 个重载一律如此：目标不存在、子串比本字符串长、`fromIndex` 越界（正数过大或为负），全都只是 `-1`，不抛任何异常。这和 {{Jref java.lang.String#charAt}} 的"越界即炸"形成对照。

**fromIndex 的语义与回退**

`lastIndexOf` 的 `fromIndex` 是**一个下标**，不是"往左数几次"，而且与 `indexOf` 的同名参数方向相反：那边是最早允许的起点，这边是**最晚**允许的位置，搜索窗口是闭区间 `[0, fromIndex]`（子串版本限制的是匹配起点，见 {{Jref java.lang.String#lastIndexOf-String-int}}）。

越界回退也和 `indexOf` 相反：

- 负数**不**按 0 处理，而是没有任何可搜的位置，直接返回 `-1`；
- 大于上界时被**夹回**上界：字符版本的上界是 `length() - 1`，子串版本是 `length() - str.length()`——所以 `lastIndexOf('a', 99)` 等价于 `lastIndexOf('a')`，不报错也不返回 `-1`。

**和 indexOf 方向相反**

同一个 `fromIndex = 4`，`"banana".indexOf('a', 4)` 是 `5`（从 4 往右找到 5），`"banana".lastIndexOf('a', 4)` 是 `3`（从 4 往左找到 3）。这是最容易记混的一对；正向版本见 {{Jref java.lang.String#indexOf-String}}。

**空串的返回值不对称**

空串在任何位置都算匹配，`lastIndexOf` 取最右：`"abc".lastIndexOf("")` 返回 `3`，即 `length()`。这和 `indexOf("")` 返回 `0` **不对称**，因为两个方向各自取端点。空串上找字符则永远 `-1`。

**只认字面，不认正则**

`lastIndexOf` 里的每个字符都是普通字符，不认正则；要用正则找位置，得走 `Pattern.compile(regex).matcher(s).find()` 再取 `start()`。

#### 按子串查找

**String.lastIndexOf(String)**

<span id="lastIndexOf-String"></span>

```java
public int lastIndexOf(String str)
```

从右往左扫，返回最后一个能让子串"贴上去"的位置。等价于 `lastIndexOf(str, length())`——允许命中的最晚起点就是 `length() - str.length()`。

三个容易踩的边界：

- **空串返回 `length()`，不是 `0`**。空串在末尾也算匹配，而"最后一次"就是最靠右的那个位置。
- 子串比本字符串长返回 `-1`，不抛异常；`null` 抛 `NullPointerException`。
- 返回值是**起点**下标，不是终点。判断"后缀"更直接的是 {{Jref java.lang.String#endsWith}}：`lastIndexOf(suffix) + suffix.length() == length()` 成立时，`endsWith` 就是 `true`。

常用于取最后一段路径、最后一个扩展名。取子串时别忘了起点要加上子串长度：`s.substring(s.lastIndexOf("/") + 1)`。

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

<span id="lastIndexOf-String-int"></span>

```java
public int lastIndexOf(String str, int fromIndex)
```

`fromIndex` 限制的是**匹配的起点**，不是匹配的终点——匹配可以向右伸出 `fromIndex` 之外。所以别把它当成"在 `[0, fromIndex]` 里找完整匹配"：`"ababab".lastIndexOf("ba", 1)` 是 `1`，起点 1 合规，匹配覆盖 `1..2`。

以 `"ababab"` 找 `"ab"` 为例（长度 6，子串长 2，最晚起点是 4）：

| 调用 | 返回值 | 说明 |
|---|---|---|
| `lastIndexOf("ab")` | `4` | 起点上限被夹到 4 |
| `lastIndexOf("ab", 3)` | `2` | 4 超界，从 3 往回找 |
| `lastIndexOf("ab", 0)` | `0` | 只允许起点 0 |
| `lastIndexOf("ab", 99)` | `4` | 越界被夹到 `length() - str.length()` |
| `lastIndexOf("ab", -1)` | `-1` | 负起点直接 `-1` |

与无参版本的差别只在起点上限：无参版本等于 `lastIndexOf(str, length())`。**空串**最能体现这个差别——`"abc".lastIndexOf("")` 是 `3`，而 `"abc".lastIndexOf("", 0)` 是 `0`，空串匹配的位置完全由 `fromIndex` 决定（超过长度时又被夹回 `length()`）。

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

#### 按字符查找

**String.lastIndexOf(int)**

<span id="lastIndexOf-int"></span>

```java
public int lastIndexOf(int ch)
```

等价于 `lastIndexOf(ch, length() - 1)`：默认允许命中的最大下标就是最后一个字符的位置。用 `"banana"` 对比两个方向：

| 调用 | 返回值 |
|---|---|
| `indexOf('a')` | `1` |
| `lastIndexOf('a')` | `5` |
| `lastIndexOf('n')` | `4` |
| `lastIndexOf('z')` | `-1` |

返回的仍然是 UTF-16 代码单元下标；增补字符（占两个代码单元）返回**高位代理**的下标，也就是整个码点的起点。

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

<span id="lastIndexOf-int-int"></span>

```java
public int lastIndexOf(int ch, int fromIndex)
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

**参见**

- {{Jref java.lang.String#indexOf-String}} —— 正方向：找第一次出现
- {{Jref java.lang.String#endsWith}} —— 只判断后缀，不需要下标
- {{Jref java.lang.String#substring-int}} —— 用找到的下标切出尾部
- {{Jref java.lang.String#contains}} —— 只关心"有没有"，不需要下标

### length() {#length}

`String` 的 **`length()`** 方法返回字符串的长度，单位是 UTF-16 **代码单元**（`char`）的个数，而不是"肉眼看到的字符数"。

```java
public int length()
```

**返回值**

代码单元（`char`）的个数，类型 `int`，最小为 `0`。空串返回 `0`；方法不抛异常，返回值不会是负数。

`String` 内部就是一个 `char` 序列，`length()` 返回序列元素个数，常数时间、无副作用。

关键在于单位是 16 位的 UTF-16 代码单元，而一个 Unicode 字符（code point）可能用 1 个或 2 个代码单元表示：

| 字符 | 码点 | `length()` | 说明 |
|---|---|---|---|
| `a` | U+0061 | 1 | ASCII |
| `中` | U+4E2D | 1 | 基本平面（BMP）内 |
| `😀` | U+1F600 | 2 | 需要代理对（surrogate pair） |
| `𠮷` | U+20BB7 | 2 | 同上，部分生僻汉字在 BMP 之外 |

所以 `length()` 数的是"下标上限"，不是"字符数"：

- 只关心有没有内容，用 {{Jref java.lang.String#isEmpty}}，它等价于 `length() == 0`。
- 要按真正的字符计数，用 {{Jref java.lang.String#codePointCount}}：`s.codePointCount(0, s.length())`。
- 遍历时下标上限永远是 `length()`，因为 {{Jref java.lang.String#charAt}}、`substring` 都按代码单元索引。

另外注意 `String` 用 `s.length()`（方法，带括号），数组用 `arr.length`（字段，不带括号）。两者写法不同，混用会编译失败。

**示例**

**普通字符串、中文与空串**

<!-- doctest java/lang/String/CharAccess.java#length-basic -->
```java
String ascii = "hello";
String han = "中文";
String empty = "";
System.out.println("\"hello\".length() -> " + ascii.length());
// => "hello".length() -> 5
System.out.println("\"中文\".length()  -> " + han.length());
// => "中文".length()  -> 2
System.out.println("\"\".length()      -> " + empty.length());
// => "".length()      -> 0
```
<!-- /doctest -->

**代理对：length() 比肉眼字符数大**

`"😀"` 只有 1 个字符，但 `length()` 是 2；`"𠮷野家"` 是 3 个汉字，`length()` 是 4。

<!-- doctest java/lang/String/CharAccess.java#length-surrogate -->
```java
String emojiOnly = "\uD83D\uDE00";
String rare = "\uD842\uDFB7野家";
System.out.println("emoji = " + emojiOnly + "，length() -> " + emojiOnly.length());
// => emoji = 😀，length() -> 2
System.out.println("rare  = " + rare + "，length() -> " + rare.length() + "（肉眼 3 个字符）");
// => rare  = 𠮷野家，length() -> 4（肉眼 3 个字符）
System.out.println("emoji.codePointCount(0, 2) -> " + emojiOnly.codePointCount(0, emojiOnly.length()));
// => emoji.codePointCount(0, 2) -> 1
System.out.println("rare.codePointCount(0, 4)  -> " + rare.codePointCount(0, rare.length()));
// => rare.codePointCount(0, 4)  -> 3
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#isEmpty}} —— 只判断是不是空串
- {{Jref java.lang.String#codePointCount}} —— 按码点计数，得到真正的字符数
- {{Jref java.lang.String#charAt}} —— 按代码单元下标取字符
- {{Jref java.lang.String#toCharArray}} —— 拿到等长的 `char[]`

### lines() {#lines}

`String` 的 **`lines()`** 方法把字符串按行切成 `Stream<String>`，行终止符 `\n`、`\r\n`、`\r` 都算，切出来的每一行**不含**终止符。

```java
public Stream<String> lines()
```

**返回值**

一个惰性求值的 `Stream<String>`，按出现顺序给出每一行。空字符串返回空流，末尾的终止符不会多切出一个空行。方法无参数、不抛异常。

Java 11 起才有这个方法，Java 8 里没有它；那时要拆行只能 `split("\n")` 或 `BufferedReader`。

只认三种行终止符：`\n`（LF）、`\r\n`（CRLF）、`\r`（CR）。别的"看起来像换行"的字符——`U+2028`（LINE SEPARATOR）、`U+0085`（NEL）、`\f`、`\u000B`——都不算，会被原样留在行内容里。`"a\u2028b".lines()` 只得到 1 行。

结尾和空串的处理容易记错，直接列表：

| 输入 | `lines()` 结果 |
|---|---|
| `"a\nb"` | `"a"`、`"b"` |
| `"a\n"` | `"a"`，末尾不多出空行 |
| `"a\n\n"` | `"a"`、`""`（两个换行之间的空行） |
| `"\n"` | 一个空行 `""` |
| `""` | 0 行 |

和 {{Jref java.lang.String#split-String-int}} 的差别有三处：`\R` 认的行终止符更多（`U+2028`、`U+0085`、`\f` 它都算，`lines()` 不算）；空串上 `split` 返回长度 1 的 `[""]`，`lines()` 返回 0 行；结尾是换行时 `split("\\R")` 的默认 limit 会把尾部空串丢掉（`"a\n\n"` 得到 `["a"]`），`lines()` 却保留中间那个空行（得到 `"a"`、`""`）——换成 `split("\\R", -1)` 又会多出一段空串，两种写法都不等价。结尾不是换行的普通文本，两者结果相同。

流是惰性的：`lines()` 只准备好"怎么切"，不调用终止操作（`forEach`、`count`、`collect`……）就不会真正扫描字符串。同一个流只能消费一次，第二次用抛 `IllegalStateException`；要再遍历就再调一次 `lines()`。

**示例**

**三种行终止符都能拆**

<!-- doctest java/lang/String/NewTextApi.java#lines-basic -->
```java
String s = "a\nb\r\nc\rd";
System.out.println("原串 length = " + s.length());
// => 原串 length = 8
System.out.println("行数 = " + s.lines().count());
// => 行数 = 4
System.out.println("各行 = " + s.lines().map(line -> "[" + line + "]").collect(Collectors.joining("")));
// => 各行 = [a][b][c][d]
System.out.println("首行 = " + s.lines().findFirst().orElse(""));
// => 首行 = a
```
<!-- /doctest -->

**与 split("\R") 对比**

<!-- doctest java/lang/String/NewTextApi.java#lines-vs-split -->
```java
String tail = "a\n";
System.out.println("lines()      -> " + Arrays.toString(tail.lines().toArray()));
// => lines()      -> [a]
System.out.println("split(\"\\\\R\") -> " + Arrays.toString(tail.split("\\R")));
// => split("\\R") -> [a]
String u2028 = "a\u2028b";
System.out.println("U+2028 时 lines() 行数     -> " + u2028.lines().count());
// => U+2028 时 lines() 行数     -> 1
System.out.println("U+2028 时 split(\"\\\\R\") 段数 -> " + u2028.split("\\R").length);
// => U+2028 时 split("\\R") 段数 -> 2
```
<!-- /doctest -->

**空串、连续换行、流只能消费一次**

<!-- doctest java/lang/String/NewTextApi.java#lines-edge -->
```java
System.out.println("\"\" 的行数     -> " + "".lines().count());
// => "" 的行数     -> 0
System.out.println("\"\\n\" 的行数   -> " + "\n".lines().count());
// => "\n" 的行数   -> 1
System.out.println("\"a\\n\\n\" 拆出  -> " + "a\n\n".lines().map(l -> "\"" + l + "\"").collect(Collectors.joining(", ")));
// => "a\n\n" 拆出  -> "a", ""
Stream<String> once = "x\ny\nz".lines();
System.out.println("先算 count -> " + once.count());
// => 先算 count -> 3
String reuse;
try {
    reuse = once.findFirst().orElse("");
} catch (IllegalStateException e) {
    reuse = "IllegalStateException";
}
System.out.println("同一个流再用一次 -> " + reuse);
// => 同一个流再用一次 -> IllegalStateException
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#split-String-int}} —— 用正则拆分，返回数组
- {{Jref java.lang.String#chars}} —— 另一个从 `String` 拿到流的入口
- {{Jref java.lang.String#stripIndent}} —— 处理多行字符串时通常和它一起用

### matches() {#matches}

`String` 的 **`matches()`** 方法判断**整串**是否与给定正则匹配，等价于 `Pattern.matches(regex, this)`。

```java
public boolean matches(String regex)
```

**参数**

<dl class="api-list">
<dt><code>regex</code></dt>
<dd>正则表达式。不能为 <code>null</code>（抛 <code>NullPointerException</code>）；语法非法时抛 <code>PatternSyntaxException</code>，它是 <code>IllegalArgumentException</code> 的子类。</dd>
</dl>

**返回值**

整串完全匹配返回 `true`，否则 `false`。不匹配只是返回值，不是异常——异常只在正则本身写坏时发生。

关键是"整串"：`matches` 要求正则吃掉**全部**字符，相当于把模式用 `\A` 和 `\z` 包起来（口语上常写成 `^...$`）。`"abc123".matches("\\d+")` 是 `false`，尽管里面确实有数字。

和 `Pattern` 的几个方法对照：

| 写法 | 匹配范围 | 例子 |
|---|---|---|
| `s.matches(regex)` / `matcher.matches()` | 整串 | `"abc123".matches("\\d+")` → `false` |
| `matcher.find()` | 任意子串 | `Pattern.compile("\\d+").matcher("abc123").find()` → `true` |
| `matcher.lookingAt()` | 从头开始匹配，但不必到结尾 | `Pattern.compile("\\d+").matcher("123abc").lookingAt()` → `true` |

所以"字符串里有没有数字"要用 `find()`，或者把模式写成 `".*\\d+.*"` 再 `matches`。`matches()` 每次调用都会**重新编译**正则，循环或高频路径里应当预编译——先 `Pattern.compile(regex)`，再 `p.matcher(s).matches()`；另外注意反斜杠要写两次，Java 字符串里 `\\d` 才是正则的 `\d`。

**示例**

**整串匹配的含义**

<!-- doctest java/lang/String/Compare.java#m-basic -->
```java
System.out.println("\"abc123\".matches(\"[a-z]+\\d+\") -> " + "abc123".matches("[a-z]+\\d+"));
// => "abc123".matches("[a-z]+\d+") -> true
System.out.println("\"abc123\".matches(\"\\d+\") -> " + "abc123".matches("\\d+"));
// => "abc123".matches("\d+") -> false
System.out.println("\"hello\".matches(\"hello\") -> " + "hello".matches("hello"));
// => "hello".matches("hello") -> true
```
<!-- /doctest -->

**与 find() 的区别**

<!-- doctest java/lang/String/Compare.java#m-full-vs-find -->
```java
System.out.println("\"abc123\".matches(\"\\d+\") -> " + "abc123".matches("\\d+"));
// => "abc123".matches("\d+") -> false
System.out.println("Pattern(\"\\d+\").matcher().find() -> " + Pattern.compile("\\d+").matcher("abc123").find());
// => Pattern("\d+").matcher().find() -> true
System.out.println("Pattern(\"\\d+\").matcher().matches() -> " + Pattern.compile("\\d+").matcher("abc123").matches());
// => Pattern("\d+").matcher().matches() -> false
System.out.println("\"abc\".matches(\"b\") -> " + "abc".matches("b"));
// => "abc".matches("b") -> false
System.out.println("Pattern(\"b\").matcher().find() -> " + Pattern.compile("b").matcher("abc").find());
// => Pattern("b").matcher().find() -> true
```
<!-- /doctest -->

**正则语法错误**

<!-- doctest java/lang/String/Compare.java#m-syntax -->
```java
try {
    "abc".matches("[a-");
} catch (PatternSyntaxException e) {
    System.out.println("非法正则 -> " + e.getClass().getSimpleName());
// => 非法正则 -> PatternSyntaxException
    System.out.println("getPattern() -> " + e.getPattern());
// => getPattern() -> [a-
    System.out.println("getIndex() -> " + e.getIndex());
// => getIndex() -> 3
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#replaceFirst}} —— 按正则替换第一处匹配
- {{Jref java.lang.String#replaceAll}} —— 按正则替换全部匹配
- {{Jref java.lang.String#split-String}} —— 按正则切分字符串
- {{Jref java.lang.String#replace-CharSequence-CharSequence}} —— 不用正则的字面替换

### offsetByCodePoints() {#offsetByCodePoints}

`String` 的 **`offsetByCodePoints(int, int)`** 方法从给定下标出发，向前（或向后）走若干个**码点**，返回走完之后的下标。

```java
public int offsetByCodePoints(int index, int codePointOffset)
```

**参数**

<dl class="api-list">
<dt><code>index</code></dt>
<dd>起点下标，合法范围 <code>0</code> 到 <code>length()</code>（注意可以等于 <code>length()</code>）。</dd>
<dt><code>codePointOffset</code></dt>
<dd>要走过的码点数。正数向后、负数向前、<code>0</code> 原地不动。</dd>
</dl>

**返回值**

走完 `codePointOffset` 个码点后的下标，范围 `0` 到 `length()`。`index` 越界，或走的过程中跑出字符串两端，抛 `IndexOutOfBoundsException`。

这是"码点坐标"和"代码单元下标"之间的换算器：用来给 `charAt`、`substring` 这类按代码单元索引的方法算参数。跨越代理对时它一次跳过两个代码单元，所以结果不是简单的 `index + codePointOffset`。

以 `"a😀b"`（`length()` 是 4，码点是 3）为例：从下标 0 走 1 个码点得到 `1`（`'a'` 之后），走 2 个码点得到 `3`（emoji 之后，跳过了两个代码单元），走 3 个码点得到 `4`（末尾）。

两点容易翻车：

- **它可以返回 `length()`**，因为这个方法是给"下一个字符的起点"用的，末尾是合法位置；但拿这个结果去调 `charAt` 就会抛异常，需要改用 `codePointAt` 或先判断。
- **走过头不"夹到边界"，而是抛异常**。`"a😀".offsetByCodePoints(0, 3)` 抛 `IndexOutOfBoundsException`，负方向同理。

按字符安全截取就是先换算再 `substring`：`s.substring(s.offsetByCodePoints(0, 1), s.offsetByCodePoints(0, 3))`。码点总数先用 {{Jref java.lang.String#codePointCount}} 算出来，可以避免越界。

**示例**

**纯 ASCII：等价于下标加减**

<!-- doctest java/lang/String/CharAccess.java#offset-basic -->
```java
String plain = "abc";
System.out.println("plain.offsetByCodePoints(0, 2)  -> " + plain.offsetByCodePoints(0, 2));
// => plain.offsetByCodePoints(0, 2)  -> 2
System.out.println("plain.offsetByCodePoints(0, 3)  -> " + plain.offsetByCodePoints(0, 3) + "（等于 length()）");
// => plain.offsetByCodePoints(0, 3)  -> 3（等于 length()）
System.out.println("plain.offsetByCodePoints(2, -1) -> " + plain.offsetByCodePoints(2, -1));
// => plain.offsetByCodePoints(2, -1) -> 1
System.out.println("plain.offsetByCodePoints(0, 0)  -> " + plain.offsetByCodePoints(0, 0));
// => plain.offsetByCodePoints(0, 0)  -> 0
```
<!-- /doctest -->

**跨越代理对时一次跳两个代码单元**

<!-- doctest java/lang/String/CharAccess.java#offset-surrogate -->
```java
String s2 = "a\uD83D\uDE00b";
System.out.println("s = " + s2 + "，length() -> " + s2.length() + "，codePointCount -> " + s2.codePointCount(0, s2.length()));
// => s = a😀b，length() -> 4，codePointCount -> 3
System.out.println("offsetByCodePoints(0, 1) -> " + s2.offsetByCodePoints(0, 1) + "（'a' 之后）");
// => offsetByCodePoints(0, 1) -> 1（'a' 之后）
System.out.println("offsetByCodePoints(0, 2) -> " + s2.offsetByCodePoints(0, 2) + "（emoji 之后，整个代理对跳过去了）");
// => offsetByCodePoints(0, 2) -> 3（emoji 之后，整个代理对跳过去了）
System.out.println("offsetByCodePoints(0, 3) -> " + s2.offsetByCodePoints(0, 3) + "（末尾）");
// => offsetByCodePoints(0, 3) -> 4（末尾）
System.out.println("charAt(offsetByCodePoints(0, 2)) -> " + s2.charAt(s2.offsetByCodePoints(0, 2)));
// => charAt(offsetByCodePoints(0, 2)) -> b
```
<!-- /doctest -->

**越界抛 IndexOutOfBoundsException**

<!-- doctest java/lang/String/CharAccess.java#offset-oob -->
```java
String tail = "a\uD83D\uDE00";
try {
    tail.offsetByCodePoints(0, 3);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("offsetByCodePoints(0, 3)  -> " + ex.getClass().getName());
// => offsetByCodePoints(0, 3)  -> java.lang.IndexOutOfBoundsException
}
try {
    tail.offsetByCodePoints(0, -1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("offsetByCodePoints(0, -1) -> " + ex.getClass().getName());
// => offsetByCodePoints(0, -1) -> java.lang.IndexOutOfBoundsException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#codePointCount}} —— 先知道有几个码点，才好定偏移量
- {{Jref java.lang.String#codePointAt}} —— 拿到偏移结果后按码点取字符
- {{Jref java.lang.String#substring-int-int}} —— 用算出来的下标安全截取
- {{Jref java.lang.String#length}} —— 代码单元总数，也就是下标上限

### regionMatches() {#regionMatches}

`String` 的 **`regionMatches()`** 方法比较**本字符串的一段**与**另一个字符串的一段**是否逐字符相同，共有两个重载：区分大小写的四参版本，和多一个 `ignoreCase` 开关的五参版本。

```java
public boolean regionMatches(int toffset, String other, int ooffset, int len)
public boolean regionMatches(boolean ignoreCase, int toffset, String other, int ooffset, int len)
```

**返回值**：`boolean`：两段区间逐字符相同返回 `true`。`len` 小于等于 `0` 时是**空区间，直接返回 `true`**（不抛异常）；区间越界返回 `false`；`other` 为 `null` 抛 `NullPointerException`。

语义：比较 `this` 从 `toffset` 开始的 `len` 个字符，与 `other` 从 `ooffset` 开始的 `len` 个字符，两个区间都左闭右开。`toffset` 与 `ooffset` 指的是**各自字符串**里的下标，互不相干——本字符串取一段、参数字符串取另一段，两个起点可以完全不同，`len` 是**长度**而不是结束下标。

两个重载共有的行为：

- **越界不抛异常，只返回 `false`**。触发条件有四种：`toffset < 0`、`ooffset < 0`、`toffset + len > length()`、`ooffset + len > other.length()`。与 `substring` / `charAt` 一越界就抛 `IndexOutOfBoundsException` 不同，这里把「区间不合法」当成「不相等」处理，适合防御式地扫描输入（JDK 8 实测结论）。
- `len == 0` 是例外——空区间永远相等，返回 `true`。
- `other` 传 `null` 抛 `NullPointerException`，这是唯一的异常来源。
- 比较单位是 UTF-16 `char`：`len` 按 `char` 计，区间若把代理对切成两半，比的就是半个字符。
- `len` 传负数属于无效输入，JDK 8 实测返回 `true`（逐字符的循环一次也不执行），不要依赖这个行为。

与相近方法的关系：{{Jref java.lang.String#startsWith-String-int}} 相当于 `regionMatches(toffset, prefix, 0, prefix.length())`；需要拿到那段内容再比较时用 `substring` 后 `equals`，代价是新建对象。

**String.regionMatches(int, String, int, int)**

<span id="regionMatches-int-String-int-int"></span>

```java
public boolean regionMatches(int toffset, String other, int ooffset, int len)
```

区分大小写的版本。要区分大小写就写它，别写成 `regionMatches(false, ...)`——选哪个重载是表达意图的问题，不是性能问题。

<!-- doctest java/lang/String/Compare.java#rm-basic -->
```java
String s = "Hello, World";
System.out.println("s.regionMatches(7, \"World\", 0, 5) -> " + s.regionMatches(7, "World", 0, 5));
// => s.regionMatches(7, "World", 0, 5) -> true
System.out.println("s.regionMatches(0, \"hello\", 0, 5) -> " + s.regionMatches(0, "hello", 0, 5));
// => s.regionMatches(0, "hello", 0, 5) -> false
System.out.println("s.regionMatches(1, \"ello!\", 0, 4) -> " + s.regionMatches(1, "ello!", 0, 4));
// => s.regionMatches(1, "ello!", 0, 4) -> true
```
<!-- /doctest -->

越界返回 `false` 而不抛异常，见上面的通用规则。

<!-- doctest java/lang/String/Compare.java#rm-range -->
```java
System.out.println("\"Hello\".regionMatches(0, \"Hello\", 0, 10) -> " + "Hello".regionMatches(0, "Hello", 0, 10));
// => "Hello".regionMatches(0, "Hello", 0, 10) -> false
System.out.println("\"Hello\".regionMatches(0, \"Hi\", 0, 5) -> " + "Hello".regionMatches(0, "Hi", 0, 5));
// => "Hello".regionMatches(0, "Hi", 0, 5) -> false
System.out.println("\"Hello\".regionMatches(0, \"Hello\", 0, 5) -> " + "Hello".regionMatches(0, "Hello", 0, 5));
// => "Hello".regionMatches(0, "Hello", 0, 5) -> true
System.out.println("\"Hello\".regionMatches(0, \"Hello\", 0, 0) -> " + "Hello".regionMatches(0, "Hello", 0, 0));
// => "Hello".regionMatches(0, "Hello", 0, 0) -> true
System.out.println("\"Hello\".regionMatches(-1, \"Hello\", 0, 2) -> " + "Hello".regionMatches(-1, "Hello", 0, 2));
// => "Hello".regionMatches(-1, "Hello", 0, 2) -> false
```
<!-- /doctest -->

<!-- doctest java/lang/String/Compare.java#rm-vs-substring -->
```java
String s2 = "Hello, World";
System.out.println("s.regionMatches(0, \"Hello\", 0, 5) -> " + s2.regionMatches(0, "Hello", 0, 5));
// => s.regionMatches(0, "Hello", 0, 5) -> true
System.out.println("s.startsWith(\"Hello\") -> " + s2.startsWith("Hello"));
// => s.startsWith("Hello") -> true
System.out.println("s.regionMatches(7, \"World\", 0, 5) -> " + s2.regionMatches(7, "World", 0, 5));
// => s.regionMatches(7, "World", 0, 5) -> true
System.out.println("s.substring(7).equals(\"World\") -> " + s2.substring(7).equals("World"));
// => s.substring(7).equals("World") -> true
```
<!-- /doctest -->

**String.regionMatches(boolean, int, String, int, int)**

<span id="regionMatches-boolean-int-String-int-int"></span>

```java
public boolean regionMatches(boolean ignoreCase, int toffset, String other, int ooffset, int len)
```

比四参版本多一个 `ignoreCase` 开关，其余语义完全相同：传 `false` 时与四参版本行为一致。

`ignoreCase` 为 `true` 时逐个字符折叠大小写再比较：每个字符先按 `Character.toUpperCase` 比一次，仍不等再按 `Character.toLowerCase` 比一次——与 {{Jref java.lang.String#equalsIgnoreCase}} 同一套折叠规则。这套规则**不读默认 `Locale`**，所以土耳其语环境下 `"I".regionMatches(true, 0, "i", 0, 1)` 也是 `true`，而 `toLowerCase().equals()` 在那里是 `false`。

范围判断、`len == 0`、`null` 抛 NPE 的行为都与四参版本一致，见通用规则。

<!-- doctest java/lang/String/Compare.java#rmi-basic -->
```java
String s3 = "Hello, World";
System.out.println("(true, 0, \"hello\", 0, 5) -> " + s3.regionMatches(true, 0, "hello", 0, 5));
// => (true, 0, "hello", 0, 5) -> true
System.out.println("(0, \"hello\", 0, 5) -> " + s3.regionMatches(0, "hello", 0, 5));
// => (0, "hello", 0, 5) -> false
System.out.println("(true, 7, \"WORLD\", 0, 5) -> " + s3.regionMatches(true, 7, "WORLD", 0, 5));
// => (true, 7, "WORLD", 0, 5) -> true
System.out.println("(true, 7, \"WORLD\", 0, 4) -> " + s3.regionMatches(true, 7, "WORLD", 0, 4));
// => (true, 7, "WORLD", 0, 4) -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/Compare.java#rmi-range -->
```java
System.out.println("\"Hello\".regionMatches(true, 0, \"Hello\", 0, 10) -> " + "Hello".regionMatches(true, 0, "Hello", 0, 10));
// => "Hello".regionMatches(true, 0, "Hello", 0, 10) -> false
System.out.println("\"Hello\".regionMatches(true, 4, \"Hello\", 0, 5) -> " + "Hello".regionMatches(true, 4, "Hello", 0, 5));
// => "Hello".regionMatches(true, 4, "Hello", 0, 5) -> false
System.out.println("\"Hello\".regionMatches(true, 0, \"Hello\", 0, 0) -> " + "Hello".regionMatches(true, 0, "Hello", 0, 0));
// => "Hello".regionMatches(true, 0, "Hello", 0, 0) -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/Compare.java#rmi-turkish -->
```java
Locale tr3 = new Locale("tr");
System.out.println("\"I\".regionMatches(true, 0, \"i\", 0, 1) -> " + "I".regionMatches(true, 0, "i", 0, 1));
// => "I".regionMatches(true, 0, "i", 0, 1) -> true
System.out.println("土耳其语 \"I\".toLowerCase(tr3) 的码点 -> U+" + Integer.toHexString("I".toLowerCase(tr3).charAt(0)));
// => 土耳其语 "I".toLowerCase(tr3) 的码点 -> U+131
System.out.println("\"I\".toLowerCase(tr3).equals(\"i\".toLowerCase(tr3)) -> " + "I".toLowerCase(tr3).equals("i".toLowerCase(tr3)));
// => "I".toLowerCase(tr3).equals("i".toLowerCase(tr3)) -> false
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#equalsIgnoreCase}} —— 整串忽略大小写比较，同一套折叠规则
- {{Jref java.lang.String#startsWith-String-int}} —— 从某个下标起判断前缀，相当于区间比较的特例
- {{Jref java.lang.String#toLowerCase-Locale}} —— 依赖区域设置的大小写转换，与折叠规则的差别

### repeat() {#repeat}

`String` 的 **`repeat(int)`** 方法把本字符串重复 `count` 次，拼成一个新字符串返回。

```java
public String repeat(int count)
```

**参数**

<dl class="api-list">
<dt><code>count</code></dt>
<dd>重复次数，必须大于等于 <code>0</code>。传负数抛 <code>IllegalArgumentException</code>。</dd>
</dl>

**返回值**

重复 `count` 次的新字符串，长度是 `length() * count`。`count == 0` 返回 `""`；本字符串本来就是空串时，任何 `count` 都返回 `""`。

Java 11 起才有这个方法，Java 8 里没有它；那时一般写 `String.join("", Collections.nCopies(n, s))` 或用 `StringBuilder` 循环追加，效果一样。

三个边界：

- **`count == 0` 返回 `""`**，不是返回原串。`"".repeat(5)` 也是 `""`，因为长度 0 乘任何数都是 0。
- **`count < 0` 抛 `IllegalArgumentException`**，消息形如 `count is negative: -1`。这是运行期检查，编译期看不出来。
- **长度溢出抛 `OutOfMemoryError`**：`length() * count` 超过 `Integer.MAX_VALUE`，或申请到的数组撑爆内存时抛。注意它是 `Error` 不是 `Exception`，`catch (Exception e)` 接不住。

字符串不可变，原字符串不受影响。实测 `count == 1` 时返回的就是原对象——这是实现细节，别把它写成依赖。

相邻方法对照：{{Jref java.lang.String#concat}} 只追加一次；{{Jref java.lang.String#join-CharSequence-CharSequence}} 是把多个元素用分隔符连起来；做定宽填充时 `" ".repeat(n)` 比手写循环清楚。

**示例**

**基本用法、count=0、空串**

<!-- doctest java/lang/String/NewTextApi.java#repeat-basic -->
```java
System.out.println("\"ab\".repeat(3) -> " + "ab".repeat(3));
// => "ab".repeat(3) -> ababab
System.out.println("\"ab\".repeat(0) -> [" + "ab".repeat(0) + "] 长度 " + "ab".repeat(0).length());
// => "ab".repeat(0) -> [] 长度 0
System.out.println("\"\".repeat(5)   -> [" + "".repeat(5) + "] 长度 " + "".repeat(5).length());
// => "".repeat(5)   -> [] 长度 0
System.out.println("\"ab\".repeat(1) -> " + "ab".repeat(1));
// => "ab".repeat(1) -> ab
System.out.println("repeat(2) 的 length -> " + "ab".repeat(2).length());
// => repeat(2) 的 length -> 4
```
<!-- /doctest -->

**负数抛 IllegalArgumentException**

<!-- doctest java/lang/String/NewTextApi.java#repeat-negative -->
```java
String boom;
try {
    boom = "ab".repeat(-1);
} catch (IllegalArgumentException e) {
    boom = e.getClass().getSimpleName() + ": " + e.getMessage();
}
System.out.println("repeat(-1) -> " + boom);
// => repeat(-1) -> IllegalArgumentException: count is negative: -1
System.out.println("只有 0 才是空串 -> [" + "ab".repeat(0) + "]");
// => 只有 0 才是空串 -> []
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#concat}} —— 只拼一次
- {{Jref java.lang.String#join-CharSequence-CharSequence}} —— 多个元素用分隔符连接
- {{Jref java.lang.String#formatted}} —— 同为后期加入的便利方法

### replace() {#replace}

`String.replace()` 有两个重载，都做**全量、字面**替换：把字符串里所有出现的待替换内容换成新内容，返回替换后的字符串。`char` 版本换单个字符、长度不变，`CharSequence` 版本换任意长度的子串、长度可以变。两个都不是正则。

```java
// 单字符：长度不变（JDK 1.0）
public String replace(char oldChar, char newChar)

// 子串：长度可变，可删可增（JDK 1.5）
public String replace(CharSequence target, CharSequence replacement)
```

**返回值**：替换后的字符串。**没有可替换内容时返回原对象本身**（`==` 为 `true`），否则必是新对象。

**参数按字面量解释**

这是 `replace` 和 `replaceAll` / `replaceFirst` 唯一的分界线：

| 方法 | 待替换的内容 | 替换成的文本 | 换几次 |
|---|---|---|---|
| `replace(char, char)` | 单个字符 | 单个字符 | 全部 |
| `replace(CharSequence, CharSequence)` | 字面子串 | 字面文本 | 全部 |
| {{Jref java.lang.String#replaceAll}} | 正则表达式 | 支持 `$1` 组引用 | 全部 |
| {{Jref java.lang.String#replaceFirst}} | 正则表达式 | 支持 `$1` 组引用 | 第一个 |

所以 `"v1.2.3".replace('.', '-')` 得到 `v1-2-3`；同样的正则写法 `replaceAll(".", "-")` 得到 `-----`，因为 `.` 在正则里匹配任意字符。这类需求优先用 `replace`：不会踩元字符，也不用付出编译正则的代价。

**`\` 和 `$` 都没有特殊含义**

最容易踩的是从正则写法里搬过来的双反斜杠：`replace("\\.", "-")` 在字面量语义下找的是「反斜杠 + 句号」两个字符，通常一个都换不掉。要换句号直接写 `replace(".", "-")`。

替换文本里的 `$1`、`\` 同样原样写入结果，不会被当成组引用，也不会报 `Illegal group reference`。下面两组对照可以逐条看输出：

<!-- doctest java/lang/String/SliceReplace.java#replace-seq-literal -->
```java
String path = "a.b.c";
System.out.println("path.replace(\".\", \"-\")      -> " + path.replace(".", "-"));
// => path.replace(".", "-")      -> a-b-c
System.out.println("path.replace(\"\\\\.\", \"-\")    -> " + path.replace("\\.", "-"));
// => path.replace("\\.", "-")    -> a.b.c
System.out.println("path.replaceAll(\"\\\\.\", \"-\") -> " + path.replaceAll("\\.", "-"));
// => path.replaceAll("\\.", "-") -> a-b-c
System.out.println("\"a+b\".replace(\"+\", \"-\")    -> " + "a+b".replace("+", "-"));
// => "a+b".replace("+", "-")    -> a-b
```
<!-- /doctest -->

<!-- doctest java/lang/String/SliceReplace.java#replace-seq-dollar -->
```java
System.out.println("\"a.b\".replace(\".\", \"$\")    -> " + "a.b".replace(".", "$"));
// => "a.b".replace(".", "$")    -> a$b
System.out.println("\"a1b\".replace(\"1\", \"$1\")   -> " + "a1b".replace("1", "$1"));
// => "a1b".replace("1", "$1")   -> a$1b
System.out.println("\"a.b\".replace(\".\", \"\\\\\")   -> [" + "a.b".replace(".", "\\") + "]");
// => "a.b".replace(".", "\\")   -> [a\b]
System.out.println("\"a1b\".replaceAll(\"(1)\", \"[$1]\") -> " + "a1b".replaceAll("(1)", "[$1]"));
// => "a1b".replaceAll("(1)", "[$1]") -> a[1]b
```
<!-- /doctest -->

**替换不递归、匹配不重叠**

从左到右扫一遍，替换进去的内容不再参与本轮的匹配：`"aaa".replace("aa", "b")` 得到 `"ba"`，而不是 `"bb"` 或 `"baa"`。两个重载和 `replaceAll` 都是这个规则。

**没有匹配时不复制**

一次也没匹配上时，两个重载都返回 `this`，不新建对象。但别用 `==` 判断有没有替换成功：`char` 版本在 `oldChar == newChar` 时同样返回 `this`。

#### 逐重载说明

**String.replace(char oldChar, char newChar)**

<span id="replace-char-char"></span>

```java
public String replace(char oldChar, char newChar)
```

一轮扫描：遇到 `oldChar` 就写 `newChar`，否则原样复制。长度不变，所以它只能表达「改成什么」，不能删、也不能加长（想删用字符串版传空串）。区分大小写。参数是原始类型，没有 `null` 问题。

`char` 是按 UTF-16 码元匹配的：emoji、生僻字占两个码元，只替换其中一半会留下孤立的代理码元。

<!-- doctest java/lang/String/SliceReplace.java#replace-char-basic -->
```java
String banana = "banana";
System.out.println("banana.replace('a', 'o')       -> " + banana.replace('a', 'o'));
// => banana.replace('a', 'o')       -> bonono
System.out.println("banana.replace(\"a\", \"o\")       -> " + banana.replace("a", "o"));
// => banana.replace("a", "o")       -> bonono
System.out.println("\"v1.2.3\".replace('.', '-')   -> " + "v1.2.3".replace('.', '-'));
// => "v1.2.3".replace('.', '-')   -> v1-2-3
System.out.println("banana                         -> " + banana);
// => banana                         -> banana
```
<!-- /doctest -->

<!-- doctest java/lang/String/SliceReplace.java#replace-char-same -->
```java
String h = "hello";
System.out.println("h.replace('x', 'y') == h -> " + (h.replace('x', 'y') == h));
// => h.replace('x', 'y') == h -> true
System.out.println("h.replace('l', 'l') == h -> " + (h.replace('l', 'l') == h));
// => h.replace('l', 'l') == h -> true
System.out.println("\"Hello\".replace('h', 'H') -> " + "Hello".replace('h', 'H') + "（区分大小写）");
// => "Hello".replace('h', 'H') -> Hello（区分大小写）
System.out.println("\"a+b\".replace('+', '-')   -> " + "a+b".replace('+', '-'));
// => "a+b".replace('+', '-')   -> a-b
```
<!-- /doctest -->

<!-- doctest java/lang/String/SliceReplace.java#replace-char-surrogate -->
```java
String smile = "A\uD83D\uDE00B";
String half = smile.replace('\uD83D', 'X');
System.out.println("smile.length() -> " + smile.length() + "（emoji 占两个 char）");
// => smile.length() -> 4（emoji 占两个 char）
System.out.println("换掉高位 \\uD83D 之后，length() -> " + half.length() + "，第 2 个码元 -> " + half.charAt(1));
// => 换掉高位 \uD83D 之后，length() -> 4，第 2 个码元 -> X
System.out.println("另一半成了孤立码元 -> " + (int) half.charAt(2));
// => 另一半成了孤立码元 -> 56832
System.out.println("整段删掉要改用字符串版 -> [" + smile.replace("\uD83D\uDE00", "") + "]");
// => 整段删掉要改用字符串版 -> [AB]
```
<!-- /doctest -->

**String.replace(CharSequence target, CharSequence replacement)**

<span id="replace-CharSequence-CharSequence"></span>

```java
public String replace(CharSequence target, CharSequence replacement)
```

按子串替换，长度自由：`replacement` 可以更长、更短，传空串就是删除。三条边界要记住：

- `target` 传空串时，每个字符位置都插入 `replacement`，两端也插：`"abc".replace("", "-")` 得到 `-a-b-c-`。
- `target` 或 `replacement` 为 `null` 抛 `NullPointerException`。
- `target` 与 `replacement` 内容相同不算「无匹配」，仍会生成新对象（与单字符版不同）。

Java 8 的实现是 `Pattern.compile(target, Pattern.LITERAL)` 加 `Matcher.quoteReplacement`：语义是字面量，但仍然过了一次正则引擎，比单字符版慢。热路径上反复替换同一个子串时，自己用 `indexOf` 加 `StringBuilder` 扫更划算。

<!-- doctest java/lang/String/SliceReplace.java#replace-seq-empty -->
```java
System.out.println("\"abc\".replace(\"\", \"-\")  -> " + "abc".replace("", "-"));
// => "abc".replace("", "-")  -> -a-b-c-
System.out.println("\"aaa\".replace(\"aa\", \"b\") -> " + "aaa".replace("aa", "b"));
// => "aaa".replace("aa", "b") -> ba
String nomatch = new String("hello");
System.out.println("无匹配时返回同一对象 -> " + (nomatch.replace("zz", "y") == nomatch));
// => 无匹配时返回同一对象 -> true
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#replaceAll}} —— 按正则替换全部匹配
- {{Jref java.lang.String#replaceFirst}} —— 按正则只替换第一个匹配
- {{Jref java.lang.String#contains}} —— 只判断有没有目标子串，不做替换

### replaceAll() {#replaceAll}

`String` 的 **`replaceAll(String regex, String replacement)`** 方法把所有匹配**正则表达式** `regex` 的子串替换成 `replacement`，返回结果。两个参数都是正则语义：第一个按正则解释，第二个里的 `$1` 是组引用。

```java
public String replaceAll(String regex, String replacement)
```

**参数**

<dl class="api-list">
<dt><code>regex</code></dt>
<dd>正则表达式。不能为 <code>null</code>；语法错误抛 <code>PatternSyntaxException</code>。</dd>
<dt><code>replacement</code></dt>
<dd>替换文本，<b>也是正则语义</b>：<code>$1</code> 引用第 1 个捕获组，<code>\</code> 转义下一个字符。不能为 <code>null</code>。</dd>
</dl>

**返回值**

替换后的字符串。没有任何匹配时返回**原对象本身**。正则语法错误抛 `PatternSyntaxException`；替换串里的组引用非法时抛 `IllegalArgumentException` 或 `IndexOutOfBoundsException`。

**第一个坑是双反斜杠。** Java 字符串字面量里的 `\\` 是一个反斜杠，而正则里要写 `\.` 才能表示"字面的句号"。两层转义叠起来：源码里的 `"\\."` 是运行时的正则 `\.`（字面的句号），源码里的 `"\\\\"` 是运行时的正则 `\\`（字面的反斜杠）。

所以 `"a.b.c".replaceAll(".", "-")` 得到 `-----`——`.` 匹配任意字符，每个字符都被换掉；`"a.b.c".replaceAll("\\.", "-")` 才是 `a-b-c`。懒得数反斜杠时用 `Pattern.quote(s)`，它把任意字符串包成字面量正则，例如 `replaceAll(Pattern.quote("."), "-")`。只想做字面量替换，直接用 {{Jref java.lang.String#replace-CharSequence-CharSequence}}，压根不用管转义。

**第二个坑是替换串里的 `$` 和 `\`。** 它们不是普通字符：`$1` 取第 1 个组，`\` 让下一个字符失去特殊含义。

- `$` 后面没跟合法组号 → `IllegalArgumentException: Illegal group reference`
- 组号超出范围（正则里只有 1 个组，却写 `$2`）→ `IndexOutOfBoundsException: No group 2`
- `\1` 不是"第 1 组"，它表示转义字符 `1`，结果就是字面的 `1`
- 想输出字面的 `$` 或 `\`，写 `\$`、`\\`，或用 `Matcher.quoteReplacement(s)`

**性能。** 每次调用都会 `Pattern.compile(regex)` 再匹配一次，Java 8 里没有任何缓存。循环里对同一模式反复替换时，先在循环外 `Pattern.compile` 一次、再用 `matcher(...).replaceAll(...)`，能省掉重复编译。（`String.split`、`String.matches` 也是同样情况。）

**空匹配**的行为要留意：`x*` 能匹配空串，`"abc".replaceAll("x*", "-")` 得到 `-a-b-c-`，每个字符位置（含两端）各插一个。想在每行开头加前缀，用 `replaceAll("(?m)^", "> ")` 这类零宽匹配正是它的用途。

**示例**

**正则元字符与双反斜杠**

<!-- doctest java/lang/String/SliceReplace.java#replace-all-escape -->
```java
String dot = "a.b.c";
System.out.println("dot.replaceAll(\".\", \"-\")   -> " + dot.replaceAll(".", "-"));
// => dot.replaceAll(".", "-")   -> -----
System.out.println("dot.replaceAll(\"\\\\.\", \"-\") -> " + dot.replaceAll("\\.", "-"));
// => dot.replaceAll("\\.", "-") -> a-b-c
System.out.println("\"a1b22c\".replaceAll(\"\\\\d+\", \"#\") -> " + "a1b22c".replaceAll("\\d+", "#"));
// => "a1b22c".replaceAll("\\d+", "#") -> a#b#c
```
<!-- /doctest -->

**捕获组与 `$` / `\`**

<!-- doctest java/lang/String/SliceReplace.java#replace-all-groups -->
```java
String date = "2024-05-06";
System.out.println("$3/$2/$1 -> " + date.replaceAll("(\\d{4})-(\\d{2})-(\\d{2})", "$3/$2/$1"));
// => $3/$2/$1 -> 06/05/2024
System.out.println("\\1      -> [" + date.replaceAll("(\\d{4})-(\\d{2})-(\\d{2})", "\\1") + "]");
// => \1      -> [1]
System.out.println("\"a1b\".replaceAll(\"\\\\d\", \"\\\\$\") -> [" + "a1b".replaceAll("\\d", "\\$") + "]");
// => "a1b".replaceAll("\\d", "\\$") -> [a$b]
```
<!-- /doctest -->

**空匹配与两类异常**

<!-- doctest java/lang/String/SliceReplace.java#replace-all-empty -->
```java
System.out.println("\"abc\".replaceAll(\"x*\", \"-\")   -> " + "abc".replaceAll("x*", "-"));
// => "abc".replaceAll("x*", "-")   -> -a-b-c-
System.out.println("\"a  b\".replaceAll(\"\\\\s+\", \"_\") -> " + "a  b".replaceAll("\\s+", "_"));
// => "a  b".replaceAll("\\s+", "_") -> a_b
try {
    "a(b".replaceAll("(", "x");
} catch (PatternSyntaxException e) {
    System.out.println("坏正则 \"(\" -> " + e.getClass().getSimpleName());
// => 坏正则 "(" -> PatternSyntaxException
}
try {
    "abc".replaceAll("b", "$");
} catch (IllegalArgumentException e) {
    System.out.println("替换串 \"$\" -> " + e.getMessage());
// => 替换串 "$" -> Illegal group reference: group index is missing
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#replaceFirst}} —— 只替换第一个匹配
- {{Jref java.lang.String#replace-CharSequence-CharSequence}} —— 字面量替换，不需要转义
- {{Jref java.lang.String#matches}} —— 只判断整串是否匹配，不替换
- {{Jref java.lang.String#split-String}} —— 按正则拆分

### replaceFirst() {#replaceFirst}

`String` 的 **`replaceFirst(String regex, String replacement)`** 方法只替换**第一个**匹配正则 `regex` 的子串，其余保持原样。参数语义与 {{Jref java.lang.String#replaceAll}} 完全相同，区别只在次数。

```java
public String replaceFirst(String regex, String replacement)
```

**参数**

<dl class="api-list">
<dt><code>regex</code></dt>
<dd>正则表达式。不能为 <code>null</code>；语法错误抛 <code>PatternSyntaxException</code>。</dd>
<dt><code>replacement</code></dt>
<dd>替换文本，同样是正则语义：<code>$1</code> 是组引用，<code>\</code> 转义下一个字符。</dd>
</dl>

**返回值**

替换掉第一处匹配后的字符串。没有匹配时返回**原对象本身**；引用不存在的捕获组抛 `IndexOutOfBoundsException`；替换串里孤立的 `$` 抛 `IllegalArgumentException`。

"第一个"是按匹配的**起始位置**算的，不是按最长/最短。匹配从左往右扫，碰到的第一个成功匹配就替换，然后把剩余部分原样拼上去——后面的匹配即使存在也不会被处理。

判断该用哪个方法：

| 需求 | 用 |
|---|---|
| 只换第一处 | `replaceFirst` |
| 换全部 | `replaceAll` |
| 换字面量、不关心次数 | {{Jref java.lang.String#replace-CharSequence-CharSequence}}（全部替换） |

正则的坑在这页同样存在：`"a.b.c".replaceFirst(".", "-")` 会把**第一个字符**换成 `-`（`.` 匹配任意字符），得到 `-.b.c`；要换第一个句号得写 `"\\."`。替换串里的 `$` 依然是组引用，写 `"$"` 单独一个字符会报 `Illegal group reference`。

`^` 这类零宽位置在 `replaceFirst` 下很实用：`"hello".replaceFirst("^", "#")` 只是加前缀。而空匹配的正则（如 `x*`）在 `replaceFirst` 里只会命中一次，`"abc".replaceFirst("x*", "-")` 得到 `-abc`，这点和 `replaceAll` 的 `-a-b-c-` 正好构成对照。

和 `replaceAll` 一样，这个方法每次调用都重新编译正则，没有缓存。

**示例**

**只替换第一处**

<!-- doctest java/lang/String/SliceReplace.java#replace-first-basic -->
```java
System.out.println("\"a1b2c3\".replaceFirst(\"\\\\d\", \"#\") -> " + "a1b2c3".replaceFirst("\\d", "#"));
// => "a1b2c3".replaceFirst("\\d", "#") -> a#b2c3
System.out.println("\"aaa\".replaceFirst(\"a\", \"b\") -> " + "aaa".replaceFirst("a", "b"));
// => "aaa".replaceFirst("a", "b") -> baa
System.out.println("\"a.b.c\".replaceFirst(\"\\\\.\", \"-\") -> " + "a.b.c".replaceFirst("\\.", "-"));
// => "a.b.c".replaceFirst("\\.", "-") -> a-b.c
System.out.println("同参数 replaceAll -> " + "a.b.c".replaceAll("\\.", "-"));
// => 同参数 replaceAll -> a-b-c
```
<!-- /doctest -->

**零宽匹配、空匹配与组引用越界**

<!-- doctest java/lang/String/SliceReplace.java#replace-first-empty -->
```java
System.out.println("插入开头 -> [" + "hello".replaceFirst("^", "#") + "]");
// => 插入开头 -> [#hello]
System.out.println("空匹配 replaceFirst -> [" + "abc".replaceFirst("x*", "-") + "]");
// => 空匹配 replaceFirst -> [-abc]
System.out.println("空匹配 replaceAll   -> [" + "abc".replaceAll("x*", "-") + "]");
// => 空匹配 replaceAll   -> [-a-b-c-]
try {
    "abc".replaceFirst("(a)", "$2");
} catch (IndexOutOfBoundsException e) {
    System.out.println("引用不存在的组 -> " + e.getClass().getSimpleName());
// => 引用不存在的组 -> IndexOutOfBoundsException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#replaceAll}} —— 替换全部匹配
- {{Jref java.lang.String#replace-CharSequence-CharSequence}} —— 字面量替换，不需要转义
- {{Jref java.lang.String#matches}} —— 只做整串匹配判断

### resolveConstantDesc() {#resolveConstantDesc}

`String` 的 **`resolveConstantDesc(MethodHandles.Lookup lookup)`** 把本实例解析成常量描述符对应的值，返回的就是字符串本身。

```java
public String resolveConstantDesc(MethodHandles.Lookup lookup)
```

**参数**

<dl class="api-list">
<dt><code>lookup</code></dt>
<dd>查找上下文。解析字段、方法句柄这类需要解析符号引用的常量时才用得上；<code>String</code> 的实现里根本没用它，传 <code>null</code> 也能正常返回。</dd>
</dl>

**返回值**

接收者本身，同一个对象引用，不抛异常。

Java 12 起才有这个方法，Java 8 里没有它。

它是 `ConstantDesc` 接口的方法：给定查找上下文，把这个"常量描述"变成实际能用的值。`String` 不需要链接也不需要在类里查什么，`this` 已经是最终值，所以方法体等于 `return this`。

和 {{Jref java.lang.String#describeConstable}} 的关系是互逆的：`describeConstable()` 得到 `Optional<String>`（描述），再对里面的值调 `resolveConstantDesc(lookup)` 又能拿回同一个对象。对 `String` 来说这一来一回没有任何变换，纯粹是让 `String` 满足常量 API 的接口约定。

普通业务代码用不到它；需要它的地方是字节码工具、`invokedynamic` 引导方法、动态常量（condy）相关代码。

**示例**

**返回的就是自己，lookup 传 null 也一样**

<!-- doctest java/lang/String/NewTextApi.java#resolveConstantDesc-basic -->
```java
MethodHandles.Lookup lookup = MethodHandles.lookup();
String target = "abc";
String resolved = target.resolveConstantDesc(lookup);
System.out.println("resolveConstantDesc() -> " + resolved);
// => resolveConstantDesc() -> abc
System.out.println("就是它自己            -> " + (resolved == target));
// => 就是它自己            -> true
System.out.println("lookup 传 null 也行   -> " + (target.resolveConstantDesc(null) == target));
// => lookup 传 null 也行   -> true
System.out.println("实现了 ConstantDesc   -> " + (target instanceof java.lang.constant.ConstantDesc));
// => 实现了 ConstantDesc   -> true
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#describeConstable}} —— 反方向：拿到 `Optional` 形式的常量描述
- {{Jref java.lang.String#intern}} —— 与"常量语义"相关的字符串池

### split() {#split}

`String.split()` 有两个重载，都用**正则表达式**把字符串切成若干段，返回 `String[]`。`split(regex)` 等价于 `split(regex, 0)`：能切多少刀切多少刀，末尾的空串丢掉。带 `limit` 的版本额外控制两件事——最多切几刀、要不要保留尾部空串。

```java
public String[] split(String regex)

public String[] split(String regex, int limit)
```

**返回值**：`String[]`：匹配不上的部分依次入数组；`limit` 为 `0` 时丢弃尾部空串，只匹配到开头时返回空数组，对空字符串调用返回 `[""]`。

**参数是正则，不是字面量**

哪怕分隔符只有一个字符，也按正则解释。元字符必须转义，或者用 `Pattern.quote` 包一层：

- `split(",")`：正常切分。`,` 不是元字符。
- `split(".")`：得到**空数组**。`.` 匹配任意字符，整串被切光、尾部空串再被丢掉。正确写法是 `split("\\.")` 或 `split(Pattern.quote("."))`。
- `split("|")`：把字符串**按每个字符拆开**。`|` 表示「或」，两侧都是空串，每个位置都零宽匹配一次。正确写法是 `split("\\|")`。
- `split("\\")`：抛 `PatternSyntaxException`，正则里单独的 `\` 是残缺的转义。按反斜杠切要写 `split("\\\\")`，或用 `Pattern.quote("\\")`。

正则元字符一共这些：`. $ | ( ) [ ] { } ^ ? * + \`。其余单字符（逗号、短横、顿号）直接写就行。`regex` 为 `null` 抛 `NullPointerException`，正则语法错误抛 `PatternSyntaxException`。

JDK 8 的实现里，`regex` 是单个非元字符（或 `\` 加一个非字母数字字符）时走 `indexOf` 快速路径、不编译正则，其余情况才进正则引擎。

<!-- doctest java/lang/String/SliceReplace.java#split-traps -->
```java
System.out.println("\"a.b.c\".split(\".\") 长度 -> " + "a.b.c".split(".").length);
// => "a.b.c".split(".") 长度 -> 0
System.out.println("\"a.b.c\".split(\"\\\\.\") -> " + Arrays.toString("a.b.c".split("\\.")));
// => "a.b.c".split("\\.") -> [a, b, c]
System.out.println("\"a|b|c\".split(\"|\") -> " + Arrays.toString("a|b|c".split("|")));
// => "a|b|c".split("|") -> [a, |, b, |, c]
System.out.println("\"a|b|c\".split(\"\\\\|\") -> " + Arrays.toString("a|b|c".split("\\|")));
// => "a|b|c".split("\\|") -> [a, b, c]
System.out.println("Pattern.quote(\".\") -> " + Arrays.toString("a.b.c".split(Pattern.quote("."))));
// => Pattern.quote(".") -> [a, b, c]
```
<!-- /doctest -->

**limit 的三种取值**

| `limit` | 最多切几刀 | 尾部空串 | 典型用途 |
|---|---|---|---|
| `> 0` | `limit - 1` | 保留 | 只关心前几列，剩下的整体留在最后一列 |
| `= 0` | 不限 | **丢弃** | 默认行为，`split(regex)` 就是这种 |
| `< 0` | 不限 | 保留 | 列数必须严格对齐的 CSV、定长日志 |

用 `"a,b,,"` 对比三种取值：`limit` 为 0 得到 `["a", "b"]`（2 段），为 -1 得到 `["a", "b", "", ""]`（4 段），为 2 得到 `["a", "b,,"]`。

正数的关键细节：切到第 `limit - 1` 刀就停，**剩余部分（含没处理的分隔符）整体作为最后一个元素**。所以 `"a,b,c,d".split(",", 3)` 是 `["a", "b", "c,d"]`，不是 `["a", "b", "c"]`。`limit` 大于实际需要的段数时，刀数等同不限，但尾部空串照样保留——`"a,b,,".split(",", 9)` 是 4 段，而 `split(",")` 只有 2 段。

**空串与空元素的固定答案**

- `"".split(",")` 得到 `[""]`：长度 1，元素是空串，永远不会是长度 0 的数组。
- `",".split(",")` 得到长度 0 的数组：两段都是空串，尾部被丢掉后一个不剩。
- `",a,b".split(",")` 得到 `["", "a", "b"]`：**开头**的空串会保留，只有尾部的会被丢。

#### 逐重载说明

**String.split(String regex)**

<span id="split-String"></span>

```java
public String[] split(String regex)
```

等价于 `split(regex, 0)`。没有匹配时返回长度 1、元素是原串的数组；整串都被匹配掉时返回长度 0 的数组。

<!-- doctest java/lang/String/SliceReplace.java#split-basic -->
```java
String csv = "a,b,,";
System.out.println("csv.split(\",\") 长度 -> " + csv.split(",").length);
// => csv.split(",") 长度 -> 2
System.out.println("csv.split(\",\") 内容 -> " + Arrays.toString(csv.split(",")));
// => csv.split(",") 内容 -> [a, b]
System.out.println("\",a,b\".split(\",\") -> " + Arrays.toString(",a,b".split(",")));
// => ",a,b".split(",") -> [, a, b]
System.out.println("\"\".split(\",\") -> 长度 " + "".split(",").length + "，唯一元素是空串");
// => "".split(",") -> 长度 1，唯一元素是空串
```
<!-- /doctest -->

**String.split(String regex, int limit)**

<span id="split-String-int"></span>

```java
public String[] split(String regex, int limit)
```

与上一个的差别只在 `limit`，正则语义完全一样——`limit` 不会把参数变成字面量。`limit == 1` 时一刀不切，返回只含原串的单元素数组。

<!-- doctest java/lang/String/SliceReplace.java#split-limit-positive -->
```java
String s2 = "a,b,c,d";
System.out.println("limit 1 -> " + Arrays.toString(s2.split(",", 1)));
// => limit 1 -> [a,b,c,d]
System.out.println("limit 2 -> " + Arrays.toString(s2.split(",", 2)));
// => limit 2 -> [a, b,c,d]
System.out.println("limit 3 -> " + Arrays.toString(s2.split(",", 3)));
// => limit 3 -> [a, b, c,d]
System.out.println("limit 9 -> " + Arrays.toString(s2.split(",", 9)));
// => limit 9 -> [a, b, c, d]
```
<!-- /doctest -->

<!-- doctest java/lang/String/SliceReplace.java#split-limit-zero-negative -->
```java
String s3 = "a,b,,";
System.out.println("limit  0 -> " + Arrays.toString(s3.split(",", 0)));
// => limit  0 -> [a, b]
System.out.println("limit -1 -> " + Arrays.toString(s3.split(",", -1)));
// => limit -1 -> [a, b, , ]
System.out.println("limit -5 -> " + Arrays.toString(s3.split(",", -5)));
// => limit -5 -> [a, b, , ]
System.out.println("默认参数 -> " + Arrays.toString(s3.split(",")));
// => 默认参数 -> [a, b]
```
<!-- /doctest -->

<!-- doctest java/lang/String/SliceReplace.java#split-limit-empty-parts -->
```java
System.out.println("\",\".split(\",\", -1) 长度 -> " + ",".split(",", -1).length);
// => ",".split(",", -1) 长度 -> 2
System.out.println("\",\".split(\",\") 长度 -> " + ",".split(",").length);
// => ",".split(",") 长度 -> 0
System.out.println("\"\".split(\",\", -1) 长度 -> " + "".split(",", -1).length);
// => "".split(",", -1) 长度 -> 1
System.out.println("\"a b \".split(\" \", -1) -> " + Arrays.toString("a b ".split(" ", -1)));
// => "a b ".split(" ", -1) -> [a, b, ]
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#splitWithDelimiters}} —— JDK 21 起：分隔符也一起留在结果里
- {{Jref java.lang.String#replaceAll}} —— 只想把分隔符换掉时，比切完再拼省事
- {{Jref java.lang.String#matches}} —— 只判断整串是否匹配某个正则

### splitWithDelimiters() {#splitWithDelimiters}

`String` 的 **`splitWithDelimiters(String regex, int limit)`** 按正则拆字符串，但把**分隔符本身也留下**：返回「片段、分隔符、片段、分隔符……」交替排列的数组。

```java
public String[] splitWithDelimiters(String regex, int limit)
```

**参数**

<dl class="api-list">
<dt><code>regex</code></dt>
<dd>分隔符正则。不能为 <code>null</code>，写错（如 <code>"["</code>）抛 <code>PatternSyntaxException</code>。</dd>
<dt><code>limit</code></dt>
<dd>与 {{Jref java.lang.String#split-String-int}} 一致：正数限制片段数，<code>0</code> 丢弃尾部空片段，负数保留尾部空片段。</dd>
</dl>

**返回值**

`String[]`：下标 `0`、`2`、`4`…… 是片段，`1`、`3`、`5`…… 是对应的分隔符原文。没有匹配时分隔符不存在，数组只有原串一个元素。

Java 21 起才有，Java 8 里没有它；那时想保留分隔符只能用 `Matcher` 自己循环切。`limit` 的语义和 `split` 相同，但数组长度要注意：

| `limit` | 行为（以 `"a,b,c"` 为例） |
|---|---|
| `> 1` | 最多切成 `limit` 个片段，尾巴整段留在最后一个片段：`2` → `"a"`、`","`、`"b,c"` |
| `1` | 不拆，返回只含原串的数组：`"a,b,c"`，长度 **1**，不是 2 倍 |
| `0` | 不限制片段数，丢弃尾部空片段：`"a"`、`","`、`"b"`、`","`、`"c"` |
| `< 0` | 不限制片段数，保留尾部空片段；此例与 `0` 结果相同 |

一般数组长度是 `2n - 1`（`n` 是片段数，末尾是片段）。但因为 `limit == 0` 会丢掉尾部空片段，数组可能以分隔符结尾：`"a,b,,".splitWithDelimiters(",", 0)` 长度 6、末位是 `","`；同一输入给 `-1` 才是长度 7 的完整交替。要保留末尾空串就显式传 `-1`。

其余行为与 `split` 一样：没有匹配返回长度 1 的数组，空串返回 `[""]`，`regex` 为 `null` 抛 `NullPointerException`。两者的差别只在于——`split` 把分隔符扔了，想还原就得回头猜原文。

**示例**

**片段与分隔符交替出现**

<!-- doctest java/lang/String/NewTextApi.java#splitWithDelimiters-basic -->
```java
String csv = "a,b,c";
String[] parts = csv.splitWithDelimiters(",", 0);
StringBuilder shown = new StringBuilder();
for (int i = 0; i < parts.length; i++) {
    shown.append(i % 2 == 0 ? "片段[" : "分隔符[").append(parts[i]).append("] ");
}
System.out.println("长度 " + parts.length + " 的数组：" + shown.toString().trim());
// => 长度 5 的数组：片段[a] 分隔符[,] 片段[b] 分隔符[,] 片段[c]
```
<!-- /doctest -->

**limit 的三种取值**

<!-- doctest java/lang/String/NewTextApi.java#splitWithDelimiters-limit -->
```java
String[] limit2 = "a,b,c".splitWithDelimiters(",", 2);
System.out.println("limit=2 -> " + Arrays.stream(limit2).map(x -> "\"" + x + "\"").collect(Collectors.joining(", ")));
// => limit=2 -> "a", ",", "b,c"
String[] limit1 = "a,b,c".splitWithDelimiters(",", 1);
System.out.println("limit=1 -> " + Arrays.toString(limit1) + "，长度 " + limit1.length);
// => limit=1 -> [a,b,c]，长度 1
System.out.println("split(2) -> " + Arrays.toString("a,b,c".split(",", 2)));
// => split(2) -> [a, b,c]
```
<!-- /doctest -->

**没有匹配、空串、尾部空片段、非法正则**

<!-- doctest java/lang/String/NewTextApi.java#splitWithDelimiters-edge -->
```java
System.out.println("没有匹配 -> " + Arrays.toString("abc".splitWithDelimiters(",", 0)));
// => 没有匹配 -> [abc]
System.out.println("空串     -> " + Arrays.toString("".splitWithDelimiters(",", 0)));
// => 空串     -> []
String[] words = "a1b22c".splitWithDelimiters("[0-9]+", 0);
System.out.println("变长分隔 -> " + Arrays.stream(words).map(x -> "\"" + x + "\"").collect(Collectors.joining(", ")));
// => 变长分隔 -> "a", "1", "b", "22", "c"
String[] trim0 = "a,b,,".splitWithDelimiters(",", 0);
System.out.println("尾部空片段 limit=0  -> 长度 " + trim0.length + "，末位 \"" + trim0[trim0.length - 1] + "\"");
// => 尾部空片段 limit=0  -> 长度 6，末位 ","
System.out.println("尾部空片段 limit=-1 -> 长度 " + "a,b,,".splitWithDelimiters(",", -1).length);
// => 尾部空片段 limit=-1 -> 长度 7
try {
    "a,b".splitWithDelimiters("[", 0);
} catch (java.util.regex.PatternSyntaxException e) {
    System.out.println("正则非法 -> PatternSyntaxException");
// => 正则非法 -> PatternSyntaxException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#split-String-int}} —— 不带分隔符的拆分
- {{Jref java.lang.String#split-String}} —— 默认 `limit = 0` 的重载
- {{Jref java.lang.String#join-CharSequence-CharSequence}} —— 反方向：把片段拼回去

### startsWith() {#startsWith}

`startsWith` 一共有 2 个重载，判断本字符串（或从某个下标开始的那一段）是否以指定前缀**开头**，返回 `boolean`。

```java
public boolean startsWith(String prefix)
public boolean startsWith(String prefix, int toffset)
```

**参数**

<dl class="api-list">
<dt><code>prefix</code></dt>
<dd>要检查的前缀，按字面比对，不认正则。<code>null</code> 抛 <code>NullPointerException</code>；空串 <code>""</code> 永远返回 <code>true</code>（<code>toffset</code> 越界时除外）。</dd>
<dt><code>toffset</code></dt>
<dd>比对在本字符串里的起始下标，从 0 开始。它是<strong>本字符串</strong>的下标，不是 <code>prefix</code> 的下标。越界时返回 <code>false</code>，不抛异常。</dd>
</dl>

**返回值**

区间 `[toffset, toffset + prefix.length())` 内的字符与 `prefix` 逐字符相同时返回 `true`，否则返回 `false`。单参数版本就是 `toffset = 0`。

**不匹配是 false，不是异常**

返回值只有 `true` / `false` 两种，没有"找不到"这种第三态，也不给位置信息。前缀比本字符串长、`toffset` 越界（负数、加上前缀长度后超出 `length()`），一律返回 `false`，不抛 `StringIndexOutOfBoundsException`——这是它比 `s.substring(0, prefix.length()).equals(prefix)` 这种朴素写法省心的地方：不创建子串，越界也不炸。

想知道前缀之后还有什么、或者从第几个字符开始不同，得用 {{Jref java.lang.String#indexOf-String}} 或 `regionMatches` 自己去比。

**区分大小写**

比对是逐字符的精确相等：`"HTTP://a.com".startsWith("http")` 是 `false`。要忽略大小写，先把两边 `toLowerCase()` 归一，或者用 {{Jref java.lang.String#regionMatches-boolean-int-String-int-int}}。

**只认字面，不认正则**

`startsWith` 里的每个字符都是普通字符，不认正则。按字面前缀判断和 {{Jref java.lang.String#matches}} 的正则判断要分清；要判断"以任意数字开头"这类模式，得自己写 `Pattern`。

**和相邻方法的分工**

| 方法 | 查哪里 | 例子 |
|---|---|---|
| `startsWith(prefix)` | 开头（`toffset = 0`） | `"https://a.com".startsWith("https://")` → `true` |
| `startsWith(prefix, toffset)` | 指定的偏移处 | `"xhttps".startsWith("https", 1)` → `true` |
| {{Jref java.lang.String#endsWith}} | 结尾 | `"a.pdf".endsWith(".pdf")` → `true` |
| {{Jref java.lang.String#contains}} | 任意位置 | `"a.pdf".contains("pdf")` → `true` |
| {{Jref java.lang.String#regionMatches-int-String-int-int}} | 任意位置的一段 | 需要给定两边的起点和长度 |

`endsWith(suffix)` 等于 `startsWith(suffix, length() - suffix.length())`——JDK 里 `endsWith` 的实现正是这一行，后缀比本串长时 `toffset` 为负，于是自然返回 `false`。

#### 重载

**String.startsWith(String)**

<span id="startsWith-String"></span>

```java
public boolean startsWith(String prefix)
```

比对从下标 `0` 开始的那一段，就是 `startsWith(prefix, 0)` 的固定写法。空串 `""` 永远返回 `true`——任何字符串都以空串开头；前缀等于本字符串本身时也返回 `true`。

<!-- doctest java/lang/String/Search.java#startsWith-basic -->
```java
String url = "https://example.com/docs";
System.out.println("url.startsWith(\"https://\") -> " + url.startsWith("https://"));
// => url.startsWith("https://") -> true
System.out.println("url.startsWith(\"http://\")  -> " + url.startsWith("http://"));
// => url.startsWith("http://")  -> false
System.out.println("url.startsWith(url)        -> " + url.startsWith(url));
// => url.startsWith(url)        -> true
System.out.println("url.startsWith(\"\")        -> " + url.startsWith(""));
// => url.startsWith("")        -> true
System.out.println("\"docs\".startsWith(url)     -> " + "docs".startsWith(url));
// => "docs".startsWith(url)     -> false
try {
    url.startsWith(null);
} catch (NullPointerException e) {
    System.out.println("url.startsWith(null)       -> NullPointerException");
// => url.startsWith(null)       -> NullPointerException
}
```
<!-- /doctest -->

**String.startsWith(String, int)**

<span id="startsWith-String-int"></span>

```java
public boolean startsWith(String prefix, int toffset)
```

语义上等价于 `s.substring(toffset).startsWith(prefix)`，区别是不创建子串，越界也不抛异常。`toffset` 指的是**本字符串**的下标，不是 `prefix` 的下标，这是最常读错的地方。

| 情况 | 结果 |
|---|---|
| `toffset < 0` | `false` |
| `toffset + prefix.length() > length()` | `false` |
| `prefix` 为空串且 `toffset <= length()` | `true` |
| `prefix` 为空串且 `toffset > length()` | `false` |

<!-- doctest java/lang/String/Search.java#startsWith-toffset -->
```java
String s3 = "hello world";
System.out.println("s3.substring(6)              -> [" + s3.substring(6) + "]");
// => s3.substring(6)              -> [world]
System.out.println("s3.startsWith(\"world\", 6)   -> " + s3.startsWith("world", 6));
// => s3.startsWith("world", 6)   -> true
System.out.println("s3.startsWith(\"wor\", 6)     -> " + s3.startsWith("wor", 6));
// => s3.startsWith("wor", 6)     -> true
System.out.println("s3.startsWith(\"hello\", 0)   -> " + s3.startsWith("hello", 0));
// => s3.startsWith("hello", 0)   -> true
System.out.println("s3.startsWith(\"world\", 5)   -> " + s3.startsWith("world", 5));
// => s3.startsWith("world", 5)   -> false
System.out.println("s3.startsWith(\"world\", 7)   -> " + s3.startsWith("world", 7));
// => s3.startsWith("world", 7)   -> false
```
<!-- /doctest -->

<!-- doctest java/lang/String/Search.java#startsWith-toffset-edge -->
```java
String s4 = "abc";
System.out.println("abc.startsWith(\"ab\", -1)   -> " + s4.startsWith("ab", -1));
// => abc.startsWith("ab", -1)   -> false
System.out.println("abc.startsWith(\"abc\", 1)   -> " + s4.startsWith("abc", 1));
// => abc.startsWith("abc", 1)   -> false
System.out.println("abc.startsWith(\"\", 3)      -> " + s4.startsWith("", 3));
// => abc.startsWith("", 3)      -> true
System.out.println("abc.startsWith(\"\", 4)      -> " + s4.startsWith("", 4));
// => abc.startsWith("", 4)      -> false
System.out.println("abc.startsWith(\"abc\", 100) -> " + s4.startsWith("abc", 100));
// => abc.startsWith("abc", 100) -> false
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#endsWith}} —— 判断后缀，本质是带上 `length() - suffix.length()` 的调用
- {{Jref java.lang.String#contains}} —— 不关心位置，只要"有没有"
- {{Jref java.lang.String#regionMatches-boolean-int-String-int-int}} —— 可忽略大小写的一段比较
- {{Jref java.lang.String#indexOf-String-int}} —— 找子串的位置，而不是判断某处是否匹配

### strip() {#strip}

`String` 的 **`strip()`** 方法去掉字符串首尾的空白，返回新字符串。空白按 `Character.isWhitespace()` 判定，所以全角空格这类"看起来是空格"的字符也能去掉。

```java
public String strip()
```

**返回值**

去掉首尾空白后的字符串。没有可去掉的空白时返回原对象本身（`s.strip() == s` 为 `true`）；全是空白时返回 `""`。方法无参数、不抛异常。

`strip()` 从两端向中间扫，逐个跳过 `Character.isWhitespace()` 为 `true` 的字符，碰到第一个非空白字符就停，返回中间那段的新字符串。

判定的边界值得记一下：

| 字符 | `isWhitespace` | `strip()` 会去掉吗 |
|---|---|---|
| 空格 `U+0020`、制表符 `\t`、换行 `\n` | `true` | ✅ |
| 全角空格 `U+3000` | `true` | ✅ |
| EM SPACE `U+2003` | `true` | ✅ |
| 不换行空格 `U+00A0` | `false` | ❌ |

它只管两端，不碰中间；要去掉字符串内部的空白得自己 `replace` 或走正则。`String` 不可变，原字符串不受影响。

**示例**

**首尾混着全角空格、EM SPACE 和半角空格**

<!-- doctest java/lang/String/Strip11.java#strip -->
```java
String s = "\u3000\u2003 Hello \u2003\u3000";
System.out.println("strip  -> [" + s.strip() + "] 长度 " + s.strip().length());
// => strip  -> [Hello] 长度 5
System.out.println("leading-> [" + s.stripLeading() + "]");
// => leading-> [Hello  　]
System.out.println("trailing->[" + s.stripTrailing() + "]");
// => trailing->[　  Hello]
```
<!-- /doctest -->

**边界情况**

全是空白、没有可去掉的空白、以及 `isWhitespace` 不认的不换行空格：

<!-- doctest java/lang/String/Strip11.java#edge -->
```java
String all = "\u3000 \t\n";
System.out.println("全空白：strip 后长度 = " + all.strip().length() + "，isEmpty = " + all.strip().isEmpty());
// => 全空白：strip 后长度 = 0，isEmpty = true

String tidy = "Hello";
System.out.println("无可去空白：返回同一对象 = " + (tidy.strip() == tidy));
// => 无可去空白：返回同一对象 = true

String nbsp = "\u00A0Hello\u00A0";
System.out.println("不换行空格 U+00A0：length " + nbsp.length() + " -> " + nbsp.strip().length());
// => 不换行空格 U+00A0：length 7 -> 7

String full = "\u3000Hello\u3000";
System.out.println("全角空格 U+3000：length " + full.length() + " -> " + full.strip().length());
// => 全角空格 U+3000：length 7 -> 5
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#trim}} —— Java 1.0 的去空白方法，判定范围与 `strip()` 不同
- {{Jref java.lang.String#stripLeading}} / {{Jref java.lang.String#stripTrailing}} —— 只去一侧
- {{Jref java.lang.String#isBlank}} —— 只判断"是不是全空白"，不返回新字符串
- {{Jref java.lang.String#replace}} —— 去掉字符串内部的空白

### stripIndent() {#stripIndent}

`String` 的 **`stripIndent()`** 方法去掉每行行首的**最小公共缩进**和行尾空白，并把行尾统一成 `\n`。

```java
public String stripIndent()
```

**返回值**

处理后的新字符串。空串返回 `""`；输入不以行终止符结尾时，结果也不以 `\n` 结尾。

Java 15 起才有（和文本块一起加的），Java 8 里没有它。"最小公共缩进"（min）是算出来的，规则两条：

1. 只统计**非空行**，取每行行首空白字符个数的最小值；
2. 如果最后一行是空白行，它的长度（全是空白）也参与取最小值。

然后每行去掉 min 个前导空白、去掉行尾全部空白，纯空白行变成 `""`，最后用 `\n` 连接。

**关键边界：字符串以 `\n` 或 `\r` 结尾时，去缩进整个不做。** 此时只做后两步——每行去掉行尾空白、行尾统一成 `\n`，行首缩进原样保留。这是为文本块设计的：文本块编译出的字符串一般以换行结尾，缩进已经由编译器按结束定界符算好，运行期不该再算一次。手写的多行字符串也常常以 `\n` 结尾，于是 `stripIndent()` 看起来"没生效"，八成是撞上了这条。

实测（`·` 表示一个空格）：

| 输入 | 结果 | 说明 |
|---|---|---|
| `"····Hello\n······World\n····!"` | `"Hello\n··World\n!"` | 以 `!` 结尾，min=4 |
| `"····Hello\n····World\n"` | 原样 | 以 `\n` 结尾，不去缩进 |
| `"···a\n·b"` | `"··a\nb"` | 长短不齐，按最小（1）算 |
| `"··a\n\n··b"` | `"a\n\nb"` | 空白行变空串 |
| `"··a\n··b  "` | `"a\nb"` | 行尾空白一律去掉 |

与 `indent(-n)` 的区别：`indent(-n)` 删固定 `n` 个字符、保留行尾空白、且一定补上结尾 `\n`；`stripIndent()` 的数量是算出来的，还会删行尾空白。下面最后一个示例把两种结果摆在一起对比。

**示例**

**典型文本块形态：算出公共缩进再删**

<!-- doctest java/lang/String/NewTextApi.java#stripIndent-basic -->
```java
String ragged = "    Hello\n      World\n    !";
System.out.println("原串          -> " + ragged.replace(" ", "·").replace("\n", "\\n"));
// => 原串          -> ····Hello\n······World\n····!
System.out.println("stripIndent() -> " + ragged.stripIndent().replace(" ", "·").replace("\n", "\\n"));
// => stripIndent() -> Hello\n··World\n!
String uneven = "   a\n b";
System.out.println("缩进不齐取最小 -> [" + uneven.stripIndent().replace(" ", "·").replace("\n", "\\n") + "]");
// => 缩进不齐取最小 -> [··a\nb]
```
<!-- /doctest -->

**以 \n 结尾时不去缩进**

<!-- doctest java/lang/String/NewTextApi.java#stripIndent-trailing-newline -->
```java
String withNl = "    Hello\n    World\n";
System.out.println("以 \\n 结尾   -> " + withNl.stripIndent().replace(" ", "·").replace("\n", "\\n"));
// => 以 \n 结尾   -> ····Hello\n····World\n
String noNl = "    Hello\n    World";
System.out.println("不以 \\n 结尾 -> " + noNl.stripIndent().replace(" ", "·").replace("\n", "\\n"));
// => 不以 \n 结尾 -> Hello\nWorld
System.out.println("两者结果不同 -> " + withNl.stripIndent().equals(noNl.stripIndent()));
// => 两者结果不同 -> false
```
<!-- /doctest -->

**与 indent(-3) 对比**

<!-- doctest java/lang/String/NewTextApi.java#stripIndent-vs-indent -->
```java
String padded = "   a   \n   b";
System.out.println("stripIndent() -> [" + padded.stripIndent().replace(" ", "·").replace("\n", "\\n") + "]");
// => stripIndent() -> [a\nb]
System.out.println("indent(-3)    -> [" + padded.indent(-3).replace(" ", "·").replace("\n", "\\n") + "]");
// => indent(-3)    -> [a···\nb\n]
System.out.println("长度 " + padded.stripIndent().length() + " vs " + padded.indent(-3).length());
// => 长度 3 vs 7
System.out.println("内容相等吗 -> " + padded.stripIndent().equals(padded.indent(-3)));
// => 内容相等吗 -> false
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#indent}} —— 按固定数量缩进，不判断公共缩进
- {{Jref java.lang.String#strip}} —— 只去整串首尾空白，不按行处理
- {{Jref java.lang.String#lines}} —— 拆行规则与它一致
- {{Jref java.lang.String#translateEscapes}} —— 文本块另一个配套方法

### stripLeading() {#stripLeading}

`String` 的 **`stripLeading()`** 方法去掉字符串**开头**连续的空白，返回新字符串。空白按 `Character.isWhitespace()` 判定，与 {{Jref java.lang.String#strip}} 同一套口径。Java 11 加入。

```java
public String stripLeading()
```

**返回值**

去掉前导空白后的字符串。没有前导空白时返回原对象本身（`s.stripLeading() == s` 为 `true`）。方法无参数、不抛异常。

`stripLeading()` 从下标 0 开始向右扫，跳过开头连续的 `isWhitespace` 字符，返回剩余部分。它**只处理开头**：尾随空白和字符串中间的空白原样保留——要去尾部配合 {{Jref java.lang.String#stripTrailing}}，要两端一起去用 {{Jref java.lang.String#strip}}。

空白的边界（全角空格 `U+3000` 算、NBSP `U+00A0` 不算等）和 `strip()` 完全一致，判定表在 [strip() 页](#strip)，这里不重复。

与 `strip()` 的关系值得实测一下：当字符串**没有尾随空白**时，`stripLeading()` 的结果和 `strip()` 内容相等（`equals` 为 `true`）；但 JDK 17 实测两者 `==` 为 `false`——各自新建了字符串对象，不是同一引用。只有首尾都没有可删空白时，两个方法才都返回原对象。所以别用 `==` 比较它们的返回值。

`String` 不可变，原字符串不受影响。Java 8 里没有这个方法；`trim()` 虽然也删前导，但判定范围不同（见 {{Jref java.lang.String#trim}}），需要精确替代时可用 `replaceFirst("^\\s+", "")`。

**示例**

**只删开头，中间和尾部不动**

<!-- doctest java/lang/String/CaseWhitespace.java#strip-leading-basic -->
```java
String m = "  mid  dle  ";
System.out.println("原串           -> [" + m + "] 长度 " + m.length());
// => 原串           -> [  mid  dle  ] 长度 12
System.out.println("stripLeading   -> [" + m.stripLeading() + "] 长度 " + m.stripLeading().length());
// => stripLeading   -> [mid  dle  ] 长度 10
System.out.println("中间与尾随空白原样保留");
// => 中间与尾随空白原样保留
```
<!-- /doctest -->

**返回引用的规则**

<!-- doctest java/lang/String/CaseWhitespace.java#strip-leading-identity -->
```java
String noLead = "abc  ";
System.out.println("无前导空白：stripLeading() == 原串 -> " + (noLead.stripLeading() == noLead));
// => 无前导空白：stripLeading() == 原串 -> true
String lead = "  abc";
System.out.println("只有前导空白时 stripLeading().equals(strip()) -> " + lead.stripLeading().equals(lead.strip())
        + "，但 == 是 " + (lead.stripLeading() == lead.strip()) + "（各建新串）");
// => 只有前导空白时 stripLeading().equals(strip()) -> true，但 == 是 false（各建新串）
String clean2 = "abc";
System.out.println("首尾都干净：stripLeading() == strip() == 原串 -> "
        + (clean2.stripLeading() == clean2 && clean2.strip() == clean2));
// => 首尾都干净：stripLeading() == strip() == 原串 -> true
```
<!-- /doctest -->

**判定边界**

<!-- doctest java/lang/String/CaseWhitespace.java#strip-leading-range -->
```java
System.out.println("\\u3000abc：stripLeading 长度 " + "\u3000abc".stripLeading().length());
// => \u3000abc：stripLeading 长度 3
System.out.println("\\u00A0abc：stripLeading 长度 " + "\u00A0abc".stripLeading().length());
// => \u00A0abc：stripLeading 长度 4

// ---------- stripTrailing ----------
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#strip}} —— 两端都删，空白判定口径相同
- {{Jref java.lang.String#stripTrailing}} —— 对称的另一侧
- {{Jref java.lang.String#trim}} —— Java 1.0 的老方法，判定范围更窄
- {{Jref java.lang.String#isBlank}} —— 判断"是不是全空白"

### stripTrailing() {#stripTrailing}

`String` 的 **`stripTrailing()`** 方法去掉字符串**结尾**连续的空白，返回新字符串。空白按 `Character.isWhitespace()` 判定，与 {{Jref java.lang.String#strip}} 同一套口径。Java 11 加入。

```java
public String stripTrailing()
```

**返回值**

去掉尾随空白后的字符串。没有尾随空白时返回原对象本身（`s.stripTrailing() == s` 为 `true`）。方法无参数、不抛异常。

`stripTrailing()` 从最后一个字符开始向左扫，跳过结尾连续的 `isWhitespace` 字符，返回剩余部分。它**只处理结尾**：前导空白和字符串中间的空白原样保留——要去开头配合 {{Jref java.lang.String#stripLeading}}，要两端一起去用 {{Jref java.lang.String#strip}}。

空白的边界（全角空格 `U+3000` 算、NBSP `U+00A0` 不算等）和 `strip()` 完全一致，判定表在 [strip() 页](#strip)，这里不重复。

与 `strip()` 的关系与 `stripLeading()` 对称：当字符串**没有前导空白**时，`stripTrailing()` 的结果和 `strip()` 内容相等（`equals` 为 `true`）；但 JDK 17 实测两者 `==` 为 `false`——各自新建了字符串对象。只有首尾都没有可删空白时，两个方法才都返回原对象。别用 `==` 比较它们的返回值。

`String` 不可变，原字符串不受影响。Java 8 里没有这个方法；`trim()` 虽然也删尾随，但判定范围不同（见 {{Jref java.lang.String#trim}}），需要精确替代时可用 `replaceAll("\\s+$", "")`。

**示例**

**只删结尾，开头和中间不动**

<!-- doctest java/lang/String/CaseWhitespace.java#strip-trailing-basic -->
```java
String m2 = "  mid  dle  ";
System.out.println("原串           -> [" + m2 + "] 长度 " + m2.length());
// => 原串           -> [  mid  dle  ] 长度 12
System.out.println("stripTrailing  -> [" + m2.stripTrailing() + "] 长度 " + m2.stripTrailing().length());
// => stripTrailing  -> [  mid  dle] 长度 10
System.out.println("前导与中间空白原样保留");
// => 前导与中间空白原样保留
```
<!-- /doctest -->

**返回引用的规则**

<!-- doctest java/lang/String/CaseWhitespace.java#strip-trailing-identity -->
```java
String noTrail = "  abc";
System.out.println("无尾随空白：stripTrailing() == 原串 -> " + (noTrail.stripTrailing() == noTrail));
// => 无尾随空白：stripTrailing() == 原串 -> true
String tail = "abc  ";
System.out.println("只有尾随空白时 stripTrailing().equals(strip()) -> " + tail.stripTrailing().equals(tail.strip())
        + "，但 == 是 " + (tail.stripTrailing() == tail.strip()) + "（各建新串）");
// => 只有尾随空白时 stripTrailing().equals(strip()) -> true，但 == 是 false（各建新串）
```
<!-- /doctest -->

**判定边界**

<!-- doctest java/lang/String/CaseWhitespace.java#strip-trailing-range -->
```java
System.out.println("abc\\u3000：stripTrailing 长度 " + "abc\u3000".stripTrailing().length());
// => abc\u3000：stripTrailing 长度 3
System.out.println("abc\\u00A0：stripTrailing 长度 " + "abc\u00A0".stripTrailing().length());
// => abc\u00A0：stripTrailing 长度 4

// ---------- isBlank ----------
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#strip}} —— 两端都删，空白判定口径相同
- {{Jref java.lang.String#stripLeading}} —— 对称的另一侧
- {{Jref java.lang.String#trim}} —— Java 1.0 的老方法，判定范围更窄
- {{Jref java.lang.String#isBlank}} —— 判断"是不是全空白"

### subSequence() {#subSequence}

`String` 的 **`subSequence(int beginIndex, int endIndex)`** 方法返回 `[beginIndex, endIndex)` 这一段字符序列。参数含义与 {{Jref java.lang.String#substring-int-int}} 完全一样，区别只在**返回类型**：声明为 `CharSequence`，实际对象仍然是 `String`。

```java
public CharSequence subSequence(int beginIndex, int endIndex)
```

**参数**

<dl class="api-list">
<dt><code>beginIndex</code></dt>
<dd>起始下标，包含在内，不能为负。</dd>
<dt><code>endIndex</code></dt>
<dd>结束下标，不包含，最大等于 <code>length()</code>。</dd>
</dl>

**返回值**

区间 `[beginIndex, endIndex)` 的字符序列。对 `String` 来说，返回的就是 `substring(beginIndex, endIndex)` 的结果：`getClass().getName()` 是 `java.lang.String`，内容、`equals`、`==` 行为都和 `substring` 一致。

`subSequence` 不是 `String` 自己的设计，而是 `CharSequence` 接口声明的方法（1.4 引入）。`String`、`StringBuilder`、`StringBuffer`、`CharBuffer` 都实现它，签名统一是 `CharSequence subSequence(int, int)`。所以这个方法的价值在于**多态**：

- 你写的方法只依赖 `CharSequence` 时，调用方传 `String`、`StringBuilder` 都能用，内部用 `subSequence` 取片段不用强转。
- 拿到返回的 `CharSequence` 后只能用接口上的东西：`length()`、`charAt()`、`toString()`、`subSequence()`。想要 `String` 特有方法（`startsWith`、`split`……）就得先 `toString()`。

`String` 的实现只有一行 `return this.substring(beginIndex, endIndex);`，所以两件事和 `substring` 一模一样：越界抛 `StringIndexOutOfBoundsException`；整段区间返回原对象本身。

一个常见误解是"`subSequence` 会返回某个轻量视图"。不会，`String` 上它就是 `substring`，同样会复制字符数组。传 `StringBuilder` 时才可能有别的实现语义。

选择建议：类型是 `String` 就用 `substring`（返回类型更具体，省得再 `toString()`）；写通用代码、参数是 `CharSequence` 时才用 `subSequence`。

**示例**

**返回的就是 String**

<!-- doctest java/lang/String/SliceReplace.java#subsequence-basic -->
```java
String w = "hello";
CharSequence cs = w.subSequence(1, 3);
System.out.println("cs -> " + cs);
// => cs -> el
System.out.println("cs.getClass().getName() -> " + cs.getClass().getName());
// => cs.getClass().getName() -> java.lang.String
System.out.println("cs.equals(w.substring(1, 3)) -> " + cs.equals(w.substring(1, 3)));
// => cs.equals(w.substring(1, 3)) -> true
System.out.println("w.subSequence(0, 5) == w -> " + (w.subSequence(0, 5) == w));
// => w.subSequence(0, 5) == w -> true
```
<!-- /doctest -->

**按 CharSequence 使用**

<!-- doctest java/lang/String/SliceReplace.java#subsequence-bounds -->
```java
String y = "hello";
CharSequence sub = y.subSequence(1, 3);
System.out.println("sub.length() -> " + sub.length());
// => sub.length() -> 2
System.out.println("sub.charAt(0) -> " + sub.charAt(0));
// => sub.charAt(0) -> e
try {
    y.subSequence(1, 9);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("subSequence(1, 9) -> " + e.getClass().getSimpleName());
// => subSequence(1, 9) -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#substring-int-int}} —— 同参数，返回类型是 `String`
- {{Jref java.lang.String#substring-int}} —— 只给起点
- {{Jref java.lang.String#charAt}} —— `CharSequence` 上也有的取字符方法

### substring() {#substring}

`String.substring()` 有两个重载，按下标截取一段并返回新字符串。区间**左闭右开** `[beginIndex, endIndex)`；只给起点时，终点默认取 `length()`。下标单位是 UTF-16 码元（`char`），不是码点。

```java
public String substring(int beginIndex)

public String substring(int beginIndex, int endIndex)
```

**返回值**：截取出的字符串；区间正好覆盖整串（`0` 到 `length()`）时返回原对象本身。`beginIndex < 0`、`endIndex > length()` 或 `beginIndex > endIndex` 抛 `StringIndexOutOfBoundsException`。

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

**下标是 UTF-16 码元**

与 {{Jref java.lang.String#charAt}} 一致：`s.substring(n)` 相当于把 `charAt(n)` 一路拼到 `charAt(length() - 1)`。emoji 占两个码元，`endIndex` 落在代理对中间就会切出孤立码元——长度照算是 1，但它不是合法字符。按码点切得先换算下标（`codePointCount` / `offsetByCodePoints`，或自己判断 `Character.isHighSurrogate`）。

**越界抛 StringIndexOutOfBoundsException**

它是 `IndexOutOfBoundsException` 的子类，三类越界：`beginIndex < 0`、`endIndex > length()`、`beginIndex > endIndex`。`beginIndex == length()` 反而是合法的，返回 `""`；所以空串上只有 `substring(0)` 和 `substring(0, 0)` 能用。

异常消息不可靠：`"hello".substring(6)` 的消息是 `String index out of range: -1`，报的是内部算出来的长度差，排查时别只盯消息。

**什么时候直接返回原对象**

`substring(0)` 和 `substring(0, length())` 直接返回 `this`；其余情况都是新对象，且不共享底层字符数组（Java 7u6 起改为复制）——从 10 MB 的字符串里切 3 个字符，不会连带留住那 10 MB。

#### 逐重载说明

**String.substring(int beginIndex)**

<span id="substring-int"></span>

```java
public String substring(int beginIndex)
```

从 `beginIndex` 截到末尾，结果长度是 `length() - beginIndex`。边界只需要记一条：`beginIndex == length()` 合法，返回空串；再大就抛异常。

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

**String.substring(int beginIndex, int endIndex)**

<span id="substring-int-int"></span>

```java
public String substring(int beginIndex, int endIndex)
```

起止都给。比单参数版多两个约束：`endIndex` 不能超过 `length()`，`beginIndex` 不能大于 `endIndex`，违反都抛 `StringIndexOutOfBoundsException`。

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

**参见**

- {{Jref java.lang.String#subSequence}} —— 同参数、同语义，返回 `CharSequence`
- {{Jref java.lang.String#charAt}} —— 只取一个字符
- {{Jref java.lang.String#codePointAt}} —— 按码点取字符，处理代理对
- {{Jref java.lang.String#indexOf-String}} —— 先定位，再截取

### toCharArray() {#toCharArray}

`String` 的 **`toCharArray()`** 方法把整个字符串复制成一个新的 `char` 数组，复制出来的数组可以随意修改，不影响原字符串。

```java
public char[] toCharArray()
```

**返回值**

新的字符数组，长度等于 `length()`，内容是整串的 UTF-16 代码单元。空串返回长度 0 的数组，方法无参数、不抛异常。

`toCharArray()` 每次调用都**新建并拷贝**一个数组：

```java
"ab".toCharArray() == "ab".toCharArray()   // false
```

所以"改字符串"的正确姿势是先转数组、改完再用 `new String(arr)` 换回来；直接改数组和原字符串没有任何关系。这也是 `String` 不可变的边界——数组是可变的，字符串不是。

几个容易混淆的点：

- **单位是 UTF-16 代码单元**，不是 code point。`"a😄b"` 的 `length()` 是 4，数组长度也是 4，其中 emoji 自己占两个元素；要按 code point 遍历用 {{Jref java.lang.String#codePoints}}。
- **总是整串**。只要一段的话用 {{Jref java.lang.String#getChars}}（可以复用缓冲区），或者 `substring` 后再转。
- **总是一次分配 + 一次拷贝**。在很热的循环里对同一大字符串反复 `toCharArray()` 会产生大量短命数组；能复用一块 `char[]` 就用 `getChars`。
- 与 `new String(char[])` 互为逆操作，各自都是一次拷贝。

**示例**

**复制出来的数组可以随便改**

<!-- doctest java/lang/String/StaticFactory.java#toCharArray-basic -->
```java
String s5 = "中文";
char[] arr = s5.toCharArray();
System.out.println("toCharArray  -> " + Arrays.toString(arr) + "，长度 " + arr.length);
// => toCharArray  -> [中, 文]，长度 2
arr[0] = 'X';
System.out.println("改数组后 s   -> " + s5);
// => 改数组后 s   -> 中文
System.out.println("改数组后 arr -> " + Arrays.toString(arr));
// => 改数组后 arr -> [X, 文]
```
<!-- /doctest -->

**每次都是新数组，与 getChars 结果一致**

<!-- doctest java/lang/String/StaticFactory.java#toCharArray-copy -->
```java
String s6 = "ab";
System.out.println("两次调用同一数组 -> " + (s6.toCharArray() == s6.toCharArray()));
// => 两次调用同一数组 -> false
System.out.println("空串长度         -> " + "".toCharArray().length);
// => 空串长度         -> 0
char[] viaGetChars = new char[s6.length()];
s6.getChars(0, s6.length(), viaGetChars, 0);
System.out.println("与 getChars 等值 -> " + Arrays.equals(viaGetChars, s6.toCharArray()));
// => 与 getChars 等值 -> true
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#getChars}} —— 复制指定区间到已有数组
- {{Jref java.lang.String#String-char}} —— 反方向：用字符数组构造字符串
- {{Jref java.lang.String#codePoints}} —— 按 code point 而不是代码单元遍历

### toLowerCase() {#toLowerCase}

`String` 的 **`toLowerCase()`** 方法按 locale 规则把字符映射成小写，返回新字符串。两个重载只差规则从哪儿来：无参版用默认 locale，另一个用你传进来的 `Locale`。

```java
public String toLowerCase()
public String toLowerCase(Locale locale)
```

**返回值**：小写后的字符串；**没有字符需要改时返回原对象本身**（`==` 为 `true`）。个别字符映射后长度会变（`İ` → 两个 `char`）。

**两个重载只差 locale 的来源**

| 重载 | 规则来源 | 结果稳定吗 |
|---|---|---|
| `toLowerCase()` | `Locale.getDefault()`，JVM 全局设置 | 不稳定：跟着机器和用户偏好走 |
| `toLowerCase(Locale)` | 参数 | 稳定：参数固定结果就固定 |

两者都不改原字符串（`String` 不可变）；`locale` 传 `null` 抛 `NullPointerException`。

**无参版是环境依赖的坑**

`Locale.getDefault()` 来自操作系统的区域设置，也可被启动参数 `-Duser.language` / `-Duser.country` 覆盖。开发机、CI、容器里的 `root` 账户（常见 `POSIX` locale）可能各不相同，同一行代码两边跑出的字符串就可能不一样。

判断标准只有一个：这份小写结果是给机器看还是给人看。

- **机器消费**——协议字段、HTTP header 名、`Map` 键、URL 路径、文件名、缓存 key——一律写 `s.toLowerCase(Locale.ROOT)`，它是语言中立规则，任何机器上结果一致。
- **给人看的展示文本**可以用无参版，用户自己的 locale 正是他期望的。

**长度不保证不变**

大小写映射不是一一对应的，输出可能比输入长：

- `İ`（U+0130，带点大写 I）在 `Locale.ROOT` 下变成 `i`（U+0069）加结合上加点（U+0307）：1 个 `char` 变 2 个，`length()` 从 1 变 2。土耳其语 locale 下只变成一个 `i`。
- 希腊语 `Σ`（capital sigma）有两个小写形：词中是 `σ`（U+03C3），词尾是 `ς`（U+03C2）。长度不变，但**结果取决于字符在词里的位置**，所以映射也不是"逐字符查表"那么简单。

按 `charAt` 遍历、按 `length()` 预分配数组、定长字段存库的代码，都别假设转换前后长度相同。

**不是 case folding**

大小写转换和"忽略大小写比较"不是一回事：

- {{Jref java.lang.String#equalsIgnoreCase}}、{{Jref java.lang.String#compareToIgnoreCase}} 和 `Character.toLowerCase(char)` 用的都是**逐字符的简单映射**，一个字符只换一个字符。`"ß".equalsIgnoreCase("SS")` 是 `false`，而 `"ß".toUpperCase(Locale.ROOT)` 恰好等于 `"SS"`——两个方法对同一个字符的结论不同。
- 想比较就先把两边转到同一方向的大小写再 `equals`，别指望 `equalsIgnoreCase` 等价于"转小写后相等"。
- 真正意义上的 case folding（`ß` ↔ `ss` 双向等价）这里没有实现。

**无变化时返回原对象（实现细节）**

实测 `"abc".toLowerCase() == "abc"` 为 `true`，本页示例也基于这个观察；但 Javadoc 没有承诺这一点，别用 `==` 判断有没有变化，要判断就写 `s.equals(s.toLowerCase(Locale.ROOT))`。

#### 默认 locale：String.toLowerCase()

**String.toLowerCase()**

<span id="toLowerCase"></span>

```java
public String toLowerCase()
```

等价于 `toLowerCase(Locale.getDefault())`。风险就是上一条：同一行代码在不同环境算出不同字符串。

两个实测过的例子：

- 默认 locale 为 `tr` 时，`"I".toLowerCase()` 是 `ı`（U+0131，无点 i），`"ID"` 变成 `"ıd"`，拿去当键名就和 `"id"` 对不上。
- 希腊语 `"ΣΣ".toLowerCase()` 在 `Locale.ROOT` 下也得到 `σς`——词尾形 `ς` 属于希腊语正字法，不是土耳其语那样的 locale 特例。

<!-- doctest java/lang/String/CaseWhitespace.java#lower-basic -->
```java
System.out.println("\"Hello World\".toLowerCase() -> " + "Hello World".toLowerCase());
// => "Hello World".toLowerCase() -> hello world
System.out.println("无变化时返回原对象 -> " + ("abc123".toLowerCase() == "abc123"));
// => 无变化时返回原对象 -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/CaseWhitespace.java#lower-turkish -->
```java
java.util.Locale tr = new java.util.Locale("tr", "TR");
System.out.println("\"I\".toLowerCase()          -> " + "I".toLowerCase());
// => "I".toLowerCase()          -> i
System.out.println("\"I\".toLowerCase(Locale.ROOT) -> " + "I".toLowerCase(java.util.Locale.ROOT));
// => "I".toLowerCase(Locale.ROOT) -> i
java.util.Locale old = java.util.Locale.getDefault();
java.util.Locale.setDefault(tr);
System.out.println("默认 Locale 为 tr 时 \"I\".toLowerCase() -> " + "I".toLowerCase()
        + "（\\u0131，无点 ı）");
// => 默认 Locale 为 tr 时 "I".toLowerCase() -> ı（\u0131，无点 ı）
System.out.println("此时 \"I\".toLowerCase(Locale.ROOT) -> " + "I".toLowerCase(java.util.Locale.ROOT));
// => 此时 "I".toLowerCase(Locale.ROOT) -> i
java.util.Locale.setDefault(old);
```
<!-- /doctest -->

<!-- doctest java/lang/String/CaseWhitespace.java#lower-greek -->
```java
String sigmas = "\u03A3\u03A3";
String lower = sigmas.toLowerCase();
System.out.println("\"ΣΣ\".toLowerCase() -> 第一个 \\u" + Integer.toHexString(lower.charAt(0))
        + "（σ），第二个 \\u" + Integer.toHexString(lower.charAt(1)) + "（ς，词尾形）");
// => "ΣΣ".toLowerCase() -> 第一个 \u3c3（σ），第二个 \u3c2（ς，词尾形）
String word = "\u039F\u03A3 \u0391\u03A3"; // ΟΣ ΑΣ
System.out.println("\"ΟΣ ΑΣ\".toLowerCase() -> " + word.toLowerCase());
// => "ΟΣ ΑΣ".toLowerCase() -> ος ας

// ---------- toLowerCase(Locale) ----------
```
<!-- /doctest -->

#### 显式 Locale：String.toLowerCase(Locale)

**String.toLowerCase(Locale locale)**

<span id="toLowerCase-Locale"></span>

```java
public String toLowerCase(Locale locale)
```

locale 决定用哪套规则，怎么选：

| 传什么 | 什么时候用 |
|---|---|
| `Locale.ROOT` | **默认答案**。语言中立，任何机器结果一致；机器消费场景一律用它 |
| `Locale.US` | 数据明确属于美式英语时。对 ASCII 字母结果与 `ROOT` 相同，把它当"更具体的 ROOT"没有额外好处 |
| `Locale.forLanguageTag("tr-TR")` | 语言/地区来自配置、`Accept-Language`、BCP 47 标签时，它直接接受 `tr-TR` 这种写法 |
| `new Locale("tr", "TR")` | 老写法，与上一行等价；新代码用 `forLanguageTag` 更省事 |

土耳其语、立陶宛语的规则由**语言部分**触发（`tr`、`az`、`lt`），`Locale.US` 不会触发它们——`"I".toLowerCase(Locale.US)` 仍是 `i`。

<!-- doctest java/lang/String/CaseWhitespace.java#lower-locale-root -->
```java
String key = "ID";
System.out.println("\"ID\".toLowerCase(tr)    -> [" + key.toLowerCase(tr) + "] 不等于 \"id\"："
        + !key.toLowerCase(tr).equals("id"));
// => "ID".toLowerCase(tr)    -> [ıd] 不等于 "id"：true
System.out.println("\"ID\".toLowerCase(Locale.ROOT) -> [" + key.toLowerCase(java.util.Locale.ROOT) + "]");
// => "ID".toLowerCase(Locale.ROOT) -> [id]
```
<!-- /doctest -->

<!-- doctest java/lang/String/CaseWhitespace.java#lower-locale-choice -->
```java
java.util.Locale trTag = java.util.Locale.forLanguageTag("tr-TR");
String boxedI = "I";
System.out.println("\"I\".toLowerCase(ROOT)  -> " + boxedI.toLowerCase(java.util.Locale.ROOT));
// => "I".toLowerCase(ROOT)  -> i
System.out.println("\"I\".toLowerCase(US)    -> " + boxedI.toLowerCase(java.util.Locale.US));
// => "I".toLowerCase(US)    -> i
System.out.println("\"I\".toLowerCase(tr-TR) -> U+"
        + Integer.toHexString(boxedI.toLowerCase(trTag).charAt(0)) + "（不是 i）");
// => "I".toLowerCase(tr-TR) -> U+131（不是 i）
try {
    boxedI.toLowerCase((java.util.Locale) null);
} catch (NullPointerException e) {
    System.out.println("locale 传 null -> " + e.getClass().getSimpleName());
// => locale 传 null -> NullPointerException
}
```
<!-- /doctest -->

<!-- doctest java/lang/String/CaseWhitespace.java#lower-locale-tr-dotted-i -->
```java
String capDottedI = "\u0130"; // İ
String rootLower = capDottedI.toLowerCase(java.util.Locale.ROOT);
String trLower = capDottedI.toLowerCase(java.util.Locale.forLanguageTag("tr-TR"));
System.out.println("'İ'.toLowerCase(ROOT)  -> 长度 " + rootLower.length() + "，码点 U+"
        + Integer.toHexString(rootLower.charAt(0)) + " U+" + Integer.toHexString(rootLower.charAt(1)));
// => 'İ'.toLowerCase(ROOT)  -> 长度 2，码点 U+69 U+307
System.out.println("'İ'.toLowerCase(tr-TR) -> 长度 " + trLower.length() + "，码点 U+"
        + Integer.toHexString(trLower.charAt(0)));
// => 'İ'.toLowerCase(tr-TR) -> 长度 1，码点 U+69

// ---------- toUpperCase ----------
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#toUpperCase}} —— 对称的大写转换，`ß` 变 `SS` 同样会变长
- {{Jref java.lang.String#equalsIgnoreCase}} —— 逐字符的大小写不敏感比较，不做多对一映射
- {{Jref java.lang.String#compareToIgnoreCase}} —— 忽略大小写排序

### toString() {#toString}

`String` 的 **`toString()`** 方法直接返回这个字符串对象本身，不做任何转换或复制。

```java
public String toString()
```

**返回值**

永远返回 `this`，所以 `s.toString() == s` 为 `true`。无参数，不抛异常。

`Object.toString()` 默认返回"类名@哈希"，`String` 覆写它只是为了符合"字符串的字符串表示就是自己"这个直觉。方法体就一句 `return this;`，因此没有拷贝开销。

由此可以推出几条实践上的结论：

- **不用为了"变成字符串"再调一次**。`s` 本身已经是 `String`，`s.toString()` 是冗余的，只会让代码更长。
- **传给需要 `Object` 或 `CharSequence` 的 API 是零成本的**。`System.out.println(s)`、`log.info(s)`、`StringBuilder.append(s)` 内部都会调到它，但拿到的就是同一个对象，不产生副本。
- **`null` 上调用会抛 `NullPointerException`**。想要 `null` 安全的转换用 {{Jref java.lang.String#valueOf-Object}}，它对 `null` 返回字符串 `"null"`。
- **覆写 `equals` 的类通常也覆写 `toString`**，`String` 是最简单的示范：内容一样，`toString` 的结果就一样，两个不同实例的 `toString()` 返回值 `equals` 为 `true`（但 `==` 为 `false`，因为各自返回自己的 `this`）。

**示例**

**返回的就是 this**

<!-- doctest java/lang/String/CharAccess.java#toString-identity -->
```java
String t = "hi";
String u = new String("hi");
System.out.println("t.toString() == t -> " + (t.toString() == t));
// => t.toString() == t -> true
System.out.println("u.toString() == u -> " + (u.toString() == u));
// => u.toString() == u -> true
System.out.println("t.toString() == u -> " + (t.toString() == u) + "（内容相同，不是同一个对象）");
// => t.toString() == u -> false（内容相同，不是同一个对象）
System.out.println("t.toString().equals(u) -> " + t.toString().equals(u));
// => t.toString().equals(u) -> true
```
<!-- /doctest -->

**通过 Object 引用调用也一样**

<!-- doctest java/lang/String/CharAccess.java#toString-usage -->
```java
String v = "hello";
Object asObject = v;
System.out.println("asObject.toString() == v -> " + (asObject.toString() == v));
// => asObject.toString() == v -> true
System.out.println("asObject.toString()      -> " + asObject.toString());
// => asObject.toString()      -> hello
System.out.println("v.toString().length()    -> " + v.toString().length());
// => v.toString().length()    -> 5
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#valueOf-Object}} —— `null` 安全的转换，返回 `"null"`
- {{Jref java.lang.String#concat}} —— 拼接返回新字符串，和 `toString` 的"返回自身"形成对比
- {{Jref java.lang.String#equals}} —— 内容比较，别和引用比较混用

### toUpperCase() {#toUpperCase}

`String` 的 **`toUpperCase()`** 方法按 locale 规则把字符映射成大写，返回新字符串。两个重载只差规则从哪儿来：无参版用默认 locale，另一个用你传进来的 `Locale`。

```java
public String toUpperCase()
public String toUpperCase(Locale locale)
```

**返回值**：大写后的字符串；**没有字符需要改时返回原对象本身**（`==` 为 `true`）。个别字符映射后长度会变（`ß` → `SS`）。

**两个重载只差 locale 的来源**

| 重载 | 规则来源 | 结果稳定吗 |
|---|---|---|
| `toUpperCase()` | `Locale.getDefault()`，JVM 全局设置 | 不稳定：跟着机器和用户偏好走 |
| `toUpperCase(Locale)` | 参数 | 稳定：参数固定结果就固定 |

两者都不改原字符串（`String` 不可变）；`locale` 传 `null` 抛 `NullPointerException`。

**无参版是环境依赖的坑**

`Locale.getDefault()` 来自操作系统的区域设置，也可被启动参数 `-Duser.language` / `-Duser.country` 覆盖。开发机、CI、容器里的 `root` 账户（常见 `POSIX` locale）可能各不相同，同一行代码两边跑出的结果就可能不一样。

判断标准只有一个：这份大写结果是给机器看还是给人看。

- **机器消费**——协议字段、HTTP header 名、`Map` 键、URL 路径、文件名、缓存 key——一律写 `s.toUpperCase(Locale.ROOT)`，它是语言中立规则，任何机器上结果一致。
- **给人看的展示文本**可以用无参版（标题、提示语），用户自己的 locale 正是他期望的。

**长度可能变长**

大写映射不是一一对应的，`ß` 这类字符会变成两个：

- `ß`（U+00DF，德语 sharp s）大写是 `SS`，`"Straße".toUpperCase(Locale.ROOT)` 是 `"STRASSE"`，`length()` 从 6 变 7。这条规则在 `Locale.ROOT`、`tr`、无参版下都一样，属于 Unicode 标准映射而不是 locale 特例。
- `ﬀ`（U+FB00，ff 连字）也变成 `FF`。
- 希腊语 `ς`（词尾 sigma）大写是 `Σ`，长度不变。

`Character.toUpperCase(char)` 只做一对一映射，`Character.toUpperCase('ß')` 原样返回 `'ß'`。需要完整映射就必须走 `String`。

**不是 case folding**

大小写转换和"忽略大小写比较"不是一回事：

- {{Jref java.lang.String#equalsIgnoreCase}}、{{Jref java.lang.String#compareToIgnoreCase}} 用的都是**逐字符的简单映射**。`"ß".equalsIgnoreCase("SS")` 是 `false`（长度都不一样），而 `"ß".toUpperCase(Locale.ROOT).equals("SS")` 是 `true`。
- 想比较就先把两边转到同一方向再 `equals`，别指望 `equalsIgnoreCase` 等价于"转大写后相等"。
- 转换也不可逆：`İ` 转小写是 `i` 加结合上加点，再转大写得到 `I` 加结合上加点，已经不是原来的单个 `İ`。

**无变化时返回原对象（实现细节）**

实测 `"ABC".toUpperCase() == "ABC"` 为 `true`，本页示例也基于这个观察；但 Javadoc 没有承诺这一点，别用 `==` 判断有没有变化，要判断就写 `s.equals(s.toUpperCase(Locale.ROOT))`。

#### 默认 locale：String.toUpperCase()

**String.toUpperCase()**

<span id="toUpperCase"></span>

```java
public String toUpperCase()
```

等价于 `toUpperCase(Locale.getDefault())`。风险就是上一条：同一行代码在不同环境算出不同字符串。

实测：默认 locale 为 `tr` 时，`"i".toUpperCase()` 是 `İ`（U+0130，带点大写 I），`"id"` 变成 `"İD"`，拿去当键名就和 `"ID"` 对不上；同一时刻 `toUpperCase(Locale.ROOT)` 仍给出 `"I"`。德语 `ß` 变 `SS` 则与 locale 无关，无参版一样会变长。

<!-- doctest java/lang/String/CaseWhitespace.java#upper-basic -->
```java
System.out.println("\"Hello World\".toUpperCase() -> " + "Hello World".toUpperCase());
// => "Hello World".toUpperCase() -> HELLO WORLD
System.out.println("无变化时返回原对象 -> " + ("ABC123".toUpperCase() == "ABC123"));
// => 无变化时返回原对象 -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/CaseWhitespace.java#upper-turkish -->
```java
java.util.Locale tr3 = new java.util.Locale("tr", "TR");
System.out.println("\"i\".toUpperCase()          -> " + "i".toUpperCase());
// => "i".toUpperCase()          -> I
System.out.println("\"i\".toUpperCase(Locale.ROOT) -> " + "i".toUpperCase(java.util.Locale.ROOT));
// => "i".toUpperCase(Locale.ROOT) -> I
System.out.println("\"i\".toUpperCase(tr)         -> " + "i".toUpperCase(tr3)
        + "（\\u0130，带点 İ）");
// => "i".toUpperCase(tr)         -> İ（\u0130，带点 İ）
java.util.Locale old3 = java.util.Locale.getDefault();
java.util.Locale.setDefault(tr3);
System.out.println("默认 Locale 为 tr 时 \"i\".toUpperCase() -> " + "i".toUpperCase()
        + "，toUpperCase(Locale.ROOT) -> " + "i".toUpperCase(java.util.Locale.ROOT));
// => 默认 Locale 为 tr 时 "i".toUpperCase() -> İ，toUpperCase(Locale.ROOT) -> I
java.util.Locale.setDefault(old3);

// ---------- toUpperCase(Locale) ----------
```
<!-- /doctest -->

#### 显式 Locale：String.toUpperCase(Locale)

**String.toUpperCase(Locale locale)**

<span id="toUpperCase-Locale"></span>

```java
public String toUpperCase(Locale locale)
```

locale 决定用哪套规则，怎么选：

| 传什么 | 什么时候用 |
|---|---|
| `Locale.ROOT` | **默认答案**。语言中立，任何机器结果一致；机器消费场景一律用它 |
| `Locale.US` | 数据明确属于美式英语时。对 ASCII 字母结果与 `ROOT` 相同，把它当"更具体的 ROOT"没有额外好处 |
| `Locale.forLanguageTag("tr-TR")` | 语言/地区来自配置、`Accept-Language`、BCP 47 标签时，它直接接受 `tr-TR` 这种写法 |
| `new Locale("tr", "TR")` | 老写法，与上一行等价；新代码用 `forLanguageTag` 更省事 |

土耳其语、立陶宛语的规则由**语言部分**触发（`tr`、`az`、`lt`），`Locale.US` 不会触发它们——`"i".toUpperCase(Locale.US)` 仍是 `I`。

<!-- doctest java/lang/String/CaseWhitespace.java#upper-locale-ssharp -->
```java
String str = "Stra\u00DFe";
String up = str.toUpperCase(java.util.Locale.ROOT);
System.out.println("\"Straße\".toUpperCase(ROOT) -> [" + up + "] 长度 " + str.length()
        + " -> " + up.length() + "（ß 变 SS，变长）");
// => "Straße".toUpperCase(ROOT) -> [STRASSE] 长度 6 -> 7（ß 变 SS，变长）
```
<!-- /doctest -->

<!-- doctest java/lang/String/CaseWhitespace.java#upper-locale-choice -->
```java
java.util.Locale trTagUpper = java.util.Locale.forLanguageTag("tr-TR");
String smallI = "i";
System.out.println("\"i\".toUpperCase(ROOT)  -> " + smallI.toUpperCase(java.util.Locale.ROOT));
// => "i".toUpperCase(ROOT)  -> I
System.out.println("\"i\".toUpperCase(US)    -> " + smallI.toUpperCase(java.util.Locale.US));
// => "i".toUpperCase(US)    -> I
System.out.println("\"i\".toUpperCase(tr-TR) -> U+"
        + Integer.toHexString(smallI.toUpperCase(trTagUpper).charAt(0)) + "（不是 I）");
// => "i".toUpperCase(tr-TR) -> U+130（不是 I）
try {
    smallI.toUpperCase((java.util.Locale) null);
} catch (NullPointerException e) {
    System.out.println("locale 传 null -> " + e.getClass().getSimpleName());
// => locale 传 null -> NullPointerException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#toLowerCase}} —— 对称的小写转换，`İ` 变 `i` 加结合上加点同样会变长
- {{Jref java.lang.String#equalsIgnoreCase}} —— 逐字符的大小写不敏感比较，不做多对一映射
- {{Jref java.lang.String#compareToIgnoreCase}} —— 忽略大小写排序

### transform() {#transform}

`String` 的 **`transform(Function)`** 把本字符串交给给定函数处理，返回函数的结果。语义就是 `f.apply(this)`，价值在于写法能挂在链式调用的中间。

```java
public <R> R transform(Function<? super String, ? extends R> f)
```

**参数**

<dl class="api-list">
<dt><code>f</code></dt>
<dd>接收本字符串、返回结果的函数。不能为 <code>null</code>，否则抛 <code>NullPointerException</code>。</dd>
</dl>

**返回值**

`f.apply(this)` 的结果，类型由函数决定（`R`）。函数返回 `String` 就得到 `String`，返回 `Integer` 就是 `Integer`。

Java 12 起才有这个方法，Java 8 里没有它。

它存在的唯一理由是**链式调用的位置**。`s.strip().toLowerCase()` 里每一步都得是 `String` 自己的方法，中间想插一段自己的处理就没地方放；`transform` 提供一条通道：

```java
"  hi  ".transform(String::strip).transform(s -> s + "!")   // "hi!"
```

它不做任何加工，也不包装异常：函数抛什么就抛什么，返回 `null` 就是 `null`。类型参数是 `<R> R`，所以返回类型跟着函数走——`"hello".transform(String::length)` 得到 `Integer`，可以接着当数字用。

Java 8 里直接调函数即可：`f.apply(s)`、`strip(s)` 语义完全一样，`transform` 只省掉一次重新开括号。因为参数类型就是 `Function`，方法引用能用的地方它都能用。

一句话结论：不是必需的能力，是写法上的便利；读别人代码时知道它等于 `f.apply(this)` 就够了。

**示例**

**在链里插入自定义处理**

<!-- doctest java/lang/String/NewTextApi.java#transform-basic -->
```java
String raw = "  hi  ";
System.out.println("transform(String::strip) -> [" + raw.transform(String::strip) + "]");
// => transform(String::strip) -> [hi]
System.out.println("链式加后缀               -> " + raw.transform(String::strip).transform(s2 -> s2 + "!"));
// => 链式加后缀               -> hi!
try {
    raw.transform(null);
} catch (NullPointerException e) {
    System.out.println("函数为 null -> NullPointerException");
// => 函数为 null -> NullPointerException
}
```
<!-- /doctest -->

**返回值类型跟着函数走**

<!-- doctest java/lang/String/NewTextApi.java#transform-generic -->
```java
Integer len = "hello".transform(String::length);
System.out.println("String::length -> " + len + "，类型 " + len.getClass().getSimpleName());
// => String::length -> 5，类型 Integer
String upper = "abc".transform(s2 -> s2.toUpperCase() + s2.length());
System.out.println("lambda 结果    -> " + upper);
// => lambda 结果    -> ABC3
System.out.println("直接调用       -> " + "abc".toUpperCase() + 3);
// => 直接调用       -> ABC3
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#formatted}} —— 同样是方便链式写法的方法
- {{Jref java.lang.String#strip}} —— 常被当作 `transform(String::strip)` 的目标
- {{Jref java.lang.String#describeConstable}} —— 同批加入、同样很少用的方法

### translateEscapes() {#translateEscapes}

`String` 的 **`translateEscapes()`** 方法把字符串里的转义序列（`\n`、`\t`、`\\`、八进制……）按字符串字面量的规则翻译成真实字符，返回新字符串。

```java
public String translateEscapes()
```

**返回值**

翻译后的新字符串。没有转义序列时内容原样返回；含未识别的转义序列时抛 `IllegalArgumentException`。

Java 15 起才有（和文本块一起加的），Java 8 里没有它。

能识别的序列：

| 序列 | 结果 | 序列 | 结果 |
|---|---|---|---|
| `\n` | 换行 `U+000A` | `\r` | 回车 `U+000D` |
| `\t` | 制表 `U+0009` | `\b` | 退格 `U+0008` |
| `\f` | 换页 `U+000C` | `\s` | 空格 `U+0020` |
| `\'` | 单引号 | `\"` | 双引号 |
| `\\` | 反斜杠 | `\0`–`\377` | 八进制转义对应的字符 |

三个容易踩的边界：

- **未识别的序列直接抛异常，不是原样保留**。`"\q".translateEscapes()` 抛 `IllegalArgumentException`，消息以 `Invalid escape sequence: \q` 开头；结尾孤零零一个 `\` 也抛。
- **`\uXXXX` 不归它管**。unicode 转义在编译期就被编译器处理掉了，`translateEscapes()` 只处理运行期字符串里的反斜杠，所以 `"\u0041"`（6 个字符 `\`、`u`、`0`、`0`、`4`、`1`）会抛 `Invalid escape sequence: \u`。想还原 `\u4e2d` 这种写法，它做不到。
- **八进制最多吃 3 位**：首位是 `0`–`3` 时取满 3 位（上限 `\377`），首位是 `4`–`7` 时只取 2 位。`"\101"` 是 `A`；`"\400"` 只吃 `\40`（那是空格），后面的 `0` 当普通字符，结果长度 2。

用途很具体：从配置文件、命令行参数、日志里读到的字符串通常带的是两个字符 `\` 和 `n`，需要还原成控制字符时用它。Java 8 里这类活一般交给第三方库（如 `StringEscapeUtils.unescapeJava`）或自己写循环。

**示例**

**九种常见转义**

<!-- doctest java/lang/String/NewTextApi.java#translateEscapes-basic -->
```java
String[] raws = {"\\n", "\\t", "\\'", "\\\"", "\\\\", "\\b", "\\f", "\\r", "\\s"};
StringBuilder points = new StringBuilder();
for (String raw : raws) {
    points.append(raw).append('=').append((int) raw.translateEscapes().charAt(0)).append(' ');
}
System.out.println("九个转义各自长度 1，码点 " + points.toString().trim());
// => 九个转义各自长度 1，码点 \n=10 \t=9 \'=39 \"=34 \\=92 \b=8 \f=12 \r=13 \s=32
String text = "第 1 行\\n第 2 行".translateEscapes();
System.out.println("含真实换行 -> " + text.contains("\n") + "，行数 " + text.lines().count());
// => 含真实换行 -> true，行数 2
```
<!-- /doctest -->

**八进制转义**

<!-- doctest java/lang/String/NewTextApi.java#translateEscapes-octal -->
```java
System.out.println("\\101\\102 -> " + "\\101\\102".translateEscapes());
// => \101\102 -> AB
String ctl = "\\0\\1\\7".translateEscapes();
System.out.println("\\0\\1\\7 长度 " + ctl.length() + "，码点 " + (int) ctl.charAt(0) + "/" + (int) ctl.charAt(1) + "/" + (int) ctl.charAt(2));
// => \0\1\7 长度 3，码点 0/1/7
String over = "\\400".translateEscapes();
System.out.println("\\400 长度 " + over.length() + "，码点 " + (int) over.charAt(0) + "/" + (int) over.charAt(1));
// => \400 长度 2，码点 32/48
```
<!-- /doctest -->

**未识别序列抛 IllegalArgumentException**

<!-- doctest java/lang/String/NewTextApi.java#translateEscapes-invalid -->
```java
String q;
try {
    q = "\\q".translateEscapes();
} catch (IllegalArgumentException e) {
    q = e.getClass().getSimpleName() + ": " + e.getMessage();
}
System.out.println("\\q -> " + q);
// => \q -> IllegalArgumentException: Invalid escape sequence: \q \\u0071
try {
    q = "\\u0041".translateEscapes();
} catch (IllegalArgumentException e) {
    q = e.getClass().getSimpleName() + ": " + e.getMessage();
}
System.out.println("\\u0041 -> " + q);
// => \u0041 -> IllegalArgumentException: Invalid escape sequence: \u \\u0075
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#stripIndent}} —— 文本块的另一个配套方法
- {{Jref java.lang.String#format-String-Object}} —— 用格式串生成内容，另一个"生成"入口
- {{Jref java.lang.String#lines}} —— 还原出换行之后通常要按行遍历

### trim() {#trim}

`String` 的 **`trim()`** 方法去掉字符串首尾所有码点不超过 `U+0020` 的字符，返回新字符串。它是 Java 1.0 的老方法，判定范围和现代空白概念并不一致。

```java
public String trim()
```

**返回值**

去掉首尾"码点 `<= ' '`"的字符后的字符串。首尾没有可删字符时返回原对象本身（`s.trim() == s` 为 `true`）；整个字符串都是可删字符时返回 `""`。方法无参数、不抛异常。

`trim()` 的判定条件是一个**数值比较**：`c <= ' '`（即 `U+0020` 及以下），不是"这个字符是不是空白"。所以：

| 字符 | 码点 | `c <= ' '` | `trim()` 会删吗 |
|---|---|---|---|
| 空格、`\t`、`\n`、`\r` | `U+0020` 及以下 | `true` | ✅ |
| 控制字符 `U+0000`–`U+001F` | 低于空格 | `true` | ✅（连不可见控制字符也删） |
| 全角空格 `U+3000`、EM SPACE `U+2003` | 高于空格 | `false` | ❌ |
| 不换行空格 NBSP `U+00A0` | 高于空格 | `false` | ❌ |

也就是说，"看起来是空白"的中文全角空格、NBSP **都不会被删**。要按 Unicode 空白判定，用 {{Jref java.lang.String#strip}}（Java 11，按 `Character.isWhitespace()` 判定，两者差异详见该页）。

引用语义实测：无可删时 `trim()` 返回原对象；全空白串（如 `"   "`）的 `trim()` 结果 `equals("")` 为 `true`，但它和字面量 `""` 是否同一个对象取决于 JDK 实现（同为 JDK 8，8u201 是 `true`，更新的构建是 `false`），别依赖这个。它只删首尾，不碰中间；`String` 不可变，原字符串不受影响。

**示例**

**基本用法**

<!-- doctest java/lang/String/CaseWhitespace.java#trim-basic -->
```java
String s = "  Hello  ";
System.out.println("trim -> [" + s.trim() + "] 长度 " + s.trim().length());
// => trim -> [Hello] 长度 5
System.out.println("\\t\\n 也算：[\\tHi\\n] trim -> [" + "\tHi\n".trim() + "]");
// => \t\n 也算：[\tHi\n] trim -> [Hi]
System.out.println("控制字符 \\u0001\\u001F 也被 trim 删掉：" + ("\u0001\u001FX\u001F".trim().equals("X")));
// => 控制字符 \u0001\u001F 也被 trim 删掉：true
```
<!-- /doctest -->

**判定范围：U+0020 及以下才删**

<!-- doctest java/lang/String/CaseWhitespace.java#trim-range -->
```java
String full = "\u3000X\u3000";
String nbsp = "\u00A0X\u00A0";
System.out.println("全角空格 U+3000：trim 后长度 " + full.trim().length() + "（没删）");
// => 全角空格 U+3000：trim 后长度 3（没删）
System.out.println("不换行空格 U+00A0：trim 后长度 " + nbsp.trim().length() + "（没删）");
// => 不换行空格 U+00A0：trim 后长度 3（没删）
System.out.println("同串 strip 后长度：" + full.strip().length() + " / " + nbsp.strip().length() + "（都删了）");
// => 同串 strip 后长度：1 / 3（都删了）
```
<!-- /doctest -->

**返回原对象还是新对象**

<!-- doctest java/lang/String/CaseWhitespace.java#trim-identity -->
```java
String clean = "abc";
System.out.println("无可删时返回原对象：" + (clean.trim() == clean));
// => 无可删时返回原对象：true
String all = "   ";
String r = all.trim();
System.out.println("全空白 trim 后 isEmpty()：" + r.isEmpty() + "，equals(\"\")：" + r.equals(""));
// => 全空白 trim 后 isEmpty()：true，equals("")：true

// ---------- stripLeading ----------
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#strip}} —— Java 11 的替代品，按 Unicode 空白判定，全角空格也能删
- {{Jref java.lang.String#stripLeading}} / {{Jref java.lang.String#stripTrailing}} —— 只删一侧
- {{Jref java.lang.String#isBlank}} —— 只判断"是不是全空白"，不返回新字符串

### valueOf() {#valueOf}

`String` 的 **`valueOf()`** 有 9 个签名，按参数分成三组：六种基本类型、任意对象、字符数组。它们做的是同一件事——把参数转成字符串——所以放在一页里。

相对于 `obj.toString()`，它的价值只有两点：`obj` 可以是基本类型（不必自己装箱），`obj` 为 `null` 时不崩（对象版本返回 `"null"`）。要控制宽度、精度、进制，别看它，用 {{Jref java.lang.String#format-String-Object}}。

```java
// 基本类型：每个重载对应一个包装类的 toString
public static String valueOf(boolean b)
public static String valueOf(char c)
public static String valueOf(int i)
public static String valueOf(long l)
public static String valueOf(float f)
public static String valueOf(double d)

// 任意对象：null 返回字符串 "null"
public static String valueOf(Object obj)

// 字符数组：整个数组，或其中一段
public static String valueOf(char[] data)
public static String valueOf(char[] data, int offset, int count)
```

**重载由参数的静态类型决定**

编译器只看 `x` 的声明类型，不看运行时的内容：

| 调用 | 选中的重载 | 结果 |
|---|---|---|
| `char c = 'a'; valueOf(c)` | `valueOf(char)` | `a` |
| `int i = 'a'; valueOf(i)` | `valueOf(int)` | `97` |
| `byte b = 42; valueOf(b)` | `valueOf(int)`（拓宽） | `42` |
| `String s = "a"; valueOf(s)` | `valueOf(Object)`（没有 `String` 重载） | `s` 本身 |

最后一行不是笔误：`String` 没有专门的重载，它走 `Object` 版本，而 `String.toString()` 返回 `this`，所以 `String.valueOf((Object) s) == s` 为 `true`。

**null：只有 Object 重载是安全的**

| 传入 | 选中的重载 | 结果 |
|---|---|---|
| `(Object) null` | `valueOf(Object)` | 字符串 `"null"` |
| `(String) null` | `valueOf(Object)` | `"null"` |
| `null` 字面量 | `valueOf(char[])` | 运行时 `NullPointerException` |
| `(char[]) null` | `valueOf(char[])` | `NullPointerException` |

原因是重载解析：字面量 `null` 同时匹配 `Object` 和 `char[]`，`char[]` 更具体，编译器选了数组版本。**`String.valueOf(null)` 能编过、会崩**，要 `"null"` 文本必须显式写成 `(Object) null`。这是这一族方法最常踩的坑。

`valueOf(Object)` 里还有一层细节：它返回 `obj.toString()` 的结果，如果某个 `toString()` 自己返回了 `null`，这里也直接返回 `null` 引用，不会替换成 `"null"`。

**数组不会展开**

`valueOf((Object) arr)` 和字符串拼接 `"x" + arr` 都走 `Object.toString()`，输出 `[I@1b6d3586` 这种「类型 + 哈希」，哈希每次运行都不同。`char[]` 只有在参数的静态类型是 `char[]` 时才被当作字符内容，一转型就退回"打印数组对象"。要看数组内容用 `Arrays.toString(arr)`。

**返回的都是新对象**

即便看起来是"现成的"结果也不在字符串池里：`String.valueOf(1) == "1"` 为 `false`，比较一律用 `equals`。`char[]` 版本还会复制数组，调用后改数组不影响已返回的字符串。

**与 `+`、`toString()`、`format()` 的分工**

- `"v=" + obj`：转换规则与 `valueOf(Object)` 一致（JLS 15.18.1），Java 8 里额外建一个 `StringBuilder`。
- `obj.toString()`：语义相同，少一层 `null` 保护，`obj` 为 `null` 直接崩。
- `String.format(...)`：需要宽度、精度、千分位、十六进制时用它；`valueOf` 只给"最短的正确表示"，浮点数会出 `1.0E7` 这种科学计数法。

#### 对象与基本类型

**String.valueOf(Object)**

<span id="valueOf-Object"></span>

```java
public static String valueOf(Object obj)
```

`obj` 为 `null` 时返回字符串 `"null"`；否则返回 `obj.toString()`。日志、错误信息、拼接用户数据这类"不能因为一个 null 就崩"的场合用它，这也是它比 `obj.toString()` 多出来的全部价值。

注意别和字面量 `null` 搞混：`valueOf(null)` 选的不是这一版，见通用规则里的 null 表。

<!-- doctest java/lang/String/StaticFactory.java#valueOf-object -->
```java
System.out.println("valueOf((Object) null) -> " + String.valueOf((Object) null));
// => valueOf((Object) null) -> null
String nil = null;
System.out.println("拼接 null -> " + ("v=" + nil));
// => 拼接 null -> v=null
List<String> list = Arrays.asList("a", "b");
System.out.println("valueOf(list) -> " + String.valueOf((Object) list));
// => valueOf(list) -> [a, b]
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#valueOf-null-overload -->
```java
String viaNullLiteral;
try {
    viaNullLiteral = String.valueOf(null);
} catch (NullPointerException e) {
    viaNullLiteral = "抛了 NullPointerException";
}
System.out.println("String.valueOf(null)          -> " + viaNullLiteral);
// => String.valueOf(null)          -> 抛了 NullPointerException
System.out.println("String.valueOf((Object) null) -> " + String.valueOf((Object) null));
// => String.valueOf((Object) null) -> null
```
<!-- /doctest -->

**String.valueOf(boolean)**

<span id="valueOf-boolean"></span>

```java
public static String valueOf(boolean b)
```

这一节代表六个基本类型重载，其余五种（`char`、`int`、`long`、`float`、`double`）同理：签名只差类型，实现各自委托对应的包装类 `Boolean.toString`、`Character.toString`、`Integer.toString` 等，没有字符集、没有格式化。

返回值：`boolean` → `"true"` / `"false"`；`char` → 含该字符的单字符字符串；`int`、`long` → 十进制文本；`float`、`double` → 最短的、能唯一还原该值的文本，可能是 `1.0E7` 这种科学计数法，`NaN`、`Infinity`、`-Infinity` 也照样输出。

两个坑：同一个 `'a'`，声明成 `char` 得到 `a`、声明成 `int` 得到 `97`（见通用规则的重载表）；浮点输出**不是格式化结果**，`0.1F` 打印 `0.1` 但 `1e7` 打印 `1.0E7`，要固定小数位得交给 `format`。

<!-- doctest java/lang/String/StaticFactory.java#valueOf-primitive -->
```java
System.out.println("boolean -> " + String.valueOf(true));
// => boolean -> true
System.out.println("char    -> " + String.valueOf('a'));
// => char    -> a
System.out.println("int     -> " + String.valueOf(42));
// => int     -> 42
System.out.println("long    -> " + String.valueOf(1234567890123L));
// => long    -> 1234567890123
System.out.println("float   -> " + String.valueOf(0.1F));
// => float   -> 0.1
System.out.println("double  -> " + String.valueOf(1.0E20));
// => double  -> 1.0E20
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#valueOf-primitive-format -->
```java
System.out.println("double 1e-3  -> " + String.valueOf(1e-3));
// => double 1e-3  -> 0.001
System.out.println("double 1e7   -> " + String.valueOf(1e7));
// => double 1e7   -> 1.0E7
System.out.println("double 0.1   -> " + String.valueOf(0.1));
// => double 0.1   -> 0.1
System.out.println("valueOf(1) == \"1\" -> " + (String.valueOf(1) == "1"));
// => valueOf(1) == "1" -> false
```
<!-- /doctest -->

#### 字符数组

**String.valueOf(char[])**

<span id="valueOf-char"></span>

```java
public static String valueOf(char[] data)
```

整个数组拷贝成字符串，长度等于 `data.length`，等价于 `new String(data)`，也等价于 {{Jref java.lang.String#copyValueOf-char}}——三个写法内容逐字符相同。

`data` 为 `null` 抛 `NullPointerException`，空数组返回 `""`。因为内部做了拷贝，之后改数组不会影响返回值。

<!-- doctest java/lang/String/StaticFactory.java#valueOf-char-array -->
```java
char[] data = {'j', 'a', 'v', 'a'};
String made = String.valueOf(data);
data[0] = 'J';
System.out.println("valueOf(char[])       -> " + made);
// => valueOf(char[])       -> java
System.out.println("改数组后 made         -> " + made);
// => 改数组后 made         -> java
System.out.println("改数组后 data         -> " + Arrays.toString(data));
// => 改数组后 data         -> [J, a, v, a]
System.out.println("valueOf((Object) data) -> " + String.valueOf((Object) data).startsWith("[C@"));
// => valueOf((Object) data) -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#valueOf-char-array-null -->
```java
try {
    String.valueOf((char[]) null);
} catch (NullPointerException e) {
    System.out.println("valueOf((char[]) null) -> NullPointerException");
// => valueOf((char[]) null) -> NullPointerException
}
System.out.println("空数组                 -> [" + String.valueOf(new char[0]) + "]");
// => 空数组                 -> []
```
<!-- /doctest -->

**String.valueOf(char[], int, int)**

<span id="valueOf-char-int-int"></span>

```java
public static String valueOf(char[] data, int offset, int count)
```

取 `[offset, offset + count)`。三个参数：`data` 不能为 `null`；`offset` 是起点下标（含）；`count` 是**长度**，不是结束下标。

这个参数形状和 `String` 里最常用的切片写法相反——`substring(begin, end)`、`getChars(srcBegin, srcEnd, ...)` 都是「起点 + 终点」。把 `substring` 的习惯搬过来写 `valueOf(data, 1, 4)` 不会报错（只要不越界），只是多拿一个字符，编译器帮不上忙。

`count` 为 0 返回空串。`offset < 0`、`count < 0`、`offset + count > data.length` 抛 `StringIndexOutOfBoundsException`；`data` 为 `null` 抛 `NullPointerException`。

<!-- doctest java/lang/String/StaticFactory.java#valueOf-char-range -->
```java
char[] data2 = "hello".toCharArray();
System.out.println("offset 1, count 3 -> " + String.valueOf(data2, 1, 3));
// => offset 1, count 3 -> ell
System.out.println("count 0           -> [" + String.valueOf(data2, 5, 0) + "]");
// => count 0           -> []
System.out.println("offset 0, count 5 -> " + String.valueOf(data2, 0, 5));
// => offset 0, count 5 -> hello
```
<!-- /doctest -->

<!-- doctest java/lang/String/StaticFactory.java#valueOf-char-range-bounds -->
```java
char[] data3 = "hello".toCharArray();
try { String.valueOf(data3, 3, 3); } catch (StringIndexOutOfBoundsException e) {
    System.out.println("offset+count>length -> StringIndexOutOfBoundsException");
// => offset+count>length -> StringIndexOutOfBoundsException
}
try { String.valueOf(data3, -1, 2); } catch (StringIndexOutOfBoundsException e) {
    System.out.println("offset<0            -> StringIndexOutOfBoundsException");
// => offset<0            -> StringIndexOutOfBoundsException
}
try { String.valueOf((char[]) null, 0, 1); } catch (NullPointerException e) {
    System.out.println("data 为 null        -> NullPointerException");
// => data 为 null        -> NullPointerException
}
```
<!-- /doctest -->

**参见**

- {{Jref java.lang.String#copyValueOf-char}} —— 与 `valueOf(char[])` 完全等价的老名字
- {{Jref java.lang.String#toString}} —— 实例方法，返回自身；在 `null` 上调用会抛异常
- {{Jref java.lang.String#format-String-Object}} —— 需要宽度、精度、千分位时用它
- {{Jref java.lang.String#String-char}} —— 构造器写法 `new String(char[])`


## 版本兼容性

`String` 类从 JDK 1.0 就有，下面的表逐行列出全部 96 个成员的起始版本：

{{Compat java.lang.String}}

{{MemberCompat java.lang.String}}

## 参见

- [equals](#equals) —— 内容比较的正确方式
- [strip](#strip) —— 去掉首尾空白，按 `Character.isWhitespace()` 判定
