---
title: NoSuchMethodException
compat: java.lang.NoSuchMethodException
---

# NoSuchMethodException

**`NoSuchMethodException`** 表示反射查找失败：指定的类里找不到与给定名称和参数类型匹配的方法，由 `Class.getMethod`、`Class.getDeclaredMethod` 等反射 API 抛出。

```java
public class NoSuchMethodException extends ReflectiveOperationException
```

## 描述

`NoSuchMethodException` 表示找不到某个特定的方法。它是反射操作的受检异常：当代码通过 `Class` 按方法名和参数类型列表查找方法，而类中不存在匹配的定义时抛出。

**查找规则：**

| API | 查找范围 | 是否要求 `public` | 是否包含继承方法 |
|---|---|---|---|
| `Class.getMethod(String, Class<?>...)` | 本类及父类、父接口中的方法 | 是，只找 `public` 方法 | 是 |
| `Class.getDeclaredMethod(String, Class<?>...)` | 仅本类声明的方法 | 否，任何访问修饰符都可以 | 否 |

参数类型列表必须与目标方法的声明**精确匹配**：参数个数和顺序要一致，基本类型要用 `int.class` 这样的基本类型类对象而不是 `Integer.class`；可变参数方法按数组类型匹配，调用反射查找时通常传入 `String[].class`。例如 `String` 有 `substring(int)`，但 `String.class.getMethod("substring", Integer.class)` 找不到它，会抛出 `NoSuchMethodException`。方法名区分大小写。

**它是受检异常。** `NoSuchMethodException` 继承自 `ReflectiveOperationException`，后者继承自 `Exception`。调用相关反射 API 时必须捕获它，或者在方法签名里声明 `throws NoSuchMethodException`（或更通用的 `throws ReflectiveOperationException` / `Exception`）。反射操作的另一类受检异常（`ClassNotFoundException`、`NoSuchFieldException`、`IllegalAccessException` 等）都以 `ReflectiveOperationException` 为共同父类，可以用它统一接住。

反射 API 抛出时的详细消息包含类名、方法名与参数类型列表，例如查找 `String` 不存在的 `missing()` 时会得到 `java.lang.String.missing()` 形式的消息，可据此核对缺少的是哪个方法。

**如何处理。** 捕获后核对方法名的拼写和大小写、参数类型的个数与顺序，注意基本类型与包装类型的区别；确认方法是否是 `public`（非 `public` 方法要用 `getDeclaredMethod`），继承来的方法要用 `getMethod` 或沿父类逐层查找。找到后如需调用非 `public` 方法，还需要在访问权限允许的前提下调用 `setAccessible(true)`。

**与相关类型的区别：**

| 类型 | 何时出现 | 是否受检 | 典型场景 |
|---|---|---|---|
| `NoSuchMethodException` | 反射 API 按名称和参数类型查找方法失败 | 是（`ReflectiveOperationException`） | `Class.getMethod` / `Class.getDeclaredMethod` 找不到方法 |
| `NoSuchMethodError` | 运行期解析方法引用失败 | 否（`Error`） | 依赖版本不一致、方法被删除或签名变化 |
| `AbstractMethodError` | 调用到的抽象方法没有具体实现 | 否（`Error`） | 实现类没有覆盖新增的抽象方法 |
| `IllegalAccessException` | 方法找到了，但无权访问 | 是（`ReflectiveOperationException`） | 反射调用私有方法前没有 `setAccessible(true)` |

**构造对象。** 它有两个构造器：无参构造器和 `NoSuchMethodException(String)`，详见 [`NoSuchMethodException(...)`](constructors/)。

## 示例

**`getMethod` 查找无参方法**

<!-- doctest java/lang/NoSuchMethodException/NoSuchMethodExceptionBasics.java#reflection-get-method -->
```java
Method length = String.class.getMethod("length");
System.out.println("找到方法 -> " + length.getName());
// => 找到方法 -> length
System.out.println("返回类型 -> " + length.getReturnType().getSimpleName());
// => 返回类型 -> int
```
<!-- /doctest -->

**按参数类型查找重载方法**

<!-- doctest java/lang/NoSuchMethodException/NoSuchMethodExceptionBasics.java#reflection-with-parameter-types -->
```java
Method parseInt = Integer.class.getMethod("parseInt", String.class);
System.out.println("找到方法 -> " + parseInt.getName());
// => 找到方法 -> parseInt
System.out.println("参数个数 -> " + parseInt.getParameterTypes().length);
// => 参数个数 -> 1
System.out.println("参数类型 -> " + parseInt.getParameterTypes()[0].getSimpleName());
// => 参数类型 -> String
```
<!-- /doctest -->

**方法不存在时抛出**

<!-- doctest java/lang/NoSuchMethodException/NoSuchMethodExceptionBasics.java#missing-method -->
```java
try {
    String.class.getMethod("missing");
} catch (NoSuchMethodException e) {
    System.out.println("getMethod 找不到 -> " + e.getClass().getName());
// => getMethod 找不到 -> java.lang.NoSuchMethodException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> java.lang.String.missing()
}
```
<!-- /doctest -->

**参数类型不匹配时抛出**

<!-- doctest java/lang/NoSuchMethodException/NoSuchMethodExceptionBasics.java#wrong-parameter-types -->
```java
try {
    String.class.getMethod("substring", Integer.class);
} catch (NoSuchMethodException e) {
    System.out.println("参数类型不匹配 -> " + e.getClass().getSimpleName());
// => 参数类型不匹配 -> NoSuchMethodException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> java.lang.String.substring(java.lang.Integer)
}
```
<!-- /doctest -->

**按父类 `ReflectiveOperationException` 捕获**

<!-- doctest java/lang/NoSuchMethodException/NoSuchMethodExceptionBasics.java#catch-as-reflective-operation-exception -->
```java
try {
    String.class.getDeclaredMethod("noSuchMethod");
} catch (ReflectiveOperationException e) {
    System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getName());
// => 按 ReflectiveOperationException 捕获 -> java.lang.NoSuchMethodException
    System.out.println("是受检异常 -> " + (e instanceof Exception));
// => 是受检异常 -> true
}
```
<!-- /doctest -->

{{Members java.lang.NoSuchMethodException}}

## 版本兼容性

{{Compat java.lang.NoSuchMethodException}}

{{MemberCompat java.lang.NoSuchMethodException}}

## 参见

- [`NoSuchMethodException` 构造器](./constructors/index.md) —— 两个构造器的用法与参数
- [`ReflectiveOperationException`](../ReflectiveOperationException/index.md) —— 直接父类
- [`NoSuchMethodError`](../NoSuchMethodError/index.md) —— 运行期解析方法引用失败时抛出的错误
- [`NoSuchFieldException`](../NoSuchFieldException/index.md) —— 反射找不到字段时抛出
- [`IllegalAccessException`](../IllegalAccessException/index.md) —— 反射访问权限不足时抛出
- {{Jref java.lang.Class#getMethod}} —— 按名称和参数类型查找公有方法
- {{Jref java.lang.Class#getDeclaredMethod}} —— 按名称和参数类型查找本类声明的方法
- [`java.lang`](../index.md) —— 本包全部类型
