---
title: isEqual()
compat: java.util.function.Predicate#isEqual
---

# isEqual()

`Predicate` 的静态方法 `isEqual` 返回一个谓词：判断传给它的参数是否与指定的目标对象**相等**，判等口径是 `Objects.equals(Object, Object)`。

```java
public static Predicate<T> isEqual(Object targetRef)
```

目标对象可以是 `null`：此时得到的谓词只对 `null` 参数返回 `true`，不会因为目标为 `null` 而在判等时抛 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>targetRef</code></dt>
<dd>用来做相等比较的目标对象引用，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回一个新的谓词 `Predicate<T>`。对参数 `t` 调用 `test(t)` 时：`targetRef` 为 `null` 则判断 `t == null`，否则返回 `targetRef.equals(t)` 的结果；两种情况都与 `Objects.equals(targetRef, t)` 的语义一致。返回类型参数 `T` 由调用处的目标类型推断。

## 示例

**与普通对象判等**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#isEqual-basic -->
```java
Predicate<String> isAbc = Predicate.isEqual("abc");
System.out.println("isAbc.test(\"abc\"): " + isAbc.test("abc"));
// => isAbc.test("abc"): true
System.out.println("isAbc.test(\"abd\"): " + isAbc.test("abd"));
// => isAbc.test("abd"): false
System.out.println("按 equals 比较，内容相同的新对象也为 true: " + isAbc.test(new String("abc")));
// => 按 equals 比较，内容相同的新对象也为 true: true
Predicate<Integer> isTen = Predicate.isEqual(Integer.valueOf(10));
System.out.println("isTen.test(10): " + isTen.test(10));
// => isTen.test(10): true
System.out.println("isTen.test(11): " + isTen.test(11));
// => isTen.test(11): false
```
<!-- /doctest -->

**目标为 null 时也安全**

<!-- doctest java/util/function/Predicate/PredicateBasics.java#isEqual-null -->
```java
Predicate<String> isEqualNull = Predicate.isEqual(null);
System.out.println("目标为 null 时 test(null): " + isEqualNull.test(null));
// => 目标为 null 时 test(null): true
System.out.println("目标为 null 时 test(\"x\"): " + isEqualNull.test("x"));
// => 目标为 null 时 test("x"): false
Predicate<String> isAbcForNull = Predicate.isEqual("abc");
System.out.println("目标非 null 时 test(null) 不抛异常: " + isAbcForNull.test(null));
// => 目标非 null 时 test(null) 不抛异常: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.function.Predicate#isEqual}}

## 参见

- {{Jref java.util.function.Predicate#test}} —— 谓词的求值方法
- {{Jref java.util.function.Predicate#negate}} —— 取反
- {{Jref java.util.Objects#equals}} —— `isEqual` 采用的判等口径
- [`Predicate`](../index.md) —— 这个类型的全部成员
