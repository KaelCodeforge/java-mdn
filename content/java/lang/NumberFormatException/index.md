---
title: NumberFormatException
compat: java.lang.NumberFormatException
---

# NumberFormatException

**`NumberFormatException`** 在应用程序尝试把字符串转换为某种数值类型、但字符串的格式不符合要求时抛出，是 `IllegalArgumentException` 的子类。

```java
public class NumberFormatException extends IllegalArgumentException
```

## 描述

当应用程序尝试把字符串转换成某种数值类型，而该字符串不具备合适的格式时，抛出 `NumberFormatException`。它是数值解析失败的统一异常：标准库中把字符串转成数字的方法在输入无法解析时都会抛出它，例如：

- `Integer.parseInt(String)`、`Integer.parseInt(String, int)`、`Integer.valueOf(String)`、`Integer.decode(String)`；
- `Long.parseLong(String)`、`Long.valueOf(String)`；
- `Short.parseShort(String)`、`Byte.parseByte(String)`；
- `Double.parseDouble(String)`、`Float.parseFloat(String)`、`Double.valueOf(String)`、`Float.valueOf(String)`；
- `BigInteger(String)`、`BigDecimal(String)` 等大数类型的字符串构造器。

**什么样的输入算格式不合适：** 整数解析要求整个字符串（除可选的正负号外）都是对应进制下的数字字符，空串、夹杂空白、包含字母或小数点都会失败；解析结果超出目标类型范围（如把 `99999999999999999999` 交给 `Long.parseLong`）同样抛出 `NumberFormatException`；带进制的重载还会检查进制是否在允许范围内。浮点解析接受 `NaN`、`Infinity` 以及带指数后缀的数字，但像 `1.2.3` 这样出现多个小数点的输入无法解析。

**它是非受检异常。** `NumberFormatException` 继承自 `IllegalArgumentException`，再往上继承 `RuntimeException`，不需要在方法签名里声明 `throws`。因此可以只捕获 `NumberFormatException` 精确处理解析失败，也可以按 `IllegalArgumentException` 统一接住各种非法参数错误。

**异常消息。** 解析方法抛出的消息通常包含导致错误的输入，例如 `Integer.parseInt("abc")` 的消息是 `For input string: "abc"`；不同解析方法的具体措辞并不统一（浮点解析对 `1.2.3` 给出的消息可能是 `multiple points`）。消息适合写入日志帮助排查，但不要依赖消息文本做程序逻辑判断。

**怎么处理。** 如果输入来自用户或外部数据，优先在解析前做格式校验（例如用正则表达式或逐字符检查），校验通过后再解析；如果无法预先校验，就捕获 `NumberFormatException`，返回约定的默认值或向调用方报告「输入不是合法数字」。需要支持带空白或千分位分隔符的输入时，先自行 `trim()` 或使用 `NumberFormat`、`DecimalFormat` 等格式化类处理，再交给基本类型的解析方法。

**构造对象。** 它有两个构造器：无参构造器和 `NumberFormatException(String)`，详见 [`NumberFormatException(...)`](constructors/)。标准库内部的解析方法会用带消息的构造器抛出它，业务代码也可以显式构造并抛出来表达自定义的格式错误。

## 示例

**解析非数字字符串**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionBasics.java#parse-int-invalid -->
```java
try {
    Integer.parseInt("abc");
} catch (NumberFormatException e) {
    System.out.println("Integer.parseInt(\"abc\") -> " + e.getClass().getName());
// => Integer.parseInt("abc") -> java.lang.NumberFormatException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> For input string: "abc"
}
```
<!-- /doctest -->

**数值超出范围**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionBasics.java#parse-long-overflow -->
```java
try {
    Long.parseLong("99999999999999999999");
} catch (NumberFormatException e) {
    System.out.println("Long.parseLong 溢出 -> " + e.getClass().getSimpleName());
// => Long.parseLong 溢出 -> NumberFormatException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> For input string: "99999999999999999999"
}
```
<!-- /doctest -->

**浮点格式错误**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionBasics.java#parse-double-invalid -->
```java
try {
    Double.parseDouble("1.2.3");
} catch (NumberFormatException e) {
    System.out.println("Double.parseDouble(\"1.2.3\") -> " + e.getClass().getSimpleName());
// => Double.parseDouble("1.2.3") -> NumberFormatException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> multiple points
}
```
<!-- /doctest -->

**输入包含空白**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionBasics.java#parse-int-whitespace -->
```java
try {
    Integer.parseInt(" 42 ");
} catch (NumberFormatException e) {
    System.out.println("带空白的输入 -> " + e.getClass().getSimpleName());
// => 带空白的输入 -> NumberFormatException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> For input string: " 42 "
}
```
<!-- /doctest -->

**按父类 `IllegalArgumentException` 捕获**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionBasics.java#catch-as-illegal-argument-exception -->
```java
try {
    Integer.valueOf("12x");
} catch (IllegalArgumentException e) {
    System.out.println("按 IllegalArgumentException 捕获 -> " + e.getClass().getName());
// => 按 IllegalArgumentException 捕获 -> java.lang.NumberFormatException
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
}
```
<!-- /doctest -->

**显式构造并抛出**

<!-- doctest java/lang/NumberFormatException/NumberFormatExceptionBasics.java#explicit-throw -->
```java
try {
    throw new NumberFormatException("无法解析 {\"id\":\"x\"}");
} catch (IllegalArgumentException e) {
    System.out.println("显式抛出并捕获 -> " + e.getClass().getName() + ": " + e.getMessage());
// => 显式抛出并捕获 -> java.lang.NumberFormatException: 无法解析 {"id":"x"}
}
```
<!-- /doctest -->

{{Members java.lang.NumberFormatException}}

## 版本兼容性

{{Compat java.lang.NumberFormatException}}

{{MemberCompat java.lang.NumberFormatException}}

## 参见

- [`NumberFormatException` 构造器](./constructors/index.md) —— 两个构造器的用法与参数
- [`IllegalArgumentException`](../IllegalArgumentException/index.md) —— 直接父类
- [`RuntimeException`](../RuntimeException/index.md) —— 非受检异常的父类
- {{Jref java.lang.Integer#parseInt-String}} —— 把字符串解析为 `int`
- {{Jref java.lang.Long#parseLong-String}} —— 把字符串解析为 `long`
- {{Jref java.lang.Double#parseDouble}} —— 把字符串解析为 `double`
- [`java.lang`](../index.md) —— 本包全部类型
