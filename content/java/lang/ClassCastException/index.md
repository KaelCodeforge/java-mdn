---
title: ClassCastException
compat: java.lang.ClassCastException
---

# ClassCastException

**`ClassCastException`** 在代码试图把一个对象强制转换为它实际并不是其实例的子类时抛出，是非受检异常。

```java
public class ClassCastException extends RuntimeException
```

## 描述

javadoc 的原话是：当代码尝试把对象强转为它并非其实例的子类时抛出。它给出的例子非常直接：

```java
Object x = new Integer(0);
System.out.println((String) x);   // 抛出 ClassCastException
```

运行时对象是 `Integer`，而代码要求它是 `String`，两者没有继承关系，强制转换在运行期检查失败，于是抛出 `ClassCastException`。编译期只能看到 `x` 的静态类型是 `Object`，而 `Object` 转 `String` 的转换在语法上是合法的，所以编译器放行，错误留到了运行期。

**哪些地方会冒出它。** 显式的 `(Type)` 强转是最直观的一处，但更多时候是编译器替我们插入的隐式转换：

| 场景 | 说明 |
|---|---|
| 显式强转 | `(String) obj`，而 `obj` 实际不是 `String` |
| 泛型擦除后的返回值 | 把 `List<Object>` 里的 `Integer` 取出来赋给 `String`，或者从原始类型 `List` 中取出元素后强转 |
| 泛型集合的读写 | 把混入的错误类型元素放进声明了具体类型的集合，读取时才暴露 |
| 数组元素赋值 | 把一个不兼容的对象放进具体类型的数组，抛出的其实是 `ArrayStoreException`（它是 `ClassCastException` 的子类） |

泛型只存在于编译期，运行期擦除为 `Object` 后，编译器会在取值处插入一次到目标类型的转换；如果集合里装的不是那个类型，错误就在那一刻以 `ClassCastException` 的形式出现。这也是为什么“同一个 List 里什么都能放”的原始类型代码容易在这里翻车。

**它是非受检异常。** `ClassCastException` 继承自 `RuntimeException`，不需要在方法签名里声明 `throws`，通常也不应该靠捕获它来写业务逻辑，因为强转失败说明类型假设本身就错了。

**怎么避免。** 用 `instanceof` 在转换前确认实际类型；或者用泛型把类型约束在编译期。字符串转数字这类“看起来像强转”的需求不要用 `(Integer) "123"`，那不是强转而是解析，应该用 `Integer.parseInt`。

**构造对象。** 它有两个构造器：无参构造器和 `ClassCastException(String)`，详见 [`ClassCastException(...)`](constructors/)。

## 示例

**强转失败**

<!-- doctest java/lang/ClassCastException/ClassCastExceptionBasics.java#cast-failure -->
```java
Object x = new Integer(0);
try {
    String s = (String) x;
    System.out.println(s);
// => (String) new Integer(0) -> java.lang.ClassCastException
} catch (ClassCastException e) {
    System.out.println("(String) new Integer(0) -> " + e.getClass().getName());
// => 是 RuntimeException -> true
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
}
```
<!-- /doctest -->

**泛型擦除后的隐式转换**

<!-- doctest java/lang/ClassCastException/ClassCastExceptionBasics.java#generics-erasure -->
```java
List<Object> values = new ArrayList<Object>();
values.add(new Integer(7));
Object first = values.get(0);
try {
    String text = (String) first;
    System.out.println(text);
// => Integer 强转 String -> ClassCastException
} catch (ClassCastException e) {
    System.out.println("Integer 强转 String -> " + e.getClass().getSimpleName());
// => instanceof 可提前判断 -> false
    System.out.println("instanceof 可提前判断 -> " + (first instanceof String));
}
```
<!-- /doctest -->

**null 强转不会抛异常**

<!-- doctest java/lang/ClassCastException/ClassCastExceptionBasics.java#null-cast-ok -->
```java
Object nothing = null;
String text = (String) nothing;
System.out.println("null 强转不抛异常 -> " + text);
// => null 强转不抛异常 -> null
```
<!-- /doctest -->

**作为非受检异常抛出并捕获**

<!-- doctest java/lang/ClassCastException/ClassCastExceptionBasics.java#catch-as-runtime-exception -->
```java
try {
    throw new ClassCastException("手工构造");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getMessage());
// => 按 RuntimeException 捕获 -> 手工构造
}
```
<!-- /doctest -->

{{Members java.lang.ClassCastException}}

## 版本兼容性

{{Compat java.lang.ClassCastException}}

{{MemberCompat java.lang.ClassCastException}}

## 参见

- [`ClassCastException(...)`](constructors/) —— 两个构造器的用法与参数
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类，非受检异常
- [`ArrayStoreException`](../ArrayStoreException/index.md) —— 数组元素类型不兼容，`ClassCastException` 的子类
- [`Class`](../Class/index.md) —— 运行期类型信息与 `cast` 方法
- [`java.lang`](../index.md) —— 本包全部类型
