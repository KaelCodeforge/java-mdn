---
title: setDefault()
compat: java.util.Locale#setDefault
---

# setDefault()

```java
public static void setDefault(java.util.Locale newLocale)
public static void setDefault(java.util.Locale.Category category, java.util.Locale newLocale)
```

## 描述

静态方法，设置当前 Java 虚拟机实例的默认 `Locale`。

### setDefault(Locale)

不带分类，同时设置所有分类的默认值；设置之后，每个 `Locale.Category` 的默认值也会一并变成新 Locale。

### setDefault(Locale.Category, Locale)

只设置指定分类（`DISPLAY` 或 `FORMAT`）的默认值。

### 注意事项

设置默认 Locale 不会影响宿主机系统的区域设置。虚拟机的默认 Locale 在启动时根据宿主环境确定，很多区域敏感的方法在没有显式传入 Locale 时都会使用它。由于修改默认值可能影响虚拟机内各个方面的功能，只有调用方准备好重新初始化同一虚拟机中区域敏感的代码时才应该调用它。

## 参数

<dl class="api-list">
<dt><code>newLocale</code></dt>
<dd>新的默认 Locale。</dd>
<dt><code>category</code></dt>
<dd>要设置默认值的分类，取值来自 <code>Locale.Category</code>（<code>DISPLAY</code> 或 <code>FORMAT</code>）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且其 `checkPermission` 不允许 `PropertyPermission("user.language", "write")` 操作 | `SecurityException` |
| `newLocale` 为 `null`，或带分类重载里的 `category` 为 `null` | `NullPointerException` |

## 示例

**设置和恢复默认 Locale**

<!-- doctest java/util/Locale/LocaleJob015.java#setDefault-basic -->
```java
{
    Locale original = Locale.getDefault();
    Locale originalDisplay = Locale.getDefault(Category.DISPLAY);
    Locale originalFormat = Locale.getDefault(Category.FORMAT);
    try {
        Locale.setDefault(Locale.FRANCE);
        System.out.println("setDefault(FRANCE) 后 getDefault -> " + Locale.getDefault());
// => setDefault(FRANCE) 后 getDefault -> fr_FR
        System.out.println("DISPLAY -> " + Locale.getDefault(Category.DISPLAY));
// => DISPLAY -> fr_FR
        System.out.println("FORMAT -> " + Locale.getDefault(Category.FORMAT));
// => FORMAT -> fr_FR
        Locale.setDefault(Locale.US);
        System.out.println("再设为 US -> " + Locale.getDefault());
// => 再设为 US -> en_US
    } finally {
        Locale.setDefault(original);
        Locale.setDefault(Category.DISPLAY, originalDisplay);
        Locale.setDefault(Category.FORMAT, originalFormat);
    }
    System.out.println("恢复后 getDefault 等于原值 -> " + Locale.getDefault().equals(original));
// => 恢复后 getDefault 等于原值 -> true
    System.out.println("恢复后 DISPLAY 等于原值 -> "
            + Locale.getDefault(Category.DISPLAY).equals(originalDisplay));
// => 恢复后 DISPLAY 等于原值 -> true
    System.out.println("恢复后 FORMAT 等于原值 -> "
            + Locale.getDefault(Category.FORMAT).equals(originalFormat));
// => 恢复后 FORMAT 等于原值 -> true
}
```
<!-- /doctest -->

**只设置指定分类**

<!-- doctest java/util/Locale/LocaleJob015.java#setDefault-category -->
```java
{
    Locale original = Locale.getDefault();
    Locale originalDisplay = Locale.getDefault(Category.DISPLAY);
    Locale originalFormat = Locale.getDefault(Category.FORMAT);
    try {
        Locale.setDefault(Category.FORMAT, Locale.GERMANY);
        System.out.println("只设 FORMAT=GERMANY -> FORMAT=" + Locale.getDefault(Category.FORMAT));
// => 只设 FORMAT=GERMANY -> FORMAT=de_DE
        System.out.println("DISPLAY 仍是原值 -> " + Locale.getDefault(Category.DISPLAY).equals(originalDisplay));
// => DISPLAY 仍是原值 -> true
        System.out.println("getDefault() 不受影响 -> " + Locale.getDefault().equals(original));
// => getDefault() 不受影响 -> true
    } finally {
        Locale.setDefault(Category.DISPLAY, originalDisplay);
        Locale.setDefault(Category.FORMAT, originalFormat);
        Locale.setDefault(original);
        Locale.setDefault(Category.DISPLAY, originalDisplay);
        Locale.setDefault(Category.FORMAT, originalFormat);
    }
}
```
<!-- /doctest -->

**null 参数**

<!-- doctest java/util/Locale/LocaleJob015.java#setDefault-null -->
```java
{
    try {
        Locale.setDefault((Locale) null);
    } catch (NullPointerException ex) {
        System.out.println("newLocale 为 null -> " + ex.getMessage());
// => newLocale 为 null -> Can't set default locale to NULL
    }
    try {
        Locale.setDefault((Category) null, Locale.US);
    } catch (NullPointerException ex) {
        System.out.println("category 为 null -> " + ex.getMessage());
// => category 为 null -> Category cannot be NULL
    }
    try {
        Locale.setDefault(Category.FORMAT, null);
    } catch (NullPointerException ex) {
        System.out.println("category 重载的 newLocale 为 null -> " + ex.getMessage());
// => category 重载的 newLocale 为 null -> Can't set default locale to NULL
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#setDefault-Locale, java.util.Locale#setDefault-LocaleCategory-Locale}}

## 参见

- {{Jref java.util.Locale#getDefault}} —— 读取当前默认 Locale
- {{Jref java.util.Locale#getDefault-LocaleCategory}} —— 读取指定分类的默认 Locale
- {{Jref java.util.Locale#Category}} —— DISPLAY / FORMAT 两个分类
- [`Locale`](../index.md) —— 这个类型的全部成员
