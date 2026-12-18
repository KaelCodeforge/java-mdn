---
title: equals()
compat: java.lang.Character#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`Character` 的 **`equals`** 方法按内容比较两个对象：当且仅当参数不是 `null`、是 `Character` 对象，且表示与当前对象相同的 `char` 值时返回 `true`。

`equals` 只比较所包装的 16 位 `char` 值，与对象身份无关：两次 `Character.valueOf('A')` 得到的结果相等。它与 `hashCode()` 一致：相等的对象哈希码也相同。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要比较的对象。可以是任意类型的引用，包括 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：参数是 `Character` 且 `charValue()` 与当前对象相等时返回 `true`；参数为 `null`、不是 `Character`（例如 `String`），或表示不同的 `char` 值时返回 `false`。不抛异常。

## 示例

<!-- doctest java/lang/Character/CharacterJob003Classification.java#equals-basic -->
```java
Character a1 = Character.valueOf('A');
Character a2 = Character.valueOf('A');
System.out.println("valueOf('A').equals(valueOf('A')) -> " + a1.equals(a2));
// => valueOf('A').equals(valueOf('A')) -> true
System.out.println("valueOf('A').equals(valueOf('a')) -> " + a1.equals(Character.valueOf('a')));
// => valueOf('A').equals(valueOf('a')) -> false
System.out.println("valueOf('中').equals(valueOf('中')) -> "
        + Character.valueOf('中').equals(Character.valueOf('中')));
// => valueOf('中').equals(valueOf('中')) -> true
System.out.println("equals(\"A\")（类型不同）          -> " + a1.equals("A"));
// => equals("A")（类型不同）          -> false
System.out.println("equals(null)                      -> " + a1.equals(null));
// => equals(null)                      -> false
System.out.println("自反：a1.equals(a1)               -> " + a1.equals(a1));
// => 自反：a1.equals(a1)               -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#equals}}

## 参见

- {{Jref java.lang.Character#hashCode}} —— 与 `equals` 配套的哈希码
- {{Jref java.lang.Character#compareTo}} —— 数值比较
- {{Jref java.lang.Character#charValue}} —— 被比较的 `char` 值
- [`Character`](../index.md) —— 这个类型的全部成员
