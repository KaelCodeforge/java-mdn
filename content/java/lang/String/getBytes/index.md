---
title: getBytes()
compat: java.lang.String#getBytes
---

# getBytes()

```java
public byte[] getBytes()
public byte[] getBytes(Charset charset)
public byte[] getBytes(String charsetName) throws UnsupportedEncodingException

@Deprecated
public void getBytes(int sourceBegin, int sourceEnd, byte[] destination, int destinationBegin)
```

## 描述

`String` 的 **`getBytes()`** 以字节数组的形式返回字符串的编码结果。前三个重载的差别只在「用哪个字符集」；第四个是老接口，已废弃，而且根本不是编码。

**字符集三选一**

| 写法 | 异常 | 什么时候用 |
|---|---|---|
| 不写（默认字符集） | 无 | 只有字节的生产者也用同一个默认编码、且跨机器无所谓时 |
| `Charset charset` | 无（`null` 抛 `NullPointerException`） | **推荐**：字符集是常量，编译期查得到 |
| `String charsetName` | 受检 `UnsupportedEncodingException` | 字符集名字来自配置或协议、运行时才知道 |

`Charset` 不可变、线程安全，常用值在 `StandardCharsets` 里有常量（`UTF_8`、`ISO_8859_1`、`US_ASCII`、`UTF_16`），适合放进 `static final` 复用，不必每次 `Charset.forName`。

**默认字符集不能假设**

`getBytes()` 等价于 `getBytes(Charset.defaultCharset())`。默认字符集由 `file.encoding` 决定，而它通常来自操作系统 locale：同一份代码在简体中文 Windows 上常常是 GBK，在多数 Linux / 容器里是 UTF-8。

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

`US_ASCII`、`ISO_8859_1` 装不下中文，每个不可映射的字符变成 `0x3F`（`?`），解码回来也救不回去。要事先判断能否无损，用 `charset.newEncoder().canEncode(s)`——注意不是无参的 `charset.canEncode()`，那个只回答「这个字符集支不支持编码」。

**与 getChars、toCharArray 的分工**

`getBytes` 处理的是**字节**，中间必然经过一次字符集转换；{{Jref java.lang.String#getChars}} 和 {{Jref java.lang.String#toCharArray}} 处理的是**字符**（UTF-16 代码单元），长度等于 `length()`，不涉及字符集。要字节用前者，要字符用后者。

### 编码为字节数组

**String.getBytes()**

<span id="getBytes"></span>

```java
public byte[] getBytes()
```

按默认字符集编码整个字符串，返回新数组；空串返回长度为 0 的数组（不是 `null`），方法不抛受检异常。默认值的来源与风险见通用规则里的「默认字符集不能假设」。

**String.getBytes(Charset charset)**

<span id="getBytes-Charset"></span>

```java
public byte[] getBytes(Charset charset)
```

这一族里最该用的重载：字符集是 `Charset` 对象，编译期可查，没有受检异常，也不会随运行环境漂移。`charset` 为 `null` 抛 `NullPointerException`；字符集名字拼错时错误在 `Charset.forName` 那一步就暴露，抛的是非受检的 `UnsupportedCharsetException` / `IllegalCharsetNameException`。

**String.getBytes(String charsetName)**

<span id="getBytes-String"></span>

```java
public byte[] getBytes(String charsetName) throws UnsupportedEncodingException
```

编码结果与 `getBytes(Charset.forName(charsetName))` 一样，区别只在错误处理：这里是**受检异常**，每个调用点都要 `try/catch` 或往外抛。名字大小写不敏感、支持别名（`"utf8"`、`"UTF-8"` 都行）；名字未注册或不合法都抛 `UnsupportedEncodingException`，`getMessage()` 就是你传进去的名字；`charsetName` 为 `null` 抛的是 `NullPointerException`。

字符集名字固定不变时优先用 `Charset` 版本：名字只解析一次，也不必写 `try/catch`。这个重载留给配置驱动的场景。

### 已废弃的按字符截断版本

**String.getBytes(int, int, byte[], int)　（已废弃）**

<span id="getBytes-int-int-byte-int"></span>

```java
@Deprecated
public void getBytes(int sourceBegin, int sourceEnd, byte[] destination, int destinationBegin)
```

它做的事是逐字符截断后写进目标数组：

```java
destination[destinationBegin + i] = (byte) charAt(sourceBegin + i);
```

也就是只留每个 `char` 的低 8 位。这**不是编码**：`中` 是 `U+4E2D`，只剩 `0x2D`，高 8 位的信息直接丢了，所以任何非 ASCII 字符都无法正确表示。已用 `getBytes()` 系列取代它。

区间参数与其它重载不同：`sourceBegin` / `sourceEnd` 是**字符下标**（起点 + 终点，左闭右开），而每个字符恰好写 1 个字节，所以 `destination` 至少要空出 `sourceEnd - sourceBegin` 个位置。

异常：`sourceBegin`、`sourceEnd` 越界或 `sourceBegin > sourceEnd` 抛 `StringIndexOutOfBoundsException`；`destination` 为 `null` 抛 `NullPointerException`；`destination` 空间不够抛 `ArrayIndexOutOfBoundsException`。

同样的活现在这么写：`s.substring(sourceBegin, sourceEnd).getBytes(StandardCharsets.US_ASCII)`——意图清楚，不必解释位截断。

## 参数

<dl class="api-list">
<dt><code>charset</code></dt>
<dd>编码使用的字符集，不能为 <code>null</code>；常用值在 <code>StandardCharsets</code> 里有常量。</dd>
<dt><code>charsetName</code></dt>
<dd>编码使用的字符集名字，大小写不敏感、支持别名；名字来自配置或协议时使用，不能为 <code>null</code>。</dd>
<dt><code>sourceBegin</code></dt>
<dd>已废弃重载的起始字符下标（含）。</dd>
<dt><code>sourceEnd</code></dt>
<dd>已废弃重载的结束字符下标（不含）；<code>sourceBegin</code> 与 <code>sourceEnd</code> 是左闭右开的字符下标。</dd>
<dt><code>destination</code></dt>
<dd>已废弃重载写入的目标数组，不能为 <code>null</code>；至少要有 <code>sourceEnd - sourceBegin</code> 个可用位置。</dd>
<dt><code>destinationBegin</code></dt>
<dd>已废弃重载写入 <code>destination</code> 的起始下标。</dd>
</dl>

## 返回值

- `getBytes()`：返回按默认字符集编码整个字符串得到的新 `byte[]`；空串返回长度为 0 的数组（不是 `null`）。
- `getBytes(Charset charset)`：返回按指定字符集编码得到的新 `byte[]`。
- `getBytes(String charsetName)`：返回按指定字符集名字编码得到的新 `byte[]`。
- `getBytes(int sourceBegin, int sourceEnd, byte[] destination, int destinationBegin)`（已废弃）：没有返回值，结果写入 `destination`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `getBytes(Charset)` 的 `charset` 为 `null` | `NullPointerException` |
| `getBytes(String)` 的 `charsetName` 为 `null` | `NullPointerException` |
| `getBytes(String)` 的字符集名字未注册或不被支持 | `UnsupportedEncodingException`（受检异常） |
| `getBytes(int, int, byte[], int)` 的 `sourceBegin`、`sourceEnd` 越界，或 `sourceBegin > sourceEnd` | `StringIndexOutOfBoundsException` |
| `getBytes(int, int, byte[], int)` 的 `destination` 为 `null` | `NullPointerException` |
| `getBytes(int, int, byte[], int)` 的 `destination` 空间不够 | `ArrayIndexOutOfBoundsException` |

## 示例

**String.getBytes()**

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

**String.getBytes(int, int, byte[], int)（已废弃）**

<!-- doctest java/lang/String/StaticFactory.java#getBytes-legacy -->
```java
byte[] destination = new byte[6];
"hello".getBytes(0, 3, destination, 1);
System.out.println("destination            -> " + Arrays.toString(destination));
// => destination            -> [0, 104, 101, 108, 0, 0]
byte[] one = new byte[2];
"\u4e2d".getBytes(0, 1, one, 0);
System.out.println("'中' 被截断成  -> " + Arrays.toString(one));
// => '中' 被截断成  -> [45, 0]
try {
    "hello".getBytes(0, 3, new byte[1], 0);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("destination 太短       -> ArrayIndexOutOfBoundsException");
// => destination 太短       -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#getBytes, java.lang.String#getBytes-Charset, java.lang.String#getBytes-String, java.lang.String#getBytes-int-int-byte-int}}

## 参见

- {{Jref java.lang.String#String-byte-Charset}} —— 反方向：按指定字符集把字节数组解成字符串
- {{Jref java.lang.String#toCharArray}} —— 要字符不要字节时用它
- {{Jref java.lang.String#getChars}} —— 把字符搬进已有的 `char[]`
