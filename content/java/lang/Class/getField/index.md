---
title: getField()
compat: java.lang.Class#getField
---

# getField()

```java
public Field getField(String name)
```

## 描述

按简单名字查找当前类或接口的一个 **`public` 字段**，找不到时抛出 `NoSuchFieldException`。查找会沿着继承链进行：先看本类声明的 `public` 字段，再按声明顺序递归查找直接父接口，最后递归查找父类。

查找规则（设当前类为 C）：

1. C 自己声明了名为 `name` 的 `public` 字段，就直接返回它。
2. 否则，按声明顺序对 C 的每个直接父接口递归应用这套规则。
3. 仍没找到且 C 有父类 S，则对 S 递归应用这套规则；C 没有父类时抛出 `NoSuchFieldException`。

注意数组类型是个例外：`int[].class.getField("length")` 找不到数组的 `length`，因为数组长度不是真正的字段。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的字段的简单名字（不带类名）。</dd>
</dl>

## 返回值

返回匹配的 `Field` 对象，指向本类、父类、父接口或父接口常量中的那个 `public` 字段。找不到时**不返回**，而是抛出 `NoSuchFieldException`。要读取实例字段的值，用返回的 `Field` 的 `get` 等取值方法；静态字段传 `null` 作为实例。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 按上述规则找不到名为 `name` 的 `public` 字段 | `NoSuchFieldException` |
| `name` 为 `null` | `NullPointerException` |
| 存在安全管理器，且调用方类加载器不是该类加载器或其祖先、`checkPackageAccess` 拒绝访问该类所在的包 | `SecurityException` |

## 示例

**找到 public 字段（含继承与接口常量）**

<!-- doctest java/lang/Class/ClassFieldReflection.java#getField-basic -->
```java
Field ratio = Child.class.getField("ratio");
System.out.println("Child.class.getField(\"ratio\") -> " + ratio.getDeclaringClass().getSimpleName() + "." + ratio.getName()
        + "，类型 " + ratio.getType().getSimpleName());
// => Child.class.getField("ratio") -> Child.ratio，类型 double
System.out.println("沿继承链找到父类的 public 字段：" + Child.class.getField("basePublic").getDeclaringClass().getSimpleName());
// => 沿继承链找到父类的 public 字段：Base
System.out.println("沿接口找到常量：" + Child.class.getField("MAX").getDeclaringClass().getSimpleName());
// => 沿接口找到常量：Config
System.out.println("反射读取字段值：" + Child.class.getField("ratio").getDouble(new Child()));
// => 反射读取字段值：0.5
```
<!-- /doctest -->

`ratio` 声明在 `Child` 自己身上，`basePublic` 是沿父类找到的，`MAX` 是接口里的常量；拿到的 `Field` 可以直接取出字段值。

**找不到与非 public 字段**

<!-- doctest java/lang/Class/ClassFieldReflection.java#getField-errors -->
```java
try {
    Child.class.getField("secret");
} catch (NoSuchFieldException e) {
    System.out.println("private 字段找不到：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => private 字段找不到：NoSuchFieldException，消息 secret
}
try {
    Child.class.getField("label");
} catch (NoSuchFieldException e) {
    System.out.println("protected 字段也找不到：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => protected 字段也找不到：NoSuchFieldException，消息 label
}
try {
    int[].class.getField("length");
} catch (NoSuchFieldException e) {
    System.out.println("数组的 length 不算字段：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 数组的 length 不算字段：NoSuchFieldException，消息 length
}
try {
    Child.class.getField(null);
} catch (NullPointerException e) {
    System.out.println("name 为 null：" + e.getClass().getSimpleName());
// => name 为 null：NullPointerException
}
```
<!-- /doctest -->

`getField` 只看 `public`，`private` 与 `protected` 字段都报 `NoSuchFieldException`，数组的 `length` 同样找不到；`name` 为 `null` 则抛 `NullPointerException`。

## 版本兼容性

{{Compat java.lang.Class#getField}}

## 参见

- {{Jref java.lang.Class#getFields}} —— 一次拿到全部 `public` 字段
- {{Jref java.lang.Class#getDeclaredField}} —— 取本类声明的字段，含非 `public`
- {{Jref java.lang.Class#getMethod}} —— 方法是按名字加参数类型查找的，不是字段
- [`Class`](../index.md) —— 这个类型的全部成员
