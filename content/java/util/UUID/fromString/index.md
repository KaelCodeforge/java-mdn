---
title: fromString()
compat: java.util.UUID#fromString
---

# fromString()

```java
public static UUID fromString(String name)
```

## 描述

根据 `toString()` 方法描述的标准字符串表示创建一个 UUID。字符串必须由五个十六进制字段组成，用四个连字符分隔，形如 `8-4-4-4-12`，总共 36 个字符；十六进制字母大小写均可。

解析时每段都按十六进制数解码后拼回两个 `long`，因此不会校验版本、变体是否合法，也不会做别的格式修正。解析结果与用相同两个 `long` 调用构造器得到的 UUID 相等。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>指定 UUID 的字符串。</dd>
</dl>

## 返回值

返回具有指定值的 `UUID`，类型为 `UUID`；相同字符串总是得到相等的 UUID。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `name` 不符合 `toString` 描述的标准表示，例如连字符分隔后不是 5 段，或某段包含非法十六进制字符 | `IllegalArgumentException`（非法十六进制字符时实际抛出的是它的子类 `NumberFormatException`） |

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#fromString-basic -->
```java
UUID parsed = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
System.out.println("解析后 -> " + parsed);
// => 解析后 -> 123e4567-e89b-12d3-a456-426614174000
System.out.println("与构造器结果一致 -> " + parsed.equals(new UUID(0x123e4567e89b12d3L, 0xa456426614174000L)));
// => 与构造器结果一致 -> true
String[] bad = {"123e4567-e89b-12d3-a456", "not-a-uuid", "123e4567-e89b-12d3-a456-42661417400g"};
for (String each : bad) {
    try {
        UUID.fromString(each);
    } catch (IllegalArgumentException ex) {
        System.out.println("非法输入 [" + each + "] -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 非法输入 [123e4567-e89b-12d3-a456] -> IllegalArgumentException: Invalid UUID string: 123e4567-e89b-12d3-a456
// => 非法输入 [not-a-uuid] -> IllegalArgumentException: Invalid UUID string: not-a-uuid
// => 非法输入 [123e4567-e89b-12d3-a456-42661417400g] -> NumberFormatException: For input string: "42661417400g"
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#fromString}}

## 参见

- {{Jref java.util.UUID#toString}} —— 格式定义与反向转换
- {{Jref java.util.UUID#UUID}} —— 直接由两个 long 构造
- [`UUID`](../index.md) —— 这个类的全部成员
