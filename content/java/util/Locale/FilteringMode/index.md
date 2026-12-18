---
title: FilteringMode
compat: java.util.Locale#FilteringMode
---

# FilteringMode

`Locale.FilteringMode` 是用于选择区域匹配中**过滤（filtering）模式**的枚举常量，对应 RFC 4647 的语言标签匹配机制。

## 语法

```java
public static final enum FilteringMode
```

## 描述

RFC 4647 定义了两种过滤：对**基本语言范围**的过滤（基本过滤）和对**扩展语言范围**的过滤（扩展过滤）。传入的语言优先级列表里包含不同类型的语言范围时，两者结果可能不同，`FilteringMode` 参数就是用来指定采用哪种过滤方式的。

枚举常量：

| 常量 | 行为 |
|---|---|
| `AUTOSELECT_FILTERING` | 根据给定的语言优先级列表自动选择：所有语言范围都是基本的就用基本过滤，否则用扩展过滤 |
| `EXTENDED_FILTERING` | 使用扩展过滤 |
| `IGNORE_EXTENDED_RANGES` | 使用基本过滤，语言优先级列表中的扩展语言范围被忽略 |
| `MAP_EXTENDED_RANGES` | 使用基本过滤；扩展语言范围先映射成基本语言范围：以 `*` 子标签开头的范围视为 `*`（如 `*-US` 视为 `*`）；`*` 不在首个子标签时去掉 `*` 及多余的 `-`（如 `ja-*-JP` 映射为 `ja-JP`） |
| `REJECT_EXTENDED_RANGES` | 使用基本过滤；只要语言优先级列表里有扩展语言范围就拒绝整个列表并抛 `IllegalArgumentException` |

官方例子：候选语言标签为 `de`、`de-DE`、`de-Deva`、`de-Deva-DE`、`de-DE-1996`、`de-Latn-DE`、`de-Latn-DE-1996`，Language Priority List 是 `"de-DE"` 或 `"de-*-DE"` 时：

| 过滤模式 | `"de-DE"` | `"de-*-DE"` |
|---|---|---|
| `AUTOSELECT_FILTERING` | 基本过滤，匹配 `de-DE`、`de-DE-1996` | 扩展过滤，匹配 `de-DE`、`de-Deva-DE`、`de-DE-1996`、`de-Latn-DE`、`de-Latn-DE-1996` |
| `EXTENDED_FILTERING` | 扩展过滤，同上五项 | 扩展过滤，同上 |
| `IGNORE_EXTENDED_RANGES` | 基本过滤，匹配 `de-DE`、`de-DE-1996` | 基本过滤，无匹配，返回 `null` |
| `MAP_EXTENDED_RANGES` | 同上一行 | `de-*-DE` 映射为 `de-DE` 后基本过滤，匹配 `de-DE`、`de-DE-1996` |
| `REJECT_EXTENDED_RANGES` | 同上一行 | `de-*-DE` 不是合法基本范围，抛 `IllegalArgumentException` |

## 示例

**不同过滤模式对扩展语言范围的处理**

<!-- doctest java/util/Locale/LocaleJob013.java#FilteringMode-basic -->
```java
System.out.println("values() = " + Arrays.toString(Locale.FilteringMode.values()));
// => values() = [AUTOSELECT_FILTERING, EXTENDED_FILTERING, IGNORE_EXTENDED_RANGES, MAP_EXTENDED_RANGES, REJECT_EXTENDED_RANGES]
List<Locale.LanguageRange> ranges = Locale.LanguageRange.parse("de-*-DE");
List<Locale> offered = Arrays.asList(new Locale("de", "DE"), new Locale("en", "US"));
System.out.println("IGNORE_EXTENDED_RANGES -> "
        + Locale.filter(ranges, offered, Locale.FilteringMode.IGNORE_EXTENDED_RANGES));
// => IGNORE_EXTENDED_RANGES -> []
System.out.println("MAP_EXTENDED_RANGES -> "
        + Locale.filter(ranges, offered, Locale.FilteringMode.MAP_EXTENDED_RANGES));
// => MAP_EXTENDED_RANGES -> [de_DE]
try {
    Locale.filter(ranges, offered, Locale.FilteringMode.REJECT_EXTENDED_RANGES);
} catch (IllegalArgumentException e) {
    System.out.println("REJECT_EXTENDED_RANGES -> " + e.getClass().getSimpleName());
// => REJECT_EXTENDED_RANGES -> IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#FilteringMode}}

## 参见

- {{Jref java.util.Locale#filter}}：按过滤机制筛选匹配的 `Locale`
- {{Jref java.util.Locale#filterTags}}：按过滤机制筛选匹配的语言标签
- {{Jref java.util.Locale#LanguageRange}}：语言优先级列表中的语言范围
- [`Locale`](../index.md)：这个类型的全部成员
