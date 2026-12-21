---
title: getKeys()
compat: java.util.ResourceBundle#getKeys
---

# getKeys()

```java
public abstract Enumeration<String> getKeys()
```

## 描述

`ResourceBundle` 的 **`getKeys`** 抽象方法返回一个键的枚举，内容是这个资源包**及其父包**包含的全部键。每个具体的资源包子类都必须实现它，供遍历和 `handleKeySet` 等操作使用。

`getKeys` 是 `ResourceBundle` 的两个抽象方法之一，另一个是 {{Jref java.util.ResourceBundle#handleGetObject}}。`ListResourceBundle` 已经实现了它：把自身内容表的键与 `parent.getKeys()` 的结果合并成枚举；手写子类时最常见的实现方式就是 `Collections.enumeration(keySet())` 或者像示例里的 `MapBundle` 那样先列出自己的键，再合并父包的键。默认的 {{Jref java.util.ResourceBundle#handleKeySet}} 会用 `getKeys()` 的结果逐个调用 `handleGetObject` 过滤掉返回 `null` 的键。

## 返回值

返回 `Enumeration<String>`：遍历本资源包和父包中所有键的枚举。按约定，如果本包存在父包，枚举结果应同时覆盖父包的键（不要重复）；重复的键只应出现一次。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#getKeys-basic -->
```java
ResourceBundle fr = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
Set<String> keys = new TreeSet<String>();
Enumeration<String> e = fr.getKeys();
while (e.hasMoreElements()) {
    keys.add(e.nextElement());
}
System.out.println("fr 包的 getKeys（含父包键）-> " + keys);
// => fr 包的 getKeys（含父包键）-> [colors, count, empty, greeting, ok]
System.out.println("包含只存在于父包的 colors -> " + keys.contains("colors"));
// => 包含只存在于父包的 colors -> true
```
<!-- /doctest -->

示例中的 `Messages_fr` 只定义了 `greeting` 和 `ok`，但 `getKeys()` 的结果里还包含来自父包 `Messages` 的 `colors`、`count`、`empty`。

## 版本兼容性

{{Compat java.util.ResourceBundle#getKeys}}

## 参见

- {{Jref java.util.ResourceBundle#handleGetObject}} —— 另一个必须实现的抽象方法
- {{Jref java.util.ResourceBundle#keySet}} —— 返回所有键的 `Set`
- {{Jref java.util.ResourceBundle#handleKeySet}} —— 只返回本包包含的键
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
