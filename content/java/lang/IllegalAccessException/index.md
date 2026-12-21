---
title: IllegalAccessException
compat: java.lang.IllegalAccessException
---

# IllegalAccessException

**`IllegalAccessException`** 是反射访问失败时抛出的受检异常：应用程序尝试通过反射创建实例、读写字段或调用方法，但当前执行的方法没有权限访问目标类、字段、方法或构造器的定义。

```java
public class IllegalAccessException extends ReflectiveOperationException
```

## 描述

当应用程序尝试**通过反射**创建实例（数组除外）、设置或获取字段、或者调用方法，而当前正在执行的方法无权访问所指定的类、字段、方法或构造器的定义时，抛出 `IllegalAccessException`。

javadoc 列出的典型抛出位置都是反射入口：

- `Class.newInstance()`；
- `Field` 的读写方法：`Field.set(Object, Object)`、`Field.get(Object)`，以及基本类型专用的 `setBoolean`、`setByte`、`setShort`、`setChar`、`setInt`、`setLong`、`setFloat`、`setDouble` 和对应的 `getBoolean`、`getByte`、`getShort`、`getChar`、`getInt`、`getLong`、`getFloat`、`getDouble`；
- `Method.invoke(Object, Object[])`；
- `Constructor.newInstance(Object[])`。

当目标成员是 `private`，或者调用方不满足目标成员的包访问 / 继承访问条件，并且没有先对反射对象调用 `setAccessible(true)` 时，这些 API 就会抛出它。

**它是受检异常。** `IllegalAccessException` 继承自 `ReflectiveOperationException`，后者继承自 `Exception`。调用相关反射 API 时必须捕获它，或者在方法签名里声明 `throws IllegalAccessException`。

**如何处理。** 如果确实需要访问非公开成员，并且运行时权限允许，可以在反射对象上调用 `setAccessible(true)` 后再访问；在模块化的运行时中，还需要目标包对调用方开放。更稳妥的做法是优先使用公开 API 或 `MethodHandles`，不要用反射去突破封装。捕获到它说明反射代码的访问条件不成立，应检查成员的修饰符与调用方的位置。

**与 `IllegalAccessError` 的区别：**

| 对比项 | `IllegalAccessException` | `IllegalAccessError` |
|---|---|---|
| 父类 | `ReflectiveOperationException`（受检的 `Exception`） | `IncompatibleClassChangeError`（`Error`） |
| 典型来源 | 反射 API 在运行时检查访问权限失败 | 已编译代码与运行时的类定义访问权限不兼容 |
| 是否受检 | 是，必须捕获或声明 | 否，不需要声明 `throws` |

**构造对象。** 它有两个构造器：无参构造器和 `IllegalAccessException(String)`，详见 [`IllegalAccessException(...)`](constructors/)。

## 示例

**反射读取私有字段，未调用 `setAccessible`**

<!-- doctest java/lang/IllegalAccessException/IllegalAccessExceptionBasics.java#reflect-private-field -->
```java
class Vault {
    private String secret = "top-secret";
}
Vault vault = new Vault();
try {
    Vault.class.getDeclaredField("secret").get(vault);
} catch (IllegalAccessException e) {
    System.out.println("未 setAccessible 读取私有字段 -> " + e.getClass().getName());
// => 未 setAccessible 读取私有字段 -> java.lang.IllegalAccessException
}
```
<!-- /doctest -->

**先 `setAccessible(true)` 再读取**

<!-- doctest java/lang/IllegalAccessException/IllegalAccessExceptionBasics.java#set-accessible-read -->
```java
class Vault2 {
    private String secret = "top-secret";
}
Vault2 vault2 = new Vault2();
java.lang.reflect.Field field = Vault2.class.getDeclaredField("secret");
field.setAccessible(true);
System.out.println("setAccessible(true) 之后 -> " + field.get(vault2));
// => setAccessible(true) 之后 -> top-secret
```
<!-- /doctest -->

**反射调用私有构造器**

<!-- doctest java/lang/IllegalAccessException/IllegalAccessExceptionBasics.java#reflect-private-constructor -->
```java
class Vault3 {
    private Vault3() {
    }
}
try {
    Vault3.class.getDeclaredConstructor().newInstance();
} catch (IllegalAccessException e) {
    System.out.println("未 setAccessible 调用私有构造器 -> " + e.getClass().getName());
// => 未 setAccessible 调用私有构造器 -> java.lang.IllegalAccessException
} catch (ReflectiveOperationException e) {
    System.out.println("其它反射异常 -> " + e.getClass().getName());
}
```
<!-- /doctest -->

**按父类 `ReflectiveOperationException` 捕获**

<!-- doctest java/lang/IllegalAccessException/IllegalAccessExceptionBasics.java#catch-as-reflective-operation-exception -->
```java
class Vault4 {
    private String secret = "top-secret";
}
Vault4 vault4 = new Vault4();
try {
    Vault4.class.getDeclaredField("secret").get(vault4);
} catch (ReflectiveOperationException e) {
    System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getName());
// => 按 ReflectiveOperationException 捕获 -> java.lang.IllegalAccessException
    System.out.println("是受检异常 -> " + (e instanceof Exception));
// => 是受检异常 -> true
}
```
<!-- /doctest -->

{{Members java.lang.IllegalAccessException}}

## 版本兼容性

{{Compat java.lang.IllegalAccessException}}

{{MemberCompat java.lang.IllegalAccessException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`ReflectiveOperationException`](../ReflectiveOperationException/index.md) —— 直接父类，反射相关受检异常的公共基类
- [`IllegalAccessError`](../IllegalAccessError/index.md) —— 链接阶段的访问权限错误
- [`Class`](../Class/index.md) —— `newInstance()` 等反射入口所在的类
