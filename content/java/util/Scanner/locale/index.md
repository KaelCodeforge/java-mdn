---
title: locale()
compat: java.util.Scanner#locale
---

# locale()

```java
public Locale locale()
```

## 描述

`Scanner` 的 **`locale`** 返回这个扫描器当前使用的区域设置。

扫描器的区域设置会影响许多默认的原始类型匹配正则表达式，例如数字的千位分组分隔符、小数点字符、正负号前后缀、`NaN` 和无穷大的本地化写法。初始区域设置来自 `Locale.getDefault(Locale.Category.FORMAT)`，可以通过 `useLocale` 修改；调用 `reset` 会把区域设置恢复为初始值。

## 返回值

返回扫描器当前使用的 `Locale`。未修改过时等于创建扫描器时的 `Locale.getDefault(Locale.Category.FORMAT)`；修改后返回设置的值。

## 示例

**初始区域设置与修改**

<!-- doctest java/util/Scanner/ScannerJob027.java#locale-basic -->
```java
Scanner localized = new Scanner("x");
System.out.println("初始是默认 FORMAT locale: " + localized.locale().equals(Locale.getDefault(Locale.Category.FORMAT)));
// => 初始是默认 FORMAT locale: true
localized.useLocale(Locale.GERMANY);
System.out.println("设置后: " + localized.locale());
// => 设置后: de_DE
localized.close();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#locale}}

## 参见

- {{Jref java.util.Scanner#useLocale}} —— 设置扫描器的区域设置
- {{Jref java.util.Scanner#reset}} —— 恢复初始区域设置与默认状态
- {{Jref java.util.Scanner#radix}} —— 查看默认进制
- [`Scanner`](../index.md) —— 这个类型的全部成员
