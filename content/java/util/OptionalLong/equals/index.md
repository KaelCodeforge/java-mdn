---
title: equals()
compat: java.util.OptionalLong#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`OptionalLong` 的 **`equals`** 判断另一个对象是否与当前实例「相等」。满足以下全部条件才算相等：

- 另一个对象也是 `OptionalLong`；
- 两个实例都没有值；或者
- 两个实例都有值，且两个 `long` 用 `==` 比较相等。

因为 `OptionalLong` 是基于值的类，判断两个实例内容是否相同应当用它，而不是引用比较 `==`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要比较是否相等的对象，可以是任意类型；不是 <code>OptionalLong</code> 时结果为 <code>false</code>，传 <code>null</code> 也返回 <code>false</code>。</dd>
</dl>

## 返回值

相等返回 `true`，否则返回 `false`。两个空实例相等，有值实例与空实例永远不相等，持有不同 `long` 值的两个实例也不相等。

## 示例

**空值、相同值、不同值与其他类型**

<!-- doctest java/util/OptionalLong/OptionalLongOps.java#equals -->
```java
OptionalLong eqAbsent1 = OptionalLong.empty();
OptionalLong eqAbsent2 = OptionalLong.empty();
System.out.println("两个空值: " + eqAbsent1.equals(eqAbsent2));
// => 两个空值: true
OptionalLong eqPresent1 = OptionalLong.of(1L);
OptionalLong eqPresent2 = OptionalLong.of(1L);
System.out.println("相同值: " + eqPresent1.equals(eqPresent2));
// => 相同值: true
System.out.println("不同值: " + eqPresent1.equals(OptionalLong.of(2L)));
// => 不同值: false
System.out.println("有值与空值: " + eqPresent1.equals(eqAbsent1));
// => 有值与空值: false
System.out.println("与其他类型: " + eqPresent1.equals(Long.valueOf(1L)));
// => 与其他类型: false
System.out.println("与 null: " + eqPresent1.equals(null));
// => 与 null: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalLong#equals}}

## 参见

- {{Jref java.util.OptionalLong#hashCode}} —— 与 `equals` 配套的哈希约定
- {{Jref java.util.OptionalLong#isPresent}} —— 判断有没有值
- {{Jref java.util.OptionalLong#toString}} —— 调试用的字符串表示
- [`OptionalLong`](../index.md) —— 这个类型的全部成员
