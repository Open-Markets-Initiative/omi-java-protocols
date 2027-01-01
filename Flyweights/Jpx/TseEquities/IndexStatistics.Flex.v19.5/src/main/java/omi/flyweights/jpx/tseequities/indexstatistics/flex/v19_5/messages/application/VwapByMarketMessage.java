package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.SecondSign;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.SecondUnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.UnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.TextView;

/**
 * Represents the VwapByMarketMessage message from the IndexStatistics protocol.
 *
 * <p>
 * In this tag, volume weighted average price (VWAP) information for each market (issue classification) will be set. This data appears as part of a statistics message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VwapByMarketMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Vwap By Market Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #outputTime()} starts, from the message's start.
     */
    public static final int OUTPUT_TIME_OFFSET = 2;

    /**
     * Where {@link #issueClassificationCode()} starts, from the message's start.
     */
    public static final int ISSUE_CLASSIFICATION_CODE_OFFSET = 8;

    /**
     * Where {@link #unitFlag()} starts, from the message's start.
     */
    public static final int UNIT_FLAG_OFFSET = 12;

    /**
     * Where {@link #vwapByMarketValue()} starts, from the message's start.
     */
    public static final int VWAP_BY_MARKET_VALUE_OFFSET = 13;

    /**
     * The decimal places of {@link #vwapByMarketValue()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_BY_MARKET_VALUE_DECIMALS = 4;

    /**
     * Where {@link #sign()} starts, from the message's start.
     */
    public static final int SIGN_OFFSET = 27;

    /**
     * Where {@link #vwapByMarketReserved()} starts, from the message's start.
     */
    public static final int VWAP_BY_MARKET_RESERVED_OFFSET = 28;

    /**
     * Where {@link #secondUnitFlag()} starts, from the message's start.
     */
    public static final int SECOND_UNIT_FLAG_OFFSET = 29;

    /**
     * Where {@link #dayOnDayComparison()} starts, from the message's start.
     */
    public static final int DAY_ON_DAY_COMPARISON_OFFSET = 30;

    /**
     * The decimal places of {@link #dayOnDayComparison()}: its raw integer is the value times ten to this power.
     */
    public static final int DAY_ON_DAY_COMPARISON_DECIMALS = 4;

    /**
     * Where {@link #secondSign()} starts, from the message's start.
     */
    public static final int SECOND_SIGN_OFFSET = 44;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView issueClassificationCodeView = new TextView(4, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VwapByMarketMessage() {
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
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the time of computation.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long outputTime() {
        return Codec.getClock(buffer, offset + OUTPUT_TIME_OFFSET, 6, "hhii");
    }

    /**
     * Indicates the issue classification code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueClassificationCode() {
        return issueClassificationCodeView.wrap(buffer, offset + ISSUE_CLASSIFICATION_CODE_OFFSET);
    }

    /**
     * Indicates the issue classification code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueClassificationCodeRaw() {
        return (Codec.getIntBE(buffer, offset + ISSUE_CLASSIFICATION_CODE_OFFSET) & 0xFFFFFFFFL);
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
     * Indicates the VWAP by market. Unit used for computation: 1/100 yen
     *
     * @return the raw integer, the value times ten to the power of VWAP_BY_MARKET_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long vwapByMarketValue() {
        return Codec.getTextDecimal(buffer, offset + VWAP_BY_MARKET_VALUE_OFFSET, 14, 4, false);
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
     * This item is reserved for future use.
     *
     * @return the character
     */
    public char vwapByMarketReserved() {
        return (char) (buffer.getByte(offset + VWAP_BY_MARKET_RESERVED_OFFSET) & 0xFF);
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #secondUnitFlagRaw()}
     */
    public SecondUnitFlag secondUnitFlag() {
        return SecondUnitFlag.get(secondUnitFlagRaw());
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value as it was sent
     */
    public char secondUnitFlagRaw() {
        return (char) (buffer.getByte(offset + SECOND_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the change in the total market value (after adjustment) from the previous day.
     *
     * @return the raw integer, the value times ten to the power of DAY_ON_DAY_COMPARISON_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long dayOnDayComparison() {
        return Codec.getTextDecimal(buffer, offset + DAY_ON_DAY_COMPARISON_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #secondSignRaw()}
     */
    public SecondSign secondSign() {
        return SecondSign.get(secondSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char secondSignRaw() {
        return (char) (buffer.getByte(offset + SECOND_SIGN_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", outputTime=");
        Codec.appendText(builder, buffer, offset + OUTPUT_TIME_OFFSET, 6);
        builder.append(", issueClassificationCode=").append(issueClassificationCode());
        UnitFlag unitFlag = unitFlag();
        if (unitFlag == null) {
            builder.append(", unitFlag=").append(unitFlagRaw());
        }
        else {
            builder.append(", unitFlag=").append(unitFlag.name());
        }
        builder.append(", vwapByMarketValue=");
        Codec.appendText(builder, buffer, offset + VWAP_BY_MARKET_VALUE_OFFSET, 14);
        Sign sign = sign();
        if (sign == null) {
            builder.append(", sign=").append(signRaw());
        }
        else {
            builder.append(", sign=").append(sign.name());
        }
        builder.append(", vwapByMarketReserved=").append(vwapByMarketReserved());
        SecondUnitFlag secondUnitFlag = secondUnitFlag();
        if (secondUnitFlag == null) {
            builder.append(", secondUnitFlag=").append(secondUnitFlagRaw());
        }
        else {
            builder.append(", secondUnitFlag=").append(secondUnitFlag.name());
        }
        builder.append(", dayOnDayComparison=");
        Codec.appendText(builder, buffer, offset + DAY_ON_DAY_COMPARISON_OFFSET, 14);
        SecondSign secondSign = secondSign();
        if (secondSign == null) {
            builder.append(", secondSign=").append(secondSignRaw());
        }
        else {
            builder.append(", secondSign=").append(secondSign.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
