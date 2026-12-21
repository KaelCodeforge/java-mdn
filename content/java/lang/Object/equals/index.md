---
title: equals()
compat: java.lang.Object#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

判断本对象与 `object` 是否「相等」。`Object` 的默认实现就是 `==`：**同一个对象才相等**；需要按内容比较的类（`String`、`Integer`……）自己覆写。

**默认实现比的是身份**：两个 `new` 出来的 `Object` 互不相等，哪怕字段全一样；`String` 覆写后变成内容比较：

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与之比较的对象，可以为 <code>null</code>（返回 <code>false</code>）。</dd>
</dl>

## 返回值

`boolean`。默认实现下只有 `this == object` 时为 `true`，`object` 为 `null` 也是 `false`；覆写后由类的「相等」定义决定。

## 示例

<!-- doctest java/lang/Object/ObjectBasics.java#equals-default -->
```java
Object a = new Object();
Object b = new Object();
System.out.println("两个不同对象 equals -> " + a.equals(b));
// => 两个不同对象 equals -> false
System.out.println("同一个对象 equals 自己 -> " + a.equals(a));
// => 同一个对象 equals 自己 -> true
String s1 = new String("hi");
String s2 = new String("hi");
System.out.println("内容相同的两个 String equals -> " + s1.equals(s2)
        + "（String 覆写了 equals，比的是内容）");
// => 内容相同的两个 String equals -> true（String 覆写了 equals，比的是内容）
```
<!-- /doctest -->

**约定：这五条得守**

- **自反**：`x.equals(x)` 永远是 `true`。
- **对称**：`a.equals(b)` 是 `true` 时，`b.equals(a)` 也必须是 `true`。
- **传递**：`a` 等于 `b`、`b` 等于 `c`，那么 `a` 也必须等于 `c`。
- **一致**：参与比较的字段没变，反复调用的结果就不能变。
- **不认 `null`**：`x.equals(null)` 永远是 `false`，而不是抛异常。

覆写 `equals` 时，`instanceof` 一次就同时挡掉「类型不对」和 `null`；先判 `this == other` 是廉价的快速路径：

<!-- doctest java/lang/Object/ObjectBasics.java#equals-contract -->
```java
Point p1 = new Point(1, 2);
Point p2 = new Point(1, 2);
Point p3 = new Point(1, 3);
System.out.println("p1.equals(p2) -> " + p1.equals(p2));
// => p1.equals(p2) -> true
System.out.println("p1.equals(p3) -> " + p1.equals(p3));
// => p1.equals(p3) -> false
System.out.println("p1.equals(\"不是点\") -> " + p1.equals("不是点"));
// => p1.equals("不是点") -> false
System.out.println("p1.equals(null) -> " + p1.equals(null));
// => p1.equals(null) -> false
```
<!-- /doctest -->

**参数类型永远是 `Object`**

把签名写成 `equals(Point other)` 不算覆写，只是重载：放进 `List<Point>` 里用 `contains` 时走的还是 `Object` 版本。`@Override` 注解能让这种笔误在编译期现形——所以覆写时永远带上它。

## 版本兼容性

{{Compat java.lang.Object#equals}}

## 参见

- [hashCode](../hashCode/) —— 与 `equals` 成对覆写，否则不能当哈希表的键
- {{Jref java.lang.String#equals}} —— 最经典的覆写实现，逐字符比较
