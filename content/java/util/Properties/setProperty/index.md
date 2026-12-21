---
title: setProperty()
compat: java.util.Properties#setProperty
---

# setProperty()

```java
public Object setProperty(String key, String value)
```

## 描述

`Properties` 的 **`setProperty`** 调用 `Hashtable` 的 `put` 方法把键值对放入本属性表，是为了与 `getProperty` 成对使用而提供的；它强制键和值都使用字符串，返回值是 `Hashtable.put` 的结果，即该键之前的值。

因为 `Properties` 继承自 `Hashtable`，也可以直接调用 `put` / `putAll`，但那样允许插入非字符串的键或值；官方强烈建议改用 `setProperty`。

返回的「之前的值」只指本属性表自身，不会去默认值表里找：即使默认值表里有这个键，只要本表里还没有，返回值仍然是 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要放入本属性表的键。</dd>
<dt><code>value</code></dt>
<dd>与 <code>key</code> 对应的值。</dd>
</dl>

## 返回值

返回本属性表中该键**之前的值**；如果之前没有这个键则返回 `null`。返回类型是 `Object`（实际存进去的值是 `String`）。

## 异常

`setProperty` 底层依赖 `Hashtable.put`，而 `Hashtable` 不允许 `null` 键或 `null` 值：`key` 或 `value` 为 `null` 时会抛出 `NullPointerException`。

## 示例

**写入、覆盖与返回值**

<!-- doctest java/util/Properties/PropertiesJob067.java#setProperty-basic -->
```java
Properties setProps = new Properties();
Object first = setProps.setProperty("lang", "zh");
Object second = setProps.setProperty("lang", "en");
System.out.println("首次返回 -> " + first);
// => 首次返回 -> null
System.out.println("覆盖返回旧值 -> " + second);
// => 覆盖返回旧值 -> zh
System.out.println("返回类型是 -> " + second.getClass().getSimpleName());
// => 返回类型是 -> String
System.out.println("当前值 -> " + setProps.getProperty("lang"));
// => 当前值 -> en
Properties setInherited = new Properties(setProps);
System.out.println("键只在默认表里时 setProperty 返回 -> " + setInherited.setProperty("lang", "de"));
// => 键只在默认表里时 setProperty 返回 -> null
System.out.println("默认表未被改动: " + setProps.getProperty("lang"));
// => 默认表未被改动: en
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#setProperty}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 按键读取属性
- {{Jref java.util.Properties#defaults}} —— 默认值表
- [`Properties`](../index.md) —— 这个类型的全部成员
