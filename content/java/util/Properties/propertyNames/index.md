---
title: propertyNames()
compat: java.util.Properties#propertyNames
---

# propertyNames()

```java
public Enumeration<?> propertyNames()
```

## 描述

`Properties` 的 **`propertyNames`** 返回本属性表中所有键的枚举，包括默认值表里名字尚未在主属性表中出现的那些键。

如果默认值表和当前属性表里有同名的键，只算一次。枚举的遍历顺序不做保证。

## 返回值

返回包含本属性表以及默认值表中全部键的 `Enumeration<?>`（同名键去重）。如果属性表中有非 `String` 类型的键，枚举过程中会抛出 `ClassCastException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本属性表中任何一个键不是字符串 | `ClassCastException` |

## 示例

**枚举自身与默认值表的键**

<!-- doctest java/util/Properties/PropertiesJob067.java#propertyNames-basic -->
```java
Properties namesDefaults = new Properties();
namesDefaults.setProperty("c", "3");
namesDefaults.setProperty("a", "0");
Properties namesChild = new Properties(namesDefaults);
namesChild.setProperty("b", "2");
namesChild.setProperty("a", "1");
List<String> nameList = new ArrayList<>();
for (Enumeration<?> e = namesChild.propertyNames(); e.hasMoreElements(); ) {
    nameList.add((String) e.nextElement());
}
Collections.sort(nameList);
System.out.println("包含自身与默认表的键并去重 -> " + nameList);
// => 包含自身与默认表的键并去重 -> [a, b, c]
System.out.println("枚举元素的类型 -> " + namesChild.propertyNames().nextElement().getClass().getSimpleName());
// => 枚举元素的类型 -> String
```
<!-- /doctest -->

**非字符串键导致异常**

<!-- doctest java/util/Properties/PropertiesJob067.java#propertyNames-non-string -->
```java
Properties badNames = new Properties();
badNames.put(1, "one");
try {
    badNames.propertyNames();
} catch (ClassCastException e) {
    System.out.println("非 String 键 -> " + e.getClass().getSimpleName());
// => 非 String 键 -> ClassCastException
}
Properties badNameDefaults = new Properties();
badNameDefaults.put(2, "two");
Properties badNameChild = new Properties(badNameDefaults);
badNameChild.setProperty("ok", "yes");
try {
    badNameChild.propertyNames();
} catch (ClassCastException e) {
    System.out.println("默认表里有非 String 键 -> " + e.getClass().getSimpleName());
// => 默认表里有非 String 键 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#propertyNames}}

## 参见

- {{Jref java.util.Properties#stringPropertyNames}} —— 直接返回键的 `Set`，并跳过非字符串键值
- {{Jref java.util.Properties#defaults}} —— 提供默认值的属性表
- [`Properties`](../index.md) —— 这个类型的全部成员
