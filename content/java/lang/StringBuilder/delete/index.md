---
title: delete()
compat: java.lang.StringBuilder#delete
---

# delete()

```java
public StringBuilder delete(int start, int end)
```

## 描述

`StringBuilder` 的 **`delete`** 删除目标字符序列中指定区间 `[start, end)` 里的字符，返回当前对象本身。

被删的子串从 `start` 开始，一直到下标 `end - 1` 为止；如果 `end` 超过了当前长度，就删到序列末尾。若 `start` 等于 `end`，则不做任何改动。删除后，后面的字符会整体前移，长度减少 `end - start`（`end` 被截断到长度时按实际删除数计算）。

## 参数

<dl class="api-list">
<dt><code>start</code></dt>
<dd>起始下标（含），不能为负，不能大于 <code>length()</code>，也不能大于 <code>end</code>。</dd>
<dt><code>end</code></dt>
<dd>结束下标（不含）；大于 <code>length()</code> 时按 <code>length()</code> 处理。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuilder` 对象本身**（`this`），不是新对象。`start` 与 `end` 相等时内容不变，同样返回原对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `start < 0` | `StringIndexOutOfBoundsException` |
| `start > end`（包括 `end` 截断到 `length()` 后仍小于 `start` 的情况，如 `start > length()`） | `StringIndexOutOfBoundsException` |

## 示例

**删除区间与边界**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#delete-basic -->
```java
{
    StringBuilder sb = new StringBuilder("abcdef");
    StringBuilder same = sb.delete(1, 4);
    System.out.println("delete(1, 4) -> " + sb);
// => delete(1, 4) -> aef
    System.out.println("返回的是原对象 -> " + (same == sb));
// => 返回的是原对象 -> true
    sb.delete(2, 2);
    System.out.println("等长区间无变化 -> " + sb);
// => 等长区间无变化 -> aef
    sb.delete(1, 100);
    System.out.println("end 超过长度 -> " + sb);
// => end 超过长度 -> a
}
```
<!-- /doctest -->

**参数非法时抛异常**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#delete-bounds -->
```java
{
    StringBuilder sb = new StringBuilder("abc");
    try {
        sb.delete(-1, 2);
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("start < 0 -> " + ex.getClass().getSimpleName());
// => start < 0 -> StringIndexOutOfBoundsException
    }
    try {
        sb.delete(2, 1);
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("start > end -> " + ex.getClass().getSimpleName());
// => start > end -> StringIndexOutOfBoundsException
    }
    try {
        sb.delete(4, 5);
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

{{Compat java.lang.StringBuilder#delete}}

## 参见

- {{Jref java.lang.StringBuilder#deleteCharAt}}：只删除指定下标的一个 `char`
- {{Jref java.lang.StringBuilder#replace}}：删除区间后插入新字符串
- {{Jref java.lang.StringBuilder#insert}}：在指定位置插入内容
- [`StringBuilder`](../index.md)：这个类型的全部成员
