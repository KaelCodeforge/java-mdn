---
title: Properties(...)
compat: java.util.Properties#constructors
---

# Properties(...)

```java
public Properties()
public Properties(java.util.Properties defaults)
```

## 描述

`Properties` 的构造器创建一张**空的属性表**：无参构造器不带默认值，带参构造器可以把另一张属性表设为默认值表。

`Properties` 表示一组可持久化的属性：每一对键和对应的值都是字符串。属性表可以包含另一张属性表作为自己的「默认值」（`defaults`）；如果在当前属性表里找不到某个键，就会去第二张属性表里查找。

无参构造器创建的空表没有任何默认值，等价于 `new Properties(null)`。

## 参数

<dl class="api-list">
<dt><code>defaults</code></dt>
<dd>作为本属性表默认值表的属性表。当本表查不到某个键时，会递归地在这张默认值表及其默认值表中查找。可以为 <code>null</code>，表示没有默认值（无参构造器就是这种情况）。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**无参构造器：一张空表**

<!-- doctest java/util/Properties/PropertiesJob067.java#constructors-empty -->
```java
Properties ctorEmpty = new Properties();
System.out.println("new Properties() 为空: " + ctorEmpty.isEmpty());
// => new Properties() 为空: true
System.out.println("查不到的键: " + ctorEmpty.getProperty("any"));
// => 查不到的键: null
```
<!-- /doctest -->

**带默认值表：本表优先，找不到再查默认表**

<!-- doctest java/util/Properties/PropertiesJob067.java#constructors-defaults -->
```java
Properties ctorParent = new Properties();
ctorParent.setProperty("shared", "from-parent");
ctorParent.setProperty("onlyParent", "parent-value");
Properties ctorChild = new Properties(ctorParent);
ctorChild.setProperty("shared", "from-child");
ctorChild.setProperty("onlyChild", "child-value");
System.out.println("子表优先: " + ctorChild.getProperty("shared"));
// => 子表优先: from-child
System.out.println("子表没有时查默认表: " + ctorChild.getProperty("onlyParent"));
// => 子表没有时查默认表: parent-value
System.out.println("都找不到: " + ctorChild.getProperty("none"));
// => 都找不到: null
System.out.println("size 只算子表自身: " + ctorChild.size());
// => size 只算子表自身: 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#Properties, java.util.Properties#Properties-Properties}}

## 参见

- {{Jref java.util.Properties#defaults}} —— 保存默认值表的字段
- {{Jref java.util.Properties#getProperty-String}} —— 按键取值时会沿着默认值表查找
- [`Properties`](../index.md) —— 这个类型的全部成员
