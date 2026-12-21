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
| `H` | 24 小时制的小时，两位补零，`00` 到 `23`；`00` 对应午夜 |
| `I` | 12 小时制的小时，两位补零，`01` 到 `12`；`01` 对应一点钟（上午或下午） |
| `k` | 24 小时制的小时，不补零，`0` 到 `23`；`0` 对应午夜 |
| `l` | 12 小时制的小时，不补零，`1` 到 `12`；`1` 对应一点钟（上午或下午） |
| `M` | 分钟，两位补零，`00` 到 `59` |
| `S` | 秒，两位补零，`00` 到 `60`（`60` 用于支持闰秒） |
| `L` | 秒内的毫秒，三位补零，`000` 到 `999` |
| `N` | 秒内的纳秒，九位补零，`000000000` 到 `999999999`；该值的精度受底层操作系统或硬件分辨率的限制 |
| `p` | 区域相关的上午/下午标记，小写，如 `"am"`、`"pm"`；前缀 `T` 会强制转为大写。注意 `p` 产生小写输出，这一点与产生大写输出的 GNU `date` 和 POSIX `strftime(3c)` 不同 |
| `z` | RFC 822 风格的 GMT 数字时区偏移，如 `-0800`，会按夏令时调整；对于 `long`、`Long` 和 `Date`，使用的时区是此 Java 虚拟机实例的默认时区 |
| `Z` | 时区缩写字符串，会按夏令时调整；对于 `long`、`Long` 和 `Date`，使用的时区是此 Java 虚拟机实例的默认时区；`Formatter` 的区域会覆盖参数自身的区域（如果有） |
| `s` | 自 1970 年 1 月 1 日 00:00:00 UTC 起的秒数，范围为 `Long.MIN_VALUE/1000` 到 `Long.MAX_VALUE/1000` |
| `Q` | 自 1970 年 1 月 1 日 00:00:00 UTC 起的毫秒数，范围为 `Long.MIN_VALUE` 到 `Long.MAX_VALUE`；该值的精度受底层操作系统或硬件分辨率的限制 |
| `B` | 区域相关的完整月份名，如 `"January"` |
| `b`、`h` | 区域相关的缩写月份名，如 `"Jan"` |
| `A` | 区域相关的星期全名，如 `"Sunday"` |
| `a` | 区域相关的星期缩写，如 `"Sun"` |
| `C` | 四位年份除以 100，两位补零，`00` 到 `99` |
| `Y` | 年份，至少四位，必要时补零；例如格里高利历中 `0092` 等于公元 `92` 年 |
| `y` | 年份的后两位，必要时补零，`00` 到 `99` |
| `j` | 一年中的第几天，三位补零，`001` 到 `366`（格里高利历）；`001` 对应一年的第一天 |
| `m` | 月份，两位补零，`01` 到 `13`；`01` 是一年的第一个月，`13` 是支持阴历所需的特殊值 |
| `d` | 月中的日，两位补零，`01` 到 `31`；`01` 是一个月的第一天 |
| `e` | 月中的日，两位，`1` 到 `31`；`1` 是一个月的第一天 |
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

另一种按位置引用参数的方式是使用 `<`（`'\u003c'`）标志，它使前一个格式说明符所用的参数被重新使用。例如下面两条语句会产生相同的字符串：

```java
Calendar c = ...;
String s1 = String.format("Duke's Birthday: %1$tm %1$te,%1$tY", c);

String s2 = String.format("Duke's Birthday: %1$tm %<te,%<tY", c);
```

### 细节与异常

除了格式说明符相关的规则外，格式化方法还可能因为下列非法条件抛出 `IllegalFormatException` 的具体子类：

- 未定义的转换符、日期时间后缀或标志字符：`UnknownFormatConversionException` 或 `UnknownFormatFlagsException`；
- 非法的宽度或精度：`IllegalFormatWidthException` 或 `IllegalFormatPrecisionException`；
- 格式说明符里的转换符不适用于对应参数：`IllegalFormatConversionException`；
- 标志与转换符不兼容或标志组合非法：例如 `FormatFlagsConversionMismatchException`、`IllegalFormatFlagsException`；
- 参数不足或缺少宽度等：`MissingFormatArgumentException`、`MissingFormatWidthException`。

这些异常可以由 `Formatter` 的任何 `format` 方法抛出，也可以由 `String.format`、`PrintStream.printf` 这类便捷方法抛出。`BigDecimal` 的 `e`、`f` 转换在舍入时默认使用 `ROUND_HALF_UP`，未指定精度时默认 6 位小数。

除非另有说明，向本类的任何方法或构造器传入 `null` 参数都会导致 `NullPointerException`。构造函数里的例外是：`Appendable` 传 `null` 时会自动新建一个 `StringBuilder`，`Locale` 传 `null` 表示不做本地化。

### 细节：总则

本节给出格式化的行为细节，包括条件与异常、支持的数据类型、本地化，以及标志、转换符和数据类型之间的交互。关于格式化概念的概览，请参阅上面的**概要（Summary）**。

任何未明确定义为转换符、日期/时间转换后缀或标志的字符都是非法的，保留给未来扩展使用。在格式字符串中使用这类字符会导致抛出 `UnknownFormatConversionException` 或 `UnknownFormatFlagsException`。

如果格式说明符包含的宽度或精度值非法，或者以其他方式不受支持，则分别抛出 `IllegalFormatWidthException` 或 `IllegalFormatPrecisionException`。

如果格式说明符包含的转换符不适用于对应参数，则抛出 `IllegalFormatConversionException`。

上述所有异常都可能由 `Formatter` 的任何 `format` 方法抛出，也可能由任何 `format` 便捷方法（例如 `String.format` 和 `PrintStream.printf`）抛出。

由大写字符（即 `'B'`、`'H'`、`'S'`、`'C'`、`'X'`、`'E'`、`'G'`、`'A'` 和 `'T'`）表示的转换符与对应的小写转换符相同，只是结果会按当前 `Locale` 的规则转换为大写。结果等价于调用 `out.toUpperCase()`。

### 细节：通用转换（General）

以下通用转换可应用于任意参数类型：

| 转换符 | 字符 | 说明 |
|---|---|---|
| `'b'` | `'\u0062'` | 产生 `Boolean.toString(boolean)` 返回的 `"true"` 或 `"false"`。如果参数为 `null`，结果为 `"false"`；如果参数是 `boolean` 或 `Boolean`，结果为 `String.valueOf()` 返回的字符串；否则结果为 `"true"`。如果给出 `#` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'B'` | `'\u0042'` | `'b'` 的大写变体。 |
| `'h'` | `'\u0068'` | 产生表示对象哈希码值的字符串。如果参数 `arg` 为 `null`，结果为 `"null"`；否则通过调用 `Integer.toHexString(arg.hashCode())` 获得结果。如果给出 `#` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'H'` | `'\u0048'` | `'h'` 的大写变体。 |
| `'s'` | `'\u0073'` | 产生一个字符串。如果参数为 `null`，结果为 `"null"`；如果参数实现 `Formattable`，则调用其 `formatTo` 方法；否则通过调用参数的 `toString()` 方法获得结果。如果给出 `#` 标志且参数不是 `Formattable`，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'S'` | `'\u0053'` | `'s'` 的大写变体。 |

以下标志适用于通用转换：

| 标志 | 字符 | 说明 |
|---|---|---|
| `'-'` | `'\u002d'` | 左对齐输出。按需在转换值末尾添加空格（`'\u0020'`），以填满字段的最小宽度。如果未提供宽度，则抛出 `MissingFormatWidthException`。如果不给出该标志，则输出右对齐。 |
| `'#'` | `'\u0023'` | 要求输出使用替代形式。形式的定义由转换符指定。 |

**宽度**是写入输出的最少字符数。如果转换值的长度小于宽度，输出将用空格（`'\u0020'`）填充，直到总字符数等于宽度。默认在左侧填充；如果给出 `'-'` 标志，则在右侧填充。如果未指定宽度，则没有最小值。

**精度**是写入输出的最大字符数。精度在宽度之前应用，因此即使宽度大于精度，输出也会被截断为 `precision` 个字符。如果未指定精度，则对字符数没有显式限制。

### 细节：字符转换（Character）

此转换可应用于 `char` 和 `Character`。当 `Character.isValidCodePoint` 返回 `true` 时，它也可应用于 `byte`、`Byte`、`short`、`Short`、`int` 和 `Integer`。如果返回 `false`，则抛出 `IllegalFormatCodePointException`。

| 转换符 | 字符 | 说明 |
|---|---|---|
| `'c'` | `'\u0063'` | 按 Unicode 字符表示中所述，把参数格式化为 Unicode 字符。当参数表示补充字符时，结果可能多于一个 16 位 `char`。如果给出 `#` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'C'` | `'\u0043'` | `'c'` 的大写变体。 |

为**通用转换**定义的 `'-'` 标志适用。如果给出 `#` 标志，则抛出 `FormatFlagsConversionMismatchException`。

宽度的定义与**通用转换**相同。

精度不适用。如果指定精度，则抛出 `IllegalFormatPrecisionException`。

### 细节：数值转换（Numeric）

数值转换分为以下类别：

1. **Byte、Short、Integer 和 Long**
2. **BigInteger**
3. **Float 和 Double**
4. **BigDecimal**

数值类型按照以下算法格式化。

#### 数字本地化算法

在取得整数部分、小数部分和指数（视数据类型而定）的数字之后，应用以下变换：

1. 字符串中的每个数字字符 `d` 替换为相对于当前区域零数字 `z` 计算出的区域相关数字，即 `d - '0' + z`。
2. 如果存在小数点，则替换为区域相关的小数分隔符。
3. 如果给出 `','`（`'\u002c'`）标志，则从最低有效位到最高有效位扫描字符串的整数部分，按区域的**分组大小**所定义的间隔插入区域相关的分组分隔符。
4. 如果给出 `'0'` 标志，则在符号字符（如果有）之后、第一个非零数字之前插入区域相关的零数字，直到字符串长度等于请求的字段宽度。
5. 如果值为负且给出 `'('` 标志，则前置 `'('`（`'\u0028'`）并追加 `')'`（`'\u0029'`）。
6. 如果值为负（或浮点负零）且未给出 `'('` 标志，则前置 `'-'`（`'\u002d'`）。
7. 如果给出 `'+'` 标志且值为正或零（或浮点正零），则前置 `'+'`（`'\u002b'`）。

如果值为 NaN 或正无穷，将分别输出字面字符串 `"NaN"` 或 `"Infinity"`。如果值为负无穷，则在给出 `'('` 标志时输出 `"(Infinity)"`，否则输出 `"-Infinity"`。这些值不做本地化。

### 细节：Byte、Short、Integer 和 Long

以下转换可应用于 `byte`、`Byte`、`short`、`Short`、`int`、`Integer`、`long` 和 `Long`。

| 转换符 | 字符 | 说明 |
|---|---|---|
| `'d'` | `'\u0064'` | 将参数格式化为十进制整数，应用**本地化算法**。如果给出 `'0'` 标志且值为负，零填充出现在符号之后。如果给出 `'#'` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'o'` | `'\u006f'` | 将参数格式化为八进制整数，不做本地化。如果 `x` 为负，结果是通过给该值加上 2ⁿ 得到的无符号值，其中 `n` 是该类型的位数，由 `Byte`、`Short`、`Integer` 或 `Long` 类中相应的静态 `SIZE` 字段返回。如果给出 `'#'` 标志，输出将始终以基数指示符 `'0'` 开头。如果给出 `'0'` 标志，则在符号指示之后用前导零填充到字段宽度。如果给出 `'('`、`'+'`、空格或 `','` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'x'` | `'\u0078'` | 将参数格式化为十六进制整数，不做本地化。如果 `x` 为负，结果是通过给该值加上 2ⁿ 得到的无符号值，其中 `n` 是该类型的位数，由 `Byte`、`Short`、`Integer` 或 `Long` 类中相应的静态 `SIZE` 字段返回。如果给出 `'#'` 标志，输出将始终以基数指示符 `"0x"` 开头。如果给出 `'0'` 标志，则在基数指示符或符号（如果存在）之后用前导零填充到字段宽度。如果给出 `'('`、空格、`'+'` 或 `','` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'X'` | `'\u0058'` | `'x'` 的大写变体。表示数字的整个字符串都会转换为大写，包括 `'x'`（如果有）和所有十六进制数字 `'a'`–`'f'`（`'\u0061'`–`'\u0066'`）。 |

如果转换符为 `'o'`、`'x'` 或 `'X'`，且同时给出 `'#'` 和 `'0'` 标志，则结果将包含基数指示符（八进制为 `'0'`，十六进制为 `"0x"` 或 `"0X"`）、若干零（由宽度决定）以及数值。

如果未给出 `'-'` 标志，空格填充出现在符号之前。

以下标志适用于数值整数转换：

| 标志 | 字符 | 说明 |
|---|---|---|
| `'+'` | `'\u002b'` | 要求所有正数的输出包含正号。如果未给出该标志，则只有负值包含符号。如果同时给出 `'+'` 和空格标志，则抛出 `IllegalFormatFlagsException`。 |
| 空格 | `'\u0020'` | 要求非负值的输出包含一个额外空格（`'\u0020'`）。如果同时给出 `'+'` 和空格标志，则抛出 `IllegalFormatFlagsException`。 |
| `'0'` | `'\u0030'` | 要求在符号或基数指示符之后用前导零填充到最小字段宽度（转换 NaN 或无穷时除外）。如果未提供宽度，则抛出 `MissingFormatWidthException`。如果同时给出 `'-'` 和 `'0'` 标志，则抛出 `IllegalFormatFlagsException`。 |
| `','` | `'\u002c'` | 要求按本地化算法的“分组”一节所述，包含区域相关的分组分隔符。 |
| `'('` | `'\u0028'` | 要求对负值前置 `'('`（`'\u0028'`）并追加 `')'`（`'\u0029'`）。 |

如果未给出任何标志，默认格式化如下：

- 输出在 `width` 内右对齐；
- 负数以 `'-'`（`'\u002d'`）开头；
- 正数和零不包含符号或额外的前导空格；
- 不包含分组分隔符。

**宽度**是写入输出的最少字符数，包括符号、数字、分组分隔符、基数指示符和括号。如果转换值的长度小于宽度，输出将用空格（`'\u0020'`）填充，直到总字符数等于宽度。默认在左侧填充；如果给出 `'-'` 标志，则在右侧填充。如果未指定宽度，则没有最小值。

精度不适用。如果指定精度，则抛出 `IllegalFormatPrecisionException`。

### 细节：BigInteger

以下转换可应用于 `BigInteger`。

| 转换符 | 字符 | 说明 |
|---|---|---|
| `'d'` | `'\u0064'` | 要求将输出格式化为十进制整数，应用**本地化算法**。如果给出 `'#'` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'o'` | `'\u006f'` | 要求将输出格式化为八进制整数，不做本地化。如果 `x` 为负，结果将是以 `'-'`（`'\u002d'`）开头的有符号值。该类型允许有符号输出，因为与基本类型不同，在不假定明确的数据类型大小的情况下无法创建无符号等价物。如果 `x` 为正或零且给出 `'+'` 标志，结果将以 `'+'`（`'\u002b'`）开头。如果给出 `'#'` 标志，输出将始终以 `'0'` 前缀开头。如果给出 `'0'` 标志，则在符号指示之后用前导零填充到字段宽度。如果给出 `','` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'x'` | `'\u0078'` | 要求将输出格式化为十六进制整数，不做本地化。如果 `x` 为负，结果将是以 `'-'`（`'\u002d'`）开头的有符号值。该类型允许有符号输出，因为与基本类型不同，在不假定明确的数据类型大小的情况下无法创建无符号等价物。如果 `x` 为正或零且给出 `'+'` 标志，结果将以 `'+'`（`'\u002b'`）开头。如果给出 `'#'` 标志，输出将始终以基数指示符 `"0x"` 开头。如果给出 `'0'` 标志，则在基数指示符或符号（如果存在）之后用前导零填充到字段宽度。如果给出 `','` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'X'` | `'\u0058'` | `'x'` 的大写变体。表示数字的整个字符串都会转换为大写，包括 `'x'`（如果有）和所有十六进制数字 `'a'`–`'f'`（`'\u0061'`–`'\u0066'`）。 |

如果转换符为 `'o'`、`'x'` 或 `'X'`，且同时给出 `'#'` 和 `'0'` 标志，则结果将包含基数指示符（八进制为 `'0'`，十六进制为 `"0x"` 或 `"0X"`）、若干零（由宽度决定）以及数值。

如果给出 `'0'` 标志且值为负，零填充出现在符号之后。

如果未给出 `'-'` 标志，空格填充出现在符号之前。

为 Byte、Short、Integer 和 Long 定义的所有标志都适用。未给出任何标志时的默认行为与 Byte、Short、Integer 和 Long 相同。

宽度的规定与 Byte、Short、Integer 和 Long 相同。

精度不适用。如果指定精度，则抛出 `IllegalFormatPrecisionException`。

### 细节：Float 和 Double

以下转换可应用于 `float`、`Float`、`double` 和 `Double`。

| 转换符 | 字符 | 说明 |
|---|---|---|
| `'e'` | `'\u0065'` | 要求使用**计算机化的科学计数法**格式化输出，应用**本地化算法**。量值 `m` 的格式化取决于其值。如果 `m` 为 NaN 或无穷，将分别输出字面字符串 `"NaN"` 或 `"Infinity"`，这些值不做本地化。如果 `m` 为正零或负零，指数将为 `"+00"`。否则，结果是一个表示参数符号和量值（绝对值）的字符串；符号的格式化在**本地化算法**中描述，量值 `m` 的格式化取决于其值。令 `n` 为满足 10ⁿ ≤ `m` < 10ⁿ⁺¹ 的唯一整数，令 `a` 为 `m` 与 10ⁿ 的数学精确商，使 1 ≤ `a` < 10。则量值表示为 `a` 的整数部分（单个十进制数字），后跟小数分隔符，后跟表示 `a` 小数部分的十进制数字，后跟指数字符 `'e'`（`'\u0065'`），后跟指数符号，后跟 `n` 的十进制整数表示（由 `Long.toString(long, int)` 方法产生），并零填充到至少两位。结果中小数部分（`m` 或 `a` 的）的位数等于精度；未指定精度时默认值为 `6`。如果精度小于 `Float.toString(float)` 或 `Double.toString(double)` 返回的字符串中小数点后出现的位数，则值使用**四舍五入（round half up）**算法舍入；否则可以追加零以达到精度。要获得值的规范表示，请视情况使用 `Float.toString(float)` 或 `Double.toString(double)`。如果给出 `','` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'E'` | `'\u0045'` | `'e'` 的大写变体。指数字符将为 `'E'`（`'\u0045'`）。 |
| `'g'` | `'\u0067'` | 要求按下述一般科学计数法格式化输出，应用**本地化算法**。按精度舍入后，结果量值 `m` 的格式化取决于其值。如果 `m` 大于等于 10⁻⁴ 且小于 10^precision，则以**十进制格式**表示；如果 `m` 小于 10⁻⁴ 或大于等于 10^precision，则以**计算机化的科学计数法**表示。`m` 中的总有效位数等于精度；未指定精度时默认值为 `6`；如果精度为 `0`，则视为 `1`。如果给出 `'#'` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'G'` | `'\u0047'` | `'g'` 的大写变体。 |
| `'f'` | `'\u0066'` | 要求使用**十进制格式**格式化输出，应用**本地化算法**。结果是一个表示参数符号和量值（绝对值）的字符串；符号的格式化在**本地化算法**中描述，量值 `m` 的格式化取决于其值。如果 `m` 为 NaN 或无穷，将分别输出字面字符串 `"NaN"` 或 `"Infinity"`，这些值不做本地化。量值格式化为 `m` 的整数部分（无前导零），后跟小数分隔符，后跟一个或多个表示 `m` 小数部分的十进制数字。结果中小数部分（`m` 或 `a` 的）的位数等于精度；未指定精度时默认值为 `6`。如果精度小于 `Float.toString(float)` 或 `Double.toString(double)` 返回的字符串中小数点后出现的位数，则值使用**四舍五入**算法舍入；否则可以追加零以达到精度。要获得值的规范表示，请视情况使用 `Float.toString(float)` 或 `Double.toString(double)`。 |
| `'a'` | `'\u0061'` | 要求以十六进制指数形式格式化输出，不做本地化。结果是一个表示参数 `x` 符号和量值（绝对值）的字符串。如果 `x` 为负或负零值，结果以 `'-'`（`'\u002d'`）开头；如果 `x` 为正或正零值且给出 `'+'` 标志，结果以 `'+'`（`'\u002b'`）开头。量值 `m` 的格式化取决于其值：如果值为 NaN 或无穷，将分别输出字面字符串 `"NaN"` 或 `"Infinity"`；如果 `m` 为零，则用字符串 `"0x0.0p0"` 表示；如果 `m` 是带有规格化表示的 `double` 值，则使用子串表示有效数字和指数字段，有效数字由字符 `"0x1."` 后跟其余有效数字作为分数部分的十六进制表示组成，指数由 `'p'`（`'\u0070'`）后跟无偏指数的十进制字符串表示（如同对指数值调用 `Integer.toString` 产生的结果），如果指定了精度，值舍入到给定的十六进制位数；如果 `m` 是带有次正规表示的 `double` 值，则除非精度被指定在 1 到 12（含）范围内，有效数字由字符 `'0x0.'` 后跟其余有效数字作为分数部分的十六进制表示组成，指数由 `'p-1022'` 表示，如果精度在 [1, 12] 区间内，次正规值被规格化使其以字符 `'0x1.'` 开头，舍入到精度指定的十六进制位数，并相应调整指数；注意次正规有效数字中必须至少有一个非零数字。如果给出 `'('` 或 `','` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'A'` | `'\u0041'` | `'a'` 的大写变体。表示数字的整个字符串都会转换为大写，包括 `'x'`（`'\u0078'`）、`'p'`（`'\u0070'`）以及所有十六进制数字 `'a'`–`'f'`（`'\u0061'`–`'\u0066'`）。 |

为 Byte、Short、Integer 和 Long 定义的所有标志都适用。

如果给出 `'#'` 标志，则小数分隔符将始终存在。

如果未给出任何标志，默认格式化如下：

- 输出在 `width` 内右对齐；
- 负数以 `'-'` 开头；
- 正数和正零不包含符号或额外的前导空格；
- 不包含分组分隔符；
- 仅当小数分隔符后面跟有数字时才会出现。

**宽度**是写入输出的最少字符数，包括适用的符号、数字、分组分隔符、小数分隔符、指数符号、基数指示符、括号以及表示无穷和 NaN 的字符串。如果转换值的长度小于宽度，输出将用空格（`'\u0020'`）填充，直到总字符数等于宽度。默认在左侧填充；如果给出 `'-'` 标志，则在右侧填充。如果未指定宽度，则没有最小值。

如果转换符为 `'e'`、`'E'` 或 `'f'`，精度是小数分隔符后的位数；未指定精度时假定为 `6`。

如果转换符为 `'g'` 或 `'G'`，精度是舍入后结果量值中的总有效位数；未指定精度时默认值为 `6`；如果精度为 `0`，则视为 `1`。

如果转换符为 `'a'` 或 `'A'`，精度是基数点之后的十六进制位数；如果未提供精度，则输出 `Double.toHexString(double)` 返回的所有数字。

### 细节：BigDecimal

以下转换可应用于 `BigDecimal`（`'a'`、`'A'` 转换不支持该类型）。

| 转换符 | 字符 | 说明 |
|---|---|---|
| `'e'` | `'\u0065'` | 要求使用**计算机化的科学计数法**格式化输出，应用**本地化算法**。量值 `m` 的格式化取决于其值。如果 `m` 为正零或负零，指数将为 `"+00"`。否则，结果是一个表示参数符号和量值（绝对值）的字符串；符号的格式化在**本地化算法**中描述，量值 `m` 的格式化取决于其值。令 `n` 为满足 10ⁿ ≤ `m` < 10ⁿ⁺¹ 的唯一整数，令 `a` 为 `m` 与 10ⁿ 的数学精确商，使 1 ≤ `a` < 10。则量值表示为 `a` 的整数部分（单个十进制数字），后跟小数分隔符，后跟表示 `a` 小数部分的十进制数字，后跟指数字符 `'e'`（`'\u0065'`），后跟指数符号，后跟 `n` 的十进制整数表示（由 `Long.toString(long, int)` 方法产生），并零填充到至少两位。结果中小数部分（`m` 或 `a` 的）的位数等于精度；未指定精度时默认值为 `6`。如果精度小于小数点右边的位数，则值使用**四舍五入**算法舍入；否则可以追加零以达到精度。要获得值的规范表示，请使用 `BigDecimal.toString()`。如果给出 `','` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'E'` | `'\u0045'` | `'e'` 的大写变体。指数字符将为 `'E'`（`'\u0045'`）。 |
| `'g'` | `'\u0067'` | 要求按下述一般科学计数法格式化输出，应用**本地化算法**。按精度舍入后，结果量值 `m` 的格式化取决于其值。如果 `m` 大于等于 10⁻⁴ 且小于 10^precision，则以**十进制格式**表示；如果 `m` 小于 10⁻⁴ 或大于等于 10^precision，则以**计算机化的科学计数法**表示。`m` 中的总有效位数等于精度；未指定精度时默认值为 `6`；如果精度为 `0`，则视为 `1`。如果给出 `'#'` 标志，则抛出 `FormatFlagsConversionMismatchException`。 |
| `'G'` | `'\u0047'` | `'g'` 的大写变体。 |
| `'f'` | `'\u0066'` | 要求使用**十进制格式**格式化输出，应用**本地化算法**。结果是一个表示参数符号和量值（绝对值）的字符串；符号的格式化在**本地化算法**中描述，量值 `m` 的格式化取决于其值。量值格式化为 `m` 的整数部分（无前导零），后跟小数分隔符，后跟一个或多个表示 `m` 小数部分的十进制数字。结果中小数部分（`m` 或 `a` 的）的位数等于精度；未指定精度时默认值为 `6`。如果精度小于小数点右边的位数，则值使用**四舍五入**算法舍入；否则可以追加零以达到精度。要获得值的规范表示，请使用 `BigDecimal.toString()`。 |

为 Byte、Short、Integer 和 Long 定义的所有标志都适用。

如果给出 `'#'` 标志，则小数分隔符将始终存在。

未给出任何标志时的默认行为与 Float 和 Double 相同。

宽度和精度的规定与 Float 和 Double 相同。

### 细节：日期/时间转换（Date/Time）

此转换可应用于 `long`、`Long`、`Calendar`、`Date` 和 `TemporalAccessor`。

| 转换符 | 字符 | 说明 |
|---|---|---|
| `'t'` | `'\u0074'` | 日期和时间转换字符的前缀。 |
| `'T'` | `'\u0054'` | `'t'` 的大写变体。 |

`'t'` 和 `'T'` 转换支持的后缀字符即上文**日期/时间转换后缀**表中列出的字符，其完整含义（包括 `00` 对应午夜、`'N'` 与 `'Q'` 精度受底层操作系统或硬件分辨率限制、`'p'` 的小写输出与 GNU `date`/POSIX `strftime(3c)` 的差异、`long`/`Long`/`Date` 使用默认时区、`'m'` 的 `13` 用于支持阴历等说明）均见该表。

为**通用转换**定义的 `'-'` 标志适用。如果给出 `'#'` 标志，则抛出 `FormatFlagsConversionMismatchException`。

宽度是写入输出的最少字符数。如果转换值的长度小于 `width`，输出将用空格（`'\u0020'`）填充，直到总字符数等于宽度。默认在左侧填充；如果给出 `'-'` 标志，则在右侧填充。如果未指定宽度，则没有最小值。

精度不适用。如果指定精度，则抛出 `IllegalFormatPrecisionException`。

### 细节：百分号转换（Percent）

此转换不对应任何参数。

| 转换符 | 说明 |
|---|---|
| `'%'` | 结果是字面量 `'%'`（`'\u0025'`）。宽度是写入输出的最少字符数，包括 `'%'`。如果转换值的长度小于 `width`，输出将用空格（`'\u0020'`）填充，直到总字符数等于宽度。填充在左侧。如果未指定宽度，则仅输出 `'%'`。为**通用转换**定义的 `'-'` 标志适用。如果提供任何其他标志，则抛出 `FormatFlagsConversionMismatchException`。精度不适用。如果指定精度，则抛出 `IllegalFormatPrecisionException`。 |

### 细节：行分隔符转换（Line Separator）

此转换不对应任何参数。

| 转换符 | 说明 |
|---|---|
| `'n'` | 平台相关的行分隔符，由 `System.getProperty("line.separator")` 返回。 |

标志、宽度和精度都不适用。如果提供其中任何一项，将分别抛出 `IllegalFormatFlagsException`、`IllegalFormatWidthException` 和 `IllegalFormatPrecisionException`。

### 细节：参数索引（Argument Index）

格式说明符可以用三种方式引用参数：

- **显式索引**：格式说明符包含参数索引时使用。参数索引是十进制整数，表示参数在参数列表中的位置。第一个参数用 `1$` 引用，第二个用 `2$`，依此类推。一个参数可以被引用多次。例如：

  ```java
  formatter.format("%4$s %3$s %2$s %1$s %4$s %3$s %2$s %1$s",
  "a", "b", "c", "d")
  // -> "d c b a d c b a"
  ```

- **相对索引**：格式说明符包含 `<`（`'\u003c'`）标志时使用，它使前一个格式说明符所用的参数被重新使用。如果前面没有参数，则抛出 `MissingFormatArgumentException`。

  ```java
  formatter.format("%s %s %<s %<s", "a", "b", "c", "d")
  // -> "a b b b"
  // "c" 和 "d" 未被引用，因此被忽略
  ```

- **普通索引**：格式说明符既不含参数索引也不含 `<` 标志时使用。每个使用普通索引的格式说明符依次获得一个指向参数列表的隐式索引，该索引独立于显式索引或相对索引所使用的索引。

  ```java
  formatter.format("%s %s %s %s", "a", "b", "c", "d")
  // -> "a b c d"
  ```

可以有一个同时使用所有索引形式的格式字符串，例如：

```java
formatter.format("%2$s %s %<s %s", "a", "b", "c", "d")
// -> "b a a b"
// "c" 和 "d" 未被引用，因此被忽略
```

参数的最大数量受《Java™ 虚拟机规范》定义的 Java 数组最大维度的限制。如果参数索引不对应可用的参数，则抛出 `MissingFormatArgumentException`。

如果参数数量多于格式说明符数量，多余的参数被忽略。

除非另有说明，向本类的任何方法或构造器传递 `null` 参数都会导致抛出 `NullPointerException`。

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
