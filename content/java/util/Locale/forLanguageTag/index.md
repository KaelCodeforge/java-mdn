---
title: forLanguageTag()
compat: java.util.Locale#forLanguageTag
---

# forLanguageTag()

```java
public static Locale forLanguageTag(String languageTag)
```

## 描述

根据 IETF BCP 47 语言标签字符串（如 `"zh-CN"`、`"en-US-u-ca-buddhist"`）解析出对应的 `Locale`。遇到不合法的子标签时，从第一个不合法的子标签起及其后的内容全部被忽略；这一点与 `Locale.Builder#setLanguageTag` 不同，后者会直接抛异常。

解析过程会做以下转换：

- 语言代码 `"und"`（未确定）映射为空语言 `""`，结果等于根区域 {{Jref java.util.Locale#ROOT}}。
- 旧语言代码 `"he"`、`"yi"`、`"id"` 分别映射为 `"iw"`、`"ji"`、`"in"`，与 `Locale` 构造器的规范化一致。
- 私有使用子标签里以 `"lvariant"` 开头的部分会被移到 `variant` 字段（不做大小写归一）；移走后私有扩展为空则丢弃该私有子标签。例如 `en-US-x-lvariant-POSIX` 的 variant 是 `POSIX`、扩展 `x` 为 `null`；`de-POSIX-x-URP-lvariant-Abc-Def` 的 variant 是 `POSIX_Abc_Def`、扩展 `x` 为 `urp`。
- 标签里有 extlang 子标签时，第一个 extlang 当作语言，主语言子标签和其他 extlang 被忽略：`ar-aao` 的语言是 `aao`，`en-abc-def-us` 的 toString 是 `abc_US`。
- 除 variant 保持原样外，其余部分做大小写归一：语言小写、script 首字母大写、国家大写、扩展小写。
- 处理后的结果如果恰好是 `ja_JP_JP` 或 `th_TH_TH` 且没有扩展，会自动补上等价的扩展（如同调用构造器）。例如 `ja-JP-x-lvariant-JP` 的 `toLanguageTag()` 是 `ja-JP-u-ca-japanese-x-lvariant-JP`，`th-TH-x-lvariant-TH` 是 `th-TH-u-nu-thai-x-lvariant-TH`。

它实现了 BCP 47 的 `Language-Tag` 产生式，支持 grandfathered（遗留）标签和独立私有使用标签。有现代替换的 grandfathered 标签会转成现代写法，比如 `i-klingon` 变成 `tlh`、`zh-guoyu` 变成 `cmn`；没有现代替换的按规则转换，比如 `en-GB-oed` 变成 `en-GB-x-oed`、`i-default` 变成 `en-x-i-default`、`cel-gaulish` 变成 `xtg-x-cel-gaulish`、`zh-min` 变成 `nan-x-zh-min`。独立的私有使用标签表示成空语言加私有扩展，例如 `x-whatever`。完整的 grandfathered 列表见 IANA Language Subtag Registry。

注意 `toLanguageTag()` 与 `forLanguageTag()` **不保证能往返**：一些写法解析后再输出会变成规范化后的不同形式。

## 参数

<dl class="api-list">
<dt><code>languageTag</code></dt>
<dd>要解析的 BCP 47 语言标签字符串，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回最能代表该语言标签的 `Locale`。语言、script、国家、variant 按上述规则提取并归一化；包含不合法的子标签时不会抛异常，而是忽略第一个不合法子标签及其后的内容（例如 `en-US-!!!-fr` 得到 `en_US`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `languageTag` 为 `null` | `NullPointerException` |

## 示例

**基本解析与大小写归一**

<!-- doctest java/util/Locale/LocaleJob014.java#forLanguageTag-basic -->
```java
{
    Locale zh = Locale.forLanguageTag("zh-CN");
    System.out.println("zh-CN -> " + zh + ", equals SIMPLIFIED_CHINESE -> "
            + zh.equals(Locale.SIMPLIFIED_CHINESE));
// => zh-CN -> zh_CN, equals SIMPLIFIED_CHINESE -> true
    Locale en = Locale.forLanguageTag("EN-us");
    System.out.println("EN-us -> " + en + ", equals US -> " + en.equals(Locale.US));
// => EN-us -> en_US, equals US -> true
    Locale hant = Locale.forLanguageTag("zh-hant-tw");
    System.out.println("zh-hant-tw -> " + hant + ", script -> " + hant.getScript());
// => zh-hant-tw -> zh_TW_#Hant, script -> Hant
}
```
<!-- /doctest -->

**各种转换规则**

<!-- doctest java/util/Locale/LocaleJob014.java#forLanguageTag-conversions -->
```java
{
    Locale und = Locale.forLanguageTag("und");
    System.out.println("und language -> [" + und.getLanguage() + "], equals ROOT -> "
            + und.equals(Locale.ROOT));
// => und language -> [], equals ROOT -> true
    System.out.println("he -> " + Locale.forLanguageTag("he").getLanguage()
            + ", yi -> " + Locale.forLanguageTag("yi").getLanguage()
            + ", id -> " + Locale.forLanguageTag("id").getLanguage());
// => he -> iw, yi -> ji, id -> in
    Locale posix = Locale.forLanguageTag("en-US-x-lvariant-POSIX");
    System.out.println("en-US-x-lvariant-POSIX: variant=" + posix.getVariant()
            + ", extension x=" + posix.getExtension('x'));
// => en-US-x-lvariant-POSIX: variant=POSIX, extension x=null
    Locale de = Locale.forLanguageTag("de-POSIX-x-URP-lvariant-Abc-Def");
    System.out.println("de-POSIX-x-URP-lvariant-Abc-Def: variant=" + de.getVariant()
            + ", extension x=" + de.getExtension('x'));
// => de-POSIX-x-URP-lvariant-Abc-Def: variant=POSIX_Abc_Def, extension x=urp
    System.out.println("ar-aao language -> " + Locale.forLanguageTag("ar-aao").getLanguage());
// => ar-aao language -> aao
    System.out.println("en-abc-def-us -> " + Locale.forLanguageTag("en-abc-def-us"));
// => en-abc-def-us -> abc_US
    System.out.println("ja-JP-x-lvariant-JP tag -> "
            + Locale.forLanguageTag("ja-JP-x-lvariant-JP").toLanguageTag());
// => ja-JP-x-lvariant-JP tag -> ja-JP-u-ca-japanese-x-lvariant-JP
    System.out.println("th-TH-x-lvariant-TH tag -> "
            + Locale.forLanguageTag("th-TH-x-lvariant-TH").toLanguageTag());
// => th-TH-x-lvariant-TH tag -> th-TH-u-nu-thai-x-lvariant-TH
}
```
<!-- /doctest -->

**遗留标签、不合法子标签与 null**

<!-- doctest java/util/Locale/LocaleJob014.java#forLanguageTag-grandfathered-and-illformed -->
```java
{
    System.out.println("i-klingon -> " + Locale.forLanguageTag("i-klingon"));
// => i-klingon -> tlh
    System.out.println("en-GB-oed -> " + Locale.forLanguageTag("en-GB-oed"));
// => en-GB-oed -> en_GB_#x-oed
    Locale bad = Locale.forLanguageTag("en-US-!!!-fr");
    System.out.println("en-US-!!!-fr -> language=" + bad.getLanguage() + ", country="
            + bad.getCountry());
// => en-US-!!!-fr -> language=en, country=US
    try {
        Locale.forLanguageTag(null);
    } catch (NullPointerException e) {
        System.out.println("languageTag 为 null -> " + e.getClass().getSimpleName());
// => languageTag 为 null -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Locale#forLanguageTag}}

## 参见

- {{Jref java.util.Locale#toLanguageTag}} —— 方向相反：把 `Locale` 转成 BCP 47 标签
- {{Jref java.util.Locale#Builder}} —— 需要严格校验、遇错抛异常时用 `Builder.setLanguageTag`
- {{Jref java.util.Locale#getScript}} —— 解析后取 script
- [`Locale`](../index.md) —— 这个类型的全部成员
