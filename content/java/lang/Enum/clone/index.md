---
title: clone()
compat: java.lang.Enum#clone
---

# clone()

```java
protected final Object clone()
```

## 描述

`Enum` 的 `clone` 总是抛出 `CloneNotSupportedException`，保证枚举常量永远不会被克隆，从而维持每个常量作为单例的身份。

枚举常量是单例：同一个常量在任意地方拿到的都是同一个对象，`equals` 也就是引用比较 `==`。如果允许克隆，就会冒出第二个「相等却不是同一个」的实例，单例身份随之失效，所以 `Enum` 把 `clone` 定成 `final` 并直接抛异常，既不能被调用，也不能被子类重写。

## 返回值

没有正常返回值。javadoc 对返回值的描述是「永不返回」：每次调用都会抛出 `CloneNotSupportedException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 任何一次调用 | `CloneNotSupportedException` |

## 示例

<!-- doctest java/lang/Enum/EnumJob068.java#clone-unavailable -->
```java
Method cloneMethod = Enum.class.getDeclaredMethod("clone");
System.out.println("clone 修饰符 -> " + Modifier.toString(cloneMethod.getModifiers()));
// => clone 修饰符 -> protected final
cloneMethod.setAccessible(true);
try {
    cloneMethod.invoke(Color.RED);
} catch (InvocationTargetException e) {
    System.out.println("反射调用 clone 抛出 -> " + e.getCause().getClass().getName());
// => 反射调用 clone 抛出 -> java.lang.CloneNotSupportedException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Enum#clone}}

## 参见

- {{Jref java.lang.Enum#equals}} —— 枚举常量按引用身份判等
- {{Jref java.lang.Enum#hashCode}} —— 与身份判等配套的哈希码
- [`Enum`](../index.md) —— 这个类型的全部成员
