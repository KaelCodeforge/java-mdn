---
title: isUnicodeIdentifierStart()
compat: java.lang.Character#isUnicodeIdentifierStart
---

# isUnicodeIdentifierStart()

`Character` 的 **`isUnicodeIdentifierStart`** 判断一个字符能否作为 Unicode 标识符的**首字符**：当且仅当 `isLetter` 返回 `true`，或 `getType` 返回 `LETTER_NUMBER` 时为 `true`。

```java
public static boolean isUnicodeIdentifierStart(char character)
public static boolean isUnicodeIdentifierStart(int codePoint)
```

Unicode 标识符允许的范围比 Java 标识符更宽，但首字符只认「字母」和「字母数字（LETTER_NUMBER，如罗马数字 `Ⅷ`）」。`_`、数字、标点都不能开头。`char` 重载无法处理增补字符（代理对），要覆盖全部 Unicode 字符请用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（<code>char</code>）。只能测试 BMP 内的单个代码单元。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点），可表示增补字符。</dd>
</dl>

## 返回值

可以作 Unicode 标识符首字符时返回 `true`，否则返回 `false`。两个重载都不抛异常，任何值都只是返回布尔结果。

## 示例

## 示例

<!-- doctest java/lang/Character/CharacterJob005Case.java#isUnicodeIdentifierStart-basic -->
```java
System.out.println("isUnicodeIdentifierStart('a')  -> " + Character.isUnicodeIdentifierStart('a'));
// => isUnicodeIdentifierStart('a')  -> true
System.out.println("isUnicodeIdentifierStart('中') -> " + Character.isUnicodeIdentifierStart('中'));
// => isUnicodeIdentifierStart('中') -> true
System.out.println("isUnicodeIdentifierStart('_')  -> " + Character.isUnicodeIdentifierStart('_'));
// => isUnicodeIdentifierStart('_')  -> false
System.out.println("isUnicodeIdentifierStart('1')  -> " + Character.isUnicodeIdentifierStart('1'));
// => isUnicodeIdentifierStart('1')  -> false
System.out.println("isUnicodeIdentifierStart('Ⅷ')  -> " + Character.isUnicodeIdentifierStart('\u2167')
        + "（LETTER_NUMBER 可以开头）");
// => isUnicodeIdentifierStart('Ⅷ')  -> true（LETTER_NUMBER 可以开头）
System.out.println("isUnicodeIdentifierStart(0x2167)  -> " + Character.isUnicodeIdentifierStart(0x2167));
// => isUnicodeIdentifierStart(0x2167)  -> true
System.out.println("isUnicodeIdentifierStart(0x1F600) -> " + Character.isUnicodeIdentifierStart(0x1F600));
// => isUnicodeIdentifierStart(0x1F600) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isUnicodeIdentifierStart-char, java.lang.Character#isUnicodeIdentifierStart-int}}

## 参见

- {{Jref java.lang.Character#isUnicodeIdentifierPart}} —— 判断能否作为标识符的后续字符
- {{Jref java.lang.Character#isJavaIdentifierStart}} —— Java 标识符的首字符规则
- {{Jref java.lang.Character#isLetter}} —— 本方法的第一条条件
- {{Jref java.lang.Character#getType}} —— 第二条条件用到的字符类别
- [`Character`](../index.md) —— 这个类型的全部成员
