---
title: appendCodePoint()
compat: java.lang.StringBuilder#appendCodePoint
---

# appendCodePoint()

```java
public StringBuilder appendCodePoint(int codePoint)
```

## 描述

`StringBuilder` 的 **`appendCodePoint`** 把一个 Unicode 码点追加到当前字符序列的末尾，按 `Character.charCount(codePoint)` 增加长度（BMP 内的码点占 1 个 `char`，增补字符占 2 个）。

效果等同于先用 `Character.toChars(codePoint)` 把码点转成 `char` 数组，再调用 `append(char[])`。因此辅助平面字符（例如 emoji）会以一对代理字符的形式写入，长度增加 2。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>要追加的 Unicode 码点，合法范围是 <code>0</code> 到 <code>0x10FFFF</code>。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuilder` 对象本身**（`this`），返回的是原对象而不是新建对象，可以继续链式调用。追加失败时抛出异常，序列内容不变。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `codePoint` 不是合法的 Unicode 码点（小于 0 或大于 `0x10FFFF`） | `IllegalArgumentException` |

## 示例

**追加普通码点与增补码点**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#appendCodePoint-basic -->
```java
{
    StringBuilder sb = new StringBuilder();
    StringBuilder same = sb.appendCodePoint(65).appendCodePoint(0x1F600);
    System.out.println("length -> " + sb.length());
// => length -> 3
    System.out.println("内容 -> " + sb);
// => 内容 -> A😀
    System.out.println("返回的是原对象 -> " + (same == sb));
// => 返回的是原对象 -> true
    System.out.println("codePointAt(1) -> U+" + Integer.toHexString(sb.codePointAt(1)).toUpperCase());
// => codePointAt(1) -> U+1F600
}
```
<!-- /doctest -->

**非法码点**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#appendCodePoint-invalid -->
```java
{
    StringBuilder sb = new StringBuilder("x");
    try {
        sb.appendCodePoint(-1);
    } catch (IllegalArgumentException ex) {
        System.out.println("负码点 -> " + ex.getClass().getSimpleName());
// => 负码点 -> IllegalArgumentException
    }
    try {
        sb.appendCodePoint(0x110000);
    } catch (IllegalArgumentException ex) {
        System.out.println("超出范围 -> " + ex.getClass().getSimpleName());
// => 超出范围 -> IllegalArgumentException
    }
    System.out.println("失败的调用没有改动内容 -> " + sb);
// => 失败的调用没有改动内容 -> x
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuilder#appendCodePoint}}

## 参见

- {{Jref java.lang.StringBuilder#append-char}}：按单个 `char` 追加
- {{Jref java.lang.Character#charCount}}：查询码点占几个 `char`
- {{Jref java.lang.String#codePointAt}}：按码点读取字符
- [`StringBuilder`](../index.md)：这个类型的全部成员
