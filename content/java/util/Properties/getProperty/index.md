---
title: getProperty()
compat: java.util.Properties#getProperty
---

# getProperty()

```java
public String getProperty(String key)
public String getProperty(String key, String defaultValue)
```

## 描述

`Properties` 的 **`getProperty`** 按指定的键查找属性值。如果本属性表里没有这个键，就递归地检查默认值表及默认值表的默认值表。

只有对应的值确实是 `String` 时才会返回；值为其他类型时视为本表未找到，继续沿默认值表查找。两个重载的区别只在找不到时的处理：单参数重载返回 `null`，双参数重载返回给定的默认值参数（即使 `defaultValue` 本身是 `null` 也照常返回）。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要查找的属性键。</dd>
<dt><code>defaultValue</code></dt>
<dd>查不到属性时要返回的默认值。只有双参数重载有这个参数。</dd>
</dl>

## 返回值

返回本属性表中与 `key` 对应的 `String` 值；本表没有时递归查默认值表。

- `getProperty(String key)`：查不到时返回 `null`。
- `getProperty(String key, String defaultValue)`：查不到时返回 `defaultValue`（`defaultValue` 为 `null` 时返回 `null`）。

## 示例

**单参数版与默认值表链**

<!-- doctest java/util/Properties/PropertiesJob067.java#getProperty-single -->
```java
Properties getOne = new Properties();
getOne.setProperty("color", "blue");
System.out.println("存在 -> " + getOne.getProperty("color"));
// => 存在 -> blue
System.out.println("不存在 -> " + getOne.getProperty("size"));
// => 不存在 -> null
getOne.put("number", 42);
System.out.println("值不是 String 视为未找到 -> " + getOne.getProperty("number"));
// => 值不是 String 视为未找到 -> null
Properties getParent = new Properties();
getParent.setProperty("region", "north");
getParent.setProperty("owner", "ops");
Properties getGrand = new Properties(getParent);
getGrand.setProperty("region", "global");
Properties getChild = new Properties(getGrand);
getChild.setProperty("name", "leaf");
System.out.println("自身 -> " + getChild.getProperty("name"));
// => 自身 -> leaf
System.out.println("父表覆盖祖先表 -> " + getChild.getProperty("region"));
// => 父表覆盖祖先表 -> global
System.out.println("递归查到祖先表 -> " + getChild.getProperty("owner"));
// => 递归查到祖先表 -> ops
```
<!-- /doctest -->

**双参数版提供兜底值**

<!-- doctest java/util/Properties/PropertiesJob067.java#getProperty-default -->
```java
Properties getDefault = new Properties();
getDefault.setProperty("mode", "fast");
System.out.println("存在 -> " + getDefault.getProperty("mode", "slow"));
// => 存在 -> fast
System.out.println("不存在 -> " + getDefault.getProperty("missing", "slow"));
// => 不存在 -> slow
Properties getDefaultChild = new Properties(getDefault);
System.out.println("默认表里有 -> " + getDefaultChild.getProperty("mode", "slow"));
// => 默认表里有 -> fast
System.out.println("默认值可以是 null -> " + getDefault.getProperty("missing", null));
// => 默认值可以是 null -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#getProperty-String, java.util.Properties#getProperty-String-String}}

## 参见

- {{Jref java.util.Properties#setProperty}} —— 写入属性键值对
- {{Jref java.util.Properties#defaults}} —— 保存默认值表的字段
- {{Jref java.util.Properties#stringPropertyNames}} —— 列出所有字符串属性键
- [`Properties`](../index.md) —— 这个类型的全部成员
