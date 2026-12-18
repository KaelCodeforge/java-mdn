---
title: Formatter
compat: java.util.Formatter
---

# Formatter

**`Formatter`** 是 `printf` 风格格式字符串的解释器：把格式说明符、宽度、对齐、精度和区域设置套用到参数上，把结果写到指定的输出目标。

```java
public final class Formatter implements java.io.Closeable, java.io.Flushable
```

## 描述

`Formatter` 为布局对齐、数值/字符串/日期时间的通用格式以及区域相关输出提供支持。它支持常见类型，例如 `byte`、`BigDecimal` 和 `Calendar`；对任意自定义类型的有限格式化定制通过 `Formattable` 接口提供。

`Formatter` **不保证线程安全**。线程安全是可选的，需要由使用这个类方法的调用方自行负责。

`Formatter` 的格式化打印大量借鉴了 C 语言的 `printf`。格式字符串虽然与 C 相似，但为了贴合 Java 语言并利用其特性做了一些定制。此外 Java 的格式化比 C **更严格**：例如某个转换符与标志不兼容时会抛出异常，而 C 会静默忽略不适用的标志。因此格式字符串对 C 程序员来说应当是眼熟的，但不保证与 C 的格式字符串完全兼容。

### 基本用法

```java
StringBuilder sb = new StringBuilder();
// 把全部输出发送到 Appendable 对象 sb
Formatter formatter = new Formatter(sb, Locale.US);

// 显式参数索引可以重排输出
formatter.format("%4$2s %3$2s %2$2s %1$2s", "a", "b", "c", "d");
// -> " d  c  b  a"

// 把一个 Locale 作为第一个参数，可以得到区域相关的数字格式；
// 精度和宽度用来对数值四舍五入并控制对齐
formatter.format(Locale.FRANCE, "e = %+10.4f", Math.E);
// -> "e =    +2,7183"

// '(' 数值标志把负数格式化成括号而不是负号，分组分隔符会自动插入
formatter.format("Amount gained or lost since last statement: $ %(,.2f", balanceDelta);
// -> "Amount gained or lost since last statement: $ (6,217.58)"
```

常见格式化请求还提供了便捷方法，例如 `System.out.format("Local time: %tT", Calendar.getInstance())` 把格式化文本写到标准输出，`System.err.printf("Unable to open file '%1$s': %2$s", fileName, exception.getMessage())` 写到标准错误。类似 C 的 `sprintf(3)`，字符串格式化还可以用静态方法 `String.format`：

```java
Calendar c = new GregorianCalendar(1995, MAY, 23);
String s = String.format("Duke's Birthday: %1$tb %1$te, %1$tY", c);
// -> s == "Duke's Birthday: May 23, 1995"
```

整个规范分为两大部分：**概要（Summary）** 面向想快速上手的读者，**细节（Details）** 给出精确的行为规定。

### 格式字符串语法

每个产生格式化输出的方法都需要一个**格式字符串**和一个**参数列表**。格式字符串是一个 `String`，可以包含固定文本以及一个或多个内嵌的**格式说明符**。例如：

```java
Calendar c = ...;
String s = String.format("Duke's Birthday: %1$tm %1$te,%1$tY", c);
```

这里格式字符串包含三个格式说明符 `%1$tm`、`%1$te`、`%1$tY`，其余部分是固定文本。参数列表是格式字符串之后传入的全部参数，上例中只有一个 `Calendar` 对象 `c`。

格式说明符分三类语法：

| 适用参数 | 语法 |
|---|---|
| 通用、字符、数值类型 | `%[argument_index$][flags][width][.precision]conversion` |
| 日期/时间类型 | `%[argument_index$][flags][width]conversion` |
| 不对应任何参数的说明符 | `%[flags][width]conversion` |

各部分含义：

- **argument_index**：可选的十进制整数，表示参数在参数列表中的位置。第一个参数写作 `1$`，第二个写作 `2$`，依此类推。
- **flags**：可选的一组字符，用来修改输出格式。哪些标志合法取决于转换符。
- **width**：可选的正十进制整数，表示写入输出的**最少**字符数。
- **precision**：可选的非负十进制整数，通常用来限制字符数；具体含义取决于转换符。
- **conversion**：必需的字符，表示参数应当如何格式化；哪些转换符合法取决于参数的数据类型。日期/时间转换符是两字符序列，第一个是 `t` 或 `T`，第二个表示具体格式。

### 转换符

转换符分为以下几类：

- **General（通用）**：可应用于任意参数类型；
- **Character（字符）**：可应用于表示 Unicode 字符的基本类型 `char`、`Character`、`byte`、`Byte`、`short`、`Short`，以及 `Character.isValidCodePoint` 返回 `true` 的 `int` / `Integer`；
- **Numeric（数值）**：又分 **Integral（整数）**（`byte`、`Byte`、`short`、`Short`、`int`、`Integer`、`long`、`Long`、`BigInteger`，但不包括 `char` 与 `Character`）和 **Floating Point（浮点）**（`float`、`Float`、`double`、`Double`、`BigDecimal`）；
- **Date/Time（日期时间）**：可应用于能编码日期或时间的类型：`long`、`Long`、`Calendar`、`Date` 和 `TemporalAccessor`；
- **Percent（百分号）**：产生字面量 `%`；
- **Line Separator（行分隔符）**：产生平台相关的行分隔符。

支持的转换符汇总如下。大写转换符（`B`、`H`、`S`、`C`、`X`、`E`、`G`、`A`、`T`）与小写版本相同，只是结果按当前 `Locale` 的规则转换成大写，等价于对结果调用 `out.toUpperCase()`。

| 转换符 | 参数类别 | 结果 |
|---|---|---|
| `b`、`B` | 通用 | 参数为 `null` 时输出 `"false"`；参数是 `boolean` 或 `Boolean` 时输出 `String.valueOf(arg)`；否则输出 `"true"` |
| `h`、`H` | 通用 | 参数为 `null` 时输出 `"null"`；否则输出 `Integer.toHexString(arg.hashCode())` |
| `s`、`S` | 通用 | 参数为 `null` 时输出 `"null"`；如果参数实现 `Formattable` 则调用 `arg.formatTo`，否则调用 `arg.toString()` |
| `c`、`C` | 字符 | 输出一个 Unicode 字符 |
| `d` | 整数 | 十进制整数 |
| `o` | 整数 | 八进制整数 |
| `x`、`X` | 整数 | 十六进制整数 |
| `e`、`E` | 浮点 | 计算机化的科学计数法十进制数 |
| `f` | 浮点 | 十进制小数 |
| `g`、`G` | 浮点 | 根据精度和舍入后的值，在科学计数法与十进制格式之间选择 |
| `a`、`A` | 浮点 | 带有效数字和指数的十六进制浮点数；`BigDecimal` 虽然是浮点类别，但**不支持**这个转换符 |
| `t`、`T` | 日期/时间 | 日期时间转换的前缀，后接具体后缀字符 |
| `%` | 百分号 | 字面量 `%` |
| `n` | 行分隔符 | 平台相关的行分隔符 |

没有明文定义为转换符的字符都是非法的，保留给未来扩展使用。

### 日期/时间转换后缀

`t` 与 `T` 后面的后缀字符用于指定日期时间格式。它们与 GNU `date` 和 POSIX `strftime` 相似但不完全相同，并额外提供了访问 Java 特性的类型（例如 `L` 表示秒内的毫秒）。

| 后缀 | 含义 |
|---|---|
| `H` | 24 小时制的小时，两位补零，`00` 到 `23` |
| `I` | 12 小时制的小时，两位补零，`01` 到 `12` |
| `k` | 24 小时制的小时，不补零，`0` 到 `23` |
| `l` | 12 小时制的小时，不补零，`1` 到 `12` |
| `M` | 分钟，两位补零，`00` 到 `59` |
| `S` | 秒，两位补零，`00` 到 `60`（`60` 用于支持闰秒） |
| `L` | 秒内的毫秒，三位补零，`000` 到 `999` |
| `N` | 秒内的纳秒，九位补零，`000000000` 到 `999999999` |
| `p` | 区域相关的上午/下午标记，小写，如 `"am"`、`"pm"`；前缀 `T` 会强制转为大写 |
| `z` | RFC 822 风格的 GMT 数字时区偏移，如 `-0800`，会按夏令时调整 |
| `Z` | 时区缩写字符串，会按夏令时调整；`Formatter` 的区域会覆盖参数自身的区域（如果有） |
| `s` | 自 1970 年 1 月 1 日 00:00:00 UTC 起的秒数 |
| `Q` | 自 1970 年 1 月 1 日 00:00:00 UTC 起的毫秒数 |
| `B` | 区域相关的完整月份名，如 `"January"` |
| `b`、`h` | 区域相关的缩写月份名，如 `"Jan"` |
| `A` | 区域相关的星期全名，如 `"Sunday"` |
| `a` | 区域相关的星期缩写，如 `"Sun"` |
| `C` | 四位年份除以 100，两位补零，`00` 到 `99` |
| `Y` | 年份，至少四位，必要时补零 |
| `y` | 年份的后两位，必要时补零，`00` 到 `99` |
| `j` | 一年中的第几天，三位补零，`001` 到 `366` |
| `m` | 月份，两位补零，`01` 到 `13` |
| `d` | 月中的日，两位补零，`01` 到 `31` |
| `e` | 月中的日，两位，`1` 到 `31` |
| `R` | 24 小时制时间，等价于 `"%tH:%tM"` |
| `T` | 24 小时制时间，等价于 `"%tH:%tM:%tS"` |
| `r` | 12 小时制时间，等价于 `"%tI:%tM:%tS %Tp"`；上午/下午标记的位置可能随区域变化 |
| `D` | 日期，等价于 `"%tm/%td/%ty"` |
| `F` | ISO 8601 完整日期，等价于 `"%tY-%tm-%td"` |
| `c` | 日期与时间，等价于 `"%ta %tb %td %tT %tZ %tY"`，例如 `"Sun Jul 20 16:17:00 EDT 1969"` |

没有定义为日期时间后缀的字符都是非法的。

### 标志、宽度与精度

支持的标志如下（`y` 表示该标志适用于对应参数类别，`-` 表示不适用）：

| 标志 | 通用 | 字符 | 整数 | 浮点 | 日期时间 | 说明 |
|---|---|---|---|---|---|---|
| `-` | y | y | y | y | y | 结果左对齐 |
| `#` | y¹ | - | y³ | y | - | 使用与转换符相关的替代形式 |
| `+` | - | - | y⁴ | y | - | 结果总是带正负号 |
| 空格 | - | - | y⁴ | y | - | 非负值前加一个空格 |
| `0` | - | - | y | y | - | 用前导零补足宽度 |
| `,` | - | - | y² | y⁵ | - | 使用区域相关的分组分隔符 |
| `(` | - | - | y⁴ | y⁵ | - | 把负数用括号括起来 |

脚注：¹ 取决于 `Formattable` 的定义；² 只用于 `d` 转换；³ 只用于 `o`、`x`、`X` 转换；⁴ 用于 `BigInteger` 的 `d`、`o`、`x`、`X` 转换，或用于 `byte`、`Byte`、`short`、`Short`、`int`、`Integer`、`long`、`Long` 的 `d` 转换；⁵ 只用于 `e`、`E`、`f`、`g`、`G` 转换。没有定义的标志字符都是非法的。

**宽度**是写入输出的最少字符数；行分隔符转换不适用宽度，提供宽度会抛异常。

**精度**的含义随参数类型变化：

- 通用类型：最多写入输出的字符数；
- 浮点转换 `a`、`A`、`e`、`E`、`f`：小数点后的位数；
- `g`、`G`：舍入后结果的总有效位数；
- 字符、整数、日期/时间、百分号与行分隔符转换：不适用，提供精度会抛异常。

### 参数索引

参数可以用三种方式引用：

| 方式 | 写法 | 说明 | 例子 |
|---|---|---|---|
| 显式索引 | `1$`、`2$` 等 | 按参数在列表中的位置引用，同一个参数可以引用多次 | `format("%4$s %3$s %2$s %1$s", "a", "b", "c", "d")` 输出 `"d c b a"` |
| 相对索引 | `<` 标志 | 复用前一个格式说明符所用的参数；前面没有参数时抛 `MissingFormatArgumentException` | `format("%s %s %<s %<s", "a", "b", "c", "d")` 输出 `"a b b b"`，未引用的 `"c"`、`"d"` 被忽略 |
| 普通索引 | 不写索引也不写 `<` | 每个使用普通索引的说明符依次取下一个参数，与显式索引、相对索引互不影响 | `format("%s %s %s %s", "a", "b", "c", "d")` 输出 `"a b c d"` |

三种方式可以在同一个格式字符串里混用，例如 `format("%2$s %s %<s %s", "a", "b", "c", "d")` 输出 `"b a a b"`。参数的最大数量受 Java 数组最大维度的限制；如果参数索引指向不存在的参数，会抛出 `MissingFormatArgumentException`；参数比格式说明符多时，多余的参数被忽略。

### 细节与异常

除了格式说明符相关的规则外，格式化方法还可能因为下列非法条件抛出 `IllegalFormatException` 的具体子类：

- 未定义的转换符、日期时间后缀或标志字符：`UnknownFormatConversionException` 或 `UnknownFormatFlagsException`；
- 非法的宽度或精度：`IllegalFormatWidthException` 或 `IllegalFormatPrecisionException`；
- 格式说明符里的转换符不适用于对应参数：`IllegalFormatConversionException`；
- 标志与转换符不兼容或标志组合非法：例如 `FormatFlagsConversionMismatchException`、`IllegalFormatFlagsException`；
- 参数不足或缺少宽度等：`MissingFormatArgumentException`、`MissingFormatWidthException`。

这些异常可以由 `Formatter` 的任何 `format` 方法抛出，也可以由 `String.format`、`PrintStream.printf` 这类便捷方法抛出。`BigDecimal` 的 `e`、`f` 转换在舍入时默认使用 `ROUND_HALF_UP`，未指定精度时默认 6 位小数。

除非另有说明，向本类的任何方法或构造器传入 `null` 参数都会导致 `NullPointerException`。构造函数里的例外是：`Appendable` 传 `null` 时会自动新建一个 `StringBuilder`，`Locale` 传 `null` 表示不做本地化。

## 示例

**重排参数、指定区域、带宽度与标志的数值格式化**

<!-- doctest java/util/Formatter/FormatterJob074.java#Formatter-overview -->
```java
StringBuilder sb = new StringBuilder();
Formatter formatter = new Formatter(sb, Locale.US);
formatter.format("%4$2s %3$2s %2$2s %1$2s", "a", "b", "c", "d");
System.out.println("重排参数 -> [" + sb + "]");
// => 重排参数 -> [ d  c  b  a]
formatter.format(" e = %+10.4f", Math.E);
System.out.println("数值宽度与带符号 -> [" + sb + "]");
// => 数值宽度与带符号 -> [ d  c  b  a e =    +2.7183]
formatter.format(Locale.FRANCE, " e = %+10.4f", Math.E);
System.out.println("指定法国区域 -> [" + sb + "]");
// => 指定法国区域 -> [ d  c  b  a e =    +2.7183 e =    +2,7183]
formatter.format(" 金额 $ %(,.2f", -6217.58);
System.out.println("括号负数与分组 -> [" + sb + "]");
// => 括号负数与分组 -> [ d  c  b  a e =    +2.7183 e =    +2,7183 金额 $ (6,217.58)]
```
<!-- /doctest -->

**百分号转义、显式索引与相对索引复用参数**

<!-- doctest java/util/Formatter/FormatterJob074.java#Formatter-class-doc-example -->
```java
StringBuilder out = new StringBuilder();
Formatter fmt = new Formatter(out, Locale.US);
fmt.format("占比 %s：%.1f%%", "完成", 87.5);
System.out.println("百分号转义 -> [" + out + "]");
// => 百分号转义 -> [占比 完成：87.5%]
out.setLength(0);
fmt.format("%2$s 排在 %1$s 前面，复用：%<s", "甲", "乙");
System.out.println("显式索引与 < 复用 -> [" + out + "]");
// => 显式索引与 < 复用 -> [乙 排在 甲 前面，复用：甲]
```
<!-- /doctest -->

{{Members java.util.Formatter}}

## 版本兼容性

{{Compat java.util.Formatter}}

{{MemberCompat java.util.Formatter}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`FormatterClosedException`](../FormatterClosedException/index.md)：对已关闭的 `Formatter` 调用方法时抛出的异常
- [`IllegalFormatException`](../IllegalFormatException/index.md)：格式字符串非法时抛出的异常体系的父类
- [`BigDecimalLayoutForm`](BigDecimalLayoutForm/index.md)：`Formatter` 内部用于 `BigDecimal` 布局的嵌套枚举
- [`String.format`](../../lang/String/format/index.md)：基于 `Formatter` 的便捷静态方法
