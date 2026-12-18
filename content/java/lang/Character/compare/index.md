---
title: compare()
compat: java.lang.Character#compare
---

# compare()

```java
public static int compare(char character, char otherCharacter)
```

## 描述

`Character` 的 **`compare`** 方法按数值比较两个 `char`：返回值与 `Character.valueOf(x).compareTo(Character.valueOf(y))` 完全相同。比较按 `char` 的无符号 16 位数值进行（因此 `'\uFFFF'` 大于 `'\u0000'`），结果不受区域设置影响；实现上返回的就是两个 `char` 数值之差。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>第一个要比较的 <code>char</code>。</dd>
<dt><code>otherCharacter</code></dt>
<dd>第二个要比较的 <code>char</code>。</dd>
</dl>

## 返回值

返回 `int`：相等返回 `0`，`character < otherCharacter` 返回小于 `0` 的值，`character > otherCharacter` 返回大于 `0` 的值。方法不抛异常。

## 示例

<!-- doctest java/lang/Character/CharacterJob003Classification.java#compare-basic -->
```java
System.out.println("compare('a', 'c') -> " + Character.compare('a', 'c'));
// => compare('a', 'c') -> -2
System.out.println("compare('c', 'a') -> " + Character.compare('c', 'a'));
// => compare('c', 'a') -> 2
System.out.println("compare('a', 'a') -> " + Character.compare('a', 'a'));
// => compare('a', 'a') -> 0
System.out.println("compare('A', 'a') -> " + Character.compare('A', 'a'));
// => compare('A', 'a') -> -32
System.out.println("compare('\\uFFFF', '\\u0000') -> "
        + Character.compare('\uFFFF', '\u0000'));
// => compare('\uFFFF', '\u0000') -> 65535
System.out.println("与 compareTo 结果一致 -> "
        + (Character.compare('A', 'z') == Character.valueOf('A').compareTo('z')));
// => 与 compareTo 结果一致 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#compare}}

## 参见

- {{Jref java.lang.Character#compareTo}} —— `Character` 对象的数值比较
- {{Jref java.lang.Character#charValue}} —— 取出原始 `char` 值
- [`Character`](../index.md) —— 这个类型的全部成员
