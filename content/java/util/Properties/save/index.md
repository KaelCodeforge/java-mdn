---
title: save()
compat: java.util.Properties#save
---

# save()

```java
public void save(java.io.OutputStream outputStream, String comments)
```

## 描述

`Properties` 的 **`save`** 调用 `store(OutputStream out, String comments)`，并**抑制**抛出的 `IOException`。

该方法已废弃：保存属性列表时如果发生 I/O 错误，它不会抛出 `IOException`，调用方无从得知写入失败。保存属性列表应改用 {{Jref java.util.Properties#store-OutputStream-String}} 或 {{Jref java.util.Properties#storeToXML-OutputStream-String}}。

写出的格式与 `store(OutputStream, String)` 相同：注释行、日期注释行以及每条 `key=value`，字节按 ISO 8859-1 编码。

## 参数

<dl class="api-list">
<dt><code>outputStream</code></dt>
<dd>接收属性列表的输出流。</dd>
<dt><code>comments</code></dt>
<dd>对属性列表的描述，作为注释写出；可以为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本 `Properties` 对象包含任何不是 `String` 的键或值 | `ClassCastException` |

写入过程中产生的 `IOException` 会被本方法吞掉，不会向调用方抛出。

## 示例

**写出属性**

<!-- doctest java/util/Properties/PropertiesJob067.java#save-basic -->
```java
Properties saveProps = new Properties();
saveProps.setProperty("user", "alice");
saveProps.setProperty("role", "admin");
ByteArrayOutputStream saveOut = new ByteArrayOutputStream();
saveProps.save(saveOut, "saved config");
String saveText = saveOut.toString("ISO-8859-1");
System.out.println("注释行存在: " + saveText.contains("#saved config"));
// => 注释行存在: true
for (String line : nonCommentLines(saveText)) {
    System.out.println(line);
// => role=admin
// => user=alice
}
```
<!-- /doctest -->

**吞掉 `IOException`**

<!-- doctest java/util/Properties/PropertiesJob067.java#save-suppress -->
```java
Properties saveSilent = new Properties();
saveSilent.setProperty("a", "1");
OutputStream failingOut = new OutputStream() {
    @Override
    public void write(int b) throws IOException {
        throw new IOException("write failed");
    }
};
saveSilent.save(failingOut, "demo");
System.out.println("save 吞掉 IOException，调用正常返回");
// => save 吞掉 IOException，调用正常返回
```
<!-- /doctest -->

**含非字符串键时的异常**

<!-- doctest java/util/Properties/PropertiesJob067.java#save-non-string -->
```java
Properties saveBad = new Properties();
saveBad.put(1, "x");
try {
    saveBad.save(new ByteArrayOutputStream(), "demo");
} catch (ClassCastException e) {
    System.out.println("非 String 键 -> " + e.getClass().getSimpleName());
// => 非 String 键 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Properties#save}}

## 参见

- {{Jref java.util.Properties#store-OutputStream-String}} —— 推荐的保存方式，IOException 会正常抛出
- {{Jref java.util.Properties#storeToXML-OutputStream-String}} —— 以 XML 格式保存
- [`Properties`](../index.md) —— 这个类型的全部成员
