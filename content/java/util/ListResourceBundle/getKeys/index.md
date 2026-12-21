---
title: getKeys()
compat: java.util.ListResourceBundle#getKeys
---

# getKeys()

```java
public Enumeration<String> getKeys()
```

## 描述

`getKeys` 返回一个 `Enumeration`，遍历本资源包**及其所有父包**中包含的键。

## 返回值

返回 `Enumeration<String>`，包含本资源包自有的键，以及沿父链从各级父包继承来的键。子包与父包同名的键只出现一次（子包覆盖父包）。普通资源包上都没有父包时，枚举的就是本包自己的键。

## 示例

<!-- doctest java/util/ListResourceBundle/ListResourceBundleBasics.java#getKeys-basic -->
```java
Messages base = new Messages();
Messages_fr fr = new Messages_fr();
Set<String> before = new TreeSet<String>();
Enumeration<String> beforeKeys = fr.getKeys();
while (beforeKeys.hasMoreElements()) {
    before.add(beforeKeys.nextElement());
}
System.out.println("未挂父包时的键 -> " + before);
// => 未挂父包时的键 -> [greeting]
fr.attach(base);
Set<String> keys = new TreeSet<String>();
Enumeration<String> e = fr.getKeys();
while (e.hasMoreElements()) {
    keys.add(e.nextElement());
}
System.out.println("挂上父包后的键 -> " + keys);
// => 挂上父包后的键 -> [answer, greeting, ok, onlyInBase]
System.out.println("父包的 onlyInBase 也被枚举到 -> " + keys.contains("onlyInBase"));
// => 父包的 onlyInBase 也被枚举到 -> true
```
<!-- /doctest -->

`ListResourceBundle` 的实现会把 `getContents()` 的键集与父包的 `getKeys()` 合并去重，所以遍历结果不需要调用方再做过滤。

## 版本兼容性

{{Compat java.util.ListResourceBundle#getKeys}}

## 参见

- {{Jref java.util.ListResourceBundle#getContents}} —— 本包自有的键值对来源
- {{Jref java.util.ListResourceBundle#handleGetObject}} —— 按键取值
- [`ListResourceBundle`](../index.md) —— 这个类型的全部成员
