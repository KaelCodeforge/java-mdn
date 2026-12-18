---
title: getName()
compat: java.lang.Class#getName
---

# getName()

```java
public String getName()
```

## 描述

返回这个 `Class` 所代表的实体（类、接口、数组类、基本类型或 `void`）的名字。

不同种类的类型返回的字符串格式不同：

- **引用类型（非数组）**：返回类的二进制名（binary name），即带包名的全限定名，成员类用 `$` 连接外围类名，例如 `java.lang.String`、`Outer$Inner`。
- **基本类型和 `void`**：返回对应的语言关键字，如 `int`、`byte`、`boolean`、`void`。
- **数组类型**：返回内部形式，即若干 `[` 表示嵌套维度，后接元素类型编码：

| 元素类型 | 编码 |
|---|---|
| `boolean` | `Z` |
| `byte` | `B` |
| `char` | `C` |
| 类或接口 | `L` 加二进制类名加 `;` |
| `double` | `D` |
| `float` | `F` |
| `int` | `I` |
| `long` | `J` |
| `short` | `S` |

例如 `String.class.getName()` 是 `"java.lang.String"`，`byte.class.getName()` 是 `"byte"`，`(new Object[3]).getClass().getName()` 是 `"[Ljava.lang.Object;"`，七维 `int` 数组是 `"[[[[[[[I"`。

## 返回值

返回类型的名字字符串，永不为 `null`：

- 非数组的引用类型返回二进制名（包名用 `.`，嵌套类用 `$`）。
- 基本类型与 `void` 返回关键字拼写。
- 数组类型返回 `[` 深度前缀加元素类型编码构成的内部形式，可与 `Class.forName` 互逆。

## 示例

**各类类型的名字格式**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getName-basic -->
```java
System.out.println("String.class：" + String.class.getName());
// => String.class：java.lang.String
System.out.println("基本类型与 void：" + int.class.getName() + ", " + byte.class.getName()
        + ", " + boolean.class.getName() + ", " + void.class.getName());
// => 基本类型与 void：int, byte, boolean, void
System.out.println("一维 int 数组：" + int[].class.getName());
// => 一维 int 数组：[I
System.out.println("一维 String 数组：" + String[].class.getName());
// => 一维 String 数组：[Ljava.lang.String;
System.out.println("七维 int 数组：" + new int[1][1][1][1][1][1][1].getClass().getName());
// => 七维 int 数组：[[[[[[[I
```
<!-- /doctest -->

`int` 返回关键字 `int`；一维 `int` 数组是 `[I`，一维 `String` 数组是 `[Ljava.lang.String;`，每多一维就多一个 `[`。

**嵌套类与 forName 互逆**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getName-nested -->
```java
System.out.println("成员类用 $ 分隔：" + PublicNested.class.getName());
// => 成员类用 $ 分隔：ClassTypeIntrospection$PublicNested
System.out.println("getName 与 Class.forName 互逆（数组）：" + (Class.forName(String[].class.getName()) == String[].class));
// => getName 与 Class.forName 互逆（数组）：true
System.out.println("getName 与 Class.forName 互逆（嵌套类）：" + (Class.forName(PublicNested.class.getName()) == PublicNested.class));
// => getName 与 Class.forName 互逆（嵌套类）：true
```
<!-- /doctest -->

成员类的名字用 `$` 连接，例如 `ClassTypeIntrospection$PublicNested`；把 `getName()` 的结果交给 `Class.forName` 能取回同一个 `Class` 对象，数组类型也一样。

## 版本兼容性

{{Compat java.lang.Class#getName}}

## 参见

- {{Jref java.lang.Class#getSimpleName}} —— 不带包名与外围类名的简短名字
- {{Jref java.lang.Class#getCanonicalName}} —— 符合源码写法的规范名，嵌套类用 `.` 连接
- {{Jref java.lang.Class#getTypeName}} —— 泛型场景下带类型参数的类型名
- [`Class`](../index.md) —— 这个类型的全部成员
