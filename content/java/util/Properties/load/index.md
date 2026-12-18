---
title: load()
compat: java.util.Properties#load
---

# load()

```java
public void load(java.io.InputStream inputStream)
public void load(java.io.Reader reader)
```

## 描述

`Properties` 的 **`load`** 从输入字节流或字符流中，以简单的面向行格式读取属性表（键和元素对），把读到的属性写入本属性表。

`load(Reader)` 从字符流读取；`load(InputStream)` 的格式与它相同，只是输入按 **ISO 8859-1** 字符编码解释，每个字节对应一个 Latin-1 字符。不在 Latin-1 范围内以及某些特殊字符，在键和元素中用 Unicode 转义（`\uXXXX`）表示。

方法返回后，指定的流仍然保持打开，不会被关闭。

### 行格式说明

属性按「行」处理，分为**自然行**（natural line）和**逻辑行**（logical line）两种。

- 自然行是以行终止符（`\n`、`\r` 或 `\r\n`）或流末尾结束的一行字符。自然行可能是空行、注释行，或者包含全部或部分键-元素对。
- 逻辑行保存一个键-元素对的全部数据；如果在行终止符前用反斜杠 `\` 转义，一个逻辑行可以跨越多个相邻的自然行。注意注释行不能这样续行：每一行注释都必须有自己的注释标记。
- 一直读取到流末尾为止。

**空白与注释**：只包含空白字符的自然行被视为空行并被忽略。注释行的第一个非空白字符是 `#` 或 `!`，注释行同样被忽略，不包含键-元素信息。除行终止符外，本格式把空格（`' '`，`\u0020`）、制表符（`'\t'`，`\u0009`）和换页符（`'\f'`，`\u000C`）视为空白。

**续行**：如果一个逻辑行跨越多条自然行，那么转义行终止符的反斜杠、行终止符本身以及下一行开头的空白都不对键或元素的值产生影响（它们被直接丢弃，不会替换成其他字符）。判断行终止符是否被转义，不能只看它前面紧挨的一个字符：行终止符前必须有**奇数个**连续的反斜杠才算被转义。由于输入从左到右处理，行终止符（或其他位置）前非零偶数个（`2n` 个）连续反斜杠，在转义处理后表示 `n` 个反斜杠。

**键与元素**：键包含从第一个非空白字符开始，直到第一个未转义的 `=`、`:` 或非行终止符的空白字符为止的所有字符（不包含该终止字符）。这些终止字符都可以通过在前面加反斜杠转义而成为键的一部分；例如 `\:\=` 表示两个字符的键 `:=`。行终止符可以用 `\r` 和 `\n` 转义序列包含在键里。键后面的空白会被跳过；如果键后面第一个非空白字符是 `=` 或 `:`，它会被忽略，其后的空白也一并跳过。行上剩下的所有字符组成对应的元素字符串；如果什么都不剩，元素就是空字符串 `""`。识别出原始的键与元素字符序列后，再按下面的规则做转义处理。

例如，下面三行都指定键 `"Truth"` 和对应的元素值 `"Beauty"`：

```text
Truth = Beauty
 Truth:Beauty
Truth                    :Beauty
```

再比如，下面几行指定单个属性：

```text
# load 读取的续行示例：
fruits                           apple, banana, pear, \
                                 cantaloupe, watermelon, \
                                 kiwi, mango
```

键是 `"fruits"`，对应的元素是 `"apple, banana, pear, cantaloupe, watermelon, kiwi, mango"`。注意每个 `\` 前面都有一个空格，这样最终结果里每个逗号后面才会保留一个空格；`\`、行终止符以及续行开头的空白只是被丢弃，并不会替换成一个或多个其他字符。

第三个例子，单独一行：

```text
cheeses
```

表示键是 `"cheeses"`，对应的元素是空字符串 `""`。

**转义规则**：键和元素中的字符可以用类似字符与字符串字面量的转义序列表示。与字符、字符串中转义序列的区别是：

- 不识别八进制转义。
- 字符序列 `\b` **不**表示退格符。
- 在无效转义字符前出现的反斜杠 `\` 不会被当作错误，反斜杠会被静默丢弃。例如 `\z` 在这里等价于单个字符 `z`；`\b` 也等价于单个字符 `b`。
- 单引号和双引号不需要转义；按上一条规则，前面带反斜杠的单引号、双引号仍然得到单引号、双引号本身。
- Unicode 转义序列中只允许出现单个 `u` 字符（即 `\uXXXX`）。

## 参数

<dl class="api-list">
<dt><code>inputStream</code></dt>
<dd>输入的字节流。每个字节按 ISO 8859-1 解释为一个字符，不会按 UTF-8 等多字节编码解码。</dd>
<dt><code>reader</code></dt>
<dd>输入的字符流。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 输入流的格式出现非法 Unicode 转义序列（`load(Reader)` 为输入中出现格式错误的 Unicode 转义） | `IllegalArgumentException` |
| 从输入流读取时发生错误 | `IOException` |

## 示例

**`load(Reader)`：注释、分隔符、续行与转义**

<!-- doctest java/util/Properties/PropertiesJob067.java#load-reader-basic -->
```java
String loadText = "# comment\n"
        + "! also comment\n"
        + "\n"
        + "name = demo\n"
        + "color:blue\n"
        + "spaced    value with spaces  \n"
        + "empty\n"
        + "continued = one, \\\n"
        + "    two, \\\n"
        + "    three\n"
        + "escaped\\:\\=key = value\n"
        + "unicode = \\u4e2d\\u6587\n";
Properties loaded = new Properties();
loaded.load(new StringReader(loadText));
List<String> loadedKeys = new ArrayList<>(loaded.stringPropertyNames());
Collections.sort(loadedKeys);
for (String k : loadedKeys) {
    System.out.println("[" + k + "] = [" + loaded.getProperty(k) + "]");
// => [color] = [blue]
// => [continued] = [one, two, three]
// => [empty] = []
// => [escaped:=key] = [value]
// => [name] = [demo]
// => [spaced] = [value with spaces  ]
// => [unicode] = [中文]
}
```
<!-- /doctest -->

**`load(InputStream)`：按 ISO 8859-1 解释字节**

<!-- doctest java/util/Properties/PropertiesJob067.java#load-input-stream -->
```java
String streamText = "name = demo\nraw = caf\u00e9\nunicode = \\u4e2d\\u6587\n";
byte[] latin1Bytes = streamText.getBytes("ISO-8859-1");
Properties loadedStream = new Properties();
loadedStream.load(new ByteArrayInputStream(latin1Bytes));
List<String> loadedStreamKeys = new ArrayList<>(loadedStream.stringPropertyNames());
Collections.sort(loadedStreamKeys);
for (String k : loadedStreamKeys) {
    System.out.println("[" + k + "] = [" + loadedStream.getProperty(k) + "]");
// => [name] = [demo]
// => [raw] = [café]
// => [unicode] = [中文]
}
```
<!-- /doctest -->

**返回后流保持打开**

<!-- doctest java/util/Properties/PropertiesJob067.java#load-stream-open -->
```java
class TrackingReader extends FilterReader {
    boolean closed = false;

    TrackingReader(Reader in) {
        super(in);
    }

    @Override
    public void close() throws IOException {
        closed = true;
        super.close();
    }
}
TrackingReader loadTracking = new TrackingReader(new StringReader("a=1\n"));
Properties loadOpen = new Properties();
loadOpen.load(loadTracking);
System.out.println("解析结果 a -> " + loadOpen.getProperty("a"));
// => 解析结果 a -> 1
System.out.println("load 后流仍打开: " + !loadTracking.closed);
// => load 后流仍打开: true
```
<!-- /doctest -->

**非法转义与读取异常**

<!-- doctest java/util/Properties/PropertiesJob067.java#load-errors -->
```java
Properties loadBadUnicode = new Properties();
try {
    loadBadUnicode.load(new StringReader("bad = \\u12G4\n"));
} catch (IllegalArgumentException e) {
    System.out.println("非法 Unicode 转义 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 非法 Unicode 转义 -> IllegalArgumentException: Malformed \uxxxx encoding.
}
class FailingReader extends Reader {
    @Override
    public int read(char[] cbuf, int off, int len) throws IOException {
        throw new IOException("read failed");
    }

    @Override
    public void close() throws IOException {
    }
}
Properties loadIo = new Properties();
try {
    loadIo.load(new FailingReader());
} catch (IOException e) {
    System.out.println("底层读取失败 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 底层读取失败 -> IOException: read failed
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#load-InputStream, java.util.Properties#load-Reader}}

## 参见

- {{Jref java.util.Properties#store}} —— 与 `load` 对应的写出方法
- {{Jref java.util.Properties#loadFromXML}} —— 从 XML 读取属性
- {{Jref java.util.Properties#getProperty-String}} —— 读取后按键取值
- [`Properties`](../index.md) —— 这个类型的全部成员
