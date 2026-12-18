---
title: LanguageRange
compat: java.util.Locale#LanguageRange
---

# LanguageRange

`Locale.LanguageRange` 表示 RFC 4647 中定义的**语言范围（Language Range）**：一个用来选择符合特定要求的语言标签的标识符。由语言范围组成的、代表用户偏好的列表称为*语言优先级列表（Language Priority List）*。

## 语法

```java
public static final class LanguageRange
```

## 描述

语言范围分**基本**和**扩展**两种，RFC 4647 用 ABNF 给出的语法是：

```text
; Locale.LanguageRange 遵循的 RFC 4647 语言范围语法
basic-language-range    = (1*8ALPHA *("-" 1*8alphanum)) / "*"
extended-language-range = (1*8ALPHA / "*") *("-" (1*8alphanum / "*"))
alphanum                = ALPHA / DIGIT
```

例如 `en`（英语）、`ja-JP`（日本日语）、`*`（匹配任意语言标签的特殊语言范围）是基本语言范围；`*-CH`（任意语言、瑞士）、`es-*`（西班牙语、任意地区）、`zh-Hant-*`（繁体中文、任意地区）是扩展语言范围。

每个 `LanguageRange` 由范围字符串 `range` 和权重 `weight` 组成：`getRange()` 返回范围字符串，`getWeight()` 返回权重。权重取值范围是 `0.0` 到 `1.0`，`MAX_WEIGHT` 为 `1.0`（表示完全符合用户偏好），`MIN_WEIGHT` 为 `0.0`。范围字符串会被规范化为小写，构造时的非法范围或越界权重会抛 `IllegalArgumentException`。

静态方法 `parse(String)` 解析逗号分隔的语言范围列表（支持 `Accept-Language` 请求头的形式，例如 `"Accept-Language: ja,en;q=0.4"` 或 `"ja,en;q=0.4"` 或 `"ja,en"`），按权重从高到低排序生成语言优先级列表，并把范围内的旧代码展开成新代码等价项（例如 `iw` 会展开出 `he`）。`parse(String, Map)` 则额外按映射表定制范围；`mapEquivalents(List, Map)` 对已有的优先级列表做同样的定制。这些方法只做语法检查，不会根据 IANA Language Subtag Registry 验证值是否存在。

`LanguageRange` 重写了 `equals` 和 `hashCode`：当且仅当两个对象的 `range` 和 `weight` 都相同时相等。

## 示例

**范围、权重、相等性**

<!-- doctest java/util/Locale/LocaleJob013.java#LanguageRange-basic -->
```java
Locale.LanguageRange basic = new Locale.LanguageRange("en-US");
Locale.LanguageRange weighted = new Locale.LanguageRange("ja-JP", 0.8);
System.out.println("range = " + basic.getRange() + "，weight = " + basic.getWeight());
// => range = en-us，weight = 1.0
System.out.println("range = " + weighted.getRange() + "，weight = " + weighted.getWeight());
// => range = ja-jp，weight = 0.8
System.out.println("equals 同 range/weight = "
        + basic.equals(new Locale.LanguageRange("en-US")));
// => equals 同 range/weight = true
System.out.println("hashCode 相等 = "
        + (basic.hashCode() == new Locale.LanguageRange("en-US").hashCode()));
// => hashCode 相等 = true
```
<!-- /doctest -->

**解析 Accept-Language 与旧代码展开**

<!-- doctest java/util/Locale/LocaleJob013.java#LanguageRange-parse -->
```java
List<Locale.LanguageRange> parsed = Locale.LanguageRange.parse("Accept-Language: ja,en-US;q=0.8,en;q=0.4");
System.out.println("parse 条数 = " + parsed.size());
// => parse 条数 = 3
System.out.println("第 1 项 = " + parsed.get(0).getRange() + " q=" + parsed.get(0).getWeight());
// => 第 1 项 = ja q=1.0
System.out.println("第 2 项 = " + parsed.get(1).getRange() + " q=" + parsed.get(1).getWeight());
// => 第 2 项 = en-us q=0.8
System.out.println("第 3 项 = " + parsed.get(2).getRange() + " q=" + parsed.get(2).getWeight());
// => 第 3 项 = en q=0.4
List<Locale.LanguageRange> legacy = Locale.LanguageRange.parse("iw");
System.out.println("iw 展开 -> " + legacy.get(0).getRange() + ", " + legacy.get(1).getRange());
// => iw 展开 -> iw, he
```
<!-- /doctest -->

**非法范围、越界权重与 null 参数**

<!-- doctest java/util/Locale/LocaleJob013.java#LanguageRange-invalid -->
```java
try {
    new Locale.LanguageRange("en_US");
} catch (IllegalArgumentException e) {
    System.out.println("en_US -> " + e.getClass().getSimpleName());
// => en_US -> IllegalArgumentException
}
try {
    new Locale.LanguageRange("en", 1.5);
} catch (IllegalArgumentException e) {
    System.out.println("weight=1.5 -> " + e.getClass().getSimpleName());
// => weight=1.5 -> IllegalArgumentException
}
try {
    Locale.LanguageRange.parse(null);
} catch (NullPointerException e) {
    System.out.println("parse(null) -> " + e.getClass().getSimpleName());
// => parse(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#LanguageRange}}

## 参见

- {{Jref java.util.Locale#filter}}：用语言优先级列表过滤匹配的区域
- {{Jref java.util.Locale#lookup}}：用语言优先级列表查找最佳匹配的区域
- {{Jref java.util.Locale#FilteringMode}}：过滤模式枚举
- [`Locale`](../index.md)：这个类型的全部成员
