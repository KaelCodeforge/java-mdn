---
title: getDeclaredMethods()
compat: java.lang.Class#getDeclaredMethods
---

# getDeclaredMethods()

```java
public Method[] getDeclaredMethods()
```

## 描述

返回当前 `Class` 所代表的类或接口**自己声明**的全部方法，包含 `public`、`protected`、包级（默认）访问和 `private` 方法，但**不包含继承来的方法**。

和 `getMethods` 相比，它不关心访问级别也不沿继承链查找：`private` 辅助方法、包级方法都会列出来，父类里没有被子类覆写的方法则不会出现。返回的数组顺序不保证：元素没有排序，也不保证任何特定次序。

## 返回值

- 返回 `Method[]`，每个元素对应本类或接口声明的一个方法。
- 若同一个类里有多个同名同参数类型、仅返回类型不同的方法（例如编译器生成的桥接方法与其覆写的目标方法），每一个都各占一个元素。
- 类初始化方法 `<clinit>` 不会出现在结果中。
- 本类没有声明任何方法、是数组类型、基本类型或 `void` 时，返回长度为 0 的数组，不会返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且调用方类加载器与该类的类加载器不同、`checkPermission` 被拒绝 `RuntimePermission("accessDeclaredMembers")` | `SecurityException` |
| 存在安全管理器，且调用方类加载器不是该类加载器或其祖先、`checkPackageAccess` 拒绝访问该类所在的包 | `SecurityException` |

## 示例

**本类声明的全部方法**

<!-- doctest java/lang/Class/ClassMethodReflection.java#getDeclaredMethods-all -->
```java
Method[] declared = Child.class.getDeclaredMethods();
String[] labels = new String[declared.length];
for (int i = 0; i < declared.length; i++) {
    labels[i] = declared[i].getName() + "/" + declared[i].getParameterTypes().length;
}
Arrays.sort(labels);
System.out.println("Child 自己声明的方法（含 private 与包级）：" + Arrays.toString(labels));
// => Child 自己声明的方法（含 private 与包级）：[add/2, basePublic/0, greet/0, overload/1, overload/2, packageOnly/0, secret/1]
System.out.println("不含从 Base 继承、又没被覆写的 baseProtected/basePackage/basePrivate");
// => 不含从 Base 继承、又没被覆写的 baseProtected/basePackage/basePrivate
System.out.println("不包含类初始化方法 <clinit>：" + !Arrays.asList(labels).contains("<clinit>/0"));
// => 不包含类初始化方法 <clinit>：true
```
<!-- /doctest -->

结果里有 `private` 的 `secret` 和包级的 `packageOnly`，`Base` 的 `baseProtected`、`basePackage`、`basePrivate` 因为没有被覆写而不在；静态初始化块对应的 `<clinit>` 也不算方法。

**边界情况**

<!-- doctest java/lang/Class/ClassMethodReflection.java#getDeclaredMethods-edge -->
```java
System.out.println("只继承、自己不声明方法的类：" + ChildNoMethods.class.getDeclaredMethods().length + " 个");
// => 只继承、自己不声明方法的类：0 个
Method[] greeterMethods = Greeter.class.getDeclaredMethods();
System.out.println("接口自己声明的方法：" + greeterMethods.length + " 个，名叫 " + greeterMethods[0].getName());
// => 接口自己声明的方法：1 个，名叫 greet
System.out.println("空接口：" + EmptyInterface.class.getDeclaredMethods().length + " 个");
// => 空接口：0 个
System.out.println("数组类型：" + int[].class.getDeclaredMethods().length + " 个");
// => 数组类型：0 个
System.out.println("基本类型：" + int.class.getDeclaredMethods().length + " 个");
// => 基本类型：0 个
```
<!-- /doctest -->

只继承、不声明方法的类返回 0 个；接口只列出自己声明的抽象方法；空接口、数组类型和基本类型都返回空数组。

## 版本兼容性

{{Compat java.lang.Class#getDeclaredMethods}}

## 参见

- {{Jref java.lang.Class#getDeclaredMethod}} —— 按名字和参数类型取本类声明的方法
- {{Jref java.lang.Class#getMethods}} —— 只要 `public` 方法，但包含继承来的方法
- {{Jref java.lang.Class#getDeclaredFields}} —— 方法层面的对应物：本类声明的全部字段
- [`Class`](../index.md) —— 这个类型的全部成员
