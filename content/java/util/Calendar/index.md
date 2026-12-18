---
title: Calendar
compat: java.util.Calendar
---

# Calendar

**`Calendar`** 是日历系统的抽象基类：它在「时间轴上的某个瞬间」（自纪元 1970 年 1 月 1 日 00:00:00.000 GMT 起算的毫秒数）与一组日历字段（`YEAR`、`MONTH`、`DAY_OF_MONTH`、`HOUR` 等）之间互相转换，并支持对日历字段做读写、加减和滚动。

## 描述

`Calendar` 是一个抽象类，提供在特定瞬间与一组日历字段之间转换的方法，也提供操作这些字段的方法（例如取得下一周的日期）。一个瞬间可以表示为相对**纪元**（`Epoch`，1970 年 1 月 1 日 00:00:00.000 GMT，公历）的毫秒偏移量。类中还定义了一些 `protected` 的字段和方法，供在包外实现具体日历系统时使用。

```java
public abstract class Calendar implements java.io.Serializable, Cloneable, java.lang.Comparable<java.util.Calendar>
```

和其它区域敏感类一样，`Calendar` 提供一个类方法 `getInstance` 来获取常用的实例。它的日历字段已经按当前日期时间初始化：

```java
Calendar rightNow = Calendar.getInstance();
```

一个 `Calendar` 对象可以给出实现特定语言和日历风格（例如日本公历、日本传统历）的日期时间格式化所需的全部日历字段值。`Calendar` 定义了某些字段的取值范围和含义：例如所有日历系统的第一个月都满足 `MONTH == JANUARY`，而 `ERA` 这类值由具体子类定义，详见各字段与子类的文档。

常用日历字段编号一览：

| 字段常量 | 编号 | 含义 |
|---|---|---|
| `ERA` | 0 | 纪元（如 AD / BC） |
| `YEAR` | 1 | 年份 |
| `MONTH` | 2 | 月份（`0` 起，`JANUARY` 为 0） |
| `WEEK_OF_YEAR` | 3 | 一年中的第几周 |
| `WEEK_OF_MONTH` | 4 | 一月中的第几周 |
| `DATE` / `DAY_OF_MONTH` | 5 | 一月中的第几天（`1` 起） |
| `DAY_OF_YEAR` | 6 | 一年中的第几天（`1` 起） |
| `DAY_OF_WEEK` | 7 | 星期几（`SUNDAY` 为 1） |
| `DAY_OF_WEEK_IN_MONTH` | 8 | 当月第几个星期几 |
| `AM_PM` | 9 | 上午 / 下午 |
| `HOUR` | 10 | 12 小时制的小时（`0` 到 `11`） |
| `HOUR_OF_DAY` | 11 | 24 小时制的小时（`0` 到 `23`） |
| `MINUTE` | 12 | 分钟 |
| `SECOND` | 13 | 秒 |
| `MILLISECOND` | 14 | 毫秒 |
| `ZONE_OFFSET` | 15 | 相对 GMT 的标准偏移（毫秒） |
| `DST_OFFSET` | 16 | 夏令时偏移（毫秒） |
| `FIELD_COUNT` | 17 | 可识别字段的数量 |

### 读取与设置日历字段

日历字段值通过 `set` 方法设置。设置到 `Calendar` 上的字段值在被解释之前不会触发计算：只有当需要算出它的时间值（自纪元起的毫秒数）或其它日历字段值时才会计算。调用 `get`、`getTimeInMillis`、`getTime`、`add` 和 `roll` 都会涉及这类计算。

### 宽松模式（Leniency）

`Calendar` 解释日历字段有两种模式：**宽松**（lenient）和**非宽松**（non-lenient）。宽松模式接受比它输出的范围更宽的字段值：当 `Calendar` 重新计算供 `get()` 读取的字段值时，所有字段都会被归一化。例如宽松的 `GregorianCalendar` 会把 `MONTH == JANUARY`、`DAY_OF_MONTH == 32` 解释为 2 月 1 日。

非宽松模式下，字段之间只要有不一致就抛异常。例如 `GregorianCalendar` 输出的 `DAY_OF_MONTH` 总是在 `1` 到当月天数之间；非宽松的 `GregorianCalendar` 在设置了越界字段后再计算时间或字段值时就会抛异常。

### 第一周（First Week）

`Calendar` 用两个与语言区域相关的参数定义七天一周：一周的第一天，以及第一周的最少天数（`1` 到 `7`）。构造 `Calendar` 时这两个数取自语言区域资源数据，也可以通过设置方法显式指定。

设置或读取 `WEEK_OF_MONTH`、`WEEK_OF_YEAR` 字段时，`Calendar` 必须先确定该月或该年的第一周作为参照。一个月或一年的第一周定义为：从 `getFirstDayOfWeek()` 开始、并至少包含 `getMinimalDaysInFirstWeek()` 天属于该月或该年的最早一个七天周期。编号为 `...`、`-1`、`0` 的周在它之前，编号 `2`、`3`……的周在它之后。注意 `get()` 返回的归一化编号可能不同：某个具体的 `Calendar` 子类可能把一年第 1 周之前的那一周记为上一年第 `n` 周。

### 日历字段的解析（Calendar Fields Resolution）

从日历字段计算日期时间时，信息可能不完整（例如只给了年和月，没有给月内的哪一天），也可能互相矛盾（例如说 1996 年 7 月 15 日是星期二，而实际上公历 1996 年 7 月 15 日是星期一）。`Calendar` 按以下方式解析出日期时间。

字段值有冲突时，`Calendar` 优先采用**最近设置**的字段。默认的字段组合如下，以最近设置的那个单个字段所决定的组合为准。

日期字段：

```text
YEAR + MONTH + DAY_OF_MONTH
YEAR + MONTH + WEEK_OF_MONTH + DAY_OF_WEEK
YEAR + MONTH + DAY_OF_WEEK_IN_MONTH + DAY_OF_WEEK
YEAR + DAY_OF_YEAR
YEAR + DAY_OF_WEEK + WEEK_OF_YEAR
```

一天中的时间字段：

```text
HOUR_OF_DAY
AM_PM + HOUR
```

所选组合里没有设置的字段使用默认值，默认值因具体日历系统而异。例如 `GregorianCalendar` 中各字段的默认值与纪元起点相同：`YEAR = 1970`、`MONTH = JANUARY`、`DAY_OF_MONTH = 1` 等。

对个别时刻的解释可能有歧义，按如下方式解决：

1. `23:59` 是一天的最后一分钟，`00:00` 是第二天的第一分钟。因此 1999 年 12 月 31 日 `23:59` < 2000 年 1 月 1 日 `00:00` < 2000 年 1 月 1 日 `00:01`。
2. 尽管历史上并不精确，午夜属于「am」，正午属于「pm」：同一天里 `12:00 am`（午夜）< `12:01 am`，`12:00 pm`（正午）< `12:01 pm`。

日期或时间的格式字符串不属于日历的定义，因为运行时必须允许用户修改或覆盖它们；格式化日期请使用 `DateFormat`。

### 字段操作

日历字段可以用三个方法修改：`set()`、`add()` 和 `roll()`。

**`set(f, value)`** 把日历字段 `f` 设为 `value`，同时设置一个内部标记表示字段 `f` 已被改动。虽然字段 `f` 立即改变，但日历的毫秒时间值要到下一次调用 `get()`、`getTime()`、`getTimeInMillis()`、`add()` 或 `roll()` 时才会重新计算，因此连续多次 `set()` 不会触发多次不必要的计算。用 `set()` 改动一个字段后，其它字段也可能随之改变，这取决于字段、字段值和日历系统；字段重算后 `get(f)` 也不一定等于 `set` 时的 `value`，具体由具体日历类决定。

例如，原本设为 1999 年 8 月 31 日的 `GregorianCalendar`，调用 `set(Calendar.MONTH, Calendar.SEPTEMBER)` 后变成临时的 1999 年 9 月 31 日；如果接着调用 `getTime()`，会解析为 1999 年 10 月 1 日。但如果在 `getTime()` 之前再调用 `set(Calendar.DAY_OF_MONTH, 30)`，日期就是 1999 年 9 月 30 日，因为 `set()` 本身不会触发重算。

**`add(f, delta)`** 给字段 `f` 加上 `delta`，相当于 `set(f, get(f) + delta)` 再加两条调整规则：

- **加法规则 1**：调用后字段 `f` 的值减去调用前的值等于 `delta`，不计字段 `f` 溢出产生的影响。当一个字段超出它的范围时就会溢出：相邻的更大字段加一或减一，该字段自身调整回范围内。
- **加法规则 2**：如果某个更小的字段本应保持不变，但由于字段 `f` 改变（或时区偏移变化等约束）导致它的最小值或最大值改变而无法保持原值，则把它调整到尽可能接近原值。更小的字段表示更小的时间单位，例如 `HOUR` 比 `DAY_OF_MONTH` 小。不要求保持不变的小字段不做调整；哪些字段应保持不变由日历系统决定。

与 `set()` 不同，`add()` 会立即重新计算日历的毫秒值和所有字段。

例如，原本设为 1999 年 8 月 31 日的 `GregorianCalendar`，调用 `add(Calendar.MONTH, 13)` 后变成 2000 年 9 月 30 日：8 月加 13 个月是次年 9 月（加法规则 1）；公历 9 月没有 31 日，加法规则 2 把 `DAY_OF_MONTH` 调成最接近的 30 日。虽然 `DAY_OF_WEEK` 是更小的字段，但它不适用规则 2，因为在公历里月份变化时它本来就要变。

**`roll(f, delta)`** 给字段 `f` 加上 `delta`，但不改变更大的字段。它相当于带一条调整规则的 `add(f, delta)`：

- **滚动规则**：调用后更大的字段保持不变。更大的字段表示更大的时间单位，例如 `DAY_OF_MONTH` 比 `HOUR` 大。

具体例子见 `GregorianCalendar` 的 `roll` 方法。

**使用模型**。为了说明 `add()` 和 `roll()` 的行为，考虑一个带有月、日、年增减按钮的界面组件，底层是一个 `GregorianCalendar`。如果界面显示 1999 年 1 月 31 日，用户按下「月份加一」按钮，应该显示什么？底层若用 `set()` 实现，可能显示 1999 年 3 月 3 日；更合理的结果是 1999 年 2 月 28 日。再按一次「月份加一」，应该显示 1999 年 3 月 31 日，而不是 3 月 28 日。保存原始日期，并根据「是否应影响更大的字段」选择 `add()` 或 `roll()`，界面就能符合用户直觉。

## 示例

**宽松模式与非宽松模式**

<!-- doctest java/util/Calendar/CalendarJob005Class.java#Calendar-lenient -->
```java
Calendar lenient = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
lenient.clear();
lenient.set(Calendar.YEAR, 2024);
lenient.set(Calendar.MONTH, Calendar.JANUARY);
lenient.set(Calendar.DAY_OF_MONTH, 32);
System.out.println("宽松模式：2024 年 1 月 32 日 -> " + ymd(lenient));
// => 宽松模式：2024 年 1 月 32 日 -> 2024-2-1

Calendar strict = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
strict.clear();
strict.setLenient(false);
strict.set(Calendar.YEAR, 2024);
strict.set(Calendar.MONTH, Calendar.JANUARY);
strict.set(Calendar.DAY_OF_MONTH, 32);
try {
    strict.getTimeInMillis();
} catch (IllegalArgumentException ex) {
    System.out.println("非宽松模式：1 月 32 日 -> " + ex.getClass().getName());
// => 非宽松模式：1 月 32 日 -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

**`add` 与 `roll` 对更大字段的影响**

<!-- doctest java/util/Calendar/CalendarJob005Class.java#Calendar-add-roll -->
```java
Calendar cal = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
cal.clear();
cal.set(1999, Calendar.AUGUST, 31);
cal.add(Calendar.MONTH, 13);
System.out.println("1999-08-31 add(MONTH, 13) -> " + ymd(cal));
// => 1999-08-31 add(MONTH, 13) -> 2000-9-30

cal.clear();
cal.set(1999, Calendar.JANUARY, 31);
cal.roll(Calendar.MONTH, true);
System.out.println("1999-01-31 roll(MONTH, true) -> " + ymd(cal));
// => 1999-01-31 roll(MONTH, true) -> 1999-2-28

cal.clear();
cal.set(1999, Calendar.JANUARY, 31);
cal.add(Calendar.MONTH, 1);
System.out.println("1999-01-31 add(MONTH, 1) -> " + ymd(cal));
// => 1999-01-31 add(MONTH, 1) -> 1999-2-28

cal.clear();
cal.set(1999, Calendar.DECEMBER, 31);
cal.roll(Calendar.MONTH, true);
System.out.println("1999-12-31 roll(MONTH, true) -> " + ymd(cal));
// => 1999-12-31 roll(MONTH, true) -> 1999-1-31

cal.clear();
cal.set(1999, Calendar.DECEMBER, 31);
cal.add(Calendar.MONTH, 1);
System.out.println("1999-12-31 add(MONTH, 1) -> " + ymd(cal));
// => 1999-12-31 add(MONTH, 1) -> 2000-1-31
```
<!-- /doctest -->

**`set` 只改字段，读取时才重算**

<!-- doctest java/util/Calendar/CalendarJob005Class.java#Calendar-set-deferred -->
```java
Calendar deferred = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
deferred.clear();
deferred.set(1999, Calendar.AUGUST, 31);
deferred.set(Calendar.MONTH, Calendar.SEPTEMBER);
System.out.println("set(MONTH, SEPTEMBER) 后再读取，9 月 31 日解析为 " + ymd(deferred));
// => set(MONTH, SEPTEMBER) 后再读取，9 月 31 日解析为 1999-10-1
Calendar patched = new GregorianCalendar(TimeZone.getTimeZone("UTC"), Locale.US);
patched.clear();
patched.set(1999, Calendar.AUGUST, 31);
patched.set(Calendar.MONTH, Calendar.SEPTEMBER);
patched.set(Calendar.DAY_OF_MONTH, 30);
System.out.println("随后 set(DAY_OF_MONTH, 30) 再解析 -> " + ymd(patched));
// => 随后 set(DAY_OF_MONTH, 30) 再解析 -> 1999-9-30
```
<!-- /doctest -->

{{Members java.util.Calendar}}

## 版本兼容性

{{Compat java.util.Calendar}}

{{MemberCompat java.util.Calendar}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`GregorianCalendar`](../GregorianCalendar/index.md)：公历的具体实现，`Calendar.getInstance()` 最常见的返回类型
- [`TimeZone`](../TimeZone/index.md)：时区与偏移规则
- {{Jref java.util.Calendar#getInstance}}：获取按当前时间初始化的日历实例
- {{Jref java.util.Calendar#Builder}}：用链式调用构造 `Calendar`
- {{Jref java.util.Calendar#setTimeInMillis}}：直接把日历设到某个毫秒时刻
