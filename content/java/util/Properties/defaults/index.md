---
title: defaults
compat: java.util.Properties#defaults
---

# defaults

```java
protected Properties defaults
```

## 描述

`Properties` 的 **`defaults`** 字段保存「本属性表查不到某个键时要去查找的默认值表」。

它表示一张属性表，其中包含当前属性表里找不到的那些键的默认值。查找按键进行：先查本表，本表没有时再递归地查 `defaults` 指向的表及其默认值表。没有默认值时该字段为 `null`。

字段是 `protected` 的，只有子类可以直接访问；外部代码通常通过 `new Properties(defaults)` 构造器设置它，或通过 {{Jref java.util.Properties#getProperty-String}}、{{Jref java.util.Properties#propertyNames}}、{{Jref java.util.Properties#stringPropertyNames}} 等会沿默认值表查找的方法间接利用它。

## 字段值

类型为 `Properties`。保存的是默认值表的引用（可以为 `null`），而不是副本：对默认值表本身所做的修改，之后通过本表查找时同样可见。

## 示例

**在子类中读取 `defaults`**

<!-- doctest java/util/Properties/PropertiesJob067.java#defaults-field -->
```java
Properties defaultsParent = new Properties();
defaultsParent.setProperty("fromDefaults", "yes");
class ExposedProperties extends Properties {
    ExposedProperties(Properties defaults) {
        super(defaults);
    }

    Properties defaultsField() {
        return defaults;
    }
}
ExposedProperties defaultsChild = new ExposedProperties(defaultsParent);
System.out.println("defaults 字段就是传入的默认表: " + (defaultsChild.defaultsField() == defaultsParent));
// => defaults 字段就是传入的默认表: true
System.out.println("类型是 Properties: " + defaultsChild.defaultsField().getClass().getSimpleName());
// => 类型是 Properties: Properties
System.out.println("通过默认表查到: " + defaultsChild.defaultsField().getProperty("fromDefaults"));
// => 通过默认表查到: yes
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#defaults}}

## 参见

- [`Properties(...)`](../constructors/index.md) —— 通过构造器传入默认值表
- {{Jref java.util.Properties#getProperty-String}} —— 沿默认值表链查找属性
- [`Properties`](../index.md) —— 这个类型的全部成员
