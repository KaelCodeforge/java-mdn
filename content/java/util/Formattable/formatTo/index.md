---
title: formatTo()
compat: java.util.Formattable#formatTo
---

# formatTo()

```java
public abstract void formatTo(java.util.Formatter formatter, int flags, int width, int precision)
```

## 描述

`Formattable` 的 **`formatTo`** 方法使用给定的 `Formatter` 格式化当前对象。当 `Formatter` 用 `%s`（或 `%S`）格式化一个实现了 `Formattable` 的对象时，会调用它并把标志、宽度、精度传进来。

- 这个方法由 `Formatter` 调用：只有实现了 `Formattable` 的对象走 `%s` / `%S` 转换时才会触发它，普通对象仍然调用 `toString()`。
- `flags` 是位掩码，用按位与检查某一位，例如 `(flags & FormattableFlags.UPPERCASE) != 0`。
- 应用 `width` 之前先应用 `precision`；`width` 与 `precision` 都是 `-1` 时表示既不补空格也不截断。
- 实现类自己负责解释和校验所有的标志，`Formatter` 只做转换。
- 方法返回 `void`，结果通过 `formatter` 写入，而不是作为返回值返回。

## 参数

<dl class="api-list">
<dt><code>formatter</code></dt>
<dd>用于格式化的 <code>Formatter</code>。实现类可以调用 <code>formatter.out()</code> 取得它使用的 <code>Appendable</code>，或调用 <code>formatter.locale()</code> 取得它使用的 <code>Locale</code>；直接调用 <code>formatter.format(...)</code> 把结果写回同一个格式化器也很常见。</dd>
<dt><code>flags</code></dt>
<dd>修改输出格式的标志位掩码。任意组合的 <code>FormattableFlags.LEFT_JUSTIFY</code>、<code>FormattableFlags.UPPERCASE</code>、<code>FormattableFlags.ALTERNATE</code> 都可能被设置；没有设置任何标志时，实现类应使用默认格式。</dd>
<dt><code>width</code></dt>
<dd>写入输出的最小字符数。如果转换结果的长度小于 <code>width</code>，需要补空格直到总字符数等于 <code>width</code>；默认在开头补空格，设置 <code>LEFT_JUSTIFY</code> 标志时在末尾补空格。<code>width</code> 为 <code>-1</code> 表示没有最小值。</dd>
<dt><code>precision</code></dt>
<dd>写入输出的最大字符数。精度在宽度之前生效，因此即使 <code>width</code> 大于 <code>precision</code>，输出也会被截断到 <code>precision</code> 个字符。<code>precision</code> 为 <code>-1</code> 表示不限制字符数。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 传入的参数不合法（格式化错误的完整列表见 `Formatter` 的 Details 章节） | `IllegalFormatException` |
| 传入 `null` 参数（除非另有说明） | `NullPointerException` |

## 示例

**在 `formatTo` 里收到的标志、宽度与精度**

<!-- doctest java/util/Formattable/FormattableDemo.java#format-to-flags -->
```java
class Probe implements Formattable {
    int flags = -9;
    int width = -9;
    int precision = -9;

    @Override
    public void formatTo(Formatter formatter, int flags, int width, int precision) {
        this.flags = flags;
        this.width = width;
        this.precision = precision;
        formatter.format("%s", "probe");
    }
}
Probe plain = new Probe();
String.format(Locale.ROOT, "%s", plain);
System.out.println("plain flags=" + plain.flags + ", width=" + plain.width
        + ", precision=" + plain.precision);
// => plain flags=0, width=-1, precision=-1
Probe upper = new Probe();
String.format(Locale.ROOT, "%S", upper);
System.out.println("%S 收到 UPPERCASE -> " + (upper.flags == FormattableFlags.UPPERCASE));
// => %S 收到 UPPERCASE -> true
Probe alt = new Probe();
String.format(Locale.ROOT, "%#s", alt);
System.out.println("%#s 收到 ALTERNATE -> " + (alt.flags == FormattableFlags.ALTERNATE));
// => %#s 收到 ALTERNATE -> true
Probe left = new Probe();
String.format(Locale.ROOT, "%-8.3s", left);
System.out.println("%-8.3s 收到 flags=" + (left.flags == FormattableFlags.LEFT_JUSTIFY)
        + ", width=" + left.width + ", precision=" + left.precision);
// => %-8.3s 收到 flags=true, width=8, precision=3
```
<!-- /doctest -->

**直接调用 `formatTo` 写入指定 Formatter**

<!-- doctest java/util/Formattable/FormattableDemo.java#format-to-direct-call -->
```java
Badge direct = new Badge("Huge Fruit, Inc.", "HUGE");
Formatter formatter = new Formatter();
direct.formatTo(formatter, 0, -1, -1);
System.out.println("直接调用 formatTo 写入 Formatter -> " + formatter);
// => 直接调用 formatTo 写入 Formatter -> Huge Fruit, Inc.
try {
    direct.formatTo(null, 0, -1, -1);
} catch (NullPointerException e) {
    System.out.println("formatter 传 null -> NullPointerException");
// => formatter 传 null -> NullPointerException
}
```
<!-- /doctest -->

**宽度与精度的组合效果**

<!-- doctest java/util/Formattable/FormattableDemo.java#format-to-width-precision -->
```java
// Formatter 把 width 与 precision 交给 Formattable.formatTo 自行应用
Badge item = new Badge("Huge Fruit, Inc.", "HUGE");
System.out.println("宽度 20、精度 8 -> [" + String.format(Locale.ROOT, "%20.8s", item) + "]");
// => 宽度 20、精度 8 -> [            Huge Fr*]
System.out.println("左对齐宽度 12、精度 8 -> [" + String.format(Locale.ROOT, "%-12.8s", item) + "]");
// => 左对齐宽度 12、精度 8 -> [Huge Fr*    ]
System.out.println("宽度 5 小于内容 -> [" + String.format(Locale.ROOT, "%5s", item) + "]");
// => 宽度 5 小于内容 -> [Huge Fruit, Inc.]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Formattable#formatTo}}

## 参见

- [`Formattable`](../index.md) —— 这个类型的全部成员
- [`FormattableFlags`](../../FormattableFlags/index.md) —— `flags` 参数使用的常量
- [`Formatter`](../../Formatter/index.md) —— 调用本方法的格式化器
- {{Jref java.util.Formatter#format-String-Object}} —— 使用 `%s` 格式化并触发 `formatTo`
