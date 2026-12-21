---
title: useLocale()
compat: java.util.Scanner#useLocale
---

# useLocale()

```java
public Scanner useLocale(java.util.Locale locale)
```

## 描述

`Scanner` 的 **`useLocale`** 设置扫描器的区域（locale）。区域会影响数字匹配正则中的许多元素，例如小数分隔符、分组分隔符、正负号前后缀、NaN 与无穷大的本地化写法。

调用 {{Jref java.util.Scanner#reset}} 会把区域恢复为初始区域，即 `Locale.getDefault(Locale.Category.FORMAT)`。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>要使用的区域，用于解释本地化的数字格式。</dd>
</dl>

## 返回值

返回这个扫描器本身（`this`），便于链式调用；返回的是原对象，不是副本。

## 示例

**切换区域影响小数解析**

<!-- doctest java/util/Scanner/ScannerJob028.java#useLocale-basic -->
```java
Scanner us = new Scanner("1.5");
Scanner usSame = us.useLocale(Locale.US);
System.out.println("useLocale() 返回自身 -> " + (usSame == us));
// => useLocale() 返回自身 -> true
System.out.println("US 解析 1.5 -> " + us.nextDouble());
// => US 解析 1.5 -> 1.5
Scanner germany = new Scanner("1,5").useLocale(Locale.GERMANY);
System.out.println("GERMANY 解析 1,5 -> " + germany.nextDouble());
// => GERMANY 解析 1,5 -> 1.5
Scanner usComma = new Scanner("1,5").useLocale(Locale.US);
try {
    usComma.nextDouble();
} catch (InputMismatchException e) {
    System.out.println("US 遇到逗号小数 -> " + e.getClass().getSimpleName());
// => US 遇到逗号小数 -> InputMismatchException
}
germany.reset();
System.out.println("reset 恢复初始区域 -> "
        + germany.locale().equals(Locale.getDefault(Locale.Category.FORMAT)));
// => reset 恢复初始区域 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#useLocale}}

## 参见

- {{Jref java.util.Scanner#locale}} —— 查看当前区域
- {{Jref java.util.Scanner#reset}} —— 恢复初始区域
- [`Scanner`](../index.md) —— 这个类型的全部成员
