---
title: deleteCharAt()
compat: java.lang.StringBuilder#deleteCharAt
---

# deleteCharAt()

```java
public StringBuilder deleteCharAt(int index)
```

## 描述

`StringBuilder` 的 **`deleteCharAt`** 删除指定下标处的一个 `char`，序列长度减 1，返回当前对象本身。

注意本方法按 **UTF-16 代码单元**（`char`）删除，而不是按 Unicode 字符。如果下标处是增补字符（由一对高低代理组成），它只会删掉其中的半个代理字符，剩下一个孤立的代理值。需要删除完整字符时，先用 `codePointAt(index)` 取码点，再用 `Character.charCount` 算出占用的 `char` 数，然后用 `delete(index, index + charCount)` 或 `deleteCharAt` 连续删除。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要删除的 <code>char</code> 的下标，合法范围是 <code>0</code> 到 <code>length() - 1</code>。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuilder` 对象本身**（`this`），不是新对象；删除后后面的字符整体前移一位。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= length()` | `StringIndexOutOfBoundsException` |

## 示例

**删除指定下标处的字符**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#deleteCharAt-basic -->
```java
{
    StringBuilder sb = new StringBuilder("abc");
    StringBuilder same = sb.deleteCharAt(1);
    System.out.println("deleteCharAt(1) -> " + sb);
// => deleteCharAt(1) -> ac
    System.out.println("返回的是原对象 -> " + (same == sb));
// => 返回的是原对象 -> true
}
```
<!-- /doctest -->

**增补字符只删掉一个代理**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#deleteCharAt-supplementary -->
```java
{
    StringBuilder sb = new StringBuilder("a\uD83D\uDE00b");
    System.out.println("原始 length -> " + sb.length());
// => 原始 length -> 4
    sb.deleteCharAt(1);
    System.out.println("删掉高代理后 length -> " + sb.length());
// => 删掉高代理后 length -> 3
    System.out.println("下标 1 的 char -> U+" + Integer.toHexString(sb.charAt(1)).toUpperCase());
// => 下标 1 的 char -> U+DE00
    StringBuilder whole = new StringBuilder("a\uD83D\uDE00b");
    whole.delete(1, 1 + Character.charCount(whole.codePointAt(1)));
    System.out.println("按 codePointAt 整字删除 -> " + whole);
// => 按 codePointAt 整字删除 -> ab
}
```
<!-- /doctest -->

**下标越界**

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#deleteCharAt-bounds -->
```java
{
    StringBuilder sb = new StringBuilder("abc");
    try {
        sb.deleteCharAt(3);
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("index == length -> " + ex.getClass().getSimpleName());
// => index == length -> StringIndexOutOfBoundsException
    }
    try {
        sb.deleteCharAt(-1);
    } catch (StringIndexOutOfBoundsException ex) {
        System.out.println("index < 0 -> " + ex.getClass().getSimpleName());
// => index < 0 -> StringIndexOutOfBoundsException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuilder#deleteCharAt}}

## 参见

- {{Jref java.lang.StringBuilder#delete}}：删除一段区间
- {{Jref java.lang.String#codePointAt}}：按码点读取字符
- {{Jref java.lang.Character#charCount}}：查询码点占几个 `char`
- [`StringBuilder`](../index.md)：这个类型的全部成员
