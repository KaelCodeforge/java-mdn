---
title: isAssignableFrom()
compat: java.lang.Class#isAssignableFrom
---

# isAssignableFrom()

```java
public boolean isAssignableFrom(Class<?> type)
```

## 描述

`Class` 的 `isAssignableFrom` 判断当前类型是否与参数类型**相同**，或者是参数类型的父类/父接口。换句话说：类型 `type` 的对象能否在编译期不经过强制转换就赋给当前类型的变量（对应标识转换或拓宽引用转换）。它相当于在运行时检查 `type` 是否为 `this` 的子类型。

## 参数

<dl class="api-list">
<dt><code>type</code></dt>
<dd>要与当前类型比较的 <code>Class</code> 对象，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：`type` 可以被赋给当前类型时返回 `true`，否则返回 `false`。具体规则：

- 类与接口按继承关系判断：`Number.class.isAssignableFrom(Integer.class)` 为 `true`，反过来为 `false`。
- 接口看实现关系：`Runnable.class.isAssignableFrom(ArrayList.class)` 按实际继承链判断。
- 当前类型是基本类型时，只有 `type` 与当前类型完全相同才返回 `true`，`int.class.isAssignableFrom(long.class)` 为 `false`，`Integer.class.isAssignableFrom(int.class)` 也为 `false`。

## 异常

| 情况 | 抛出 |
|---|---|
| `type` 为 `null` | `NullPointerException` |

## 示例

**引用类型之间**

<!-- doctest java/lang/Class/ClassMembers011.java#isAssignableFrom-basic -->
```java
System.out.println("Number <- Integer: " + Number.class.isAssignableFrom(Integer.class));
// => Number <- Integer: true
System.out.println("Integer <- Number: " + Integer.class.isAssignableFrom(Number.class));
// => Integer <- Number: false
System.out.println("Object <- String: " + Object.class.isAssignableFrom(String.class));
// => Object <- String: true
System.out.println("String <- Object: " + String.class.isAssignableFrom(Object.class));
// => String <- Object: false
System.out.println("Runnable <- ArrayList: " + Runnable.class.isAssignableFrom(java.util.ArrayList.class));
// => Runnable <- ArrayList: false
```
<!-- /doctest -->

**基本类型与 null**

<!-- doctest java/lang/Class/ClassMembers011.java#isAssignableFrom-primitive-and-null -->
```java
System.out.println("int <- int: " + int.class.isAssignableFrom(int.class));
// => int <- int: true
System.out.println("int <- long: " + int.class.isAssignableFrom(long.class));
// => int <- long: false
System.out.println("Integer <- int: " + Integer.class.isAssignableFrom(int.class));
// => Integer <- int: false
try {
    Number.class.isAssignableFrom(null);
} catch (NullPointerException e) {
    System.out.println("传 null 抛: " + e.getClass().getSimpleName());
// => 传 null 抛: NullPointerException
}
```
<!-- /doctest -->

注意方向：`A.isAssignableFrom(B)` 问的是「B 能否赋给 A」，父类在左、子类在右。

## 版本兼容性

{{Compat java.lang.Class#isAssignableFrom}}

## 参见

- {{Jref java.lang.Class#isInstance}}：用对象实例来判断类型
- {{Jref java.lang.Class#cast}}：检查不通过时直接转型
- {{Jref java.lang.Class#asSubclass}}：把类型收窄成子类
- [`Class`](../index.md)
