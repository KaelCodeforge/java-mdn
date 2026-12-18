---
title: SIMPLIFIED_CHINESE
compat: java.util.Locale#SIMPLIFIED_CHINESE
---

# SIMPLIFIED_CHINESE

```java
public static final Locale SIMPLIFIED_CHINESE
```

## 描述

`Locale.SIMPLIFIED_CHINESE` 是**简体中文（中国大陆）**区域的常量，等价于 `new Locale("zh", "CN")`，toString 为 `zh_CN`。

## 字段值

类型 `Locale`，`public static final`，不可变。语言 `zh`、国家 `CN`。源码里 `CHINA` 和 `PRC` 都直接指向这个对象，所以 `Locale.SIMPLIFIED_CHINESE == Locale.CHINA`、`Locale.SIMPLIFIED_CHINESE == Locale.PRC` 都是 `true`。要用中国大陆的中文显示或格式化时，直接引用它比每次构造 `new Locale("zh", "CN")` 更清晰。

## 示例

<!-- doctest java/util/Locale/LocaleJob014.java#SIMPLIFIED_CHINESE-basic -->
```java
{
    Locale sc = Locale.SIMPLIFIED_CHINESE;
    System.out.println("toString -> " + sc);
// => toString -> zh_CN
    System.out.println("language -> " + sc.getLanguage() + ", country -> " + sc.getCountry());
// => language -> zh, country -> CN
    System.out.println("equals new Locale(\"zh\", \"CN\") -> " + sc.equals(new Locale("zh", "CN")));
// => equals new Locale("zh", "CN") -> true
    System.out.println("== Locale.CHINA -> " + (sc == Locale.CHINA) + ", == Locale.PRC -> "
            + (sc == Locale.PRC));
// => == Locale.CHINA -> true, == Locale.PRC -> true
    System.out.println("getDisplayCountry(Locale.CHINESE) -> " + sc.getDisplayCountry(Locale.CHINESE));
// => getDisplayCountry(Locale.CHINESE) -> 中国
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#SIMPLIFIED_CHINESE}}

## 参见

- {{Jref java.util.Locale#TRADITIONAL_CHINESE}} —— 繁体中文（台湾）
- {{Jref java.util.Locale#CHINA}} / {{Jref java.util.Locale#PRC}} —— 指向同一个对象的别名
- {{Jref java.util.Locale#getCountry}} —— 取出国家代码
- [`Locale`](../index.md) —— 这个类型的全部成员
