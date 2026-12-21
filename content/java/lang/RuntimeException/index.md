---
title: RuntimeException
compat: java.lang.RuntimeException
---

# RuntimeException

**`RuntimeException`** 是那些可以在 Java 虚拟机正常运行期间抛出的异常的父类，它和它的子类都是**非受检异常**（unchecked exceptions），编译器不要求声明或捕获。

```java
public class RuntimeException extends Exception
```

## 描述

javadoc 对它的定义分两层：

**第一层：什么时候会出现。** `RuntimeException` 是那些可以在 Java 虚拟机正常运行期间（during the normal operation of the Java Virtual Machine）抛出的异常的父类。最典型的例子是整数除零抛出的 `ArithmeticException`、访问 `null` 引用抛出的 `NullPointerException`、非法类型转换抛出的 `ClassCastException`，这类问题不是 I/O 中断之类的环境故障，而是程序运行时出现的条件。

**第二层：非受检异常。** `RuntimeException` 及其子类是**非受检异常**（unchecked exceptions）。如果方法或构造器的执行可能抛出这类异常并传播到方法或构造器的边界之外，它们**不需要**在方法或构造器的 `throws` 子句中声明。编译器不会强制调用方处理它们。对应的语言规范依据是《Java 语言规范》第 11.2 节「异常的编译期检查」（Compile-Time Checking of Exceptions）。

`Throwable` 之下的分类关系如下：

| 分支 | 是否受检 | 典型类型 | 何时使用 |
|---|---|---|---|
| `Error` 及其子类 | 非受检 | `OutOfMemoryError`、`LinkageError` | 严重故障，不应捕获 |
| `Exception` 的普通子类 | 受检 | `IOException`、`InterruptedException` | 调用方必须处理或声明的可恢复条件 |
| `RuntimeException` 及其子类 | 非受检 | `NullPointerException`、`IllegalArgumentException`、`IllegalStateException`、`ClassCastException` | 编程错误或调用方可以预先避免的条件 |

**继承关系。** `RuntimeException` 继承自 `Exception`，所以它也是 `Exception` 的子类：`catch (Exception e)` 能捕获它；但 `catch (RuntimeException e)` 捕获不到普通的受检异常，也捕获不到 `Error`。

**常见子类。** 下表列出日常最常遇到的几个：

| 子类 | 典型触发场景 |
|---|---|
| `NullPointerException` | 对 `null` 引用调用方法或访问字段 |
| `IllegalArgumentException` | 传入的参数值不合法 |
| `IllegalStateException` | 对象当前状态不允许该操作 |
| `ArithmeticException` | 整数除以零、精确算术溢出等 |
| `ClassCastException` | 类型转换失败 |
| `IndexOutOfBoundsException` | 数组或列表下标越界 |
| `NumberFormatException` | 字符串无法解析为数字 |
| `UnsupportedOperationException` | 容器或实现不支持该操作 |
| `SecurityException` | 安全管理器拒绝访问 |

**怎么用。** 自定义非受检异常时继承 `RuntimeException`，通常提供 `(String message)` 与 `(String message, Throwable cause)` 构造器；参数校验、状态检查等编程错误可以用它表达。它一般表示调用方可以预先避免的错误，而不是需要调用方恢复的环境问题。

**构造对象。** 它有 5 个构造器：无参、只带消息、同时带消息与原因、只带原因，以及供子类使用的受保护完整构造器（可关闭抑制与栈回溯）；详见 [`RuntimeException(...)`](constructors/)。

## 示例

**构造与类型判断**

<!-- doctest java/lang/RuntimeException/RuntimeExceptionBasics.java#construct-and-catch -->
```java
RuntimeException e = new RuntimeException("参数不合法");
System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 参数不合法
System.out.println("是 Exception -> " + (e instanceof Exception));
// => 是 Exception -> true
System.out.println("是 Error      -> " + ((Object) e instanceof Error));
// => 是 Error      -> false
```
<!-- /doctest -->

**无需声明 `throws` 即可抛出**

<!-- doctest java/lang/RuntimeException/RuntimeExceptionBasics.java#unchecked-no-declaration -->
```java
System.out.println("classify(20) -> " + classify(20));
// => classify(20) -> 成年
try {
    classify(-1);
} catch (RuntimeException ex) {
    System.out.println("未声明 throws 也能抛出 -> " + ex.getClass().getName());
// => 未声明 throws 也能抛出 -> java.lang.RuntimeException
    System.out.println("消息 -> " + ex.getMessage());
// => 消息 -> 年龄不能为负数: -1
}
```
<!-- /doctest -->

**按公共父类捕获各种运行时异常**

<!-- doctest java/lang/RuntimeException/RuntimeExceptionBasics.java#catch-subclasses-as-runtime-exception -->
```java
try {
    int zero = 0;
    int result = 10 / zero;
} catch (RuntimeException ex) {
    System.out.println("整数除零 -> " + ex.getClass().getSimpleName());
// => 整数除零 -> ArithmeticException
}
try {
    Object obj = "text";
    Integer number = (Integer) obj;
} catch (RuntimeException ex) {
    System.out.println("非法类型转换 -> " + ex.getClass().getSimpleName());
// => 非法类型转换 -> ClassCastException
}
try {
    int[] arr = new int[2];
    arr[5] = 1;
} catch (RuntimeException ex) {
    System.out.println("数组越界 -> " + ex.getClass().getSimpleName());
// => 数组越界 -> ArrayIndexOutOfBoundsException
}
try {
    Integer.parseInt("abc");
} catch (RuntimeException ex) {
    System.out.println("数字格式错误 -> " + ex.getClass().getSimpleName());
// => 数字格式错误 -> NumberFormatException
}
try {
    String s = null;
    int length = s.length();
} catch (RuntimeException ex) {
    System.out.println("空引用调用 -> " + ex.getClass().getSimpleName());
// => 空引用调用 -> NullPointerException
}
```
<!-- /doctest -->

**包装原因**

<!-- doctest java/lang/RuntimeException/RuntimeExceptionBasics.java#wrapping-cause -->
```java
IllegalStateException root = new IllegalStateException("数据库连接已关闭");
RuntimeException wrapped = new RuntimeException("保存失败", root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> 保存失败
System.out.println("cause 是原异常 -> " + (wrapped.getCause() == root));
// => cause 是原异常 -> true
```
<!-- /doctest -->

**自定义非受检异常**

<!-- doctest java/lang/RuntimeException/RuntimeExceptionBasics.java#custom-runtime-exception -->
```java
try {
    throw new ValidationException("字段 name 不能为空");
} catch (RuntimeException ex) {
    System.out.println("自定义非受检异常 -> " + ex.getClass().getSimpleName());
// => 自定义非受检异常 -> ValidationException
    System.out.println("是 RuntimeException -> " + (ex instanceof RuntimeException));
// => 是 RuntimeException -> true
    System.out.println("消息 -> " + ex.getMessage());
// => 消息 -> 字段 name 不能为空
}
```
<!-- /doctest -->

{{Members java.lang.RuntimeException}}

## 版本兼容性

{{Compat java.lang.RuntimeException}}

{{MemberCompat java.lang.RuntimeException}}

## 参见

- [`RuntimeException(...)`](constructors/) —— 5 个构造器的用法与参数
- [`Exception`](../Exception/index.md) —— 直接父类，受检异常的根
- [`Error`](../Error/index.md) —— 另一条分支，严重错误
- [`NullPointerException`](../NullPointerException/index.md) —— 常见子类
- [`IllegalArgumentException`](../IllegalArgumentException/index.md) —— 常见子类
- [`IllegalStateException`](../IllegalStateException/index.md) —— 常见子类
- [`ArithmeticException`](../ArithmeticException/index.md) —— 常见子类
- [`java.lang`](../index.md) —— 本包全部类型
