---
title: asSubclass()
compat: java.lang.Class#asSubclass
---

# asSubclass()

```java
public Class<? extends U> asSubclass(Class<U> type)
```

## 描述

`Class` 的 **`asSubclass(Class<U>)`** 方法把当前 `Class` 对象“收窄”为指定类 `type` 所代表类的子类。它先检查转换是否合法，不合法就抛出 `ClassCastException`；转换成功时总是返回当前这个 `Class` 对象本身的引用。

当客户端需要把一个 `Class` 对象传给只接受某类及其子类的 API 时，这个方法很有用。直接强转会产生编译期未检查警告，因为泛型在运行期被擦除、编译器无法检查转换的正确性；`asSubclass` 把这项检查挪到运行期并给出清晰的失败异常。

## 参数

<dl class="api-list">
<dt><code>type</code></dt>
<dd>要转换到的目标类型的 <code>Class</code> 对象。</dd>
</dl>

## 返回值

返回当前的 `Class` 对象本身，静态类型表达为 `Class<? extends U>`；成功时返回值与调用者满足 `==`。这里的“子类”包含类自身，所以 `Foo.class.asSubclass(Foo.class)` 也是合法的。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前 `Class` 对象代表的类不是 `type` 所代表类的子类（包含类自身时合法） | `ClassCastException` |

## 示例

**合法收窄：返回同一个 Class 对象**

<!-- doctest java/lang/Class/ClassJob009Types.java#asSubclass-ok -->
```java
Class<?> animalClass = Dog.class;
Class<? extends Animal> narrowed = animalClass.asSubclass(Animal.class);
System.out.println("narrowed.getName() -> " + narrowed.getName());
// => narrowed.getName() -> ClassJob009Types$Dog
System.out.println("成功后返回同一个 Class 对象 -> " + (narrowed == animalClass));
// => 成功后返回同一个 Class 对象 -> true
Class<? extends Dog> itself = Dog.class.asSubclass(Dog.class);
System.out.println("类本身也算自己的子类型 -> " + (itself == Dog.class));
// => 类本身也算自己的子类型 -> true
```
<!-- /doctest -->

**不是子类时抛 ClassCastException**

<!-- doctest java/lang/Class/ClassJob009Types.java#asSubclass-fail -->
```java
try {
    Animal.class.asSubclass(Dog.class);
} catch (ClassCastException ex) {
    System.out.println("Animal.class.asSubclass(Dog.class) -> " + ex.getClass().getName());
// => Animal.class.asSubclass(Dog.class) -> java.lang.ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Class#asSubclass}}

## 参见

- {{Jref java.lang.Class#cast}} —— 对对象实例做带检查的类型转换
- {{Jref java.lang.Class#isAssignableFrom}} —— 只判断类型关系，不抛异常
- [`Class`](../index.md) —— 这个类型的全部成员
