---
title: Formatter(...)
compat: java.util.Formatter#constructors
---

# Formatter(...)

```java
public Formatter()
public Formatter(Appendable appendable)
public Formatter(Appendable appendable, java.util.Locale locale)
public Formatter(java.io.File file)
public Formatter(java.io.File file, String charsetName)
public Formatter(java.io.File file, String charsetName, java.util.Locale locale)
public Formatter(java.util.Locale locale)
public Formatter(java.io.OutputStream outputStream)
public Formatter(java.io.OutputStream outputStream, String charsetName)
public Formatter(java.io.OutputStream outputStream, String charsetName, java.util.Locale locale)
public Formatter(java.io.PrintStream printStream)
public Formatter(String fileName)
public Formatter(String fileName, String charsetName)
public Formatter(String fileName, String charsetName, java.util.Locale locale)
```

## 描述

创建一个 `Formatter`，同时指定格式化输出的**目标**（`StringBuilder`、`Appendable`、文件、输出流或打印流）、可选的**字符集**以及可选的**区域设置**。

这些重载可以按目标分四组：

| 目标 | 重载 | 说明 |
|---|---|---|
| 内存缓冲 | `Formatter()`、`Formatter(Locale)` | 输出写入内部新建的 `StringBuilder`，可以通过 {{Jref java.util.Formatter#out}} 取得它，或通过 {{Jref java.util.Formatter#toString}} 取出内容 |
| `Appendable` | `Formatter(Appendable)`、`Formatter(Appendable, Locale)` | 输出写到给定的 `Appendable`；如果传 `null`，则自动新建一个 `StringBuilder` |
| 文件 | `Formatter(File)`、`Formatter(File, String)`、`Formatter(File, String, Locale)`、`Formatter(String)`、`Formatter(String, String)`、`Formatter(String, String, Locale)` | 输出写入指定路径的文件；文件已存在会被截断为零长度，不存在则新建。输出经过缓冲 |
| 输出流 | `Formatter(OutputStream)`、`Formatter(OutputStream, String)`、`Formatter(OutputStream, String, Locale)`、`Formatter(PrintStream)` | 输出写入给定的流并经过缓冲；`PrintStream` 版本直接把字符写到该打印流，使用打印流自己的字符集 |

各项设置的回退规则：

- **字符集**：没有提供 `charsetName` 的构造器使用当前 Java 虚拟机的默认字符集；`PrintStream` 构造器使用 `PrintStream` 自身的字符集。
- **区域**：没有提供 `locale` 的构造器使用当前虚拟机默认的 `FORMAT` 类别区域（`Locale.getDefault(Locale.Category.FORMAT)`）；显式传 `null` 则不应用本地化。
- **字符集名**：必须是受支持的字符集名，否则抛出 `UnsupportedEncodingException`。`charsetName` 传 `null` 抛 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>appendable</code></dt>
<dd>格式化输出的目标 <code>Appendable</code>。传 <code>null</code> 时会新建一个 <code>StringBuilder</code>。</dd>
<dt><code>locale</code></dt>
<dd>格式化期间应用的区域设置。传 <code>null</code> 表示不应用本地化。</dd>
<dt><code>file</code></dt>
<dd>用作格式化输出目标的文件。文件已存在时会被截断为零长度，否则新建文件；输出写入文件并经过缓冲。</dd>
<dt><code>charsetName</code></dt>
<dd>受支持的字符集名称。既出现在文件目标的构造器中，也出现在输出流目标的构造器中。</dd>
<dt><code>outputStream</code></dt>
<dd>用作格式化输出目标的输出流。输出会经过缓冲。</dd>
<dt><code>printStream</code></dt>
<dd>用作格式化输出目标的打印流。写入它的字符使用该打印流自身的字符集编码。</dd>
<dt><code>fileName</code></dt>
<dd>用作格式化输出目标的文件路径字符串。文件已存在时会被截断为零长度，否则新建文件；输出写入文件并经过缓冲。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器且 `checkWrite(file.getPath())` / `checkWrite(fileName)` 拒绝写访问 | `SecurityException` |
| 给定的文件对象或文件名不是已存在的可写普通文件，且无法新建同名普通文件，或者打开、创建文件时发生其它错误 | `FileNotFoundException` |
| 指定的字符集名称不受支持 | `UnsupportedEncodingException` |
| 传给 `PrintStream` 构造器的 `printStream` 为 `null`（或其它显式不接受 `null` 的参数传 `null`） | `NullPointerException` |

## 示例

**内存目标：无参、`Appendable` 与 `Locale` 构造器**

<!-- doctest java/util/Formatter/FormatterJob074.java#constructors-appendable -->
```java
Formatter defaultFmt = new Formatter();
System.out.println("无参构造的 out 是 StringBuilder -> "
        + (defaultFmt.out() instanceof StringBuilder));
// => 无参构造的 out 是 StringBuilder -> true
System.out.println("无参构造使用默认 FORMAT 区域 -> "
        + defaultFmt.locale().equals(Locale.getDefault(Locale.Category.FORMAT)));
// => 无参构造使用默认 FORMAT 区域 -> true

StringBuilder target = new StringBuilder();
Formatter appendableFmt = new Formatter(target);
appendableFmt.format("值=%s", "42");
System.out.println("Appendable 构造写入目标 -> [" + target + "]");
// => Appendable 构造写入目标 -> [值=42]
System.out.println("out() 返回同一个目标 -> " + (appendableFmt.out() == target));
// => out() 返回同一个目标 -> true

Formatter nullAppendableFmt = new Formatter((Appendable) null);
System.out.println("Appendable 传 null 时内部新建 StringBuilder -> "
        + (nullAppendableFmt.out() instanceof StringBuilder));
// => Appendable 传 null 时内部新建 StringBuilder -> true

StringBuilder localized = new StringBuilder();
Formatter localeFmt = new Formatter(localized, Locale.US);
localeFmt.format("%,d", 1234567);
System.out.println("Appendable+Locale -> [" + localized + "]");
// => Appendable+Locale -> [1,234,567]

Formatter nullLocaleFmt = new Formatter(new StringBuilder(), (Locale) null);
System.out.println("Locale 传 null 表示不做本地化 -> locale() = " + nullLocaleFmt.locale());
// => Locale 传 null 表示不做本地化 -> locale() = null

Formatter localeOnlyFmt = new Formatter(Locale.US);
System.out.println("Locale 构造的 out 是 StringBuilder -> "
        + (localeOnlyFmt.out() instanceof StringBuilder));
// => Locale 构造的 out 是 StringBuilder -> true
localeOnlyFmt.format("%,.1f", 1234.5);
System.out.println("Locale 构造输出 -> [" + localeOnlyFmt + "]");
// => Locale 构造输出 -> [1,234.5]
```
<!-- /doctest -->

**按文件名构造（三种字符集/区域组合）**

<!-- doctest java/util/Formatter/FormatterJob074.java#constructors-file-string -->
```java
String path1 = emptyTempPath().getPath();
Formatter strFmt = new Formatter(path1);
strFmt.format("plain=%s", "ok");
strFmt.close();
File file1 = new File(path1);
System.out.println("String 文件名（默认字符集） -> [" + readUtf8(file1) + "]");
// => String 文件名（默认字符集） -> [plain=ok]
file1.delete();

String path2 = emptyTempPath().getPath();
Formatter strCharsetFmt = new Formatter(path2, "UTF-8");
strCharsetFmt.format("中文=%s", "好");
strCharsetFmt.close();
File file2 = new File(path2);
System.out.println("String 文件名+字符集 -> [" + readUtf8(file2) + "]");
// => String 文件名+字符集 -> [中文=好]
file2.delete();

String path3 = emptyTempPath().getPath();
Formatter strAllFmt = new Formatter(path3, "UTF-8", Locale.US);
strAllFmt.format("中文=%s，千分位=%,d", "好", 12345);
strAllFmt.close();
File file3 = new File(path3);
System.out.println("String 文件名+字符集+Locale -> [" + readUtf8(file3) + "]");
// => String 文件名+字符集+Locale -> [中文=好，千分位=12,345]
file3.delete();
```
<!-- /doctest -->

**按 `File` 对象构造（三种字符集/区域组合）**

<!-- doctest java/util/Formatter/FormatterJob074.java#constructors-file-object -->
```java
File file4 = emptyTempPath();
Formatter fileFmt = new Formatter(file4);
fileFmt.format("plain=%s", "ok");
fileFmt.close();
System.out.println("File（默认字符集） -> [" + readUtf8(file4) + "]");
// => File（默认字符集） -> [plain=ok]
file4.delete();

File file5 = emptyTempPath();
Formatter fileCharsetFmt = new Formatter(file5, "UTF-8");
fileCharsetFmt.format("中文=%s", "好");
fileCharsetFmt.close();
System.out.println("File+字符集 -> [" + readUtf8(file5) + "]");
// => File+字符集 -> [中文=好]
file5.delete();

File file6 = emptyTempPath();
Formatter fileAllFmt = new Formatter(file6, "UTF-8", Locale.US);
fileAllFmt.format("中文=%s，十六进制=%x", "好", 255);
fileAllFmt.close();
System.out.println("File+字符集+Locale -> [" + readUtf8(file6) + "]");
// => File+字符集+Locale -> [中文=好，十六进制=ff]
file6.delete();
```
<!-- /doctest -->

**输出流与打印流构造器**

<!-- doctest java/util/Formatter/FormatterJob074.java#constructors-stream -->
```java
ByteArrayOutputStream out1 = new ByteArrayOutputStream();
Formatter osFmt = new Formatter(out1);
osFmt.format("plain=%s", "ok");
osFmt.close();
System.out.println("OutputStream -> [" + new String(out1.toByteArray(), "UTF-8") + "]");
// => OutputStream -> [plain=ok]

ByteArrayOutputStream out2 = new ByteArrayOutputStream();
Formatter osCharsetFmt = new Formatter(out2, "UTF-8");
osCharsetFmt.format("中文=%s", "好");
osCharsetFmt.close();
System.out.println("OutputStream+字符集 -> ["
        + new String(out2.toByteArray(), "UTF-8") + "]");
// => OutputStream+字符集 -> [中文=好]

ByteArrayOutputStream out3 = new ByteArrayOutputStream();
Formatter osLocaleFmt = new Formatter(out3, "UTF-8", Locale.US);
osLocaleFmt.format("%,d", 12345);
osLocaleFmt.close();
System.out.println("OutputStream+字符集+Locale -> ["
        + new String(out3.toByteArray(), "UTF-8") + "]");
// => OutputStream+字符集+Locale -> [12,345]

ByteArrayOutputStream out4 = new ByteArrayOutputStream();
PrintStream printStream = new PrintStream(out4, true, "UTF-8");
Formatter psFmt = new Formatter(printStream);
psFmt.format("print=%s", "ok");
psFmt.flush();
System.out.println("PrintStream -> [" + new String(out4.toByteArray(), "UTF-8") + "]");
// => PrintStream -> [print=ok]
```
<!-- /doctest -->

**失败情况：文件无法创建、字符集不支持、`PrintStream` 为 `null`**

<!-- doctest java/util/Formatter/FormatterJob074.java#constructors-errors -->
```java
File notDirectory = File.createTempFile("FormatterJob074", ".tmp");
try {
    new Formatter(new File(notDirectory, "child.txt"));
} catch (FileNotFoundException e) {
    System.out.println("父路径不是目录 -> " + e.getClass().getSimpleName());
// => 父路径不是目录 -> FileNotFoundException
}
notDirectory.delete();
try {
    new Formatter(new ByteArrayOutputStream(), "NO-SUCH-074");
} catch (UnsupportedEncodingException e) {
    System.out.println("不支持的字符集 -> " + e.getClass().getSimpleName());
// => 不支持的字符集 -> UnsupportedEncodingException
}
try {
    new Formatter((PrintStream) null);
} catch (NullPointerException e) {
    System.out.println("PrintStream 传 null -> " + e.getClass().getSimpleName());
// => PrintStream 传 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Formatter#Formatter, java.util.Formatter#Formatter-Appendable, java.util.Formatter#Formatter-Appendable-Locale, java.util.Formatter#Formatter-File, java.util.Formatter#Formatter-File-String, java.util.Formatter#Formatter-File-String-Locale, java.util.Formatter#Formatter-Locale, java.util.Formatter#Formatter-OutputStream, java.util.Formatter#Formatter-OutputStream-String, java.util.Formatter#Formatter-OutputStream-String-Locale, java.util.Formatter#Formatter-PrintStream, java.util.Formatter#Formatter-String, java.util.Formatter#Formatter-String-String, java.util.Formatter#Formatter-String-String-Locale}}

## 参见

- {{Jref java.util.Formatter#format}}：向这个 `Formatter` 写入格式化内容
- {{Jref java.util.Formatter#out}}：读取输出目标
- {{Jref java.util.Formatter#close}}：关闭 `Formatter` 并释放文件等资源
- [`Formatter`](../index.md)：这个类型的全部成员
