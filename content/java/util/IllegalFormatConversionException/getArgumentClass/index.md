---
title: getArgumentClass()
compat: java.util.IllegalFormatConversionException#getArgumentClass
---

# getArgumentClass()

```java
public Class<?> getArgumentClass()
```

## 描述

返回与格式转换符不兼容的那个参数的实际类。

例如 `String.format("%d", "abc")` 抛出异常时，此方法返回 `String.class`（类型名 `java.lang.String`）。这个类来自运行时对象的 `getClass()`，所以以基本类型传入的参数会以包装类型出现（如 `42` 对应 `Integer.class`），而不是 `int.class`；数组参数则是对应的数组类（如 `int[].class`）。

## 返回值

返回 `Class<?>` 对象，非 `null`（构造器拒绝 `null`）；返回的是构造时传入的同一个 `Class` 实例（`==` 相等），而不是类名字符串。类型名可以用 `getName()` 获取：普通类得到全限定名（如 `java.lang.String`），数组类得到虚拟机内部名称（如 `[I`）。

## 示例

<!-- doctest java/util/IllegalFormatConversionException/IllegalFormatConversionBasics.java#getArgumentClass -->
```java
Class<?> argClass = String.class;
IllegalFormatConversionException argEx = new IllegalFormatConversionException('d', argClass);
System.out.println("getArgumentClass(): " + argEx.getArgumentClass().getName());
// => getArgumentClass(): java.lang.String
System.out.println("返回构造时传入的同一个 Class 引用: " + (argEx.getArgumentClass() == argClass));
// => 返回构造时传入的同一个 Class 引用: true
try {
    String.format("%d", 1.5);
} catch (IllegalFormatConversionException ex) {
    System.out.println("double 配 %d 的 argumentClass: " + ex.getArgumentClass().getName());
// => double 配 %d 的 argumentClass: java.lang.Double
}
try {
    String.format("%d", new int[] {1, 2});
} catch (IllegalFormatConversionException ex) {
    System.out.println("int[] 配 %d 的 argumentClass: " + ex.getArgumentClass().getName());
// => int[] 配 %d 的 argumentClass: [I
}
```
<!-- /doctest -->

直接构造时返回的就是传入的同一个 `String.class` 引用；`1.5` 自动装箱为 `Double`，所以 `%d` 配它得到 `java.lang.Double`；`int[]` 配 `%d` 得到数组类型名 `[I`。

## 版本兼容性

{{Compat java.util.IllegalFormatConversionException#getArgumentClass}}

## 参见

- {{Jref java.util.IllegalFormatConversionException#getConversion}} —— 与该参数类型不匹配的转换符
- {{Jref java.util.IllegalFormatConversionException#getMessage}} —— 参数类名在诊断消息中的位置
- [`IllegalFormatConversionException`](../index.md) —— 这个类型的全部成员
