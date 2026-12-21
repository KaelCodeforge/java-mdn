---
title: NullPointerException
compat: java.lang.NullPointerException
---

# NullPointerException

**`NullPointerException`** 在应用程序于「必须有对象」的地方使用了 `null` 时抛出，是最常见的非受检异常之一。

```java
public class NullPointerException extends RuntimeException
```

## 描述

当应用程序在需要对象的地方使用了 `null` 时，抛出 `NullPointerException`。javadoc 明确列出的情形包括：

- 调用 `null` 对象的实例方法；
- 访问或修改 `null` 对象的字段；
- 把 `null` 当作数组来取它的长度；
- 把 `null` 当作数组来访问或修改它的槽位（数组元素）；
- 把 `null` 当作 `Throwable` 值抛出（`throw null;`）。

除了 javadoc 列出的这些直接情形，自动拆箱也会触发它：把值为 `null` 的包装类对象（如 `Integer`）赋给基本类型变量、或参与需要基本类型的运算时，拆箱会读取其成员，等价于在 `null` 上调用方法。增强 `for` 循环遍历的数组或 `Iterable` 为 `null`、`switch` 的字符串为 `null` 时同样会抛出它。

javadoc 还要求：**应用程序应当抛出此类的实例，以表明对 `null` 对象的其它非法使用。** 也就是说，当你自己的方法收到不该为 `null` 的参数或发现内部状态不该为 `null` 时，应当主动抛出带说明消息的 `NullPointerException`，而不是等到后续某个操作意外触发。

另外，javadoc 特别说明：**`NullPointerException` 对象可以由虚拟机构造，效果如同抑制被禁用、且（或）栈轨迹不可写。** 因此，由虚拟机在运行期抛出的实例，不应假设它的栈轨迹一定可写、`addSuppressed` 一定可用，也不要依赖它的消息文本（由虚拟机抛出的实例消息可能为空，或因运行时不同而带有补充说明）。

**它是非受检异常。** `NullPointerException` 继承自 `RuntimeException`，不需要在方法签名里声明 `throws`。它表示的是编程错误（某个引用本不该为空），而不是可以恢复的业务条件。

**怎么写、怎么避免：**

- 在方法入口对必须非空的参数做检查，并用 `Objects.requireNonNull` 尽早失败：

```java
public void setName(String name) {
    this.name = Objects.requireNonNull(name, "name 不能为空");
}
```

- 返回集合或数组的方法，在「没有内容」时返回空集合或空数组，而不是 `null`。
- 对可能为 `null` 的返回值，先判断再使用，或把「可能不存在」表达为返回类型的一部分。
- 局部变量在声明时就确认它已经指向一个真实对象。

`Objects.requireNonNull` 的各重载见 [`Objects.requireNonNull`](../../util/Objects/requireNonNull/index.md)。

**与相邻类型的区别。** 数组下标越界抛的是 `IndexOutOfBoundsException`（数组为 `ArrayIndexOutOfBoundsException`），而不是 `NullPointerException`；数组引用本身为 `null` 时还没有机会做下标检查，抛出的才是 `NullPointerException`。

**构造对象。** 它有两个构造器：无参构造器和 `NullPointerException(String)`，详见 [`NullPointerException(...)`](constructors/)。

## 示例

**调用 `null` 对象的实例方法**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionBasics.java#call-method-on-null -->
```java
String text = null;
try {
    text.length();
} catch (NullPointerException e) {
    System.out.println("调用 null 的实例方法 -> " + e.getClass().getName());
// => 调用 null 的实例方法 -> java.lang.NullPointerException
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
}
```
<!-- /doctest -->

**访问 `null` 对象的字段**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionBasics.java#access-field-on-null -->
```java
Point point = null;
try {
    int x = point.x;
    System.out.println(x);
// => 访问 null 对象的字段 -> NullPointerException
} catch (NullPointerException e) {
    System.out.println("访问 null 对象的字段 -> " + e.getClass().getSimpleName());
}
```
<!-- /doctest -->

**取 `null` 数组的长度**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionBasics.java#array-length-on-null -->
```java
int[] numbers = null;
try {
    int size = numbers.length;
    System.out.println(size);
// => 取 null 数组的长度 -> NullPointerException
} catch (NullPointerException e) {
    System.out.println("取 null 数组的长度 -> " + e.getClass().getSimpleName());
}
```
<!-- /doctest -->

**读写 `null` 数组的元素**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionBasics.java#array-slot-on-null -->
```java
try {
    numbers[0] = 1;
} catch (NullPointerException e) {
    System.out.println("读写 null 数组的元素 -> " + e.getClass().getSimpleName());
// => 读写 null 数组的元素 -> NullPointerException
}
```
<!-- /doctest -->

**抛出 `null`**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionBasics.java#throw-null -->
```java
try {
    throw null;
} catch (NullPointerException e) {
    System.out.println("throw null -> " + e.getClass().getName());
// => throw null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

**自动拆箱 `null`**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionBasics.java#unboxing-null -->
```java
Integer boxed = null;
try {
    int value = boxed;
    System.out.println(value);
// => 自动拆箱 null -> NullPointerException
} catch (NullPointerException e) {
    System.out.println("自动拆箱 null -> " + e.getClass().getSimpleName());
}
```
<!-- /doctest -->

**显式抛出带消息的实例**

<!-- doctest java/lang/NullPointerException/NullPointerExceptionBasics.java#explicit-throw -->
```java
try {
    throw new NullPointerException("参数 name 不能为空");
} catch (RuntimeException e) {
    System.out.println("显式抛出并捕获 -> " + e.getClass().getName() + ": " + e.getMessage());
// => 显式抛出并捕获 -> java.lang.NullPointerException: 参数 name 不能为空
}
```
<!-- /doctest -->

{{Members java.lang.NullPointerException}}

## 版本兼容性

{{Compat java.lang.NullPointerException}}

{{MemberCompat java.lang.NullPointerException}}

## 参见

- [`NullPointerException` 构造器](./constructors/index.md) —— 两个构造器的用法与参数
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- [`ArrayIndexOutOfBoundsException`](../ArrayIndexOutOfBoundsException/index.md) —— 数组下标越界时抛出
- [`Objects.requireNonNull`](../../util/Objects/requireNonNull/index.md) —— 参数非空检查的推荐工具
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- [`java.lang`](../index.md) —— 本包全部类型
