---
title: getContents()
compat: java.util.ListResourceBundle#getContents
---

# getContents()

```java
protected abstract Object[][] getContents()
```

## 描述

`getContents` 是 `ListResourceBundle` 的抽象方法，子类必须实现它：返回一个二维 `Object` 数组，每个元素是一对「键、值」。

返回的数组本身就是资源包的「数据源」：值的类型不受限制，字符串、数组、自定义对象都可以直接放进去。

`ListResourceBundle` 在首次访问时调用本方法并把结果建成查找表，因此：

- 数组里的键或值为 `null` 时，建立查找表会抛 `NullPointerException`；
- 键重复时，后出现的值覆盖先出现的值；
- 键区分大小写。

## 返回值

返回 `Object[][]`：每个元素都是一个长度为 2 的 `Object` 数组，`[0]` 是键（必须为 `String`），`[1]` 是与该键关联的值（可以是任意对象）。

## 示例

<!-- doctest java/util/ListResourceBundle/ListResourceBundleBasics.java#getContents-basic -->
```java
Messages m = new Messages();
Object[][] contents = m.getContents();
System.out.println("条目数 -> " + contents.length);
// => 条目数 -> 4
for (Object[] pair : contents) {
    System.out.println("键 " + pair[0] + " -> " + pair[1] + "（" + pair[1].getClass().getSimpleName() + "）");
// => 键 greeting -> Hello（String）
// => 键 ok -> OK（String）
// => 键 answer -> 42（Integer）
// => 键 onlyInBase -> base（String）
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListResourceBundle#getContents}}

## 参见

- {{Jref java.util.ListResourceBundle#handleGetObject}} —— 按单个键取值的入口
- {{Jref java.util.ListResourceBundle#getKeys}} —— 枚举全部键
- [`ListResourceBundle`](../index.md) —— 这个类型的全部成员
