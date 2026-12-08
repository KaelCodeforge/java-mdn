---
title: String.lines()
compat: java.lang.String#lines
---

# String.lines()

`String` 的 **`lines()`** 方法把字符串按行切成 `Stream<String>`，行终止符 `\n`、`\r\n`、`\r` 都算，切出来的每一行**不含**终止符。

## 语法

```java
public Stream<String> lines()
```

### 返回值

一个惰性求值的 `Stream<String>`，按出现顺序给出每一行。空字符串返回空流，末尾的终止符不会多切出一个空行。方法无参数、不抛异常。

## 描述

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

## 示例

### 三种行终止符都能拆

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

### 与 split("\R") 对比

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

### 空串、连续换行、流只能消费一次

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

## 版本兼容性

{{Compat java.lang.String#lines}}

## 参见

- {{Jref java.lang.String#split-String-int}} —— 用正则拆分，返回数组
- {{Jref java.lang.String#chars}} —— 另一个从 `String` 拿到流的入口
- {{Jref java.lang.String#stripIndent}} —— 处理多行字符串时通常和它一起用
