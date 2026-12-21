---
title: getKeys()
compat: java.util.PropertyResourceBundle#getKeys
---

# getKeys()

```java
public Enumeration<String> getKeys()
```

## 描述

返回这个 `ResourceBundle` 及其**父资源包**中所有键的枚举。子包和父包恰好有同名键时，枚举里只出现一次，值为子包中的那个。

这个方法覆盖了抽象基类 `ResourceBundle` 的 `getKeys()`。返回的 `Enumeration` 依次给出本资源包自己的键，再继续给出父资源包链上的键；如果这个资源包没有父包，就只有自己的键。

## 返回值

包含本资源包及其父资源包中所有键的 `Enumeration<String>`。

## 示例

<!-- doctest java/util/PropertyResourceBundle/PropertyResourceBundleBasics.java#get-keys -->
```java
ResourceBundle parent = new PropertyResourceBundle(new StringReader("shared=from-parent\nonlyParent=p\n"));
ChildBundle child = new ChildBundle(new StringReader("shared=from-child\nonlyChild=c\n"), parent);
System.out.println("子包 getKeys（含父包）: " + sortedKeys(child.getKeys()));
// => 子包 getKeys（含父包）: [onlyChild, onlyParent, shared]
PropertyResourceBundle alone = new PropertyResourceBundle(new StringReader("k1=v1\nk2=v2\n"));
System.out.println("单独资源包的 getKeys: " + sortedKeys(alone.getKeys()));
// => 单独资源包的 getKeys: [k1, k2]
```
<!-- /doctest -->

子包的 `getKeys()` 同时列出了自己的键（`shared`、`onlyChild`）和父包的键（`onlyParent`），其中父子都有的 `shared` 只出现一次；单独的资源包只列出自己的两个键。为了输出稳定，这里把枚举收进 `TreeSet` 再打印。

## 版本兼容性

{{Compat java.util.PropertyResourceBundle#getKeys}}

## 参见

- {{Jref java.util.PropertyResourceBundle#handleKeySet}} —— 只返回本资源包自己的键
- {{Jref java.util.PropertyResourceBundle#handleGetObject}} —— 按键取对应的值
- [`PropertyResourceBundle`](../index.md) —— 这个类型的全部成员
- [`ResourceBundle.keySet`](../../ResourceBundle/) —— 把所有键作为 `Set` 返回
