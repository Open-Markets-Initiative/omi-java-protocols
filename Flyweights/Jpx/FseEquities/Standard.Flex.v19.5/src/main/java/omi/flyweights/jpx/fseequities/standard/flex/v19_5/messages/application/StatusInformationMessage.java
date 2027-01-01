package omi.flyweights.jpx.fseequities.standard.flex.v19_5.messages.application;

import omi.flyweights.jpx.fseequities.standard.flex.v19_5.enums.ChangeFlag;
import omi.flyweights.jpx.fseequities.standard.flex.v19_5.enums.ShortSellingRegulationFlag;
import omi.flyweights.jpx.fseequities.standard.flex.v19_5.types.Codec;
import omi.flyweights.jpx.fseequities.standard.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.fseequities.standard.flex.v19_5.types.Message;
import omi.flyweights.jpx.fseequities.standard.flex.v19_5.types.TextView;

/**
 * Represents the StatusInformationMessage message from the Standard protocol.
 *
 * <p>
 * In this tag, status information (Issue Status, Status Flag and Short Selling Regulation Flag) is set. This tag appears as part of realtime data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatusInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Status Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #reserved2()} starts, from the message's start.
     */
    public static final int RESERVED_2_OFFSET = 0;

    /**
     * Where {@link #changeFlag()} starts, from the message's start.
     */
    public static final int CHANGE_FLAG_OFFSET = 2;

    /**
     * Where {@link #issueStatus()} starts, from the message's start.
     */
    public static final int ISSUE_STATUS_OFFSET = 3;

    /**
     * Where {@link #statusFlag()} starts, from the message's start.
     */
    public static final int STATUS_FLAG_OFFSET = 5;

    /**
     * Where {@link #shortSellingRegulationFlag()} starts, from the message's start.
     */
    public static final int SHORT_SELLING_REGULATION_FLAG_OFFSET = 7;

    /**
     * Where {@link #preciseTime()} starts, from the message's start.
     */
    public static final int PRECISE_TIME_OFFSET = 8;

    /**
     * Where {@link #reserved4()} starts, from the message's start.
     */
    public static final int RESERVED_4_OFFSET = 20;

    private final TextView reserved2View = new TextView(2, (byte) ' ', true, true);

    private final TextView issueStatusView = new TextView(2, (byte) ' ', true, true);

    private final TextView statusFlagView = new TextView(2, (byte) ' ', true, true);

    private final TextView reserved4View = new TextView(4, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatusInformationMessage() {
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
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved2() {
        return reserved2View.wrap(buffer, offset + RESERVED_2_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reserved2Raw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_2_OFFSET) & 0xFFFFL);
    }

    /**
     * For issue status, status flag or short selling regulation flag, indicates whether this has changed or not.
     *
     * @return the value, or null when the protocol declares none for {@link #changeFlagRaw()}
     */
    public ChangeFlag changeFlag() {
        return ChangeFlag.get(changeFlagRaw());
    }

    /**
     * For issue status, status flag or short selling regulation flag, indicates whether this has changed or not.
     *
     * @return the value as it was sent
     */
    public char changeFlagRaw() {
        return (char) (buffer.getByte(offset + CHANGE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates issue status.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueStatus() {
        return issueStatusView.wrap(buffer, offset + ISSUE_STATUS_OFFSET);
    }

    /**
     * Indicates issue status.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueStatusRaw() {
        return (Codec.getShortBE(buffer, offset + ISSUE_STATUS_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the status of the trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView statusFlag() {
        return statusFlagView.wrap(buffer, offset + STATUS_FLAG_OFFSET);
    }

    /**
     * Indicates the status of the trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long statusFlagRaw() {
        return (Codec.getShortBE(buffer, offset + STATUS_FLAG_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates whether short selling regulation applies or not.
     *
     * @return the value, or null when the protocol declares none for {@link #shortSellingRegulationFlagRaw()}
     */
    public ShortSellingRegulationFlag shortSellingRegulationFlag() {
        return ShortSellingRegulationFlag.get(shortSellingRegulationFlagRaw());
    }

    /**
     * Indicates whether short selling regulation applies or not.
     *
     * @return the value as it was sent
     */
    public char shortSellingRegulationFlagRaw() {
        return (char) (buffer.getByte(offset + SHORT_SELLING_REGULATION_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the changed time of Status Change Information.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long preciseTime() {
        return Codec.getClock(buffer, offset + PRECISE_TIME_OFFSET, 12, "hhiissffffff");
    }

    /**
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved4() {
        return reserved4View.wrap(buffer, offset + RESERVED_4_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reserved4Raw() {
        return (Codec.getIntBE(buffer, offset + RESERVED_4_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved2=").append(reserved2());
        ChangeFlag changeFlag = changeFlag();
        if (changeFlag == null) {
            builder.append(", changeFlag=").append(changeFlagRaw());
        }
        else {
            builder.append(", changeFlag=").append(changeFlag.name());
        }
        builder.append(", issueStatus=").append(issueStatus());
        builder.append(", statusFlag=").append(statusFlag());
        ShortSellingRegulationFlag shortSellingRegulationFlag = shortSellingRegulationFlag();
        if (shortSellingRegulationFlag == null) {
            builder.append(", shortSellingRegulationFlag=").append(shortSellingRegulationFlagRaw());
        }
        else {
            builder.append(", shortSellingRegulationFlag=").append(shortSellingRegulationFlag.name());
        }
        builder.append(", preciseTime=");
        Codec.appendText(builder, buffer, offset + PRECISE_TIME_OFFSET, 12);
        builder.append(", reserved4=").append(reserved4());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
