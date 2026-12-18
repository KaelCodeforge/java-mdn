---
title: IllegalArgumentException
compat: java.lang.IllegalArgumentException
---

# IllegalArgumentException

**`IllegalArgumentException`** 表示方法收到了不合法或不合适的参数，是方法做入参校验时最常抛出的异常。

```java
public class IllegalArgumentException extends RuntimeException
```

## 描述

`IllegalArgumentException` 表示一个方法被传入了非法或不合适的实参时抛出。参数不合法包括：数值超出允许范围、字符串格式不对、组合约束不成立、对象类型或内容不符合方法要求等。

**在方法开头做校验。** 公开方法收到不符合约定的参数时，应当在第一行检查并抛出它，让错误在进入方法时就暴露，并附带能定位问题的消息。例如：

```java
public void setAge(int age) {
    if (age < 0) {
        throw new IllegalArgumentException("age 必须大于等于 0，实际为 " + age);
    }
    this.age = age;
}
```

**它是非受检异常。** `IllegalArgumentException` 继承自 `RuntimeException`，调用方不会被编译器强迫捕获；它表示调用方传参有编程错误，通常应由调用方修正代码而不是在 `catch` 里恢复。

**标准库里的用法。** 许多标准方法在参数非法时抛出的就是它或它的某个子类。例如 `Integer.parseInt("abc")` 抛出的是 `NumberFormatException`，而 `NumberFormatException` 继承自 `IllegalArgumentException`，因此可以用 `catch (IllegalArgumentException e)` 统一接住这类参数错误。

**与 `IllegalStateException` 的区别：**

| 对比项 | `IllegalArgumentException` | `IllegalStateException` |
|---|---|---|
| 含义 | 传进来的参数本身不合法 | 参数没问题，但对象当前状态不允许这个操作 |
| 例子 | `setAge(-1)` 中 `-1` 不在允许范围内 | 连接已经关闭，再调用 `send("hello")` |
| 修复方向 | 调用方改正传入的参数 | 调用方先调整对象状态或换一个时机调用 |

**与 `NullPointerException` 的关系。** 参数为 `null` 且方法不接受 `null` 时，有些方法抛 `IllegalArgumentException`，有些通过 `Objects.requireNonNull` 抛 `NullPointerException`。两种做法都可以，但应当在方法文档中写明，并对同一组 API 保持一致。

**构造对象。** 它有四个构造器：无参、仅详细消息、同时指定消息与 cause、仅指定 cause，详见 [`IllegalArgumentException(...)`](constructors/)。需要保留底层异常时（例如解析失败后包装成参数错误），优先用带 cause 的构造器，而不是把底层异常的消息拼进字符串里丢掉调用栈。

## 示例

**在入参校验中抛出并捕获**

<!-- doctest java/lang/IllegalArgumentException/IllegalArgumentExceptionBasics.java#validate-argument -->
```java
int age = -1;
try {
    if (age < 0) {
        throw new IllegalArgumentException("age 必须大于等于 0，实际为 " + age);
    }
} catch (IllegalArgumentException e) {
    System.out.println("捕获 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 捕获 -> IllegalArgumentException: age 必须大于等于 0，实际为 -1
}
```
<!-- /doctest -->

**标准库中的子类 `NumberFormatException`**

<!-- doctest java/lang/IllegalArgumentException/IllegalArgumentExceptionBasics.java#standard-library -->
```java
try {
    Integer.parseInt("abc");
} catch (IllegalArgumentException e) {
    System.out.println("parseInt(\"abc\") 抛出 -> " + e.getClass().getName());
// => parseInt("abc") 抛出 -> java.lang.NumberFormatException
    System.out.println("按 IllegalArgumentException 捕获 -> " + (e instanceof IllegalArgumentException));
// => 按 IllegalArgumentException 捕获 -> true
}
```
<!-- /doctest -->

**与 `IllegalStateException` 的对照**

<!-- doctest java/lang/IllegalArgumentException/IllegalArgumentExceptionBasics.java#vs-illegal-state -->
```java
IllegalArgumentException argError = new IllegalArgumentException("参数值域不对");
IllegalStateException stateError = new IllegalStateException("状态不对");
System.out.println("两者都是 RuntimeException -> "
        + (argError instanceof RuntimeException && stateError instanceof RuntimeException));
// => 两者都是 RuntimeException -> true
RuntimeException runtimeArg = argError;
System.out.println("IllegalArgumentException 不是 IllegalStateException -> "
        + !(runtimeArg instanceof IllegalStateException));
// => IllegalArgumentException 不是 IllegalStateException -> true
```
<!-- /doctest -->

{{Members java.lang.IllegalArgumentException}}

## 版本兼容性

{{Compat java.lang.IllegalArgumentException}}

{{MemberCompat java.lang.IllegalArgumentException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类，所有运行时异常的基类
- [`IllegalStateException`](../IllegalStateException/index.md) —— 对象状态不允许当前操作时抛出
- [`NumberFormatException`](../NumberFormatException/index.md) —— 数字格式错误，`IllegalArgumentException` 的子类
- [`NullPointerException`](../NullPointerException/index.md) —— 参数为 `null` 时常见的另一个选择
