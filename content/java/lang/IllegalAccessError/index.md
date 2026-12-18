---
title: IllegalAccessError
compat: java.lang.IllegalAccessError
---

# IllegalAccessError

**`IllegalAccessError`** 表示应用程序试图访问或修改它没有访问权限的字段，或者调用它没有访问权限的方法。

```java
public class IllegalAccessError extends IncompatibleClassChangeError
```

## 描述

`IllegalAccessError` 在应用程序试图访问或修改一个它无权访问的字段，或者调用一个它无权访问的方法时抛出。它属于链接错误家族：继承自 `IncompatibleClassChangeError`，后者继承自 `LinkageError`，最终继承自 `Error`。

**通常由编译器提前发现。** javadoc 明确说明：正常情况下这个错误在编译期就会被编译器发现，例如在类外直接读取另一个类的 `private` 字段根本编译不过；只有在类的定义发生了不兼容的变更时，它才可能在运行期出现。典型情形是编译时某个成员还是公开的、运行时类路径上的新版本却把它改成了 `private` 或移走了，而调用方的 class 文件没有重新编译；类加载器加载了不同版本的类时也可能出现。

**它是 `Error`，不是受检异常。** 完整继承链为 `IllegalAccessError` → `IncompatibleClassChangeError` → `LinkageError` → `Error` → `Throwable`。普通业务代码不应该捕获它：出现这个错误说明类路径、依赖版本或编译产物不一致，正确做法是统一依赖版本并重新编译，而不是在 `catch` 里兜底。

**与 `IllegalAccessException` 的区别：**

| 对比项 | `IllegalAccessError` | `IllegalAccessException` |
|---|---|---|
| 父类 | `IncompatibleClassChangeError`（属于 `Error`） | `ReflectiveOperationException`（属于受检的 `Exception`） |
| 典型来源 | 已编译代码与运行时的类定义访问权限不兼容 | 反射 API 在运行时检查访问权限失败 |
| 是否受检 | 否，不需要声明 `throws` | 是，必须捕获或声明 |

**构造对象。** 它有两个构造器：无参构造器创建不带详细消息的对象，`IllegalAccessError(String)` 保存指定的详细消息，详见 [`IllegalAccessError(...)`](constructors/)。这两个构造器都不接收 cause。

## 示例

**继承层次**

<!-- doctest java/lang/IllegalAccessError/IllegalAccessErrorBasics.java#hierarchy -->
```java
System.out.println("父类 -> " + IllegalAccessError.class.getSuperclass().getName());
// => 父类 -> java.lang.IncompatibleClassChangeError
System.out.println("是 Error -> " + Error.class.isAssignableFrom(IllegalAccessError.class));
// => 是 Error -> true
System.out.println("是 Exception -> " + Exception.class.isAssignableFrom(IllegalAccessError.class));
// => 是 Exception -> false
```
<!-- /doctest -->

**构造并捕获为 `Error`**

<!-- doctest java/lang/IllegalAccessError/IllegalAccessErrorBasics.java#construct-and-catch -->
```java
try {
    throw new IllegalAccessError("访问了 private 成员");
} catch (IllegalAccessError e) {
    System.out.println("捕获到 -> " + e);
// => 捕获到 -> java.lang.IllegalAccessError: 访问了 private 成员
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 访问了 private 成员
}
```
<!-- /doctest -->

**按父类 `LinkageError` 捕获**

<!-- doctest java/lang/IllegalAccessError/IllegalAccessErrorBasics.java#catch-as-linkage-error -->
```java
try {
    throw new IllegalAccessError("类定义不兼容");
} catch (LinkageError e) {
    System.out.println("按父类 LinkageError 捕获 -> " + e.getClass().getName());
// => 按父类 LinkageError 捕获 -> java.lang.IllegalAccessError
    System.out.println("说明 -> " + e.getMessage());
// => 说明 -> 类定义不兼容
}
```
<!-- /doctest -->

{{Members java.lang.IllegalAccessError}}

## 版本兼容性

{{Compat java.lang.IllegalAccessError}}

{{MemberCompat java.lang.IllegalAccessError}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`Error`](../Error/index.md) —— 所有错误的基类
- [`IncompatibleClassChangeError`](../IncompatibleClassChangeError/index.md) —— 直接父类，类定义不兼容时抛出
- [`IllegalAccessException`](../IllegalAccessException/index.md) —— 反射访问权限不足时抛出的受检异常
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
