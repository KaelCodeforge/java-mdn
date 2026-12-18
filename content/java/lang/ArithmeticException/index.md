---
title: ArithmeticException
compat: java.lang.ArithmeticException
---

# ArithmeticException

**`ArithmeticException`** 表示算术运算出现了异常条件，例如整数除以零，是非受检异常。

```java
public class ArithmeticException extends RuntimeException
```

## 描述

当算术运算出现了异常条件（exceptional arithmetic condition）时抛出 `ArithmeticException`。最典型的例子是整数除法或取模的除数为零：

```java
int quotient = 1 / 0;   // 抛出 ArithmeticException
int remainder = 1 % 0;  // 同样抛出 ArithmeticException
```

javadoc 还特别说明：虚拟机可以像「抑制被禁用」并且「栈轨迹不可写」那样构造 `ArithmeticException` 对象。也就是说，由虚拟机在运行时抛出的实例，其栈轨迹可能为空，或者对异常的抑制行为与普通构造出来的异常不同；捕获时不应对栈轨迹或 suppressed 列表做必然存在的假设。

**常见来源。** 除了整数与 `long` 的除零、取模零，以下运算在无法给出有限结果时也会抛出它：

| 场景 | 例子 |
|---|---|
| 整数除零或取模零 | `1 / 0`、`1 % 0` |
| 精确算术溢出 | `Math.addExact(Integer.MAX_VALUE, 1)` |
| 精确类型转换溢出 | `Math.toIntExact(Long.MAX_VALUE)` |
| `BigDecimal` 除法无法整除且未指定舍入模式 | `new BigDecimal("1").divide(new BigDecimal("3"))` |

**它是非受检异常。** `ArithmeticException` 继承自 `RuntimeException`，不需要在方法签名里声明 `throws`。它表示的是运算本身的数学条件无法满足，而不是参数类型错误。例如 `Integer.parseInt("abc")` 抛出的是 `NumberFormatException`，而不是 `ArithmeticException`。

**怎么处理。** 能预先检查的条件（如做除法前判断除数是否为 0）优先检查，并抛出带清晰消息的异常或返回约定的结果；只有确实需要统一处理算术失败时，才在调用处捕获 `ArithmeticException`。

**构造对象。** 它有两个构造器：无参构造器和 `ArithmeticException(String)`，详见 [`ArithmeticException(...)`](constructors/)。

## 示例

**整数除零**

<!-- doctest java/lang/ArithmeticException/ArithmeticExceptionBasics.java#integer-divide-by-zero -->
```java
int divisor = 0;
try {
    int result = 10 / divisor;
    divisor = result;
} catch (ArithmeticException e) {
    System.out.println("10 / 0 -> " + e.getClass().getName());
// => 10 / 0 -> java.lang.ArithmeticException
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
}
```
<!-- /doctest -->

**BigDecimal 无法整除**

<!-- doctest java/lang/ArithmeticException/ArithmeticExceptionBasics.java#bigdecimal-divide -->
```java
BigDecimal one = new BigDecimal("1");
BigDecimal three = new BigDecimal("3");
try {
    one.divide(three);
} catch (ArithmeticException e) {
    System.out.println("1 / 3 未指定舍入模式 -> " + e.getClass().getSimpleName());
// => 1 / 3 未指定舍入模式 -> ArithmeticException
}
System.out.println("指定舍入模式后 -> "
        + one.divide(three, 4, RoundingMode.HALF_UP).toPlainString());
// => 指定舍入模式后 -> 0.3333
```
<!-- /doctest -->

**精确算术溢出**

<!-- doctest java/lang/ArithmeticException/ArithmeticExceptionBasics.java#exact-overflow -->
```java
try {
    Math.addExact(Integer.MAX_VALUE, 1);
} catch (ArithmeticException e) {
    System.out.println("Math.addExact 溢出 -> " + e.getClass().getName());
// => Math.addExact 溢出 -> java.lang.ArithmeticException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> integer overflow
}
```
<!-- /doctest -->

**手工构造并抛出**

<!-- doctest java/lang/ArithmeticException/ArithmeticExceptionBasics.java#throw-and-catch -->
```java
try {
    throw new ArithmeticException("手工构造的算术异常");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getMessage());
// => 按 RuntimeException 捕获 -> 手工构造的算术异常
}
```
<!-- /doctest -->

{{Members java.lang.ArithmeticException}}

## 版本兼容性

{{Compat java.lang.ArithmeticException}}

{{MemberCompat java.lang.ArithmeticException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- [`IndexOutOfBoundsException`](../IndexOutOfBoundsException/index.md) —— 数组或字符串下标越界时抛出
- [`NumberFormatException`](../NumberFormatException/index.md) —— 数字格式错误时抛出
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
