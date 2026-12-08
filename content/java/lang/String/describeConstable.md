---
title: String.describeConstable()
compat: java.lang.String#describeConstable
---

# String.describeConstable()

`String` 的 **`describeConstable()`** 返回一个装着本字符串的 `Optional<String>`。字符串本来就是可以被加载的常量，所以它的"常量描述"就是它自己。

## 语法

```java
public Optional<String> describeConstable()
```

### 返回值

`Optional` 里的值就是接收者本身：`isPresent()` 恒为 `true`，`get()` 拿到的和原字符串是同一个对象引用。不会返回空 `Optional`，也不抛异常。

## 描述

Java 12 起才有这个方法，Java 8 里没有它。

它是 `Constable` / `ConstantDesc` 这套常量 API 的一半：`describeConstable()` 回答"这个值能不能用常量描述、描述是什么"，{{Jref java.lang.String#resolveConstantDesc}} 回答"把描述解析成实际值"。`String` 在字节码里对应 `CONSTANT_String`，是天然的可加载常量，所以描述符不需要包装、也不需要查找，直接就是 `this`。

普通业务代码几乎用不到它。会碰到它的场景基本只有三类：写字节码生成/修改工具、处理 `invokedynamic` 与动态常量（condy）、自己实现 `Constable`。日常的字符串拼接、比较、拆分完全不需要。

顺带一提：本方法返回 `Optional` 而不是直接返回 `String`，是为了让"不可描述成常量"的类型（比如任意对象）能合法地返回 `Optional.empty()`，`String` 只是永远走有值那一支。

## 示例

### 返回的 Optional 里就是自己

<!-- doctest java/lang/String/NewTextApi.java#describeConstable-basic -->
```java
String literal = "abc";
System.out.println("describeConstable() -> " + literal.describeConstable());
// => describeConstable() -> Optional[abc]
System.out.println("isPresent()         -> " + literal.describeConstable().isPresent());
// => isPresent()         -> true
System.out.println("里面就是同一个对象  -> " + (literal.describeConstable().get() == literal));
// => 里面就是同一个对象  -> true
System.out.println("空串也一样          -> " + "".describeConstable());
// => 空串也一样          -> Optional[]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#describeConstable}}

## 参见

- {{Jref java.lang.String#resolveConstantDesc}} —— 反方向：把描述解析成值
- {{Jref java.lang.String#intern}} —— 字符串池，跟"常量"沾边的另一个机制
- {{Jref java.lang.String#toString}} —— 拿回自身，日常真正会用到的那个
