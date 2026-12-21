---
title: getDefault()
compat: java.util.Locale#getDefault
---

# getDefault()

```java
public static Locale getDefault()
public static Locale getDefault(java.util.Locale.Category category)
```

## 描述

获取当前 JVM 实例的默认区域，或不带参数时为整个默认区域，带 `Category` 时为该类别（显示或格式化）的默认区域。JVM 启动时根据宿主环境初始化默认区域；许多区域敏感方法在没有显式指定区域时就会用它。默认值可以通过 `setDefault` 修改。

`DISPLAY` 与 `FORMAT` 两套默认值可以不同：用 `setDefault(Category, Locale)` 只改一类不会影响另一类，也不会改变无参 `getDefault()` 返回的默认区域；而 `setDefault(Locale)` 会把三类一起设成同一个区域。所以无参 `getDefault()` 和 `getDefault(Category.FORMAT)` 在分别设置后可能不一致。

## 参数

<dl class="api-list">
<dt><code>category</code></dt>
<dd>要取哪一类默认区域：<code>Locale.Category.DISPLAY</code> 用于界面显示（如月份名、国家名），<code>Locale.Category.FORMAT</code> 用于日期、时间、数字等格式化。仅带参重载有该参数，不能为 <code>null</code>。</dd>
</dl>

## 返回值

无参重载返回 JVM 当前默认区域；带参重载返回指定类别的默认区域。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 带参重载的 `category` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#getDefault-basic -->
```java
{
    Locale saved = Locale.getDefault();
    Locale savedDisplay = Locale.getDefault(Locale.Category.DISPLAY);
    Locale savedFormat = Locale.getDefault(Locale.Category.FORMAT);
    try {
        Locale.setDefault(Locale.FRANCE);
        System.out.println("setDefault(FRANCE) 后 getDefault() -> " + Locale.getDefault());
// => setDefault(FRANCE) 后 getDefault() -> fr_FR
        System.out.println("DISPLAY -> " + Locale.getDefault(Locale.Category.DISPLAY)
                + ", FORMAT -> " + Locale.getDefault(Locale.Category.FORMAT));
// => DISPLAY -> fr_FR, FORMAT -> fr_FR
        Locale.setDefault(Locale.Category.DISPLAY, Locale.US);
        System.out.println("只改 DISPLAY 为 US 后 getDefault() -> " + Locale.getDefault());
// => 只改 DISPLAY 为 US 后 getDefault() -> fr_FR
        System.out.println("DISPLAY -> " + Locale.getDefault(Locale.Category.DISPLAY)
                + ", FORMAT -> " + Locale.getDefault(Locale.Category.FORMAT));
// => DISPLAY -> en_US, FORMAT -> fr_FR
    } finally {
        Locale.setDefault(saved);
        Locale.setDefault(Locale.Category.DISPLAY, savedDisplay);
        Locale.setDefault(Locale.Category.FORMAT, savedFormat);
    }
    try {
        Locale.getDefault(null);
    } catch (NullPointerException e) {
        System.out.println("category 为 null -> " + e.getClass().getSimpleName());
// => category 为 null -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#getDefault, java.util.Locale#getDefault-LocaleCategory}}

## 参见

- {{Jref java.util.Locale#setDefault}} —— 修改默认区域
- {{Jref java.util.Locale#Category}} —— `DISPLAY` / `FORMAT` 分类
- {{Jref java.util.Locale#ROOT}} —— 想要区域中立结果时的另一种选择
- [`Locale`](../index.md) —— 这个类型的全部成员
