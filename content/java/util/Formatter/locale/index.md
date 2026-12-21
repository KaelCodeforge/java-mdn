---
title: locale()
compat: java.util.Formatter#locale
---

# locale()

```java
public Locale locale()
```

## 描述

返回构造这个 `Formatter` 时设置的区域设置（`Locale`）。

这个值是构造时确定的：无参构造和未指定区域的构造器使用当前虚拟机默认的 `FORMAT` 区域；构造时显式传入 `null` 则返回 `null`，表示不应用本地化。带 `Locale` 参数的 {{Jref java.util.Formatter#format}} 重载只在本次格式化时临时使用指定区域，**不会改变**这里的值。

## 返回值

返回 `Locale`：构造时设置的区域；如果构造时传入 `null`（不应用本地化），返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 `Formatter` 已经通过调用 `close()` 关闭 | `FormatterClosedException` |

## 示例

**读取构造时的区域，验证 `format(Locale, ...)` 不改变它**

<!-- doctest java/util/Formatter/FormatterJob074.java#locale-basic -->
```java
StringBuilder localeSb = new StringBuilder();
Formatter usFmt = new Formatter(localeSb, Locale.US);
System.out.println("构造时指定的区域 -> " + usFmt.locale());
// => 构造时指定的区域 -> en_US
usFmt.format(Locale.FRANCE, "%.1f", 1234.5);
System.out.println("format(Locale) 输出 -> [" + localeSb + "]");
// => format(Locale) 输出 -> [1234,5]
System.out.println("format(Locale) 不改变构造时的区域 -> " + usFmt.locale());
// => format(Locale) 不改变构造时的区域 -> en_US
Formatter noLocaleFmt = new Formatter(new StringBuilder(), (Locale) null);
System.out.println("传 null 构造 -> " + noLocaleFmt.locale());
// => 传 null 构造 -> null
usFmt.close();
try {
    usFmt.locale();
} catch (FormatterClosedException e) {
    System.out.println("关闭后 locale -> " + e.getClass().getSimpleName());
// => 关闭后 locale -> FormatterClosedException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Formatter#locale}}

## 参见

- {{Jref java.util.Formatter#format}}：带 `Locale` 参数的重载可以临时指定区域
- {{Jref java.util.Formatter#Formatter}}：构造器决定 `locale()` 的返回值
- {{Jref java.util.Formatter#close}}：关闭后 `locale()` 抛异常
- [`Formatter`](../index.md)：这个类型的全部成员
