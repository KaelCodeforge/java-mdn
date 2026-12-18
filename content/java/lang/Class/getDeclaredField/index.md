---
title: getDeclaredField()
compat: java.lang.Class#getDeclaredField
---

# getDeclaredField()

```java
public Field getDeclaredField(String name)
```

## 描述

`Class` 的 **`getDeclaredField(String)`** 方法返回一个 `Field` 对象，反射当前 `Class` 所代表类或接口中指定的已声明字段。

`name` 是字段的简单名称。方法只查找当前类自己声明的字段，包括各种访问级别，但不包括继承来的字段。如果当前 `Class` 表示数组类型，它不会找到数组的 `length` 字段，因为 `length` 不是类声明的字段。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的字段的简单名称。</dd>
</dl>

## 返回值

返回 `Field` 对象，表示当前类中指定名称的字段。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 找不到指定名称的字段 | `NoSuchFieldException` |
| `name` 为 `null` | `NullPointerException` |
| 存在安全管理器 `s`，调用方类加载器与该类的类加载器不同，且以 `RuntimePermission("accessDeclaredMembers")` 调用 `s.checkPermission` 拒绝访问该类声明的字段 | `SecurityException` |
| 存在安全管理器 `s`，调用方类加载器不是当前类类加载器的同一或祖先，且 `s.checkPackageAccess()` 拒绝访问当前类的包 | `SecurityException` |

## 示例

**读取 public 与 private 字段**

<!-- doctest java/lang/Class/ClassJob009Members.java#getDeclaredField-basic -->
```java
Field xField = Fields.class.getDeclaredField("x");
System.out.println("字段名 -> " + xField.getName() + "，类型 -> " + xField.getType().getName());
// => 字段名 -> x，类型 -> int
Fields fields = new Fields();
System.out.println("读取 public 字段 x -> " + xField.get(fields));
// => 读取 public 字段 x -> 1
Field secretField = Fields.class.getDeclaredField("secret");
secretField.setAccessible(true);
System.out.println("读取 private 字段 secret -> " + secretField.get(fields));
// => 读取 private 字段 secret -> s
```
<!-- /doctest -->

**不存在的字段与继承字段**

<!-- doctest java/lang/Class/ClassJob009Members.java#getDeclaredField-missing -->
```java
try {
    Fields.class.getDeclaredField("nope");
} catch (NoSuchFieldException ex) {
    System.out.println("不存在的字段 -> " + ex.getClass().getName());
// => 不存在的字段 -> java.lang.NoSuchFieldException
}
try {
    SubFields.class.getDeclaredField("x");
} catch (NoSuchFieldException ex) {
    System.out.println("继承来的字段不在 getDeclaredField 结果里 -> "
            + ex.getClass().getName());
// => 继承来的字段不在 getDeclaredField 结果里 -> java.lang.NoSuchFieldException
}
```
<!-- /doctest -->

**name 为 null**

<!-- doctest java/lang/Class/ClassJob009Members.java#getDeclaredField-null -->
```java
try {
    Fields.class.getDeclaredField(null);
} catch (NullPointerException ex) {
    System.out.println("name 为 null -> " + ex.getClass().getName());
// => name 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

**数组类型没有声明 length 字段**

<!-- doctest java/lang/Class/ClassJob009Members.java#getDeclaredField-array -->
```java
try {
    int[].class.getDeclaredField("length");
} catch (NoSuchFieldException ex) {
    System.out.println("数组类型的 length 字段找不到 -> " + ex.getClass().getName());
// => 数组类型的 length 字段找不到 -> java.lang.NoSuchFieldException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#getDeclaredField}}

## 参见

- {{Jref java.lang.Class#getDeclaredFields}} —— 返回全部声明字段的数组
- {{Jref java.lang.Class#getField}} —— 查找 public 字段（包含继承）
- {{Jref java.lang.Class#getDeclaredMethod}} —— 对应的已声明方法查找
- [`Class`](../index.md) —— 这个类型的全部成员
