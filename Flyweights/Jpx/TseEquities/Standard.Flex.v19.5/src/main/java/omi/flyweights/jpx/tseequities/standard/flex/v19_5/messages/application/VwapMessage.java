package omi.flyweights.jpx.tseequities.standard.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.standard.flex.v19_5.enums.LotSizeUnitFlag;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.standard.flex.v19_5.types.TextView;

/**
 * Represents the VwapMessage message from the Standard protocol.
 *
 * <p>
 * In this tag, by-issue Volume Weighted Stock Price average (VWAP) Information is set. This tag appears as part of realtime data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VwapMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Vwap Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #allDayVwapReserved()} starts, from the message's start.
     */
    public static final int ALL_DAY_VWAP_RESERVED_OFFSET = 2;

    /**
     * Where {@link #allDayVwapLotSizeUnitFlag()} starts, from the message's start.
     */
    public static final int ALL_DAY_VWAP_LOT_SIZE_UNIT_FLAG_OFFSET = 3;

    /**
     * Where {@link #allDayVwapValue()} starts, from the message's start.
     */
    public static final int ALL_DAY_VWAP_VALUE_OFFSET = 4;

    /**
     * The decimal places of {@link #allDayVwapValue()}: its raw integer is the value times ten to this power.
     */
    public static final int ALL_DAY_VWAP_VALUE_DECIMALS = 4;

    /**
     * Where {@link #allDayVwapSign()} starts, from the message's start.
     */
    public static final int ALL_DAY_VWAP_SIGN_OFFSET = 18;

    /**
     * Where {@link #allDayVwapTime()} starts, from the message's start.
     */
    public static final int ALL_DAY_VWAP_TIME_OFFSET = 19;

    /**
     * Where {@link #allDayVwapSecondReserved()} starts, from the message's start.
     */
    public static final int ALL_DAY_VWAP_SECOND_RESERVED_OFFSET = 25;

    /**
     * Where {@link #currentSessionVwapReserved()} starts, from the message's start.
     */
    public static final int CURRENT_SESSION_VWAP_RESERVED_OFFSET = 26;

    /**
     * Where {@link #currentSessionVwapLotSizeUnitFlag()} starts, from the message's start.
     */
    public static final int CURRENT_SESSION_VWAP_LOT_SIZE_UNIT_FLAG_OFFSET = 27;

    /**
     * Where {@link #currentSessionVwapValue()} starts, from the message's start.
     */
    public static final int CURRENT_SESSION_VWAP_VALUE_OFFSET = 28;

    /**
     * The decimal places of {@link #currentSessionVwapValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CURRENT_SESSION_VWAP_VALUE_DECIMALS = 4;

    /**
     * Where {@link #currentSessionVwapSign()} starts, from the message's start.
     */
    public static final int CURRENT_SESSION_VWAP_SIGN_OFFSET = 42;

    /**
     * Where {@link #currentSessionVwapTime()} starts, from the message's start.
     */
    public static final int CURRENT_SESSION_VWAP_TIME_OFFSET = 43;

    /**
     * Where {@link #currentSessionVwapSecondReserved()} starts, from the message's start.
     */
    public static final int CURRENT_SESSION_VWAP_SECOND_RESERVED_OFFSET = 49;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VwapMessage() {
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
     * This item is reserved.
     *
     * @return the character
     */
    public char allDayVwapReserved() {
        return (char) (buffer.getByte(offset + ALL_DAY_VWAP_RESERVED_OFFSET) & 0xFF);
    }

    /**
     * Indicates the lot size unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #allDayVwapLotSizeUnitFlagRaw()}
     */
    public LotSizeUnitFlag allDayVwapLotSizeUnitFlag() {
        return LotSizeUnitFlag.get(allDayVwapLotSizeUnitFlagRaw());
    }

    /**
     * Indicates the lot size unit flag.
     *
     * @return the value as it was sent
     */
    public char allDayVwapLotSizeUnitFlagRaw() {
        return (char) (buffer.getByte(offset + ALL_DAY_VWAP_LOT_SIZE_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the All-Day VWAP.
     *
     * @return the raw integer, the value times ten to the power of ALL_DAY_VWAP_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long allDayVwapValue() {
        return Codec.getTextDecimal(buffer, offset + ALL_DAY_VWAP_VALUE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates sign.
     *
     * @return the value, or null when the protocol declares none for {@link #allDayVwapSignRaw()}
     */
    public Sign allDayVwapSign() {
        return Sign.get(allDayVwapSignRaw());
    }

    /**
     * Indicates sign.
     *
     * @return the value as it was sent
     */
    public char allDayVwapSignRaw() {
        return (char) (buffer.getByte(offset + ALL_DAY_VWAP_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time at which the current price, Special Quote price or Sequential Trade Quote price of the relevant issue, which is subject to computation of Direct and Final yield, occurred or changed.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long allDayVwapTime() {
        return Codec.getClock(buffer, offset + ALL_DAY_VWAP_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char allDayVwapSecondReserved() {
        return (char) (buffer.getByte(offset + ALL_DAY_VWAP_SECOND_RESERVED_OFFSET) & 0xFF);
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char currentSessionVwapReserved() {
        return (char) (buffer.getByte(offset + CURRENT_SESSION_VWAP_RESERVED_OFFSET) & 0xFF);
    }

    /**
     * Indicates the lot size unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #currentSessionVwapLotSizeUnitFlagRaw()}
     */
    public LotSizeUnitFlag currentSessionVwapLotSizeUnitFlag() {
        return LotSizeUnitFlag.get(currentSessionVwapLotSizeUnitFlagRaw());
    }

    /**
     * Indicates the lot size unit flag.
     *
     * @return the value as it was sent
     */
    public char currentSessionVwapLotSizeUnitFlagRaw() {
        return (char) (buffer.getByte(offset + CURRENT_SESSION_VWAP_LOT_SIZE_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Current-Session VWAP.
     *
     * @return the raw integer, the value times ten to the power of CURRENT_SESSION_VWAP_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long currentSessionVwapValue() {
        return Codec.getTextDecimal(buffer, offset + CURRENT_SESSION_VWAP_VALUE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates sign.
     *
     * @return the value, or null when the protocol declares none for {@link #currentSessionVwapSignRaw()}
     */
    public Sign currentSessionVwapSign() {
        return Sign.get(currentSessionVwapSignRaw());
    }

    /**
     * Indicates sign.
     *
     * @return the value as it was sent
     */
    public char currentSessionVwapSignRaw() {
        return (char) (buffer.getByte(offset + CURRENT_SESSION_VWAP_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time at which the current price, Special Quote price or Sequential Trade Quote price of the relevant issue, which is subject to computation of Direct and Final yield, occurred or changed.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long currentSessionVwapTime() {
        return Codec.getClock(buffer, offset + CURRENT_SESSION_VWAP_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char currentSessionVwapSecondReserved() {
        return (char) (buffer.getByte(offset + CURRENT_SESSION_VWAP_SECOND_RESERVED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", allDayVwapReserved=").append(allDayVwapReserved());
        LotSizeUnitFlag allDayVwapLotSizeUnitFlag = allDayVwapLotSizeUnitFlag();
        if (allDayVwapLotSizeUnitFlag == null) {
            builder.append(", allDayVwapLotSizeUnitFlag=").append(allDayVwapLotSizeUnitFlagRaw());
        }
        else {
            builder.append(", allDayVwapLotSizeUnitFlag=").append(allDayVwapLotSizeUnitFlag.name());
        }
        builder.append(", allDayVwapValue=");
        Codec.appendText(builder, buffer, offset + ALL_DAY_VWAP_VALUE_OFFSET, 14);
        Sign allDayVwapSign = allDayVwapSign();
        if (allDayVwapSign == null) {
            builder.append(", allDayVwapSign=").append(allDayVwapSignRaw());
        }
        else {
            builder.append(", allDayVwapSign=").append(allDayVwapSign.name());
        }
        builder.append(", allDayVwapTime=");
        Codec.appendText(builder, buffer, offset + ALL_DAY_VWAP_TIME_OFFSET, 6);
        builder.append(", allDayVwapSecondReserved=").append(allDayVwapSecondReserved());
        builder.append(", currentSessionVwapReserved=").append(currentSessionVwapReserved());
        LotSizeUnitFlag currentSessionVwapLotSizeUnitFlag = currentSessionVwapLotSizeUnitFlag();
        if (currentSessionVwapLotSizeUnitFlag == null) {
            builder.append(", currentSessionVwapLotSizeUnitFlag=").append(currentSessionVwapLotSizeUnitFlagRaw());
        }
        else {
            builder.append(", currentSessionVwapLotSizeUnitFlag=").append(currentSessionVwapLotSizeUnitFlag.name());
        }
        builder.append(", currentSessionVwapValue=");
        Codec.appendText(builder, buffer, offset + CURRENT_SESSION_VWAP_VALUE_OFFSET, 14);
        Sign currentSessionVwapSign = currentSessionVwapSign();
        if (currentSessionVwapSign == null) {
            builder.append(", currentSessionVwapSign=").append(currentSessionVwapSignRaw());
        }
        else {
            builder.append(", currentSessionVwapSign=").append(currentSessionVwapSign.name());
        }
        builder.append(", currentSessionVwapTime=");
        Codec.appendText(builder, buffer, offset + CURRENT_SESSION_VWAP_TIME_OFFSET, 6);
        builder.append(", currentSessionVwapSecondReserved=").append(currentSessionVwapSecondReserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
