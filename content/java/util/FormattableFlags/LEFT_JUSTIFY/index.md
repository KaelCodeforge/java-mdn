---
title: LEFT_JUSTIFY
compat: java.util.FormattableFlags#LEFT_JUSTIFY
---

# LEFT_JUSTIFY

```java
public static final int LEFT_JUSTIFY
```

## 描述

`FormattableFlags` 的 **`LEFT_JUSTIFY`** 常量是传给 `Formattable.formatTo` 的左对齐标志位，对应格式说明符里的 `-` 标志。设置时要求输出左对齐：不足最小宽度时在转换结果末尾补空格；未设置时输出右对齐。

在 `formatTo` 中通过 `(flags & FormattableFlags.LEFT_JUSTIFY) != 0` 判断是否设置。标志本身不会移动内容：`Formattable` 实现需要根据 `width` 参数自行补齐空格（`'\u0020'`）到最小宽度，左对齐时补在末尾，右对齐时补在前面。

## 字段值

类型 `int`，常量值 `1`（`1 << 0`，二进制 `1`），以 `public static final` 声明。它是位掩码的一位，可以与其他标志按位或组合，例如 `LEFT_JUSTIFY | UPPERCASE` 得 `3`。对应格式说明符中的 `'-'`（`'\u002d'`）。

## 示例

**读取常量值，并在 Formattable 中对比左对齐与右对齐**

<!-- doctest java/util/FormattableFlags/FormattableFlagsJob092.java#LEFT_JUSTIFY-basic -->
```java
System.out.println("LEFT_JUSTIFY = " + FormattableFlags.LEFT_JUSTIFY);
// => LEFT_JUSTIFY = 1
System.out.println("二进制 = " + Integer.toBinaryString(FormattableFlags.LEFT_JUSTIFY));
// => 二进制 = 1
System.out.println("与 UPPERCASE 按位或 = " + (FormattableFlags.LEFT_JUSTIFY | FormattableFlags.UPPERCASE));
// => 与 UPPERCASE 按位或 = 3
class Pad implements Formattable {
    @Override
    public void formatTo(Formatter formatter, int flags, int width, int precision) {
        StringBuilder sb = new StringBuilder("ok");
        while (width > sb.length()) {
            if ((flags & FormattableFlags.LEFT_JUSTIFY) != 0) {
                sb.append(' ');
            } else {
                sb.insert(0, ' ');
            }
        }
        formatter.format("%s", sb.toString());
    }
}
Pad pad = new Pad();
System.out.println("左对齐 %-6s: |" + String.format(Locale.ROOT, "%-6s", pad) + "|");
// => 左对齐 %-6s: |ok    |
System.out.println("未设置时右对齐 %6s: |" + String.format(Locale.ROOT, "%6s", pad) + "|");
// => 未设置时右对齐 %6s: |    ok|
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.FormattableFlags#LEFT_JUSTIFY}}

## 参见

- {{Jref java.util.FormattableFlags#UPPERCASE}}：转大写标志
- {{Jref java.util.FormattableFlags#ALTERNATE}}：替代形式标志
- {{Jref java.util.Formattable#formatTo}}：接收 flags 的方法
- [`FormattableFlags`](../index.md)：这个类型的全部成员
