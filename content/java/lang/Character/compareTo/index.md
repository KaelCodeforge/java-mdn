---
title: compareTo()
compat: java.lang.Character#compareTo
---

# compareTo()

```java
public int compareTo(Character anotherCharacter)
```

## 描述

`Character` 的实例方法 **`compareTo`** 按数值比较两个 `Character` 对象，是 `Comparable<Character>` 的实现。比较按无符号数值进行（`char` 本身是无符号 16 位），严格按数值比较，不受区域设置影响；实现上返回的就是两个对象所表示的 `char` 数值之差。

## 参数

<dl class="api-list">
<dt><code>anotherCharacter</code></dt>
<dd>要与之比较的 <code>Character</code> 对象。</dd>
</dl>

## 返回值

返回 `int`：

- 两者相等返回 `0`。
- 当前对象数值上小于参数返回小于 `0` 的值。
- 当前对象数值上大于参数返回大于 `0` 的值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `anotherCharacter` 为 `null` | `NullPointerException` |

## 示例

**比较两个 Character 对象**

<!-- doctest java/lang/Character/CharacterJob003Classification.java#compareTo-basic -->
```java
Character a = Character.valueOf('a');
Character c = Character.valueOf('c');
System.out.println("'a'.compareTo('c') -> " + a.compareTo(c));
// => 'a'.compareTo('c') -> -2
System.out.println("'c'.compareTo('a') -> " + c.compareTo(a));
// => 'c'.compareTo('a') -> 2
System.out.println("'a'.compareTo('a') -> " + a.compareTo(Character.valueOf('a')));
// => 'a'.compareTo('a') -> 0
System.out.println("'Z'.compareTo('a') -> "
        + Character.valueOf('Z').compareTo(Character.valueOf('a')));
// => 'Z'.compareTo('a') -> -7
System.out.println("与 Character.compare 结果一致 -> "
        + (Character.valueOf('A').compareTo(Character.valueOf('z'))
                == Character.compare('A', 'z')));
// => 与 Character.compare 结果一致 -> true
```
<!-- /doctest -->

**传入 null**

<!-- doctest java/lang/Character/CharacterJob003Classification.java#compareTo-null -->
```java
try {
    Character.valueOf('a').compareTo(null);
} catch (NullPointerException ex) {
    System.out.println("compareTo(null) -> " + ex.getClass().getName());
// => compareTo(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#compareTo}}

## 参见

- {{Jref java.lang.Character#compare}} —— 直接比较两个 `char` 的静态方法
- {{Jref java.lang.Character#charValue}} —— 取出参与比较的 `char` 值
- {{Jref java.lang.Character#equals}} —— 判断两个 `Character` 是否相等
- [`Character`](../index.md) —— 这个类型的全部成员
