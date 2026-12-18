---
title: Boolean
compat: java.lang.Boolean
---

# Boolean

**`Boolean`** 是基本类型 `boolean` 的包装类：它把一个 `boolean` 值装在对象里，并提供基本值与字符串之间的转换、比较、哈希以及布尔逻辑运算等工具方法和常量。

## 描述

`Boolean` 类包装一个基本类型 `boolean` 的值；每个 `Boolean` 类型的对象内部只包含一个类型为 `boolean` 的字段。除此之外，这个类还提供了许多在 `boolean` 与 `String` 之间互相转换的方法，以及其他处理布尔值时常用的常量和工具方法。

```java
public final class Boolean implements java.io.Serializable, java.lang.Comparable<java.lang.Boolean>
```

类的使用可以按场景归纳：

| 场景 | 成员 | 说明 |
|---|---|---|
| 创建对象 | {{Jref java.lang.Boolean#valueOf}} | 静态工厂，返回共享的常量对象，优先使用 |
| | [`Boolean(...)`](../constructors/index.md) | 两个构造器，每次都会创建新实例 |
| 共享常量 | {{Jref java.lang.Boolean#TRUE}} / {{Jref java.lang.Boolean#FALSE}} | 表示 `true` / `false` 的唯一对象实例 |
| 基本类型信息 | {{Jref java.lang.Boolean#TYPE}} | 表示基本类型 `boolean` 的 `Class` 对象 |
| 基本值互转 | {{Jref java.lang.Boolean#booleanValue}} | 取出对象包装的 `boolean` |
| | {{Jref java.lang.Boolean#parseBoolean}} | 解析字符串为基本类型 `boolean` |
| | {{Jref java.lang.Boolean#toString}} | 把 `boolean` 转成 `"true"` / `"false"` |
| 比较与判等 | {{Jref java.lang.Boolean#compare}} / {{Jref java.lang.Boolean#compareTo}} | `false` 小于 `true` |
| | {{Jref java.lang.Boolean#equals}} | 仅当参数是表示相同值的 `Boolean` 时为 `true` |
| | {{Jref java.lang.Boolean#hashCode}} | `true` 的哈希码是 `1231`，`false` 是 `1237` |
| 逻辑运算 | {{Jref java.lang.Boolean#logicalAnd}} / {{Jref java.lang.Boolean#logicalOr}} / {{Jref java.lang.Boolean#logicalXor}} | 把逻辑与、逻辑或、逻辑异或封装成静态方法 |
| 系统属性 | {{Jref java.lang.Boolean#getBoolean}} | 读取名为参数的系统属性是否为 `"true"` |

有几个容易混淆的点值得单独说明：

- **字符串解析只认 `"true"`**：{{Jref java.lang.Boolean#parseBoolean}} 与 {{Jref java.lang.Boolean#valueOf}} 的字符串重载都只把忽略大小写等于 `"true"` 的字符串当作真；`"yes"`、`"1"`、带空格的 `" true "` 以及 `null` 一律得到 `false`。
- **`getBoolean` 读的是系统属性**：它按参数名去 `System.getProperty` 里查值，不是把参数本身当布尔字符串解析；属性不存在时返回 `false`。
- **`valueOf` 与构造器**：`valueOf` 返回 `TRUE` / `FALSE` 常量，用 `==` 比较即可成立；`new Boolean(true)` 每次产生新对象，只满足 `equals`。
- **自动装箱与拆箱**：把 `boolean` 赋给 `Boolean` 会调用 `valueOf`，把 `Boolean` 当 `boolean` 用会调用 `booleanValue()`；若 `Boolean` 引用为 `null`，拆箱会抛 `NullPointerException`。

## 示例

<!-- doctest java/lang/Boolean/BooleanJob060.java#Boolean-basics -->
```java
Boolean boxed = Boolean.valueOf(true);
boolean primitive = Boolean.parseBoolean("false");
System.out.println("包装对象: " + boxed + "，拆箱: " + boxed.booleanValue());
// => 包装对象: true，拆箱: true
System.out.println("字符串转基本类型: " + primitive + "，再转字符串: " + Boolean.toString(primitive));
// => 字符串转基本类型: false，再转字符串: false
```
<!-- /doctest -->

{{Members java.lang.Boolean}}

## 版本兼容性

{{Compat java.lang.Boolean}}

{{MemberCompat java.lang.Boolean}}

## 参见

- [`java.lang`](../index.md): 本包全部类型
- {{Jref java.lang.Comparable#compareTo}}: `Boolean` 实现的比较约定
- [`Integer`](../Integer/index.md): 另一个数值包装类，可以对照其 `valueOf` 缓存与解析方法
