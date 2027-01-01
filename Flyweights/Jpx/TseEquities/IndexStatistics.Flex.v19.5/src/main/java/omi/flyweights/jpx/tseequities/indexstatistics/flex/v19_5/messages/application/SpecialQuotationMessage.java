package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.UnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.TextView;

/**
 * Represents the SpecialQuotationMessage message from the IndexStatistics protocol.
 *
 * <p>
 * In this tag, special quotation (S.Q.) information will be set. This data appears as part of index data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpecialQuotationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Special Quotation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #reserved2()} starts, from the message's start.
     */
    public static final int RESERVED_2_OFFSET = 0;

    /**
     * Where {@link #sqType()} starts, from the message's start.
     */
    public static final int SQ_TYPE_OFFSET = 2;

    /**
     * Where {@link #unitFlag()} starts, from the message's start.
     */
    public static final int UNIT_FLAG_OFFSET = 6;

    /**
     * Where {@link #indexValue()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_OFFSET = 7;

    /**
     * The decimal places of {@link #indexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_VALUE_DECIMALS = 4;

    /**
     * Where {@link #sign()} starts, from the message's start.
     */
    public static final int SIGN_OFFSET = 21;

    /**
     * Where {@link #timeC6Hhmmss()} starts, from the message's start.
     */
    public static final int TIME_C6_HHMMSS_OFFSET = 22;

    /**
     * Where {@link #reserved1()} starts, from the message's start.
     */
    public static final int RESERVED_1_OFFSET = 28;

    private final TextView reserved2View = new TextView(2, (byte) ' ', true, true);

    private final TextView sqTypeView = new TextView(4, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpecialQuotationMessage() {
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
     * Indicates the type of S.Q.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sqType() {
        return sqTypeView.wrap(buffer, offset + SQ_TYPE_OFFSET);
    }

    /**
     * Indicates the type of S.Q.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sqTypeRaw() {
        return (Codec.getIntBE(buffer, offset + SQ_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #unitFlagRaw()}
     */
    public UnitFlag unitFlag() {
        return UnitFlag.get(unitFlagRaw());
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value as it was sent
     */
    public char unitFlagRaw() {
        return (char) (buffer.getByte(offset + UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the opening price of the index. Unit used for computation: 1/100 (the second decimal places will be set)
     *
     * @return the raw integer, the value times ten to the power of INDEX_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long indexValue() {
        return Codec.getTextDecimal(buffer, offset + INDEX_VALUE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #signRaw()}
     */
    public Sign sign() {
        return Sign.get(signRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char signRaw() {
        return (char) (buffer.getByte(offset + SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time at which the opening price was computed.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeC6Hhmmss() {
        return Codec.getClock(buffer, offset + TIME_C6_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * This item is reserved for future use.
     *
     * @return the character
     */
    public char reserved1() {
        return (char) (buffer.getByte(offset + RESERVED_1_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved2=").append(reserved2());
        builder.append(", sqType=").append(sqType());
        UnitFlag unitFlag = unitFlag();
        if (unitFlag == null) {
            builder.append(", unitFlag=").append(unitFlagRaw());
        }
        else {
            builder.append(", unitFlag=").append(unitFlag.name());
        }
        builder.append(", indexValue=");
        Codec.appendText(builder, buffer, offset + INDEX_VALUE_OFFSET, 14);
        Sign sign = sign();
        if (sign == null) {
            builder.append(", sign=").append(signRaw());
        }
        else {
            builder.append(", sign=").append(sign.name());
        }
        builder.append(", timeC6Hhmmss=");
        Codec.appendText(builder, buffer, offset + TIME_C6_HHMMSS_OFFSET, 6);
        builder.append(", reserved1=").append(reserved1());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
