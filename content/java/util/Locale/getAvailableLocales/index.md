---
title: getAvailableLocales()
compat: java.util.Locale#getAvailableLocales
---

# getAvailableLocales()

```java
public static Locale[] getAvailableLocales()
```

## 描述

返回当前运行环境里所有已安装的 `Locale` 数组，是 Java 运行时支持的区域与已安装的 `LocaleServiceProvider` 实现所支持区域的并集。规范保证其中至少包含一个与 `Locale.US` 相等的实例。

数组内容取决于运行环境与已安装的 provider，顺序不作保证。可以把它当作候选池传给 {{Jref java.util.Locale#filter}}，或在设置界面里列出可选区域。判断某个区域是否可用时用 `Arrays.asList(...).contains(locale)` 或 `equals` 比较，不要比较引用。

## 返回值

返回一个 `Locale[]` 数组，包含所有已安装的区域。每次调用返回的数组彼此独立，修改它不会影响系统状态。

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#getAvailableLocales-basic -->
```java
{
    Locale[] available = Locale.getAvailableLocales();
    List<Locale> list = Arrays.asList(available);
    System.out.println("length > 0 -> " + (available.length > 0));
// => length > 0 -> true
    System.out.println("contains Locale.US -> " + list.contains(Locale.US));
// => contains Locale.US -> true
    System.out.println("contains new Locale(\"zh\", \"CN\") -> "
            + list.contains(new Locale("zh", "CN")));
// => contains new Locale("zh", "CN") -> true
    System.out.println("contains Locale.JAPAN -> " + list.contains(Locale.JAPAN));
// => contains Locale.JAPAN -> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getAvailableLocales}}

## 参见

- {{Jref java.util.Locale#getDefault}} —— 当前默认区域
- {{Jref java.util.Locale#filter}} —— 从可用区域中按优先级筛选
- {{Jref java.util.Locale#getISOCountries}} / {{Jref java.util.Locale#getISOLanguages}} —— 全部合法国家码与语言码
- [`Locale`](../index.md) —— 这个类型的全部成员
