---
title: String.toString()
compat: java.lang.String#toString
---

# String.toString()

`String` 的 **`toString()`** 方法直接返回这个字符串对象本身，不做任何转换或复制。

## 语法

```java
public String toString()
```

### 返回值

永远返回 `this`，所以 `s.toString() == s` 为 `true`。无参数，不抛异常。

## 描述

`Object.toString()` 默认返回"类名@哈希"，`String` 覆写它只是为了符合"字符串的字符串表示就是自己"这个直觉。方法体就一句 `return this;`，因此没有拷贝开销。

由此可以推出几条实践上的结论：

- **不用为了"变成字符串"再调一次**。`s` 本身已经是 `String`，`s.toString()` 是冗余的，只会让代码更长。
- **传给需要 `Object` 或 `CharSequence` 的 API 是零成本的**。`System.out.println(s)`、`log.info(s)`、`StringBuilder.append(s)` 内部都会调到它，但拿到的就是同一个对象，不产生副本。
- **`null` 上调用会抛 `NullPointerException`**。想要 `null` 安全的转换用 {{Jref java.lang.String#valueOf-Object}}，它对 `null` 返回字符串 `"null"`。
- **覆写 `equals` 的类通常也覆写 `toString`**，`String` 是最简单的示范：内容一样，`toString` 的结果就一样，两个不同实例的 `toString()` 返回值 `equals` 为 `true`（但 `==` 为 `false`，因为各自返回自己的 `this`）。

## 示例

### 返回的就是 this

<!-- doctest java/lang/String/CharAccess.java#toString-identity -->
```java
String t = "hi";
String u = new String("hi");
System.out.println("t.toString() == t -> " + (t.toString() == t));
// => t.toString() == t -> true
System.out.println("u.toString() == u -> " + (u.toString() == u));
// => u.toString() == u -> true
System.out.println("t.toString() == u -> " + (t.toString() == u) + "（内容相同，不是同一个对象）");
// => t.toString() == u -> false（内容相同，不是同一个对象）
System.out.println("t.toString().equals(u) -> " + t.toString().equals(u));
// => t.toString().equals(u) -> true
```
<!-- /doctest -->

### 通过 Object 引用调用也一样

<!-- doctest java/lang/String/CharAccess.java#toString-usage -->
```java
String v = "hello";
Object asObject = v;
System.out.println("asObject.toString() == v -> " + (asObject.toString() == v));
// => asObject.toString() == v -> true
System.out.println("asObject.toString()      -> " + asObject.toString());
// => asObject.toString()      -> hello
System.out.println("v.toString().length()    -> " + v.toString().length());
// => v.toString().length()    -> 5
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#toString}}

## 参见

- {{Jref java.lang.String#valueOf-Object}} —— `null` 安全的转换，返回 `"null"`
- {{Jref java.lang.String#concat}} —— 拼接返回新字符串，和 `toString` 的"返回自身"形成对比
- {{Jref java.lang.String#equals}} —— 内容比较，别和引用比较混用
