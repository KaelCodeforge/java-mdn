---
title: getName()
compat: java.lang.Character#getName
---

# getName()

```java
public static String getName(int codePoint)
```

## 描述

`Character` 的 **`getName`** 方法返回指定码点的 Unicode 名称；码点未分配字符时返回 `null`。

如果某个已分配的字符没有在《UnicodeData》文件里单独给出名称，返回的名字按下面的规则拼出：先取它所在 Unicode 块的标识名，把下划线换成空格，再加一个空格和该码点的大写十六进制表示。等价于：

```java
Character.UnicodeBlock.of(codePoint).toString().replace('_', ' ') + " "
        + Integer.toHexString(codePoint).toUpperCase(Locale.ENGLISH)
```

例如汉字 `U+4E2D` 得到 `CJK UNIFIED IDEOGRAPHS 4E2D`，私用区字符 `U+E000` 得到 `PRIVATE USE AREA E000`。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>要查询名称的字符（Unicode 码点）。</dd>
</dl>

## 返回值

返回 `String`：该码点的 Unicode 名称；如果码点未分配字符则返回 `null`。返回值是新字符串，不涉及返回原对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `codePoint` 不是合法的 Unicode 码点（小于 `0` 或大于 `0x10FFFF`） | `IllegalArgumentException` |

## 示例

**常见字符的名称**

<!-- doctest java/lang/Character/CharacterJob003Classification.java#getName-basic -->
```java
System.out.println("getName('A')        -> " + Character.getName('A'));
// => getName('A')        -> LATIN CAPITAL LETTER A
System.out.println("getName('\\u4E2D')   -> " + Character.getName('\u4E2D'));
// => getName('\u4E2D')   -> CJK UNIFIED IDEOGRAPHS 4E2D
System.out.println("getName(0x1F600)    -> " + Character.getName(0x1F600));
// => getName(0x1F600)    -> GRINNING FACE
System.out.println("getName(0xE000)     -> " + Character.getName(0xE000));
// => getName(0xE000)     -> PRIVATE USE AREA E000
System.out.println("getName(0x0378)     -> " + Character.getName(0x0378));
// => getName(0x0378)     -> null
```
<!-- /doctest -->

**非法码点**

<!-- doctest java/lang/Character/CharacterJob003Classification.java#getName-invalid -->
```java
try {
    Character.getName(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("getName(-1) -> " + ex.getClass().getName());
// => getName(-1) -> java.lang.IllegalArgumentException
}
try {
    Character.getName(0x110000);
} catch (IllegalArgumentException ex) {
    System.out.println("getName(0x110000) -> " + ex.getClass().getName());
// => getName(0x110000) -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#getName}}

## 参见

- {{Jref java.lang.Character#isValidCodePoint}} —— 判断码点是否合法
- {{Jref java.lang.Character#UNASSIGNED}} —— 未分配字符对应的通用类别
- {{Jref java.lang.Character#UnicodeBlock}} —— 没有单独名称时用于生成兜底名称的字符块
- {{Jref java.lang.Character#getType}} —— 查询码点的通用类别
- [`Character`](../index.md) —— 这个类型的全部成员
