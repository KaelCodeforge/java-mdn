---
title: getEnclosingConstructor()
compat: java.lang.Class#getEnclosingConstructor
---

# getEnclosingConstructor()

```java
public Constructor<?> getEnclosingConstructor()
```

## 描述

如果这个 `Class` 代表的类或接口是**写在某个构造器里的局部类或匿名类**，返回它所在的立即外围构造器的 `Constructor` 对象；否则返回 `null`。

以下几个情况都返回 `null`：

- 局部类或匿名类直接嵌在类型声明、实例初始化块或静态初始化块里；
- 不是局部类也不是匿名类，例如成员类、顶层类；
- 局部类写在普通方法或静态方法里，这时要改用 `getEnclosingMethod`，它既有外围方法也有外围类，但不会有外围构造器。

## 返回值

返回立即外围构造器的 `Constructor<?>` 对象（当该类是位于构造器内的局部类或匿名类时）；否则返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且调用方类加载器与外围类的类加载器不同、`checkPermission` 被拒绝 `RuntimePermission("accessDeclaredMembers")` | `SecurityException` |
| 存在安全管理器，且调用方类加载器不是外围类类加载器或其祖先、`checkPackageAccess` 拒绝访问外围类所在的包 | `SecurityException` |

## 示例

**构造器里的局部类与其它位置对比**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getEnclosingConstructor -->
```java
new ClassTypeIntrospection();
Constructor<?> ctor = localInConstructor.getEnclosingConstructor();
System.out.println("构造器里的局部类，外围构造器属于：" + ctor.getDeclaringClass().getSimpleName());
// => 构造器里的局部类，外围构造器属于：ClassTypeIntrospection
new ClassTypeIntrospection().enclosingHolder();
System.out.println("方法里的局部类没有外围构造器：" + localInMethod.getEnclosingConstructor());
// => 方法里的局部类没有外围构造器：null
System.out.println("成员类返回：" + PublicNested.class.getEnclosingConstructor());
// => 成员类返回：null
System.out.println("顶层类返回：" + ClassTypeIntrospection.class.getEnclosingConstructor());
// => 顶层类返回：null
```
<!-- /doctest -->

在构造器里定义的局部类，其 `getEnclosingConstructor()` 返回声明该构造器的类的 `Constructor`；方法里的局部类、成员类、顶层类都返回 `null`。

## 版本兼容性

{{Compat java.lang.Class#getEnclosingConstructor}}

## 参见

- {{Jref java.lang.Class#getEnclosingMethod}} —— 局部类写在方法里时用这个
- {{Jref java.lang.Class#getEnclosingClass}} —— 只关心外围类时用它，局部类也能拿到
- {{Jref java.lang.Class#getDeclaringClass}} —— 成员类型的声明类，不适用于局部类
- [`Class`](../index.md) —— 这个类型的全部成员
