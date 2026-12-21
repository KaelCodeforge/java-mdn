---
title: valueOf()
compat: java.lang.Enum#valueOf
---

# valueOf()

```java
public static T valueOf(Class<T> enumType, String name)
```

## 描述

`Enum` 的静态方法 `valueOf` 返回指定枚举类型中名字匹配的枚举常量：名称必须与声明该常量时使用的标识符完全一致，多余空白也不允许。

对于具体的枚举类型 `T`，编译器还会隐式声明一个 `public static T valueOf(String)` 方法，通常直接写 `Color.valueOf("RED")` 更简洁；`Enum.valueOf(Color.class, "RED")` 则适合在只有 `Class` 对象的泛型代码里按名查常量。某个枚举类型的全部常量还可以通过该类型隐式的 `public static T[] values()` 取得。

## 参数

<dl class="api-list">
<dt><code>enumType</code></dt>
<dd>要从中返回常量的枚举类型的 <code>Class</code> 对象。</dd>
<dt><code>name</code></dt>
<dd>要返回的常量名称，必须精确匹配声明标识符。</dd>
</dl>

## 返回值

返回 `T`，名称匹配的那个枚举常量。枚举常量是单例，所以返回的就是该常量本身（与 `Color.RED` 是同一个对象）。名称不匹配或类型不是枚举时不会返回，直接抛异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定枚举类型中没有该名称的常量，或指定的 `Class` 对象不表示枚举类型 | `IllegalArgumentException` |
| `enumType` 或 `name` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#valueOf-basic -->
```java
Color red = Enum.valueOf(Color.class, "RED");
System.out.println("Enum.valueOf(Color.class, \"RED\") == Color.RED -> " + (red == Color.RED));
// => Enum.valueOf(Color.class, "RED") == Color.RED -> true
System.out.println("隐式 valueOf(\"GREEN\") == Color.GREEN -> " + (Color.valueOf("GREEN") == Color.GREEN));
// => 隐式 valueOf("GREEN") == Color.GREEN -> true
try {
    Enum.valueOf(Color.class, "red");
} catch (IllegalArgumentException e) {
    System.out.println("大小写不匹配的常量名 -> " + e.getClass().getSimpleName());
// => 大小写不匹配的常量名 -> IllegalArgumentException
}
try {
    Enum.valueOf((Class) String.class, "RED");
} catch (IllegalArgumentException e) {
    System.out.println("非枚举类型 -> " + e.getClass().getSimpleName());
// => 非枚举类型 -> IllegalArgumentException
}
try {
    Enum.valueOf(Color.class, null);
} catch (NullPointerException e) {
    System.out.println("name 为 null -> " + e.getClass().getSimpleName());
// => name 为 null -> NullPointerException
}
try {
    Enum.valueOf((Class) null, "RED");
} catch (NullPointerException e) {
    System.out.println("enumType 为 null -> " + e.getClass().getSimpleName());
// => enumType 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#valueOf}}

## 参见

- {{Jref java.lang.Enum#name}} —— 常量名与 `valueOf` 的匹配规则
- {{Jref java.lang.Enum#toString}} —— 可重写的显示字符串，与按名查找无关
- [`Enum`](../index.md) —— 这个类型的全部成员
