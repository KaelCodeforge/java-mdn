---
title: Category
compat: java.util.Locale#Category
---

# Category

`Locale.Category` 是表示**区域类别**的枚举，用来按用途获取或设置默认区域：不同功能可以有自己的默认 `Locale`，例如界面显示用的默认区域和日期、数字、货币格式化用的默认区域可以不同。

## 语法

```java
public static final enum Category
```

## 描述

它有两个枚举常量：

| 常量 | 含义 | 对应系统属性的语言/文字/国家/变体键 |
|---|---|---|
| `DISPLAY` | 用于显示用户界面的默认区域 | `user.language.display`、`user.script.display`、`user.country.display`、`user.variant.display` |
| `FORMAT` | 用于格式化日期、数字和／或货币的默认区域 | `user.language.format`、`user.script.format`、`user.country.format`、`user.variant.format` |

配合 `Locale.getDefault(Locale.Category)` 按类别读取默认区域，配合 `Locale.setDefault(Locale.Category, Locale)` 按类别设置默认区域。无参数的 `Locale.getDefault()` 返回 JVM 的默认区域；无参数的 `Locale.setDefault(Locale)` 会同时把 `DISPLAY` 和 `FORMAT` 两个类别的默认区域都设为指定区域。`getDisplayXXX` 等展示类方法默认使用 `DISPLAY` 区域，而 `NumberFormat` 等格式化类的无参便捷方法使用 `FORMAT` 区域。

## 示例

**枚举常量与按类别读取默认区域**

<!-- doctest java/util/Locale/LocaleJob013.java#Category-basic -->
```java
System.out.println("values() = " + Arrays.toString(Locale.Category.values()));
// => values() = [DISPLAY, FORMAT]
System.out.println("valueOf(\"FORMAT\") = " + Locale.Category.valueOf("FORMAT"));
// => valueOf("FORMAT") = FORMAT
System.out.println("DISPLAY.ordinal() = " + Locale.Category.DISPLAY.ordinal()
        + "，FORMAT.ordinal() = " + Locale.Category.FORMAT.ordinal());
// => DISPLAY.ordinal() = 0，FORMAT.ordinal() = 1
System.out.println("getDefault(FORMAT) 非空 = " + (Locale.getDefault(Locale.Category.FORMAT) != null));
// => getDefault(FORMAT) 非空 = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#Category}}

## 参见

- {{Jref java.util.Locale#getDefault}}：读取默认区域，可按 `Category` 指定类别
- {{Jref java.util.Locale#setDefault}}：设置默认区域，可按 `Category` 指定类别
- {{Jref java.util.Locale#getDisplayCountry}}：展示类方法使用 `DISPLAY` 区域
- [`Locale`](../index.md)：这个类型的全部成员
