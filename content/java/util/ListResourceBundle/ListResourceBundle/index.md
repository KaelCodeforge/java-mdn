---
title: ListResourceBundle(...)
compat: java.util.ListResourceBundle#ListResourceBundle
---

# ListResourceBundle(...)

```java
public ListResourceBundle()
```

## 描述

`ListResourceBundle` 唯一的构造器：通常由子类构造器隐式调用（`super()`），创建一个尚未加载键值对的资源包实例。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/ListResourceBundle/ListResourceBundleBasics.java#constructor-basic -->
```java
Messages created = new Messages();
System.out.println("隐式调用 super() 构造的资源包可用 -> " + created.getString("greeting"));
// => 隐式调用 super() 构造的资源包可用 -> Hello
ResourceBundle anonymous = new ListResourceBundle() {
    protected Object[][] getContents() {
        return new Object[][] {{"only", "one"}};
    }
};
System.out.println("匿名子类 -> " + anonymous.getString("only"));
// => 匿名子类 -> one
```
<!-- /doctest -->

构造器只负责初始化对象本身，键值对在第一次访问时才通过 `getContents()` 懒加载。

## 版本兼容性

{{Compat java.util.ListResourceBundle#ListResourceBundle}}

## 参见

- {{Jref java.util.ListResourceBundle#getContents}} —— 子类提供键值对数组的入口
- {{Jref java.util.ListResourceBundle#getKeys}} —— 枚举资源包及其父包的键
- [`ListResourceBundle`](../index.md) —— 这个类型的全部成员
