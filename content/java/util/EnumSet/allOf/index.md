---
title: allOf()
compat: java.util.EnumSet#allOf
---

# allOf()

```java
public static EnumSet<E> allOf(Class<E> elementType)
```

## 描述

`EnumSet` 的 **`allOf`** 创建一个包含指定枚举类型全部元素的枚举集合。

元素按枚举常量的声明顺序排列，集合大小等于该枚举的常量个数；它等价于先 [`noneOf`](../noneOf/index.md) 再添加全部常量。想要一个「全集」来配合 [`complementOf`](../complementOf/index.md) 求补集时，本方法最方便。

## 参数

<dl class="api-list">
<dt><code>elementType</code></dt>
<dd>枚举类型的类对象，结果的元素类型由它决定。</dd>
</dl>

## 返回值

返回 `EnumSet<E>`，一个包含 `elementType` 对应枚举全部常量的新集合，按枚举常量的自然顺序排列。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `elementType` 为 `null` | `NullPointerException` |
| 传入的 `Class` 不是枚举类型（实现检测到没有枚举常量） | `ClassCastException` |

## 示例

**全集、空指针与非枚举类型**

<!-- doctest java/util/EnumSet/EnumSetJob080.java#allOf-basic -->
```java
EnumSet<Day> all = EnumSet.allOf(Day.class);
System.out.println("allOf size = " + all.size() + ", 内容 = " + all);
// => allOf size = 7, 内容 = [MON, TUE, WED, THU, FRI, SAT, SUN]
System.out.println("包含 SUN = " + all.contains(Day.SUN));
// => 包含 SUN = true
try {
    EnumSet.allOf(null);
} catch (NullPointerException e) {
    System.out.println("allOf(null) -> NullPointerException");
// => allOf(null) -> NullPointerException
}
try {
    EnumSet.allOf((Class) String.class);
} catch (ClassCastException e) {
    System.out.println("非枚举类型 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 非枚举类型 -> ClassCastException: class java.lang.String not an enum
}
```
<!-- /doctest -->

`Day` 的七个常量全部进入集合；`allOf(null)` 抛 `NullPointerException`；传入 `String.class` 时实现会抛出 `ClassCastException`，消息写明它不是枚举。

## 版本兼容性

{{Compat java.util.EnumSet#allOf}}

## 参见

- {{Jref java.util.EnumSet#noneOf}} —— 同一枚举类型的空集合
- {{Jref java.util.EnumSet#complementOf}} —— 常与全集配合求补集
- {{Jref java.util.EnumSet#of}} —— 只包含指定元素
- [`EnumSet`](../index.md) —— 这个类型的全部成员
