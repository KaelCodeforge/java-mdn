---
title: format()
compat: java.lang.String#format
---

# format()

```java
public static String format(String format, Object... arguments)
public static String format(Locale locale, String format, Object... arguments)
```

## 描述

`String` 的 **`format()`** 按格式串把参数拼成一个新字符串。两个重载只差一件事：`Locale` 是显式传，还是干脆不给——而不给和给 `null` 又是两种不同的行为。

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

参数为 `null` 不会抛异常：`%s`、`%d`、`%f` 输出 `null`，`%b` 输出 `false`；参数比说明符多时静默忽略。

**Locale 决定数字与日期怎么写**

| 格式串 | 参数 | `Locale.US` | `Locale.GERMANY` |
|---|---|---|---|
| `%,.2f` | `1234567.891` | `1,234,567.89` | `1.234.567,89` |
| `%1$tB` | 2024-03-05 | `March` | `März` |

差异只来自分组符、小数点符号、月份与星期名，`%s`、`%x` 这类不看区域。两个细节：`Locale.FRANCE` 的整数分组符是不换行空格 `U+00A0`，肉眼和普通空格没区别但 `equals` 会失败；日期时间说明符（`%tF`、`%tc`……）还额外受 JVM 默认时区影响。

**三种 Locale 状态要分清**

| 写法 | 实际用的 Locale |
|---|---|
| `format(fmt, arguments)` | `Locale.getDefault()`，跟着机器走 |
| `format(Locale.US, fmt, arguments)` | 你给的那个，与机器无关 |
| `format((Locale) null, fmt, arguments)` | **不做本地化**，实测与 `Locale.ROOT` 一致，不跟随默认 |

第三行是最容易搞错的一条：`null` 不等于「用默认 Locale」。javadoc 的原话是 *no localization is applied*，示例里把默认 Locale 改成 `Locale.GERMANY` 再对比，`null` 的结果依然是 `1,234.50` 而不是 `1.234,50`。

另外，`null` 必须转型：`String.format(null, "%s", "x")` **编译不过**，两个重载都匹配，报「对 format 的引用不明确」。

**输出要稳定的地方一律显式传 `Locale`**：协议报文、CSV、文件名、日志解析、单元测试断言。`Locale.ROOT` 或 `Locale.US` 都行，关键是别依赖机器；只给人看的控制台提示可以跟随默认。

**实例方法版 formatted()**

`"%s-%s".formatted("a", "b")` 只是把格式串换成接收者，输出与 `String.format(...)` 完全相同，见 [formatted()](../formatted/)。如果只是拼接、不需要宽度精度，用 `+` 或 `StringBuilder` 更快。

### 使用默认 Locale 的版本

**String.format(String, Object...)**

<span id="format-String-Object"></span>

```java
public static String format(String format, Object... arguments)
```

用 `Locale.getDefault()`。机器换个区域设置，千分位、小数点、月份名都跟着变，所以它不适合产出要跨机器比对的字符串。`format` 不能为 `null`（抛 `NullPointerException`），`arguments` 可以多给。

### 指定 Locale 的版本

**String.format(Locale, String, Object...)**

<span id="format-Locale-String-Object"></span>

```java
public static String format(Locale locale, String format, Object... arguments)
```

参数顺序是 `Locale` 在前、格式串在后。要跨机器稳定就传 `Locale.ROOT` 或 `Locale.US`；`locale` 传 `(Locale) null` 得到的是「不做本地化」的结果，不是默认 Locale 的结果。

## 参数

<dl class="api-list">
<dt><code>format</code></dt>
<dd>格式串，不能为 <code>null</code>；其中 <code>%</code> 开头的说明符按格式规则替换，<code>%%</code> 表示字面 <code>%</code>。</dd>
<dt><code>arguments</code></dt>
<dd>要填入格式串的可变参数；可以比说明符多（多余的静默忽略），参数本身可以为 <code>null</code>（<code>%s</code>、<code>%d</code>、<code>%f</code> 输出 <code>null</code>，<code>%b</code> 输出 <code>false</code>）。</dd>
<dt><code>locale</code></dt>
<dd>本地化区域。传 <code>(Locale) null</code> 表示不做本地化（与 <code>Locale.ROOT</code> 一致），不是使用默认 Locale；省略该参数的重载使用 <code>Locale.getDefault()</code>。</dd>
</dl>

## 返回值

返回拼好的新字符串；格式串里没有说明符时就是它本身的内容。两个重载返回值相同。

## 异常

| 情况 | 异常 |
|---|---|
| 类型不匹配（`%d` 收到 `String`） | `IllegalFormatConversionException` |
| 说明符比参数多 | `MissingFormatArgumentException` |
| 不认识的转换符（`%q`、结尾孤零零一个 `%`） | `UnknownFormatConversionException` |
| `format` 为 `null` | `NullPointerException` |

这些都是 `java.util.IllegalFormatException` 的子类。格式串来自配置文件或用户输入时，catch 父类才不会漏。

## 示例

**String.format(String, Object...)**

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

**String.format(Locale, String, Object...)**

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

## 版本兼容性

{{Compat java.lang.String#format-Locale-String-Object, java.lang.String#format-String-Object}}

## 参见

- {{Jref java.lang.String#formatted}} —— 实例方法版，输出与 `format` 相同
- {{Jref java.lang.String#valueOf-Object}} —— 只要「最短的正确表示」、不要格式控制时用它
- {{Jref java.lang.String#toUpperCase-Locale}} —— 大小写转换同样受 `Locale` 影响
- {{Jref java.lang.String#join-CharSequence-CharSequence}} —— 纯拼接不需要格式串，它更直接
