package omi.flyweights.jpx.nseequities.standard.flex.v19_5.messages.application;

import omi.flyweights.jpx.nseequities.standard.flex.v19_5.enums.TradingVolumeTurnoverUnitFlag;
import omi.flyweights.jpx.nseequities.standard.flex.v19_5.types.Codec;
import omi.flyweights.jpx.nseequities.standard.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.nseequities.standard.flex.v19_5.types.Message;
import omi.flyweights.jpx.nseequities.standard.flex.v19_5.types.TextView;

/**
 * Represents the TurnoverMessage message from the Standard protocol.
 *
 * <p>
 * In this tag, by-issue Turnover Information is set. This tag appears as part of realtime data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TurnoverMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Turnover Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #turnoverInYenValueReserved()} starts, from the message's start.
     */
    public static final int TURNOVER_IN_YEN_VALUE_RESERVED_OFFSET = 2;

    /**
     * Where {@link #tradingVolumeTurnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET = 3;

    /**
     * Where {@link #turnoverValue()} starts, from the message's start.
     */
    public static final int TURNOVER_VALUE_OFFSET = 4;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 18;

    /**
     * Where {@link #secondReserved()} starts, from the message's start.
     */
    public static final int SECOND_RESERVED_OFFSET = 24;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView turnoverValueView = new TextView(14, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TurnoverMessage() {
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
    public char turnoverInYenValueReserved() {
        return (char) (buffer.getByte(offset + TURNOVER_IN_YEN_VALUE_RESERVED_OFFSET) & 0xFF);
    }

    /**
     * The unit of the numerical value to be set in the integral part.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingVolumeTurnoverUnitFlagRaw()}
     */
    public TradingVolumeTurnoverUnitFlag tradingVolumeTurnoverUnitFlag() {
        return TradingVolumeTurnoverUnitFlag.get(tradingVolumeTurnoverUnitFlagRaw());
    }

    /**
     * The unit of the numerical value to be set in the integral part.
     *
     * @return the value as it was sent
     */
    public char tradingVolumeTurnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * This item shows the cumulative turnover for the morning and afternoon sessions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView turnoverValue() {
        return turnoverValueView.wrap(buffer, offset + TURNOVER_VALUE_OFFSET);
    }

    /**
     * Indicates the time at which the current price, Special Quote price or Sequential Trade Quote price of the relevant issue, which is subject to computation of Direct and Final yield, occurred or changed.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char secondReserved() {
        return (char) (buffer.getByte(offset + SECOND_RESERVED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", turnoverInYenValueReserved=").append(turnoverInYenValueReserved());
        TradingVolumeTurnoverUnitFlag tradingVolumeTurnoverUnitFlag = tradingVolumeTurnoverUnitFlag();
        if (tradingVolumeTurnoverUnitFlag == null) {
            builder.append(", tradingVolumeTurnoverUnitFlag=").append(tradingVolumeTurnoverUnitFlagRaw());
        }
        else {
            builder.append(", tradingVolumeTurnoverUnitFlag=").append(tradingVolumeTurnoverUnitFlag.name());
        }
        builder.append(", turnoverValue=").append(turnoverValue());
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        builder.append(", secondReserved=").append(secondReserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
