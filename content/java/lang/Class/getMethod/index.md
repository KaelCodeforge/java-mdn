---
title: getMethod()
compat: java.lang.Class#getMethod
---

# getMethod()

```java
public Method getMethod(String name, Class<?>[] parameterTypes)
```

## 描述

按方法名和参数类型查找当前类或接口的一个 **`public` 方法**，包含自己声明的和继承来的。找不到时抛出 `NoSuchMethodException`。

`parameterTypes` 按声明顺序列出形参类型；传 `null` 等价于传空数组，方便查找无参方法。名字是 `"<init>"` 或 `"<clinit>"` 时直接抛 `NoSuchMethodException`（构造器要用 `getConstructor` 系列）。

其余情况下，设当前类为 C，查找算法为：

1. 在 C 里找匹配的方法：C 恰好声明了一个指定名字、形参类型完全相同的 `public` 方法，就返回它；若有多个（例如返回类型不同的桥接方法），返回类型更具体的那个会被选中，否则任选其一。
2. C 里找不到时：如果 C 是 `Object` 以外的类，就对父类递归执行本算法；如果 C 是 `Object` 或接口，则在 C 的父接口里查找匹配方法。

两个例外：数组类型上不会找到 `clone()`；父接口里声明的 `static` 方法不算本类或接口的成员，也不会被找到。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的方法的简单名字。</dd>
<dt><code>parameterTypes</code></dt>
<dd>形参类型数组，按声明顺序排列；无参方法可传空数组，也可直接传 <code>null</code>，会被当作空数组处理。</dd>
</dl>

## 返回值

返回匹配的 `Method` 对象，可能声明在本类、父类或父接口中；只有 `public` 方法才会被找到。找不到时不返回，而是抛出 `NoSuchMethodException`。返回的 `Method` 可直接调用 `invoke` 执行（前提是方法本身是 `public` 的）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 找不到匹配的方法，或名字是 `"<init>"` / `"<clinit>"` | `NoSuchMethodException` |
| `name` 为 `null` | `NullPointerException` |
| 存在安全管理器，且调用方类加载器不是该类加载器或其祖先、`checkPackageAccess` 拒绝访问该类所在的包 | `SecurityException` |

## 示例

**查找 public 方法与继承方法**

<!-- doctest java/lang/Class/ClassMethodReflection.java#getMethod-public -->
```java
Method inherited = Child.class.getMethod("toString");
System.out.println("继承自 Object 的 public 方法也能找到，声明类是 " + inherited.getDeclaringClass().getSimpleName());
// => 继承自 Object 的 public 方法也能找到，声明类是 Object
System.out.println("调用 greet：" + Child.class.getMethod("greet").invoke(new Child()));
// => 调用 greet：hi
Method waitMethod = Child.class.getMethod("wait", long.class);
System.out.println("Object.wait(long) 声明在 " + waitMethod.getDeclaringClass().getSimpleName());
// => Object.wait(long) 声明在 Object
Method noArgs = Child.class.getMethod("greet", (Class<?>[]) null);
System.out.println("parameterTypes 为 null 视为空数组：" + noArgs.equals(Child.class.getMethod("greet", new Class<?>[0])));
// => parameterTypes 为 null 视为空数组：true
```
<!-- /doctest -->

`toString` 与 `wait(long)` 都声明在 `Object`，通过 `Child.class.getMethod` 依然能拿到；返回的 `Method` 可以直接 `invoke` 调用 `greet`；`parameterTypes` 传 `null` 被当成空数组，与传 `new Class<?>[0]` 得到同一个方法。

**private 方法、非法名字与 null**

<!-- doctest java/lang/Class/ClassMethodReflection.java#getMethod-errors -->
```java
try {
    Child.class.getMethod("secret", String.class);
} catch (NoSuchMethodException e) {
    System.out.println("private 方法找不到：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => private 方法找不到：NoSuchMethodException，消息 ClassMethodReflection$Child.secret(java.lang.String)
}
try {
    Child.class.getMethod("<init>", new Class<?>[0]);
} catch (NoSuchMethodException e) {
    System.out.println("<init> 被拒绝：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => <init> 被拒绝：NoSuchMethodException，消息 ClassMethodReflection$Child.<init>()
}
try {
    Child.class.getMethod(null);
} catch (NullPointerException e) {
    System.out.println("name 为 null：" + e.getClass().getSimpleName());
// => name 为 null：NullPointerException
}
```
<!-- /doctest -->

`private` 的 `secret` 不是 `public`，`getMethod` 找不到；`"<init>"` 被明确拒绝；`name` 为 `null` 抛 `NullPointerException`。

## 版本兼容性

{{Compat java.lang.Class#getMethod}}

## 参见

- {{Jref java.lang.Class#getMethods}} —— 一次拿到全部 `public` 方法
- {{Jref java.lang.Class#getDeclaredMethod}} —— 取本类声明的方法，含非 `public`
- {{Jref java.lang.Class#getField}} —— 字段层面的对应物：按名字取 `public` 字段
- [`Class`](../index.md) —— 这个类型的全部成员
