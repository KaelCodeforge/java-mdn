---
title: String.formatted()
compat: java.lang.String#formatted
---

# String.formatted()

`String` 的 **`formatted(Object... args)`** 把本字符串当格式串，用给定参数填占位符，返回新字符串。它与 `String.format(this, args)` 完全等价。

## 语法

```java
public String formatted(Object... args)
```

### 参数

<dl class="api-list">
<dt><code>args</code></dt>
<dd>依次对应格式串里说明符的参数，可以是任意对象（基本类型自动装箱）。个数可以少于或多于实际需要。</dd>
</dl>

### 返回值

格式化后的新字符串。格式串里没有说明符时内容原样返回；空格式串返回 `""`。

## 描述

Java 15 起才有这个方法，Java 8 里没有它——那时写 `String.format("%s 有 %d 个", name, n)`。

它只是把 `String.format` 的参数顺序换了个位置：接收者成了格式串。好处是模板可以先存进变量或常量，再在链上填值：

| 写法 | 起始版本 | 说明 |
|---|---|---|
| `"%s-%d".formatted("a", 1)` | Java 15 | 实例方法 |
| `String.format("%s-%d", "a", 1)` | Java 1.5 | 静态方法，输出完全相同 |

格式说明符的语法、宽度对齐、`%n`、`%%` 这些细节与 {{Jref java.lang.String#format-String-Object}} 一模一样，用默认 `Locale`，所以千分位和小数点跟着机器区域设置走。

异常也一致，都是 `IllegalFormatException` 的非受检子类：类型不匹配（`%d` 收到 `String`）抛 `IllegalFormatConversionException`，说明符比参数多抛 `MissingFormatArgumentException`，不认识的转换符抛 `UnknownFormatConversionException`。参数为 `null` 不抛异常，`%s` 直接输出 `null`；多给的参数被静默忽略。

## 示例

### 填占位符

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

### 与 String.format 等价，以及格式化异常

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

## 版本兼容性

{{Compat java.lang.String#formatted}}

## 参见

- {{Jref java.lang.String#format-String-Object}} —— 静态版，默认 `Locale`
- {{Jref java.lang.String#format-Locale-String-Object}} —— 显式指定 `Locale`，输出稳定
- {{Jref java.lang.String#transform}} —— 另一个为了链式写法加的方法
