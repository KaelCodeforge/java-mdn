---
title: Scanner(...)
compat: java.util.Scanner#constructors
---

# Scanner(...)

```java
public Scanner(java.io.File source)
public Scanner(java.io.File source, String charsetName)
public Scanner(java.io.InputStream source)
public Scanner(java.io.InputStream source, String charsetName)
public Scanner(java.nio.file.Path source)
public Scanner(java.nio.file.Path source, String charsetName)
public Scanner(Readable source)
public Scanner(java.nio.channels.ReadableByteChannel source)
public Scanner(java.nio.channels.ReadableByteChannel source, String charsetName)
public Scanner(String source)
```

## 描述

`Scanner` 的构造器组：从文件、输入流、`Path`、`Readable`、可读字节通道或字符串创建扫描器，按指定来源逐词读取并解析原始类型与字符串。

带字符集参数的重载会把来源的字节按指定字符集解码成字符；不带的版本对 `InputStream`、`ReadableByteChannel`、`File`、`Path` 使用平台的默认字符集。`Readable` 和 `String` 来源本身已经是字符，不需要字符集。构造完成后默认使用空白字符作为分隔符。

## 参数

<dl class="api-list">
<dt><code>source</code></dt>
<dd>要扫描的来源：文件、输入流、文件路径、实现 <code>Readable</code> 的字符来源、可读字节通道或字符串。</dd>
<dt><code>charsetName</code></dt>
<dd>把来源中的字节转换为字符时使用的编码类型名称，例如 <code>UTF-8</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `File` 来源不存在（`File` 构造器） | `FileNotFoundException` |
| 打开 `Path` 来源时发生 I/O 错误（`Path` 构造器） | `IOException` |
| 指定的字符集名不存在或不受支持 | `IllegalArgumentException` |
| 传入的 `source` 或 `charsetName` 为 `null` | `NullPointerException` |

## 示例

**从字符串创建**

<!-- doctest java/util/Scanner/ScannerJob027.java#constructors-string -->
```java
Scanner fromString = new Scanner("10 apple 2.5");
System.out.println("nextInt: " + fromString.nextInt());
// => nextInt: 10
System.out.println("next: " + fromString.next());
// => next: apple
System.out.println("nextDouble: " + fromString.nextDouble());
// => nextDouble: 2.5
fromString.close();
```
<!-- /doctest -->

**从输入流创建，指定与不指定字符集**

<!-- doctest java/util/Scanner/ScannerJob027.java#constructors-stream -->
```java
InputStream in = new ByteArrayInputStream("hello 42".getBytes(StandardCharsets.UTF_8));
Scanner fromStream = new Scanner(in);
System.out.println("InputStream: " + fromStream.next() + " / " + fromStream.nextInt());
// => InputStream: hello / 42
fromStream.close();
InputStream chinese = new ByteArrayInputStream("中文".getBytes("UTF-8"));
Scanner fromStreamCharset = new Scanner(chinese, "UTF-8");
System.out.println("InputStream+UTF-8: " + fromStreamCharset.next());
// => InputStream+UTF-8: 中文
fromStreamCharset.close();
```
<!-- /doctest -->

**从 Readable 与可读字节通道创建**

<!-- doctest java/util/Scanner/ScannerJob027.java#constructors-readable -->
```java
Scanner fromReader = new Scanner(new StringReader("readable 7"));
System.out.println("Readable: " + fromReader.next() + " / " + fromReader.nextInt());
// => Readable: readable / 7
fromReader.close();
ReadableByteChannel channel = Channels.newChannel(new ByteArrayInputStream("channel 8".getBytes(StandardCharsets.UTF_8)));
Scanner fromChannel = new Scanner(channel);
System.out.println("ReadableByteChannel: " + fromChannel.next() + " / " + fromChannel.nextInt());
// => ReadableByteChannel: channel / 8
fromChannel.close();
ReadableByteChannel chineseChannel = Channels.newChannel(new ByteArrayInputStream("数据".getBytes("UTF-8")));
Scanner fromChannelCharset = new Scanner(chineseChannel, "UTF-8");
System.out.println("ReadableByteChannel+UTF-8: " + fromChannelCharset.next());
// => ReadableByteChannel+UTF-8: 数据
fromChannelCharset.close();
```
<!-- /doctest -->

**从 File 与 Path 创建**

<!-- doctest java/util/Scanner/ScannerJob027.java#constructors-file -->
```java
Path file = Files.createTempFile("scanner-job027-", ".txt");
try {
    Files.write(file, "file 7".getBytes(StandardCharsets.UTF_8));
    Scanner fromFile = new Scanner(file.toFile());
    System.out.println("File: " + fromFile.next() + " / " + fromFile.nextInt());
// => File: file / 7
    fromFile.close();
    Files.write(file, "中文 8".getBytes("UTF-8"));
    Scanner fromFileCharset = new Scanner(file.toFile(), "UTF-8");
    System.out.println("File+UTF-8: " + fromFileCharset.next() + " / " + fromFileCharset.nextInt());
// => File+UTF-8: 中文 / 8
    fromFileCharset.close();
    Files.write(file, "path 9".getBytes(StandardCharsets.UTF_8));
    Scanner fromPath = new Scanner(file);
    System.out.println("Path: " + fromPath.next() + " / " + fromPath.nextInt());
// => Path: path / 9
    fromPath.close();
    Files.write(file, "路径 10".getBytes("UTF-8"));
    Scanner fromPathCharset = new Scanner(file, "UTF-8");
    System.out.println("Path+UTF-8: " + fromPathCharset.next() + " / " + fromPathCharset.nextInt());
// => Path+UTF-8: 路径 / 10
    fromPathCharset.close();
} finally {
    Files.deleteIfExists(file);
}
```
<!-- /doctest -->

**来源不存在、字符集无效与 null 来源**

<!-- doctest java/util/Scanner/ScannerJob027.java#constructors-exceptions -->
```java
Path missing = Files.createTempFile("scanner-job027-missing-", ".txt");
Files.delete(missing);
try {
    new Scanner(missing.toFile());
} catch (FileNotFoundException e) {
    System.out.println("不存在的 File: " + e.getClass().getSimpleName());
// => 不存在的 File: FileNotFoundException
}
try {
    new Scanner(missing);
} catch (IOException e) {
    System.out.println("不存在的 Path: 抛出 IOException");
// => 不存在的 Path: 抛出 IOException
}
try {
    new Scanner(new ByteArrayInputStream("x".getBytes(StandardCharsets.UTF_8)), "NoSuchCharsetXYZ");
} catch (IllegalArgumentException e) {
    System.out.println("未知字符集: " + e.getClass().getSimpleName());
// => 未知字符集: IllegalArgumentException
}
try {
    new Scanner((String) null);
} catch (NullPointerException e) {
    System.out.println("source 为 null: " + e.getClass().getSimpleName());
// => source 为 null: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#Scanner-File, java.util.Scanner#Scanner-File-String, java.util.Scanner#Scanner-InputStream, java.util.Scanner#Scanner-InputStream-String, java.util.Scanner#Scanner-Path, java.util.Scanner#Scanner-Path-String, java.util.Scanner#Scanner-Readable, java.util.Scanner#Scanner-ReadableByteChannel, java.util.Scanner#Scanner-ReadableByteChannel-String, java.util.Scanner#Scanner-String}}

## 参见

- {{Jref java.util.Scanner#close}} —— 关闭扫描器并释放来源
- {{Jref java.util.Scanner#delimiter}} —— 查看当前分隔符
- {{Jref java.util.Scanner#useDelimiter}} —— 修改分词使用的分隔符
- {{Jref java.util.Scanner#next}} —— 读取下一个 token
- [`Scanner`](../index.md) —— 这个类型的全部成员
