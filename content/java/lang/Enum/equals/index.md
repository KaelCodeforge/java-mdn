---
title: equals()
compat: java.lang.Enum#equals
---

# equals()

```java
public final boolean equals(Object other)
```

## 描述

`Enum` 的 `equals` 仅在指定对象就是当前这个枚举常量本身时返回 `true`，效果等同于 `==`。

每个枚举常量都是单例，没有值相同但对象不同的情况，所以等价的判定就是引用比较。方法被声明为 `final`，枚举类不能重写它。与 `==` 相比，`equals` 唯一多出的作用是：参数可以是任意对象，不必在编译期就是同一个枚举类型，传 `null` 或别的类型会得到 `false` 而不是空指针异常。

## 参数

<dl class="api-list">
<dt><code>other</code></dt>
<dd>要与当前对象比较相等性的对象。</dd>
</dl>

## 返回值

返回 `boolean`：`other` 与当前常量是同一个对象时返回 `true`；`other` 为 `null`、是另一个枚举常量或任意其他类型的对象时返回 `false`。

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#equals-identity -->
```java
System.out.println("RED.equals(RED) -> " + Color.RED.equals(Color.RED));
// => RED.equals(RED) -> true
System.out.println("RED.equals(GREEN) -> " + Color.RED.equals(Color.GREEN));
// => RED.equals(GREEN) -> false
System.out.println("RED.equals(\"RED\") -> " + Color.RED.equals("RED"));
// => RED.equals("RED") -> false
System.out.println("RED.equals(null) -> " + Color.RED.equals(null));
// => RED.equals(null) -> false
System.out.println("与 == 等价 -> " + (Color.RED.equals(Color.valueOf("RED")) == (Color.RED == Color.valueOf("RED"))));
// => 与 == 等价 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#equals}}

## 参见

- {{Jref java.lang.Enum#hashCode}} —— 与身份判等一致的哈希码
- {{Jref java.lang.Enum#compareTo}} —— 按声明顺序比较大小
- [`Enum`](../index.md) —— 这个类型的全部成员
