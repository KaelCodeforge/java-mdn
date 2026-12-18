---
title: SuppressWarnings
compat: java.lang.SuppressWarnings
---

# SuppressWarnings

**`@SuppressWarnings`** 指示编译器抑制被标注元素（以及被标注元素内部包含的所有程序元素）中指定名称的编译告警。

```java
public @interface SuppressWarnings extends java.lang.annotation.Annotation
```

## 描述

javadoc 对它的语义分几层说明。

**作用范围与叠加规则。** 注解中列出的告警会在被标注元素内部被抑制，包含在该元素里的所有程序元素也一并生效。一个元素上被抑制的告警集合，是它所有外层包含元素所抑制告警的**超集**。例如：在一个类上抑制告警 A、在它的某个方法上抑制告警 B，那么在这个方法里 A 和 B 都会被抑制。

**尽量标在最内层。** javadoc 明确给出风格建议：程序员应当把这个注解用在**生效的最深层元素**上。如果只想在某个方法里抑制一条告警，就标注那个方法，而不是标注整个类。标注范围越大，越容易顺带掩盖掉新出现、本应处理的告警。

**告警名称由 `value()` 给出。** `value()` 返回 `String[]`，列出要抑制的告警名称：

- 名称允许重复，第二次及之后出现的同名项会被忽略；
- 出现编译器不认识的告警名称**不是错误**：编译器必须忽略自己不认识的名称；不过如果注解里含有不认识的名称，编译器也可以给出告警；
- 字符串 `"unchecked"` 用于抑制未检查告警（例如未经检查的强制转换、原始类型的使用）。各编译器厂商会各自文档化额外支持的名称。

**只在编译期生效。** 该注解带有 `@Retention(RetentionPolicy.SOURCE)`，不会被保留到运行期，因此不能通过反射从类或方法上读到它；它的目标元素类型是 `TYPE`、`FIELD`、`METHOD`、`PARAMETER`、`CONSTRUCTOR` 和 `LOCAL_VARIABLE`。

**使用原则。** 它只应处理“确实安全但编译器看不出来”或“有意为之”的告警；不要用它把一整个类或包的大范围告警一律压掉。能修正的问题（例如补上泛型参数、去掉多余的转换）应优先修正，只对确知无害的个别位置做精确抑制。

## 示例

**在方法上抑制 `unchecked` 告警**

<!-- doctest java/lang/SuppressWarnings/SuppressWarningsBasics.java#suppress-on-method -->
```java
List<String> names = rawList();
System.out.println("返回值 -> " + names);
// => 返回值 -> [alpha, beta]
System.out.println("元素类型 -> " + names.get(0).getClass().getName());
// => 元素类型 -> java.lang.String
```
<!-- /doctest -->

**仅在源码保留：运行期读不到注解**

<!-- doctest java/lang/SuppressWarnings/SuppressWarningsBasics.java#source-retention -->
```java
Retention retention = SuppressWarnings.class.getAnnotation(Retention.class);
System.out.println("Retention -> " + retention.value());
// => Retention -> SOURCE
Method method = SuppressWarningsBasics.class.getDeclaredMethod("rawList");
System.out.println("运行时读到注解 -> " + method.getAnnotation(SuppressWarnings.class));
// => 运行时读到注解 -> null
```
<!-- /doctest -->

**可标注的元素类型**

<!-- doctest java/lang/SuppressWarnings/SuppressWarningsBasics.java#targets -->
```java
Target target = SuppressWarnings.class.getAnnotation(Target.class);
System.out.println("可用元素 -> " + Arrays.toString(target.value()));
// => 可用元素 -> [TYPE, FIELD, METHOD, PARAMETER, CONSTRUCTOR, LOCAL_VARIABLE]
```
<!-- /doctest -->

**重复名称与未识别的名称**

<!-- doctest java/lang/SuppressWarnings/SuppressWarningsBasics.java#duplicate-names -->
```java
System.out.println("重复告警名 -> " + duplicateNames());
// => 重复告警名 -> 重复名称被忽略
System.out.println("未识别的告警名 -> " + unknownName());
// => 未识别的告警名 -> 未识别的名称被忽略
```
<!-- /doctest -->

{{Members java.lang.SuppressWarnings}}

## 版本兼容性

{{Compat java.lang.SuppressWarnings}}

{{MemberCompat java.lang.SuppressWarnings}}

## 参见

- [`value()`](value/) —— 要抑制的告警名称数组
- [`java.lang`](../index.md) —— 本包全部类型
- [`Deprecated`](../Deprecated/index.md) —— 标记弃用，与抑制告警配合使用
- [`SafeVarargs`](../SafeVarargs/index.md) —— 声明可变参数方法不会造成堆污染
