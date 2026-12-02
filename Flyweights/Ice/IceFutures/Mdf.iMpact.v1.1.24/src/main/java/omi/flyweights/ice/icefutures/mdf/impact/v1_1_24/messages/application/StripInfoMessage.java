package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.TextView;

/**
 * Represents the StripInfoMessage message from the Mdf protocol.
 *
 * <p>
 * This message will be sent out if there is strip date change during the trading session. If client does not care about strip date changes, client should ignore these messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StripInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strip Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * Where {@link #oldStripId()} starts, from the message's start.
     */
    public static final int OLD_STRIP_ID_OFFSET = 0;

    /**
     * Where {@link #stripType()} starts, from the message's start.
     */
    public static final int STRIP_TYPE_OFFSET = 2;

    /**
     * Where {@link #beginYear()} starts, from the message's start.
     */
    public static final int BEGIN_YEAR_OFFSET = 22;

    /**
     * Where {@link #beginMonth()} starts, from the message's start.
     */
    public static final int BEGIN_MONTH_OFFSET = 24;

    /**
     * Where {@link #beginDay()} starts, from the message's start.
     */
    public static final int BEGIN_DAY_OFFSET = 26;

    /**
     * Where {@link #endYear()} starts, from the message's start.
     */
    public static final int END_YEAR_OFFSET = 28;

    /**
     * Where {@link #endMonth()} starts, from the message's start.
     */
    public static final int END_MONTH_OFFSET = 30;

    /**
     * Where {@link #endDay()} starts, from the message's start.
     */
    public static final int END_DAY_OFFSET = 32;

    /**
     * Where {@link #stripInfo()} starts, from the message's start.
     */
    public static final int STRIP_INFO_OFFSET = 34;

    /**
     * Where {@link #stripId()} starts, from the message's start.
     */
    public static final int STRIP_ID_OFFSET = 84;

    private final TextView stripTypeView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView stripInfoView = new TextView(50, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StripInfoMessage() {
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
     * Not used. Kept here for backward compatibility. Client should use the new 4-byte StripID field.
     *
     * @return the value
     */
    public short oldStripId() {
        return Codec.getShortBE(buffer, offset + OLD_STRIP_ID_OFFSET);
    }

    /**
     * Strip Type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stripType() {
        return stripTypeView.wrap(buffer, offset + STRIP_TYPE_OFFSET);
    }

    /**
     * 4 digit year
     *
     * @return the value
     */
    public short beginYear() {
        return Codec.getShortBE(buffer, offset + BEGIN_YEAR_OFFSET);
    }

    /**
     * Month range 1-12
     *
     * @return the value
     */
    public short beginMonth() {
        return Codec.getShortBE(buffer, offset + BEGIN_MONTH_OFFSET);
    }

    /**
     * Begin Day
     *
     * @return the value
     */
    public short beginDay() {
        return Codec.getShortBE(buffer, offset + BEGIN_DAY_OFFSET);
    }

    /**
     * 4 digit year
     *
     * @return the value
     */
    public short endYear() {
        return Codec.getShortBE(buffer, offset + END_YEAR_OFFSET);
    }

    /**
     * Month range 1-12
     *
     * @return the value
     */
    public short endMonth() {
        return Codec.getShortBE(buffer, offset + END_MONTH_OFFSET);
    }

    /**
     * End Day
     *
     * @return the value
     */
    public short endDay() {
        return Codec.getShortBE(buffer, offset + END_DAY_OFFSET);
    }

    /**
     * Strip Info
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stripInfo() {
        return stripInfoView.wrap(buffer, offset + STRIP_INFO_OFFSET);
    }

    /**
     * StripID
     *
     * @return the value
     */
    public int stripId() {
        return Codec.getIntBE(buffer, offset + STRIP_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("oldStripId=").append(oldStripId());
        builder.append(", stripType=").append(stripType());
        builder.append(", beginYear=").append(beginYear());
        builder.append(", beginMonth=").append(beginMonth());
        builder.append(", beginDay=").append(beginDay());
        builder.append(", endYear=").append(endYear());
        builder.append(", endMonth=").append(endMonth());
        builder.append(", endDay=").append(endDay());
        builder.append(", stripInfo=").append(stripInfo());
        builder.append(", stripId=").append(stripId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
