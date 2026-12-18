---
title: replace()
compat: java.lang.StringBuilder#replace
---

# replace()

```java
public StringBuilder replace(int start, int end, String string)
```

## 描述

`StringBuilder` 的 **`replace`** 用指定字符串替换字符序列中区间 `[start, end)` 里的字符，返回当前对象本身。

替换分两步完成：先删掉子串中的字符，再把指定字符串插入到 `start` 处；如果新字符串更长，序列会相应扩容。若 `end` 超过当前长度，就按长度处理（即替换到末尾）；若 `start` 等于 `end`，相当于在 `start` 处插入新字符串；若 `string` 为 `null`，则当作 `"null"` 插入。

## 参数

<dl class="api-list">
<dt><code>start</code></dt>
<dd>被替换区间的起始下标（含），不能为负，不能大于 <code>length()</code>，也不能大于 <code>end</code>。</dd>
<dt><code>end</code></dt>
<dd>被替换区间的结束下标（不含）；大于 <code>length()</code> 时按 <code>length()</code> 处理。</dd>
<dt><code>string</code></dt>
<dd>用来替换旧内容的新字符串；为 <code>null</code> 时插入 <code>"null"</code>。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuilder` 对象本身**（`this`），不是新对象。替换后序列的长度按「原长度减去被删字符数再加上新字符串长度」变化。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `start < 0` | `StringIndexOutOfBoundsException` |
| `start > length()` | `StringIndexOutOfBoundsException` |
| `start > end` | `StringIndexOutOfBoundsException` |

## 示例

**替换区间与各种边界**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#replace-basic -->
```java
{
    StringBuilder sb = new StringBuilder("hello world");
    StringBuilder same = sb.replace(6, 11, "Java");
    System.out.println("replace(6, 11, \"Java\") -> " + sb);
// => replace(6, 11, "Java") -> hello Java
    System.out.println("返回的是原对象 -> " + (same == sb));
// => 返回的是原对象 -> true
    sb.replace(0, 5, "Hi");
    System.out.println("换成更短的串 -> " + sb);
// => 换成更短的串 -> Hi Java
    sb.replace(2, 2, "XY");
    System.out.println("start == end 相当于插入 -> " + sb);
// => start == end 相当于插入 -> HiXY Java
    sb.replace(3, 100, "!");
    System.out.println("end 超过长度 -> " + sb);
// => end 超过长度 -> HiX!
}
```
<!-- /doctest -->

**参数非法时抛异常**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#replace-bounds -->
```java
{
    StringBuilder sb = new StringBuilder("abc");
    try {
        sb.replace(-1, 2, "x");
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("start < 0 -> " + ex.getClass().getSimpleName());
// => start < 0 -> StringIndexOutOfBoundsException
    }
    try {
        sb.replace(2, 1, "x");
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("start > end -> " + ex.getClass().getSimpleName());
// => start > end -> StringIndexOutOfBoundsException
    }
    try {
        sb.replace(4, 5, "x");
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("start > length -> " + ex.getClass().getSimpleName());
// => start > length -> StringIndexOutOfBoundsException
    }
    System.out.println("失败的调用没有改动内容 -> " + sb);
// => 失败的调用没有改动内容 -> abc
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuilder#replace}}

## 参见

- {{Jref java.lang.StringBuilder#delete}}：只删除区间
- {{Jref java.lang.StringBuilder#insert}}：在指定位置插入
- {{Jref java.lang.StringBuilder#append}}：在末尾追加
- [`StringBuilder`](../index.md)：这个类型的全部成员
