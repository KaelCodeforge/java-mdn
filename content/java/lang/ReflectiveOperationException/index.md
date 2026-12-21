---
title: ReflectiveOperationException
compat: java.lang.ReflectiveOperationException
---

# ReflectiveOperationException

**`ReflectiveOperationException`** 是核心反射（core reflection）中被反射操作抛出的各个异常的公共父类，本身是受检异常。

```java
public class ReflectiveOperationException extends Exception
```

## 描述

`ReflectiveOperationException` 是核心反射中反射操作所抛异常的公共父类（common superclass）。它的常见直接子类覆盖了反射调用最常见的几类失败：

| 子类 | 什么时候抛出 |
|---|---|
| `ClassNotFoundException` | `Class.forName`、类加载器根据名称找不到类时 |
| `IllegalAccessException` | 反射访问一个当前调用方无权访问的类、字段、方法或构造器时 |
| `InstantiationException` | 通过 `Class.newInstance` 或 `Constructor.newInstance` 实例化抽象类、接口、数组类等无法实例化的类型时 |
| `NoSuchFieldException` | 按名称查找字段，但该类没有该字段时 |
| `NoSuchMethodException` | 按名称和参数类型查找方法或构造器，但找不到匹配项时 |
| `java.lang.reflect.InvocationTargetException` | 反射调用的底层方法或构造器抛出异常时，把它作为原因包装后抛出 |

它的意义在于：**只捕获一种类型就能统一处理所有反射失败**。例如 `Class.forName` 只抛 `ClassNotFoundException`，`getMethod` 只抛 `NoSuchMethodException`，两者都继承自 `ReflectiveOperationException`，因此可以写一个 `catch (ReflectiveOperationException e)` 覆盖反射相关的多种失败。

**与 `LinkageError` 的分工。** 官方类文档的 `@see` 指向 `LinkageError`，提示了这两类错误的边界。反射操作除了这些受检异常，还可能因为类链接失败而抛出 `LinkageError`（属于 `Error`，非受检）。`ReflectiveOperationException` 只覆盖「反射本身找不到或不允许访问」这类可预期的失败，不包含链接错误。

**继承关系。** 它直接继承自 `Exception`，不继承自 `RuntimeException`，所以是**受检异常**：调用可能抛出它的方法时必须捕获或在 `throws` 中声明。它也不是 `RuntimeException` 的子类，因此 `catch (RuntimeException e)` 捕获不到它。

**构造对象。** 它有 4 个构造器：无参、只带消息、带消息与原因、只带原因，详见 [`ReflectiveOperationException(...)`](constructors/)。自定义反射工具类时也可以继承它来抛出自己的反射相关异常。

## 示例

**类型层级**

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionBasics.java#type-hierarchy -->
```java
ReflectiveOperationException base = new ReflectiveOperationException("反射失败");
System.out.println("是 Exception   -> " + (base instanceof Exception));
// => 是 Exception   -> true
System.out.println("是 Throwable   -> " + (base instanceof Throwable));
// => 是 Throwable   -> true
System.out.println("是 RuntimeException -> " + ((Object) base instanceof RuntimeException));
// => 是 RuntimeException -> false
```
<!-- /doctest -->

**五个直接子类**

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionBasics.java#subclasses -->
```java
Class<?>[] types = {
    ClassNotFoundException.class,
    IllegalAccessException.class,
    InstantiationException.class,
    NoSuchFieldException.class,
    NoSuchMethodException.class
};
for (Class<?> type : types) {
    System.out.println(type.getSimpleName() + " 是 ReflectiveOperationException 子类 -> "
            + ReflectiveOperationException.class.isAssignableFrom(type));
// => ClassNotFoundException 是 ReflectiveOperationException 子类 -> true
// => IllegalAccessException 是 ReflectiveOperationException 子类 -> true
// => InstantiationException 是 ReflectiveOperationException 子类 -> true
// => NoSuchFieldException 是 ReflectiveOperationException 子类 -> true
// => NoSuchMethodException 是 ReflectiveOperationException 子类 -> true
}
```
<!-- /doctest -->

**按公共父类捕获各种反射失败**

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionBasics.java#catch-class-not-found -->
```java
try {
    Class.forName("com.example.NotExist");
} catch (ReflectiveOperationException e) {
    System.out.println("Class.forName 失败 -> " + e.getClass().getSimpleName());
// => Class.forName 失败 -> ClassNotFoundException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> com.example.NotExist
}
```
<!-- /doctest -->

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionBasics.java#catch-no-such-method -->
```java
try {
    String.class.getMethod("noSuchMethod");
} catch (ReflectiveOperationException e) {
    System.out.println("getMethod 失败 -> " + e.getClass().getSimpleName());
// => getMethod 失败 -> NoSuchMethodException
}
```
<!-- /doctest -->

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionBasics.java#catch-no-such-field -->
```java
try {
    String.class.getField("noSuchField");
} catch (ReflectiveOperationException e) {
    System.out.println("getField 失败 -> " + e.getClass().getSimpleName());
// => getField 失败 -> NoSuchFieldException
}
```
<!-- /doctest -->

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionBasics.java#catch-illegal-access -->
```java
try {
    HiddenCtor.class.getDeclaredConstructor().newInstance();
} catch (ReflectiveOperationException e) {
    System.out.println("访问私有构造器 -> " + e.getClass().getSimpleName());
// => 访问私有构造器 -> IllegalAccessException
}
```
<!-- /doctest -->

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionBasics.java#catch-instantiation -->
```java
try {
    java.io.InputStream.class.getDeclaredConstructor().newInstance();
} catch (ReflectiveOperationException e) {
    System.out.println("实例化抽象类 -> " + e.getClass().getSimpleName());
// => 实例化抽象类 -> InstantiationException
}
```
<!-- /doctest -->

**一个 `catch` 统一处理多种失败**

<!-- doctest java/lang/ReflectiveOperationException/ReflectiveOperationExceptionBasics.java#single-catch-for-all -->
```java
String[] labels = {"类不存在", "方法不存在", "字段不存在"};
for (int i = 0; i < labels.length; i++) {
    try {
        if (i == 0) {
            Class.forName("com.example.NotExist");
        } else if (i == 1) {
            String.class.getMethod("noSuchMethod");
        } else {
            String.class.getField("noSuchField");
        }
    } catch (ReflectiveOperationException e) {
        System.out.println(labels[i] + " -> " + e.getClass().getSimpleName());
// => 类不存在 -> ClassNotFoundException
// => 方法不存在 -> NoSuchMethodException
// => 字段不存在 -> NoSuchFieldException
    }
}
```
<!-- /doctest -->

{{Members java.lang.ReflectiveOperationException}}

## 版本兼容性

{{Compat java.lang.ReflectiveOperationException}}

{{MemberCompat java.lang.ReflectiveOperationException}}

## 参见

- [`ReflectiveOperationException(...)`](constructors/) —— 4 个构造器的用法与参数
- [`Exception`](../Exception/index.md) —— 直接父类，受检异常的根
- [`ClassNotFoundException`](../ClassNotFoundException/index.md) —— 直接子类
- [`IllegalAccessException`](../IllegalAccessException/index.md) —— 直接子类
- [`InstantiationException`](../InstantiationException/index.md) —— 直接子类
- [`NoSuchFieldException`](../NoSuchFieldException/index.md) —— 直接子类
- [`NoSuchMethodException`](../NoSuchMethodException/index.md) —— 直接子类
- [`LinkageError`](../LinkageError/index.md) —— 反射操作可能抛出的另一类错误
- [`java.lang`](../index.md) —— 本包全部类型
