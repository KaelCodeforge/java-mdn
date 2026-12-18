import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/** UUID 各成员示例：固定字符串保证输出确定，随机 UUID 只打印它的类型属性 */
public class UuidJob063 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        UUID overview = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        System.out.println("fromString -> " + overview);
        System.out.println("version -> " + overview.version() + "，variant -> " + overview.variant());
        System.out.println("timestamp -> " + overview.timestamp());
        System.out.println("toString 往返后 equals -> " + overview.equals(UUID.fromString(overview.toString())));

        section("UUID-constructor");
        UUID constructed = new UUID(0x123e4567e89b12d3L, 0xa456426614174000L);
        System.out.println("toString -> " + constructed);
        System.out.println("等于 fromString 解析结果 -> " + constructed.equals(UUID.fromString("123e4567-e89b-12d3-a456-426614174000")));
        System.out.println("version -> " + constructed.version() + "，variant -> " + constructed.variant());
        System.out.println("全零 -> " + new UUID(0L, 0L));

        section("clockSequence-v1");
        UUID timeBased = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        System.out.println("版本 1 的 clockSequence -> " + timeBased.clockSequence());
        try {
            UUID.randomUUID().clockSequence();
        } catch (UnsupportedOperationException ex) {
            System.out.println("非版本 1 UUID -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }

        section("compareTo-order");
        UUID u1 = UUID.fromString("00000000-0000-0000-0000-000000000001");
        UUID u2 = UUID.fromString("00000000-0000-0000-0000-000000000002");
        UUID u3 = UUID.fromString("00000000-0001-0000-0000-000000000000");
        System.out.println("u1.compareTo(u2) -> " + u1.compareTo(u2) + "（高位相同，再比低位）");
        System.out.println("u2.compareTo(u1) -> " + u2.compareTo(u1));
        System.out.println("u1.compareTo(u1) -> " + u1.compareTo(u1));
        System.out.println("u2.compareTo(u3) -> " + u2.compareTo(u3) + "（u3 高位更大，低位不参与）");
        List<UUID> sorted = new ArrayList<UUID>(Arrays.asList(u3, u2, u1));
        Collections.sort(sorted);
        System.out.println("排序后 -> " + sorted);

        section("equals-bits");
        UUID sameA = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        UUID sameB = UUID.fromString("123E4567-E89B-12D3-A456-426614174000");
        UUID other = UUID.fromString("123e4567-e89b-12d3-a456-426614174001");
        System.out.println("大小写不同但内容相同 -> " + sameA.equals(sameB));
        System.out.println("只在最低位不同 -> " + sameA.equals(other));
        System.out.println("与 null 比 -> " + sameA.equals(null));
        System.out.println("与字符串比 -> " + sameA.equals(sameA.toString()));

        section("fromString-basic");
        UUID parsed = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        System.out.println("解析后 -> " + parsed);
        System.out.println("与构造器结果一致 -> " + parsed.equals(new UUID(0x123e4567e89b12d3L, 0xa456426614174000L)));
        String[] bad = {"123e4567-e89b-12d3-a456", "not-a-uuid", "123e4567-e89b-12d3-a456-42661417400g"};
        for (String each : bad) {
            try {
                UUID.fromString(each);
            } catch (IllegalArgumentException ex) {
                System.out.println("非法输入 [" + each + "] -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
            }
        }

        section("getLeastSignificantBits-basic");
        UUID least = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        System.out.println("getLeastSignificantBits -> " + least.getLeastSignificantBits());
        System.out.println("十六进制 -> 0x" + Long.toHexString(least.getLeastSignificantBits()));
        System.out.println("等于构造器传入的第二个 long -> " + (least.getLeastSignificantBits() == 0xa456426614174000L));

        section("getMostSignificantBits-basic");
        UUID most = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        System.out.println("getMostSignificantBits -> " + most.getMostSignificantBits());
        System.out.println("十六进制 -> 0x" + Long.toHexString(most.getMostSignificantBits()));
        System.out.println("等于构造器传入的第一个 long -> " + (most.getMostSignificantBits() == 0x123e4567e89b12d3L));

        section("hashCode-basic");
        UUID h1 = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        UUID h2 = UUID.fromString("123E4567-E89B-12D3-A456-426614174000");
        long hilo = h1.getMostSignificantBits() ^ h1.getLeastSignificantBits();
        System.out.println("hashCode -> " + h1.hashCode());
        System.out.println("等于 ((int)(hilo >> 32)) ^ (int) hilo -> " + (((int) (hilo >> 32)) ^ (int) hilo));
        System.out.println("相同值的 hashCode 相等 -> " + (h1.hashCode() == h2.hashCode()));
        System.out.println("全零 UUID 的 hashCode -> " + new UUID(0L, 0L).hashCode());

        section("nameUUIDFromBytes-md5");
        UUID named = UUID.nameUUIDFromBytes("hello".getBytes(StandardCharsets.UTF_8));
        System.out.println("nameUUIDFromBytes(\"hello\") -> " + named);
        System.out.println("version -> " + named.version() + "，variant -> " + named.variant());
        UUID again = UUID.nameUUIDFromBytes("hello".getBytes(StandardCharsets.UTF_8));
        System.out.println("同样字节结果相同 -> " + named.equals(again));
        UUID another = UUID.nameUUIDFromBytes("hellp".getBytes(StandardCharsets.UTF_8));
        System.out.println("字节不同结果不同 -> " + (!named.equals(another)));

        section("node-v1");
        UUID timeUuid = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        System.out.println("node 十六进制 -> 0x" + Long.toHexString(timeUuid.node()));
        System.out.println("node 十进制 -> " + timeUuid.node());
        try {
            UUID.randomUUID().node();
        } catch (UnsupportedOperationException ex) {
            System.out.println("非版本 1 UUID -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }

        section("randomUUID-v4");
        UUID r1 = UUID.randomUUID();
        System.out.println("version -> " + r1.version());
        System.out.println("variant -> " + r1.variant());
        System.out.println("toString 长度 -> " + r1.toString().length());
        System.out.println("toString 能解析回相等的 UUID -> " + r1.equals(UUID.fromString(r1.toString())));

        section("timestamp-v1");
        UUID timeOnly = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");
        System.out.println("timestamp -> " + timeOnly.timestamp());
        System.out.println("从 1582-10-15 UTC 起的 100 纳秒数，为正 -> " + (timeOnly.timestamp() > 0));
        try {
            UUID.randomUUID().timestamp();
        } catch (UnsupportedOperationException ex) {
            System.out.println("非版本 1 UUID -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }

        section("toString-format");
        System.out.println("全零 -> " + new UUID(0L, 0L));
        UUID formatted = UUID.fromString("123E4567-E89B-12D3-A456-426614174000");
        System.out.println("大写输入解析后 toString -> " + formatted);
        String text = formatted.toString();
        System.out.println("长度 -> " + text.length() + "，连字符位置 -> " + text.charAt(8) + text.charAt(13) + text.charAt(18) + text.charAt(23));
        System.out.println("十六进制为小写 -> " + text.equals(text.toLowerCase()));

        section("variant-values");
        System.out.println("全零（NCS 保留） -> " + new UUID(0L, 0L).variant());
        System.out.println("IETF RFC 4122（randomUUID） -> " + UUID.randomUUID().variant());
        System.out.println("微软保留 -> " + new UUID(0L, 0xC000000000000000L).variant());
        System.out.println("未来保留 -> " + new UUID(0L, 0xE000000000000000L).variant());

        section("version-values");
        UUID v1 = UUID.fromString("00000000-0000-1000-8000-000000000000");
        UUID v2 = UUID.fromString("00000000-0000-2000-8000-000000000000");
        UUID v3 = UUID.nameUUIDFromBytes("hello".getBytes(StandardCharsets.UTF_8));
        UUID v4 = UUID.randomUUID();
        System.out.println("v1.version() -> " + v1.version());
        System.out.println("v2.version() -> " + v2.version());
        System.out.println("nameUUIDFromBytes 的 version -> " + v3.version());
        System.out.println("randomUUID 的 version -> " + v4.version());
    }
}
