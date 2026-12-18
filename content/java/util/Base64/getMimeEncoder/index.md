---
title: getMimeEncoder()
compat: java.util.Base64#getMimeEncoder
---

# getMimeEncoder()

```java
public static Base64.Encoder getMimeEncoder()
public static Base64.Encoder getMimeEncoder(int lineLength, byte[] lineSeparator)
```

## 描述

返回使用 **MIME** 类型 Base64 编码方案进行编码的 `Encoder`，有两个重载：

- `getMimeEncoder()`：按默认的每行最多 76 个字符、CRLF 换行；使用 RFC 2045 表 1 的标准字母表，行之间用回车加换行（`\r\n`）分隔，编码输出末尾不追加分隔符。
- `getMimeEncoder(int lineLength, byte[] lineSeparator)`：可以自定义每行长度和行分隔符；使用同样的标准字母表，按 `lineLength`（向下取整到 4 的倍数）切分输出行，并在行之间插入 `lineSeparator`；`lineLength <= 0` 时等价于不折行（与基本编码器的输出一样）。

## 参数

<dl class="api-list">
<dt><code>lineLength</code></dt>
<dd>每个输出行的长度；会向下取整到最接近的 4 的倍数。若 <code>lineLength &lt;= 0</code>，输出不再分行。</dd>
<dt><code>lineSeparator</code></dt>
<dd>每隔 <code>lineLength</code> 个字符插入一次的行分隔符字节序列，不能为 <code>null</code>。</dd>
</dl>

## 返回值

两个重载都返回 `Base64.Encoder`：

- `getMimeEncoder()`：返回按每行不超过 76 个字符、`\r\n` 换行的编码器。
- `getMimeEncoder(int lineLength, byte[] lineSeparator)`：返回按指定 `lineLength` 和 `lineSeparator` 折行的编码器。

返回的编码器是线程安全的，可以被多个线程并发使用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `lineSeparator` 中包含「The Base64 Alphabet」（RFC 2045 表 1）里的任何字符，例如字母、数字、`+`、`/` | `IllegalArgumentException` |
| `lineSeparator` 为 `null` | `NullPointerException` |

`=` 不在 Base64 字母表中，因此不触犯第一条；但把 `=` 用作行分隔符通常没有意义。分隔符里可以放心放换行、竖线等字母表外字符。

## 示例

**默认 MIME 编码：76 字符一行、CRLF 换行**

<!-- doctest java/util/Base64/Base64Job078.java#getMimeEncoder-default -->
```java
byte[] sixtyMime = new byte[60];
Arrays.fill(sixtyMime, (byte) 'A');
String mime = Base64.getMimeEncoder().encodeToString(sixtyMime);
System.out.println("总长度: " + mime.length());
// => 总长度: 82
System.out.println("含 CRLF: " + mime.contains("\r\n"));
// => 含 CRLF: true
System.out.println("内容: [" + mime.replace("\r\n", "\\r\\n") + "]");
// => 内容: [QUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFBQUFB\r\nQUFB]
String[] mimeLines = mime.split("\r\n", -1);
System.out.println("行数: " + mimeLines.length + "，首行长度: " + mimeLines[0].length() + "，末行长度: " + mimeLines[mimeLines.length - 1].length());
// => 行数: 2，首行长度: 76，末行长度: 4
System.out.println("结尾带分隔符: " + mime.endsWith("\r\n"));
// => 结尾带分隔符: false
```
<!-- /doctest -->

60 个字节 `'A'` 编码出 80 个 Base64 字符，被折成 76 个字符加 `\r\n` 加 4 个字符两行，总长度 82；输出末尾没有多余的行分隔符。

**自定义行长度与分隔符，以及非法分隔符**

<!-- doctest java/util/Base64/Base64Job078.java#getMimeEncoder-custom -->
```java
byte[] sixtyCustom = new byte[60];
Arrays.fill(sixtyCustom, (byte) 'A');
String custom = Base64.getMimeEncoder(10, new byte[] {'|'}).encodeToString(sixtyCustom);
String[] customLines = custom.split("\\|", -1);
System.out.println("lineLength=10 向下取整到 8，行数: " + customLines.length + "，每行长度: " + customLines[0].length());
// => lineLength=10 向下取整到 8，行数: 10，每行长度: 8
System.out.println("自定义分隔符 |: " + custom.substring(0, 25) + "...");
// => 自定义分隔符 |: QUFBQUFB|QUFBQUFB|QUFBQUF...
String noLines = Base64.getMimeEncoder(0, new byte[] {'\n'}).encodeToString(sixtyCustom);
System.out.println("lineLength=0 不折行: 长度 " + noLines.length() + "，含换行 " + noLines.contains("\n"));
// => lineLength=0 不折行: 长度 80，含换行 false
try {
    Base64.getMimeEncoder(16, new byte[] {'A'});
} catch (IllegalArgumentException e) {
    System.out.println("分隔符含字母表字符抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 分隔符含字母表字符抛: IllegalArgumentException，消息: Illegal base64 line separator character 0x41
}
try {
    Base64.getMimeEncoder(16, null);
} catch (NullPointerException e) {
    System.out.println("分隔符为 null 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 分隔符为 null 抛: NullPointerException，消息: null
}
```
<!-- /doctest -->

`lineLength = 10` 向下取整为 8，于是 80 个字符被切成 10 行、每行 8 个；`lineLength = 0` 完全不折行。分隔符里放了字母 `A` 会抛 `IllegalArgumentException`，传 `null` 会抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.Base64#getMimeEncoder, java.util.Base64#getMimeEncoder-int-byte}}

## 参见

- {{Jref java.util.Base64#getMimeDecoder}} ：与 MIME 方案配对的解码器，会忽略换行和字母表外字符
- {{Jref java.util.Base64#getEncoder}} ：不折行的基本编码器
- {{Jref java.util.Base64#getUrlEncoder}} ：URL 与文件名安全编码器
- {{Jref java.util.Base64#Encoder}} ：编码器类型
- [`Base64`](../index.md) ：这个类型的全部成员
