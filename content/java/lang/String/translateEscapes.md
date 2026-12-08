---
title: String.translateEscapes()
compat: java.lang.String#translateEscapes
---

# String.translateEscapes()

`String` 的 **`translateEscapes()`** 方法把字符串里的转义序列（`\n`、`\t`、`\\`、八进制……）按字符串字面量的规则翻译成真实字符，返回新字符串。

## 语法

```java
public String translateEscapes()
```

### 返回值

翻译后的新字符串。没有转义序列时内容原样返回；含未识别的转义序列时抛 `IllegalArgumentException`。

## 描述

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

## 示例

### 九种常见转义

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

### 八进制转义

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

### 未识别序列抛 IllegalArgumentException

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

## 版本兼容性

{{Compat java.lang.String#translateEscapes}}

## 参见

- {{Jref java.lang.String#stripIndent}} —— 文本块的另一个配套方法
- {{Jref java.lang.String#format-String-Object}} —— 用格式串生成内容，另一个"生成"入口
- {{Jref java.lang.String#lines}} —— 还原出换行之后通常要按行遍历
