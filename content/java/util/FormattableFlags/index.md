---
title: FormattableFlags
compat: java.util.FormattableFlags
---

# FormattableFlags

**`FormattableFlags`** 是传给 `Formattable.formatTo` 的格式标志常量集合，用来修改自定义 `Formattable` 的输出格式。

## 描述

`FormattableFlags` 中的常量作为标志位传递给 `Formattable.formatTo(Formatter, int, int, int)` 的 `flags` 参数，用来改变实现了 `Formattable` 的对象的输出格式。`Formattable` 的实现类负责解释和校验这些标志：`Formatter` 只负责把格式说明符里对应的标志翻译成这里的位，并把 `flags` 传给 `formatTo`。

```java
public class FormattableFlags
```

本类只有三个 `public static final int` 常量，没有公开构造器（构造器私有），不能实例化。三个常量都是 2 的幂，可以按位或组合成标志掩码：

| 常量 | 值 | 对应格式说明符 | 含义 |
|---|---|---|---|
| {{Jref java.util.FormattableFlags#LEFT_JUSTIFY}} | `1`（`1 << 0`） | `-` | 左对齐；不足最小宽度时在转换结果末尾补空格，未设置则右对齐 |
| {{Jref java.util.FormattableFlags#UPPERCASE}} | `2`（`1 << 1`） | `S` | 按创建 formatter 参数时给定的区域设置规则把输出转成大写 |
| {{Jref java.util.FormattableFlags#ALTERNATE}} | `4`（`1 << 2`） | `#` | 要求输出使用替代形式，具体形式由 `Formattable` 的实现自行定义 |

### 如何解读 flags

`formatTo` 收到的 `flags` 是位掩码，用按位与检查某一位是否设置：

```java
public void formatTo(Formatter formatter, int flags, int width, int precision) {
    if ((flags & FormattableFlags.UPPERCASE) != 0) {
        // 按 formatter.locale() 的规则转大写
    }
    if ((flags & FormattableFlags.LEFT_JUSTIFY) != 0) {
        // 左对齐，在末尾补空格到 width
    }
    if ((flags & FormattableFlags.ALTERNATE) != 0) {
        // 使用替代形式
    }
}
```

如果没有设置任何标志，`Formattable` 应使用实现类的默认格式。`width`（最小输出字符数）与 `precision`（最大输出字符数）也会一起传给 `formatTo`，由实现类自行应用；例如左对齐标志只有在 `width` 大于输出长度时才有可见效果。只有参数实现了 `Formattable`，`%s`（以及大写形式 `%S`）转换才会调用它的 `formatTo`；对普通字符串使用 `#` 标志会抛出 `FormatFlagsConversionMismatchException`。

## 示例

**实现 Formattable 并用三种标志控制输出**

<!-- doctest java/util/FormattableFlags/FormattableFlagsJob092.java#FormattableFlags-class-overview -->
```java
class Tag implements Formattable {
    private final String name;

    Tag(String name) {
        this.name = name;
    }

    @Override
    public void formatTo(Formatter formatter, int flags, int width, int precision) {
        String out = name;
        if ((flags & FormattableFlags.UPPERCASE) != 0) {
            out = out.toUpperCase(formatter.locale());
        }
        if ((flags & FormattableFlags.ALTERNATE) != 0) {
            out = "<" + out + ">";
        }
        if (width > out.length()) {
            StringBuilder sb = new StringBuilder(out);
            while (sb.length() < width) {
                if ((flags & FormattableFlags.LEFT_JUSTIFY) != 0) {
                    sb.append(' ');
                } else {
                    sb.insert(0, ' ');
                }
            }
            out = sb.toString();
        }
        formatter.format("%s", out);
    }
}
Tag tag = new Tag("java");
System.out.println("默认 %s -> [" + String.format(Locale.ROOT, "%s", tag) + "]");
// => 默认 %s -> [java]
System.out.println("大写 %S -> [" + String.format(Locale.ROOT, "%S", tag) + "]");
// => 大写 %S -> [JAVA]
System.out.println("替代形式 %#s -> [" + String.format(Locale.ROOT, "%#s", tag) + "]");
// => 替代形式 %#s -> [<java>]
System.out.println("左对齐 %-8s -> [" + String.format(Locale.ROOT, "%-8s", tag) + "]");
// => 左对齐 %-8s -> [java    ]
System.out.println("未设置左对齐 %8s -> [" + String.format(Locale.ROOT, "%8s", tag) + "]");
// => 未设置左对齐 %8s -> [    java]
```
<!-- /doctest -->

{{Members java.util.FormattableFlags}}

## 版本兼容性

{{Compat java.util.FormattableFlags}}

{{MemberCompat java.util.FormattableFlags}}

## 参见

- {{Jref java.util.FormattableFlags#LEFT_JUSTIFY}}：左对齐标志
- {{Jref java.util.FormattableFlags#UPPERCASE}}：转大写标志
- {{Jref java.util.FormattableFlags#ALTERNATE}}：替代形式标志
- {{Jref java.util.Formattable#formatTo}}：接收并使用这些标志的方法
- [`Formatter`](../Formatter/index.md)：格式说明符的解释器
- [`java.util`](../index.md)：本包全部类型
