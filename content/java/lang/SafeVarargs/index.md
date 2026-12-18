---
title: SafeVarargs
compat: java.lang.SafeVarargs
---

# SafeVarargs

**`@SafeVarargs`** 是程序员做出的断言：被标注的方法或构造器的方法体不会对其可变参数做可能不安全的操作。应用它之后，编译器会抑制关于不可具体化（non-reifiable）可变参数类型的未检查告警，以及调用点上关于参数化数组创建的未检查告警。

```java
public @interface SafeVarargs extends java.lang.annotation.Annotation
```

## 描述

`@SafeVarargs` 是一个程序员断言：被标注的方法或构造器的方法体不会对其可变参数（varargs）参数执行可能不安全的操作。给方法或构造器加上这个注解后，编译器会抑制两类未检查告警：

- 可变参数类型是不可具体化（non-reifiable）类型时产生的未检查告警；
- 调用点上创建参数化数组（parameterized array）时产生的未检查告警。

**额外的使用限制。** 除了 `@Target` 元注解施加的限制外，编译器还必须对这个注解实现额外的使用限制。如果一个方法或构造器声明被 `@SafeVarargs` 标注，并且满足以下任一条件，就会产生编译错误：

- 声明是固定参数个数（fixed arity）的方法或构造器；
- 声明是可变参数方法，但它既不是 `static` 也不是 `final`（也不是 `private`）。

也就是说，`@SafeVarargs` 只能标注 `static` 方法、`final` 实例方法、构造器，以及 `private` 实例方法。

**编译器被鼓励发出告警的情形。** 当这个注解用在不满足以下安全条件的方法或构造器上时，编译器被鼓励发出警告：

- 可变参数的元素类型是可具体化（reifiable）类型，包括基本类型、`Object` 和 `String`。对于可具体化的元素类型，这个注解本来要抑制的未检查告警根本不会出现，标注它没有意义。
- 方法或构造器的方法体执行了可能不安全的操作，例如对可变参数数组的某个元素赋值，而这种赋值会产生未检查告警。**有些不安全操作不会触发未检查告警**：下面的别名（aliasing）写法就编译无误，但会在运行期导致 `ClassCastException`：

```java
@SafeVarargs // 实际上并不安全！
static void m(List<String>... stringLists) {
    Object[] array = stringLists;
    List<Integer> tmpList = Arrays.asList(42);
    array[0] = tmpList;               // 语义上非法，但编译不报警告
    String s = stringLists[0].get(0); // 运行期抛出 ClassCastException！
}
```

平台未来的版本可能会把这类不安全操作规定为编译错误。

**元注解。** 该注解带 `@Documented`、`@Retention(RetentionPolicy.RUNTIME)` 和 `@Target({ElementType.CONSTRUCTOR, ElementType.METHOD})`，可以标注构造器和方法，并且会保留到运行期。

## 示例

**安全地转发泛型可变参数**

<!-- doctest java/lang/SafeVarargs/SafeVarargsJob113.java#safe-varargs-factory -->
```java
List<String> list = listOf("a", "b", "c");
System.out.println("listOf -> " + list);
// => listOf -> [a, b, c]
System.out.println("元素类型 -> " + list.get(0).getClass().getName());
// => 元素类型 -> java.lang.String
List<Integer> empty = listOf();
System.out.println("listOf() -> " + empty);
// => listOf() -> []
```
<!-- /doctest -->

**`final` 实例方法也能标注**

<!-- doctest java/lang/SafeVarargs/SafeVarargsJob113.java#safe-final-method -->
```java
Joiner joiner = new Joiner();
System.out.println("join -> " + joiner.join("x", "y", "z"));
// => join -> xyz
```
<!-- /doctest -->

**元注解与运行期读取**

<!-- doctest java/lang/SafeVarargs/SafeVarargsJob113.java#meta-annotations -->
```java
Retention retention = SafeVarargs.class.getAnnotation(Retention.class);
Target target = SafeVarargs.class.getAnnotation(Target.class);
System.out.println("Retention -> " + retention.value());
// => Retention -> RUNTIME
System.out.println("Target -> " + Arrays.toString(target.value()));
// => Target -> [CONSTRUCTOR, METHOD]
Method method = SafeVarargsJob113.class.getDeclaredMethod("listOf", Object[].class);
System.out.println("运行期读到 @SafeVarargs -> " + method.isAnnotationPresent(SafeVarargs.class));
// => 运行期读到 @SafeVarargs -> true
```
<!-- /doctest -->

**断言错误时仍然会在运行期失败**

<!-- doctest java/lang/SafeVarargs/SafeVarargsJob113.java#unsafe-body -->
```java
try {
    unsafe(new ArrayList<String>(), new ArrayList<String>());
} catch (ClassCastException e) {
    System.out.println("运行时捕获 -> " + e.getClass().getSimpleName());
// => 运行时捕获 -> ClassCastException
}
```
<!-- /doctest -->

{{Members java.lang.SafeVarargs}}

## 版本兼容性

{{Compat java.lang.SafeVarargs}}

{{MemberCompat java.lang.SafeVarargs}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`SuppressWarnings`](../SuppressWarnings/index.md) —— 抑制指定编译告警的注解
- [`Deprecated`](../Deprecated/index.md) —— 标记程序元素已弃用的注解
