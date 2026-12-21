---
title: parent
compat: java.util.ResourceBundle#parent
---

# parent

```java
protected ResourceBundle parent
```

## 描述

`ResourceBundle` 的 **`parent`** 字段保存这个资源包的父包：当本包找不到某个键时，{{Jref java.util.ResourceBundle#getObject}} 会沿着 `parent` 继续查找。父包与子包构成一条链，本地化资源包只覆盖与默认包不同的键，其余键由父包提供。

## 字段值

类型是 `ResourceBundle`，初始值为 `null`，表示没有父包。字段是 `protected`，子类可以直接读写，包内代码也能访问；外部代码不能直接改它，子类通常通过 {{Jref java.util.ResourceBundle#setParent}} 设置它。用 {{Jref java.util.ResourceBundle#getBundle-String-Locale-ClassLoader-ResourceBundleControl}} 加载资源包时，框架会自动根据候选区域列表把找到的资源包串成父链，不需要手写这段逻辑。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#parent-field -->
```java
MapBundle base = new MapBundle("title", "Base title", "shared", "from base");
MapBundle child = new MapBundle("shared", "from child", "extra", "child only");
System.out.println("初始时 child.parent -> " + child.parentField());
// => 初始时 child.parent -> null
child.attach(base);
System.out.println("setParent 后 child.parent == base -> " + (child.parentField() == base));
// => setParent 后 child.parent == base -> true
System.out.println("子包自己的 shared -> " + child.getString("shared"));
// => 子包自己的 shared -> from child
System.out.println("子包没有的 title 沿 parent 查找 -> " + child.getString("title"));
// => 子包没有的 title 沿 parent 查找 -> Base title
```
<!-- /doctest -->

示例中的 `MapBundle` 在子类方法里读取 `parent` 字段验证它的值；`child.getString("title")` 在子包中找不到，于是顺着 `parent` 找到了父包里的值。

## 版本兼容性

{{Compat java.util.ResourceBundle#parent}}

## 参见

- {{Jref java.util.ResourceBundle#setParent}} —— 通过受保护的方法设置父包
- {{Jref java.util.ResourceBundle#getObject}} —— 沿父链逐级查找对象
- {{Jref java.util.ResourceBundle#keySet}} —— 汇总本包与所有父包的键
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
