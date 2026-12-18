---
title: stringPropertyNames()
compat: java.util.Properties#stringPropertyNames
---

# stringPropertyNames()

```java
public Set<String> stringPropertyNames()
```

## 描述

`Properties` 的 **`stringPropertyNames`** 返回一个键的 `Set`，其中每个键以及它对应的值都是字符串；同时包含默认值表里名字尚未在主属性表中出现的键。

键或值不是 `String` 类型的属性会被忽略：不放进返回的集合，也不会抛异常。

返回的集合**不由** `Properties` 对象支撑（backed）：之后修改 `Properties` 不会反映到这个集合里，修改这个集合也不会影响 `Properties`。

## 返回值

返回本属性表及默认值表中「键和值都是字符串」的键组成的 `Set<String>`。返回的是调用时的一份独立快照，与 `Properties` 对象不共享数据。

## 示例

**过滤非字符串键值、合并默认表、与属性表互不影响**

<!-- doctest java/util/Properties/PropertiesJob067.java#stringPropertyNames-basic -->
```java
Properties strDefaults = new Properties();
strDefaults.setProperty("host", "default-host");
strDefaults.setProperty("timeout", "30");
strDefaults.put(9, "nine");
Properties strChild = new Properties(strDefaults);
strChild.setProperty("host", "localhost");
strChild.setProperty("port", "8080");
strChild.put("count", 3);
strChild.put(7, "seven");
System.out.println("stringPropertyNames -> " + new TreeSet<>(strChild.stringPropertyNames()));
// => stringPropertyNames -> [host, port, timeout]
Set<String> strNameSet = strChild.stringPropertyNames();
strChild.setProperty("later", "yes");
System.out.println("之后新增属性，已取出的 Set 不变 -> " + new TreeSet<>(strNameSet));
// => 之后新增属性，已取出的 Set 不变 -> [host, port, timeout]
strNameSet.remove("port");
System.out.println("从 Set 删除后 Properties 仍保留 -> " + strChild.getProperty("port"));
// => 从 Set 删除后 Properties 仍保留 -> 8080
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#stringPropertyNames}}

## 参见

- {{Jref java.util.Properties#propertyNames}} —— 以 `Enumeration` 形式返回全部键
- {{Jref java.util.Properties#getProperty-String}} —— 按键取值
- {{Jref java.util.Properties#defaults}} —— 提供默认值的属性表
- [`Properties`](../index.md) —— 这个类型的全部成员
