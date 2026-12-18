---
title: ALTERNATE
compat: java.util.FormattableFlags#ALTERNATE
---

# ALTERNATE

```java
public static final int ALTERNATE
```

## 描述

`FormattableFlags` 的 **`ALTERNATE`** 常量是传给 `Formattable.formatTo` 的替代形式标志位，对应格式说明符里的 `#` 标志。设置时要求输出使用替代形式；替代形式的具体定义由 `Formattable` 的实现类自行规定。

`Formatter` 只负责把格式说明符中的 `#` 翻译成这个标志位并传给 `formatTo`，不规定替代形式长什么样：输出什么由实现类决定（例如更简短的形式、带前缀的形式或另一种表示）。在 `formatTo` 中用 `(flags & FormattableFlags.ALTERNATE) != 0` 判断是否设置。只有实现 `Formattable` 的参数才能使用 `#` 标志；对普通字符串使用 `%#s` 会抛出 `FormatFlagsConversionMismatchException`。

## 字段值

类型 `int`，常量值 `4`（`1 << 2`，二进制 `100`），以 `public static final` 声明。它对应格式说明符中的 `'#'`（`'\u0023'`），可与另外两个标志按位或组合；三个标志全部设置时值为 `7`。

## 示例

**读取常量值，并对比默认形式与 %#s 替代形式**

<!-- doctest java/util/FormattableFlags/FormattableFlagsJob092.java#ALTERNATE-basic -->
```java
System.out.println("ALTERNATE = " + FormattableFlags.ALTERNATE);
// => ALTERNATE = 4
System.out.println("二进制 = " + Integer.toBinaryString(FormattableFlags.ALTERNATE));
// => 二进制 = 100
System.out.println("三个标志全部按位或 = "
        + (FormattableFlags.LEFT_JUSTIFY | FormattableFlags.UPPERCASE | FormattableFlags.ALTERNATE));
// => 三个标志全部按位或 = 7
class Version implements Formattable {
    @Override
    public void formatTo(Formatter formatter, int flags, int width, int precision) {
        String out = "1.2";
        if ((flags & FormattableFlags.ALTERNATE) != 0) {
            out = "v" + out;
        }
        formatter.format("%s", out);
    }
}
Version version = new Version();
System.out.println("不带 #: " + String.format(Locale.ROOT, "%s", version));
// => 不带 #: 1.2
System.out.println("带 # 即 %#s: " + String.format(Locale.ROOT, "%#s", version));
// => 带 # 即 %#s: v1.2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.FormattableFlags#ALTERNATE}}

## 参见

- {{Jref java.util.FormattableFlags#LEFT_JUSTIFY}}：左对齐标志
- {{Jref java.util.FormattableFlags#UPPERCASE}}：转大写标志
- {{Jref java.util.Formattable#formatTo}}：接收 flags 的方法
- [`FormattableFlags`](../index.md)：这个类型的全部成员
