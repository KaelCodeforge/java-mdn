---
title: getDeclaredMethod()
compat: java.lang.Class#getDeclaredMethod
---

# getDeclaredMethod()

按方法名和参数类型查找当前类或接口**自己声明**的某个方法，不限访问级别，能找到 `private`、`protected` 和包级方法，但不查找继承来的方法。找不到时抛出 `NoSuchMethodException`。

```java
public Method getDeclaredMethod(String name, Class<?>[] parameterTypes)
```

`name` 是方法简单名，`parameterTypes` 按声明顺序列出形参类型的 `Class` 对象。同一个类里若有多个同名同参数类型、仅返回类型不同的方法（例如桥接方法与被覆写的方法），其中返回类型更具体的那个会被返回；否则任选其一。名字是 `"<init>"` 或 `"<clinit>"` 时直接抛 `NoSuchMethodException`。数组类型上调用本方法不会找到 `clone()`。

方法本身可能不是 `public`，调用非 `public` 方法前通常需要 `setAccessible(true)`。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的方法的简单名字。无参方法只传名字即可，因为 <code>parameterTypes</code> 是可变参数。</dd>
<dt><code>parameterTypes</code></dt>
<dd>形参类型数组，按声明顺序排列；无参方法可以不传或传空数组。基本类型要写 <code>int.class</code> 这类类字面量，而不是包装类型。</dd>
</dl>

## 返回值

返回匹配的 `Method` 对象，即使它声明为 `private` 等非 `public` 访问级别也会返回；是否找到只看「名字 + 参数类型」。没有匹配的方法时不返回，而是抛出 `NoSuchMethodException`。返回的 `Method` 只是描述符，真正调用要再调用 `invoke`，非 `public` 方法需先 `setAccessible(true)`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 找不到匹配的方法，或名字是 `"<init>"` / `"<clinit>"` | `NoSuchMethodException` |
| `name` 为 `null` | `NullPointerException` |
| 存在安全管理器，且调用方类加载器与该类的类加载器不同、`checkPermission` 被拒绝 `RuntimePermission("accessDeclaredMembers")` | `SecurityException` |
| 存在安全管理器，且调用方类加载器不是该类加载器或其祖先、`checkPackageAccess` 拒绝访问该类所在的包 | `SecurityException` |

## 示例

**按名字与参数类型找到方法并调用**

<!-- doctest java/lang/Class/ClassMethodReflection.java#getDeclaredMethod-basic -->
```java
Method secret = Child.class.getDeclaredMethod("secret", String.class);
secret.setAccessible(true);
System.out.println("反射调用 private 方法：" + secret.invoke(new Child(), "abc"));
// => 反射调用 private 方法：secret:abc
Method add = Child.class.getDeclaredMethod("add", int.class, int.class);
System.out.println("按参数类型找到方法：" + add.invoke(new Child(), 2, 3));
// => 按参数类型找到方法：5
System.out.println("无参方法可以不写参数类型：" + Child.class.getDeclaredMethod("greet").invoke(new Child()));
// => 无参方法可以不写参数类型：hi
System.out.println("同名重载按参数类型区分：" + Child.class.getDeclaredMethod("overload", long.class).invoke(new Child(), 5L)
        + " / " + Child.class.getDeclaredMethod("overload", long.class, int.class).invoke(new Child(), 5L, 1));
// => 同名重载按参数类型区分：5 / 6
```
<!-- /doctest -->

`secret` 是 `private` 方法，`getDeclaredMethod` 依然能拿到，`setAccessible(true)` 后即可通过反射调用；同名重载 `overload` 靠参数类型数组区分。

**找不到、名字非法与 null**

<!-- doctest java/lang/Class/ClassMethodReflection.java#getDeclaredMethod-errors -->
```java
try {
    Child.class.getDeclaredMethod("basePrivate");
} catch (NoSuchMethodException e) {
    System.out.println("继承来的方法不在 declared 范围：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 继承来的方法不在 declared 范围：NoSuchMethodException，消息 ClassMethodReflection$Child.basePrivate()
}
try {
    Child.class.getDeclaredMethod("<init>");
} catch (NoSuchMethodException e) {
    System.out.println("<init> 被拒绝：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => <init> 被拒绝：NoSuchMethodException，消息 ClassMethodReflection$Child.<init>()
}
try {
    Child.class.getDeclaredMethod("add", int.class);
} catch (NoSuchMethodException e) {
    System.out.println("参数类型对不上：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 参数类型对不上：NoSuchMethodException，消息 ClassMethodReflection$Child.add(int)
}
try {
    Child.class.getDeclaredMethod(null);
} catch (NullPointerException e) {
    System.out.println("name 为 null：" + e.getClass().getSimpleName());
// => name 为 null：NullPointerException
}
```
<!-- /doctest -->

父类声明的 `basePrivate` 不在本类「声明」的范围里；`"<init>"`、参数类型不匹配都抛 `NoSuchMethodException`，`name` 为 `null` 抛 `NullPointerException`。

## 版本兼容性

{{Compat java.lang.Class#getDeclaredMethod}}

## 参见

- {{Jref java.lang.Class#getDeclaredMethods}} —— 一次拿到本类声明的全部方法
- {{Jref java.lang.Class#getMethod}} —— 按名字与参数类型查找 `public` 方法，包含继承来的方法
- {{Jref java.lang.Class#getDeclaredField}} —— 对应的字段查找方法
- [`Class`](../index.md) —— 这个类型的全部成员
