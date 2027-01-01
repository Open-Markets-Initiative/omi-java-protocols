package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.TypeOfCancellation;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the GlobalCancellation message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GlobalCancellation extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Global Cancellation";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #typeOfCancellation()} starts, from the message's start.
     */
    public static final int TYPE_OF_CANCELLATION_OFFSET = 2;

    /**
     * Where {@link #mmCatUserTime()} starts, from the message's start.
     */
    public static final int MM_CAT_USER_TIME_OFFSET = 3;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView mmCatUserTimeView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GlobalCancellation() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Type of cancellation A: All L: Locked O: OrdersOnly Q: QuotesOnly
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfCancellationRaw()}
     */
    public TypeOfCancellation typeOfCancellation() {
        return TypeOfCancellation.get(typeOfCancellationRaw());
    }

    /**
     * Type of cancellation A: All L: Locked O: OrdersOnly Q: QuotesOnly
     *
     * @return the value as it was sent
     */
    public char typeOfCancellationRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_CANCELLATION_OFFSET) & 0xFF);
    }

    /**
     * Time at which Market Maker sent their Bulk Quote message to BOX, represented in number of nanoseconds since midnight of the current day, use Eastern Time zone. Must be left blank if not used. BOX will not do any validation of the value provided. The Base62 character set is: “0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ abcdefghijklmnopqrstuvwxyz” Any other character is evaluated as 0.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmCatUserTime() {
        return mmCatUserTimeView.wrap(buffer, offset + MM_CAT_USER_TIME_OFFSET);
    }

    /**
     * Time at which Market Maker sent their Bulk Quote message to BOX, represented in number of nanoseconds since midnight of the current day, use Eastern Time zone. Must be left blank if not used. BOX will not do any validation of the value provided. The Base62 character set is: “0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ abcdefghijklmnopqrstuvwxyz” Any other character is evaluated as 0.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmCatUserTimeRaw() {
        return Codec.getLongBE(buffer, offset + MM_CAT_USER_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("group=").append(group());
        TypeOfCancellation typeOfCancellation = typeOfCancellation();
        if (typeOfCancellation == null) {
            builder.append(", typeOfCancellation=").append(typeOfCancellationRaw());
        }
        else {
            builder.append(", typeOfCancellation=").append(typeOfCancellation.name());
        }
        builder.append(", mmCatUserTime=").append(mmCatUserTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
