---
title: UPPERCASE
compat: java.util.FormattableFlags#UPPERCASE
---

# UPPERCASE

```java
public static final int UPPERCASE
```

## 描述

`FormattableFlags` 的 **`UPPERCASE`** 常量是传给 `Formattable.formatTo` 的大写标志位，对应格式说明符里的大写转换符 `S`。设置时要求按照创建 `formatter` 参数时给定的区域设置（locale）规则把输出转换为大写。

转换后的输出应与对结果调用 `String#toUpperCase(Locale)` 等价，其中的 `Locale` 即 `formatter.locale()`；在 `formatTo` 里通常写成 `out.toUpperCase(formatter.locale())`。用按位与 `(flags & FormattableFlags.UPPERCASE) != 0` 判断是否设置。

## 字段值

类型 `int`，常量值 `2`（`1 << 1`，二进制 `10`），以 `public static final` 声明。它对应格式说明符中的 `'S'`（`'\u0053'`），可与 `LEFT_JUSTIFY`、`ALTERNATE` 按位或组合，例如 `LEFT_JUSTIFY | UPPERCASE` 得 `3`。

## 示例

**读取常量值，并在 %s 与 %S 下对比输出**

<!-- doctest java/util/FormattableFlags/FormattableFlagsJob092.java#UPPERCASE-basic -->
```java
System.out.println("UPPERCASE = " + FormattableFlags.UPPERCASE);
// => UPPERCASE = 2
System.out.println("二进制 = " + Integer.toBinaryString(FormattableFlags.UPPERCASE));
// => 二进制 = 10
class Greeting implements Formattable {
    private final String text;

    Greeting(String text) {
        this.text = text;
    }

    @Override
    public void formatTo(Formatter formatter, int flags, int width, int precision) {
        String out = text;
        if ((flags & FormattableFlags.UPPERCASE) != 0) {
            out = out.toUpperCase(formatter.locale());
        }
        formatter.format("%s", out);
    }
}
Greeting greeting = new Greeting("hello");
System.out.println("小写 %s: " + String.format(Locale.ROOT, "%s", greeting));
// => 小写 %s: hello
System.out.println("大写 %S: " + String.format(Locale.ROOT, "%S", greeting));
// => 大写 %S: HELLO
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.FormattableFlags#UPPERCASE}}

## 参见

- {{Jref java.util.FormattableFlags#LEFT_JUSTIFY}}：左对齐标志
- {{Jref java.util.FormattableFlags#ALTERNATE}}：替代形式标志
- {{Jref java.util.Formattable#formatTo}}：接收 flags 的方法
- [`FormattableFlags`](../index.md)：这个类型的全部成员
