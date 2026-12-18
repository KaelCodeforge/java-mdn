---
title: booleanValue()
compat: java.lang.Boolean#booleanValue
---

# booleanValue()

```java
public boolean booleanValue()
```

## 描述

`booleanValue()` 返回这个 `Boolean` 对象所包装的基本类型 `boolean` 值。它与 `valueOf(boolean)` 互逆；在需要拆箱（把 `Boolean` 当 `boolean` 用）时，编译器自动插入的也正是这个方法。

返回值来自对象创建时保存的值，与调用多少次无关；如果 `Boolean` 引用本身是 `null`，调用实例方法会抛 `NullPointerException`（自动拆箱同理）。

## 返回值

返回 `boolean`：`Boolean.TRUE.booleanValue()` 为 `true`，`Boolean.FALSE.booleanValue()` 为 `false`。

## 示例

<!-- doctest java/lang/Boolean/BooleanJob060.java#booleanValue-basic -->
```java
Boolean truthy = Boolean.valueOf(true);
Boolean falsy = Boolean.valueOf(false);
boolean a = truthy.booleanValue();
System.out.println("TRUE 拆箱: " + a);
// => TRUE 拆箱: true
System.out.println("FALSE 拆箱: " + falsy.booleanValue());
// => FALSE 拆箱: false
System.out.println("拆箱结果与解析一致: " + (Boolean.parseBoolean("TrUe") == truthy.booleanValue()));
// => 拆箱结果与解析一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#booleanValue}}

## 参见

- {{Jref java.lang.Boolean#valueOf}}: 把 `boolean` 包装成 `Boolean`
- {{Jref java.lang.Boolean#parseBoolean}}: 从字符串得到基本类型 `boolean`
- [`Boolean`](../index.md): 这个类型的全部成员
