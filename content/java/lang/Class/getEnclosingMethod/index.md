---
title: getEnclosingMethod()
compat: java.lang.Class#getEnclosingMethod
---

# getEnclosingMethod()

```java
public Method getEnclosingMethod()
```

## 描述

如果这个 `Class` 代表的类或接口是**写在某个方法里的局部类或匿名类**，返回它所在的立即外围方法的 `Method` 对象；否则返回 `null`。

「在方法里」指词法上直接位于某个方法体中。以下几种情况都返回 `null`：

- 类或接口直接声明在类型体里（成员类），即使它在某个方法内部被使用；
- 局部类或匿名类的直接外层是实例初始化块、静态初始化块或另一个类型声明；
- 顶层类；
- 局部类直接写在构造器里，这时属于构造器而不是方法，要改用 `getEnclosingConstructor`。

## 返回值

返回立即外围方法的 `Method` 对象（当该类是位于方法内的局部类或匿名类时）；否则返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且调用方类加载器与外围类的类加载器不同、`checkPermission` 被拒绝 `RuntimePermission("accessDeclaredMembers")` | `SecurityException` |
| 存在安全管理器，且调用方类加载器不是外围类类加载器或其祖先、`checkPackageAccess` 拒绝访问外围类所在的包 | `SecurityException` |

## 示例

**局部类与匿名类所在的方法**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getEnclosingMethod -->
```java
new ClassTypeIntrospection();
new ClassTypeIntrospection().enclosingHolder();
Method enclosing = localInMethod.getEnclosingMethod();
System.out.println("方法里的局部类，外围方法是：" + enclosing.getDeclaringClass().getSimpleName() + "." + enclosing.getName());
// => 方法里的局部类，外围方法是：ClassTypeIntrospection.enclosingHolder
System.out.println("方法里的匿名类，外围方法同样是：" + anonymousInMethod.getEnclosingMethod().getName());
// => 方法里的匿名类，外围方法同样是：enclosingHolder
System.out.println("成员类没有外围方法：" + PublicNested.class.getEnclosingMethod());
// => 成员类没有外围方法：null
System.out.println("顶层类没有外围方法：" + ClassTypeIntrospection.class.getEnclosingMethod());
// => 顶层类没有外围方法：null
System.out.println("构造器里的局部类不算在方法里：" + localInConstructor.getEnclosingMethod());
// => 构造器里的局部类不算在方法里：null
```
<!-- /doctest -->

方法里的局部类与匿名类都返回 `enclosingHolder` 方法；成员类、顶层类返回 `null`；构造器里定义的局部类由构造器包围，`getEnclosingMethod` 也为 `null`。

## 版本兼容性

{{Compat java.lang.Class#getEnclosingMethod}}

## 参见

- {{Jref java.lang.Class#getEnclosingConstructor}} —— 局部类写在构造器里时用这个
- {{Jref java.lang.Class#getEnclosingClass}} —— 只关心外围类时用它，局部类也能拿到
- {{Jref java.lang.Class#getDeclaringClass}} —— 成员类型的声明类，不适用于局部类
- [`Class`](../index.md) —— 这个类型的全部成员
