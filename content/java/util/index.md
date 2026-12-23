---
title: java.util
---

# java.util

**`java.util`** 是 Java 的工具包：集合框架（`List`、`Set`、`Map`、`Queue`）、日期时间、随机数、正则、数组与集合的工具类都在这里。写业务代码时 `import` 最多的包就是它。

## 描述

`java.lang` 提供语言绕不开的类型，`java.util` 提供**容器和工具**。两者的分工可以这么记：`String`、`Object`、`Integer` 在 `java.lang`，而 `ArrayList`、`HashMap`、`Arrays`、`Collections`、`Objects` 在 `java.util`。

这个包大致分几块：

| 分区 | 代表类型 | 用途 |
|---|---|---|
| 集合框架 | `Collection`、`List`、`Set`、`Map`、`Iterator` | 存一组元素，按序、按唯一性、按键值组织 |
| 数组与集合工具 | `Arrays`、`Collections`、`Objects` | 全是静态方法，不实例化，就地处理数组/集合 |
| 日期时间 | `Date`、`Calendar`、`TimeZone` | 老 API，新代码一般用 `java.time` |
| 杂项 | `Optional`、`Random`、`UUID`、`Scanner`、`StringTokenizer`、`BitSet`、`Properties`、`Locale` | 各管一摊 |

范围说明：`java.util.concurrent`、[`java.util.function`](./function/index.md)、[`java.util.stream`](./stream/index.md)、`java.util.regex`、`java.util.jar`、`java.util.zip`、`java.util.logging`、`java.util.prefs` 都是 `java.util` 的**子包**，各算一个包，不在本页范围内。`ArrayList` 是 `java.util` 的类，但它的并发版本 `CopyOnWriteArrayList` 在 `java.util.concurrent` 里。

## 类型清单

本包 109 个类型已全部收录，每个类型都有类页与成员页。按类别列出：

### 接口（23）

[`Collection`](./Collection/index.md)、[`Comparator`](./Comparator/index.md)、[`Deque`](./Deque/index.md)、[`Enumeration`](./Enumeration/index.md)、[`EventListener`](./EventListener/index.md)、[`Formattable`](./Formattable/index.md)、[`Iterator`](./Iterator/index.md)、[`List`](./List/index.md)、[`ListIterator`](./ListIterator/index.md)、[`Map`](./Map/index.md)、[`NavigableMap`](./NavigableMap/index.md)、[`NavigableSet`](./NavigableSet/index.md)、[`Observer`](./Observer/index.md)、[`PrimitiveIterator`](./PrimitiveIterator/index.md)、[`Queue`](./Queue/index.md)、[`RandomAccess`](./RandomAccess/index.md)、[`SequencedCollection`](./SequencedCollection/index.md)、[`SequencedMap`](./SequencedMap/index.md)、[`SequencedSet`](./SequencedSet/index.md)、[`Set`](./Set/index.md)、[`SortedMap`](./SortedMap/index.md)、[`SortedSet`](./SortedSet/index.md)、[`Spliterator`](./Spliterator/index.md)

### 类（86）

[`AbstractCollection`](./AbstractCollection/index.md)、[`AbstractList`](./AbstractList/index.md)、[`AbstractMap`](./AbstractMap/index.md)、[`AbstractQueue`](./AbstractQueue/index.md)、[`AbstractSequentialList`](./AbstractSequentialList/index.md)、[`AbstractSet`](./AbstractSet/index.md)、[`ArrayDeque`](./ArrayDeque/index.md)、[`ArrayList`](./ArrayList/index.md)、[`Arrays`](./Arrays/index.md)、[`Base64`](./Base64/index.md)、[`BitSet`](./BitSet/index.md)、[`Calendar`](./Calendar/index.md)、[`Collections`](./Collections/index.md)、[`ConcurrentModificationException`](./ConcurrentModificationException/index.md)、[`Currency`](./Currency/index.md)、[`Date`](./Date/index.md)、[`Dictionary`](./Dictionary/index.md)、[`DoubleSummaryStatistics`](./DoubleSummaryStatistics/index.md)、[`DuplicateFormatFlagsException`](./DuplicateFormatFlagsException/index.md)、[`EmptyStackException`](./EmptyStackException/index.md)、[`EnumMap`](./EnumMap/index.md)、[`EnumSet`](./EnumSet/index.md)、[`EventListenerProxy`](./EventListenerProxy/index.md)、[`EventObject`](./EventObject/index.md)、[`FormatFlagsConversionMismatchException`](./FormatFlagsConversionMismatchException/index.md)、[`FormattableFlags`](./FormattableFlags/index.md)、[`Formatter`](./Formatter/index.md)、[`FormatterClosedException`](./FormatterClosedException/index.md)、[`GregorianCalendar`](./GregorianCalendar/index.md)、[`HashMap`](./HashMap/index.md)、[`HashSet`](./HashSet/index.md)、[`Hashtable`](./Hashtable/index.md)、[`HexFormat`](./HexFormat/index.md)、[`IdentityHashMap`](./IdentityHashMap/index.md)、[`IllegalFormatCodePointException`](./IllegalFormatCodePointException/index.md)、[`IllegalFormatConversionException`](./IllegalFormatConversionException/index.md)、[`IllegalFormatException`](./IllegalFormatException/index.md)、[`IllegalFormatFlagsException`](./IllegalFormatFlagsException/index.md)、[`IllegalFormatPrecisionException`](./IllegalFormatPrecisionException/index.md)、[`IllegalFormatWidthException`](./IllegalFormatWidthException/index.md)、[`IllformedLocaleException`](./IllformedLocaleException/index.md)、[`InputMismatchException`](./InputMismatchException/index.md)、[`IntSummaryStatistics`](./IntSummaryStatistics/index.md)、[`InvalidPropertiesFormatException`](./InvalidPropertiesFormatException/index.md)、[`LinkedHashMap`](./LinkedHashMap/index.md)、[`LinkedHashSet`](./LinkedHashSet/index.md)、[`LinkedList`](./LinkedList/index.md)、[`ListResourceBundle`](./ListResourceBundle/index.md)、[`Locale`](./Locale/index.md)、[`LongSummaryStatistics`](./LongSummaryStatistics/index.md)、[`MissingFormatArgumentException`](./MissingFormatArgumentException/index.md)、[`MissingFormatWidthException`](./MissingFormatWidthException/index.md)、[`MissingResourceException`](./MissingResourceException/index.md)、[`NoSuchElementException`](./NoSuchElementException/index.md)、[`Objects`](./Objects/index.md)、[`Observable`](./Observable/index.md)、[`Optional`](./Optional/index.md)、[`OptionalDouble`](./OptionalDouble/index.md)、[`OptionalInt`](./OptionalInt/index.md)、[`OptionalLong`](./OptionalLong/index.md)、[`PriorityQueue`](./PriorityQueue/index.md)、[`Properties`](./Properties/index.md)、[`PropertyPermission`](./PropertyPermission/index.md)、[`PropertyResourceBundle`](./PropertyResourceBundle/index.md)、[`Random`](./Random/index.md)、[`ResourceBundle`](./ResourceBundle/index.md)、[`Scanner`](./Scanner/index.md)、[`ServiceConfigurationError`](./ServiceConfigurationError/index.md)、[`ServiceLoader`](./ServiceLoader/index.md)、[`SimpleTimeZone`](./SimpleTimeZone/index.md)、[`Spliterators`](./Spliterators/index.md)、[`SplittableRandom`](./SplittableRandom/index.md)、[`Stack`](./Stack/index.md)、[`StringJoiner`](./StringJoiner/index.md)、[`StringTokenizer`](./StringTokenizer/index.md)、[`TimeZone`](./TimeZone/index.md)、[`Timer`](./Timer/index.md)、[`TimerTask`](./TimerTask/index.md)、[`TooManyListenersException`](./TooManyListenersException/index.md)、[`TreeMap`](./TreeMap/index.md)、[`TreeSet`](./TreeSet/index.md)、[`UUID`](./UUID/index.md)、[`UnknownFormatConversionException`](./UnknownFormatConversionException/index.md)、[`UnknownFormatFlagsException`](./UnknownFormatFlagsException/index.md)、[`Vector`](./Vector/index.md)、[`WeakHashMap`](./WeakHashMap/index.md)
