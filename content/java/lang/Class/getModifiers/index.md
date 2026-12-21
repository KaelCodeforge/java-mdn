---
title: getModifiers()
compat: java.lang.Class#getModifiers
---

# getModifiers()

```java
public int getModifiers()
```

## 描述

返回这个类或接口的修饰符，编码成一个 `int` 位掩码。掩码由 `public`、`protected`、`private`、`final`、`static`、`abstract`、`interface` 等常量按位或组成，应交给 `java.lang.reflect.Modifier` 的方法解码。

特殊类型的规则：

- **数组类**：`public`、`private`、`protected` 修饰符与它的元素类型相同。
- **基本类型或 `void`**：`public` 恒为 `true`，`protected` 与 `private` 恒为 `false`。
- 数组类、基本类型、`void` 的 `final` 恒为 `true`，`interface` 恒为 `false`；其余修饰符的值不作规定。

解码时不要自己去比位，用 `Modifier.toString(int)` 得到可读文本，或用 `Modifier.isPublic`、`isFinal`、`isAbstract`、`isInterface` 等谓词判断。

## 返回值

返回表示该类型修饰符的 `int` 位掩码，不是字符串；用 `Modifier.toString` 或 `Modifier.isXxx` 解码。基本类型与数组类型的部分修饰符由规范固定（见上），其余位未定义。

## 示例

**普通类、成员类与接口的修饰符**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getModifiers-class -->
```java
System.out.println("String：" + Modifier.toString(String.class.getModifiers()));
// => String：public final
System.out.println("PublicNested：" + Modifier.toString(PublicNested.class.getModifiers()));
// => PublicNested：public static final
System.out.println("PrivateNested：" + Modifier.toString(PrivateNested.class.getModifiers()));
// => PrivateNested：private static
System.out.println("AbstractShape：" + Modifier.toString(AbstractShape.class.getModifiers()));
// => AbstractShape：abstract static
System.out.println("Marker 接口：" + Modifier.toString(Marker.class.getModifiers()));
// => Marker 接口：abstract static interface
```
<!-- /doctest -->

`String` 是 `public final`，`public static final` 嵌套类带 `static`，接口的掩码解码后包含 `abstract` 与 `interface`。

**基本类型与数组类型**

<!-- doctest java/lang/Class/ClassTypeIntrospection.java#getModifiers-primitive-array -->
```java
int intMods = int.class.getModifiers();
System.out.println("int：" + Modifier.toString(intMods) + "（public=" + Modifier.isPublic(intMods)
        + ", final=" + Modifier.isFinal(intMods) + ", abstract=" + Modifier.isAbstract(intMods)
        + ", interface=" + Modifier.isInterface(intMods) + "）");
// => int：public abstract final（public=true, final=true, abstract=true, interface=false）
int arrayMods = int[].class.getModifiers();
System.out.println("int[]：" + Modifier.toString(arrayMods) + "（public=" + Modifier.isPublic(arrayMods)
        + ", final=" + Modifier.isFinal(arrayMods) + ", abstract=" + Modifier.isAbstract(arrayMods)
        + ", interface=" + Modifier.isInterface(arrayMods) + "）");
// => int[]：public abstract final（public=true, final=true, abstract=true, interface=false）
```
<!-- /doctest -->

`int` 与 `int[]` 都固定带 `public`、`abstract`、`final`，不带 `interface`；用 `Modifier.isXxx` 判断比直接看整数值可读得多。

## 版本兼容性

{{Compat java.lang.Class#getModifiers}}

## 参见

- {{Jref java.lang.Class#isInterface}} —— 只想判断是不是接口时的直接谓词
- {{Jref java.lang.Class#isEnum}} —— 判断是不是枚举类型
- {{Jref java.lang.Class#isArray}} —— 判断是不是数组类型
- [`Class`](../index.md) —— 这个类型的全部成员
