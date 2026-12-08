---
title: String.indent()
compat: java.lang.String#indent
---

# String.indent()

`String` 的 **`indent(int)`** 方法按给定数量调整每一行的缩进，并把行尾统一成 `\n`。

## 语法

```java
public String indent(int n)
```

### 参数

<dl class="api-list">
<dt><code>n</code></dt>
<dd>缩进调整量。正数在行首补 <code>n</code> 个空格；负数删掉每行行首最多 <code>-n</code> 个空白字符；<code>0</code> 只统一行尾。</dd>
</dl>

### 返回值

调整后的新字符串。非空输入的结果**一定**以 `\n` 结尾；输入是空串时返回 `""`。

## 描述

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

## 示例

### 正数：每行补空格，空白行也补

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

### 负数：每行删掉前导空白（tab 算 1 个）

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

### 0：只统一行尾换行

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

## 版本兼容性

{{Compat java.lang.String#indent}}

## 参见

- {{Jref java.lang.String#stripIndent}} —— 按算出来的公共缩进去缩进
- {{Jref java.lang.String#lines}} —— `indent` 内部就是按它拆行
- {{Jref java.lang.String#stripLeading}} —— 只去行首空白，不碰行尾
