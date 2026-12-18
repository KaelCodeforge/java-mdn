---
title: getMethods()
compat: java.lang.Class#getMethods
---

# getMethods()

```java
public Method[] getMethods()
```

## 描述

返回当前 `Class` 所代表的类或接口的**所有 `public` 方法**，既包括自己声明的，也包括从父类和父接口继承来的。

它比 `getDeclaredMethods` 多了继承链、少了非 `public` 方法。有几个容易忽略的规矩：

- 普通类一定有从 `Object` 继承来的 `public` 方法；接口则**不会**列出 `Object` 隐式声明的方法，只列出接口及其父接口里显式声明的方法。
- 数组类型的 `getMethods` 是 `Object` 的 `public` 方法，**不含 `clone()`**。
- 父接口里声明的 `static` 方法不算本类或本接口的成员，不会出现在结果里。
- 基本类型和 `void` 返回长度为 0 的数组。
- 返回的数组顺序不保证：元素没有排序，也不保证任何特定次序。

## 返回值

返回 `Method[]`，元素覆盖本类声明的和继承的全部 `public` 方法。

- 同一个类型里若有多个同名同参数类型、仅返回类型不同的 `public` 方法（例如协变返回产生的桥接方法），每个都各占一个元素。
- 类初始化方法 `<clinit>` 不会出现；数组类型的结果不含 `clone()`。
- 接口的结果不包含 `Object` 的方法，也没有父接口的静态方法；因此没有显式声明方法的接口返回长度为 0 的数组。
- 基本类型和 `void` 返回长度为 0 的数组，不会返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且调用方类加载器不是该类加载器或其祖先、`checkPackageAccess` 拒绝访问该类所在的包 | `SecurityException` |

## 示例

**收集 public 方法：本类声明与从 Object 继承**

<!-- doctest java/lang/Class/ClassMethodReflection.java#getMethods-public -->
```java
Method[] methods = Child.class.getMethods();
List<String> own = new ArrayList<>();
int fromObject = 0;
for (Method m : methods) {
    if (m.getDeclaringClass() == Child.class) {
        own.add(m.getName() + "/" + m.getParameterTypes().length);
    } else if (m.getDeclaringClass() == Object.class) {
        fromObject++;
    }
}
Collections.sort(own);
System.out.println("声明在 Child 上的 public 方法：" + own);
// => 声明在 Child 上的 public 方法：[add/2, basePublic/0, greet/0, overload/1, overload/2]
System.out.println("从 Object 继承的 public 方法数与 Object.class.getMethods() 一致：" + (fromObject == Object.class.getMethods().length));
// => 从 Object 继承的 public 方法数与 Object.class.getMethods() 一致：true
System.out.println("private 的 secret 与包级的 packageOnly 不出现：" + (!own.contains("secret/1") && !own.contains("packageOnly/0")));
// => private 的 secret 与包级的 packageOnly 不出现：true
```
<!-- /doctest -->

`Child` 自己声明的 `public` 方法是 `add`、覆写后的 `basePublic`、`greet` 和两个 `overload`；`private` 的 `secret` 与包级的 `packageOnly` 不出现，同时结果里还混有从 `Object` 继承来的 `public` 方法（`toString`、`equals`、`wait` 等）。

**接口、数组与基本类型**

<!-- doctest java/lang/Class/ClassMethodReflection.java#getMethods-edge -->
```java
System.out.println("基本类型的 public 方法数：" + int.class.getMethods().length);
// => 基本类型的 public 方法数：0
Method[] greeterPublic = Greeter.class.getMethods();
System.out.println("只声明了 greet 的接口，getMethods 不含 Object 的方法，只有：" + greeterPublic.length + " 个：" + greeterPublic[0].getName());
// => 只声明了 greet 的接口，getMethods 不含 Object 的方法，只有：1 个：greet
System.out.println("空接口：" + EmptyInterface.class.getMethods().length + " 个");
// => 空接口：0 个
boolean arrayHasClone = false;
for (Method m : int[].class.getMethods()) {
    if (m.getName().equals("clone")) {
        arrayHasClone = true;
    }
}
System.out.println("数组类型的 getMethods 不含 clone：" + !arrayHasClone);
// => 数组类型的 getMethods 不含 clone：true
System.out.println("数组类型只带 Object 的 public 方法，数量与 Object 相同：" + (int[].class.getMethods().length == Object.class.getMethods().length));
// => 数组类型只带 Object 的 public 方法，数量与 Object 相同：true
```
<!-- /doctest -->

只声明 `greet` 的接口只返回 1 个方法，空接口返回 0 个而不是 `Object` 的方法；数组类型不含 `clone()`，方法数恰好等于 `Object` 的 `public` 方法数；基本类型返回 0 个。

## 版本兼容性

{{Compat java.lang.Class#getMethods}}

## 参见

- {{Jref java.lang.Class#getMethod}} —— 按名字和参数类型取单个 `public` 方法
- {{Jref java.lang.Class#getDeclaredMethods}} —— 本类声明的全部方法，含非 `public`
- {{Jref java.lang.Class#getFields}} —— 字段层面的对应物：所有可访问的 `public` 字段
- [`Class`](../index.md) —— 这个类型的全部成员
