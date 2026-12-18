---
title: ResourceBundle(...)
compat: java.util.ResourceBundle#ResourceBundle
---

# ResourceBundle(...)

```java
public ResourceBundle()
```

## 描述

`ResourceBundle` 的**唯一构造器**：由子类构造器调用（通常是隐式调用 `super()`），本身不做任何初始化，只负责让子类实例得以创建。`ResourceBundle` 是抽象类，不能直接 `new ResourceBundle()`，要么继承并实现 {{Jref java.util.ResourceBundle#handleGetObject}} 和 {{Jref java.util.ResourceBundle#getKeys}}，要么直接用现成的 `ListResourceBundle`、`PropertyResourceBundle`，更常见的则是通过 {{Jref java.util.ResourceBundle#getBundle-String}} 工厂方法把加载和缓存交给框架完成。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#constructor-subclass -->
```java
MapBundle bundle = new MapBundle("greeting", "Hello", "count", Integer.valueOf(3));
System.out.println("子类构造器隐式调用 super()，得到可用的 ResourceBundle 实例");
// => 子类构造器隐式调用 super()，得到可用的 ResourceBundle 实例
System.out.println("greeting -> " + bundle.getString("greeting"));
// => greeting -> Hello
System.out.println("count -> " + bundle.getObject("count"));
// => count -> 3
ResourceBundle anonymous = new ResourceBundle() {
    protected Object handleGetObject(String key) {
        return "fixed".equals(key) ? "value" : null;
    }

    public Enumeration<String> getKeys() {
        return Collections.enumeration(Collections.singletonList("fixed"));
    }
};
System.out.println("匿名子类 fixed -> " + anonymous.getString("fixed"));
// => 匿名子类 fixed -> value
```
<!-- /doctest -->

示例里的 `MapBundle` 继承 `ResourceBundle` 并实现了两个抽象方法；`new MapBundle(...)` 会自动触发对 `ResourceBundle()` 的隐式调用。匿名子类的写法同样可行，但只能用于简单场景。

通过 `getBundle` 加载的资源包，其 `getBaseBundleName()` 和 `getLocale()` 会被框架填好；手动 `new` 出来的实例这两个值分别是 `null` 和 `null`，见 {{Jref java.util.ResourceBundle#getBaseBundleName}} 与 {{Jref java.util.ResourceBundle#getLocale}}。

## 版本兼容性

{{Compat java.util.ResourceBundle#ResourceBundle}}

## 参见

- {{Jref java.util.ResourceBundle#handleGetObject}} —— 子类必须实现：按键取单个对象
- {{Jref java.util.ResourceBundle#getKeys}} —— 子类必须实现：返回本包及父包的键
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
