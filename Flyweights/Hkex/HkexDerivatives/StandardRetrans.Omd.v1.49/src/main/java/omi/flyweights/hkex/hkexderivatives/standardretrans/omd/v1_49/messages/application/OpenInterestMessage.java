package omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v1_49.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v1_49.enums.DayIndicator;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v1_49.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v1_49.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v1_49.types.Message;

/**
 * Represents the OpenInterestMessage message from the StandardRetrans protocol.
 *
 * <p>
 * Issued to show the Previous Day settlement price and open interest
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenInterestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open Interest Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #dayIndicator()} starts, from the message's start.
     */
    public static final int DAY_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 8;

    /**
     * Where {@link #settlement()} starts, from the message's start.
     */
    public static final int SETTLEMENT_OFFSET = 12;

    /**
     * Where {@link #dealCount()} starts, from the message's start.
     */
    public static final int DEAL_COUNT_OFFSET = 16;

    /**
     * Where {@link #grossOi()} starts, from the message's start.
     */
    public static final int GROSS_OI_OFFSET = 20;

    /**
     * Where {@link #netOi()} starts, from the message's start.
     */
    public static final int NET_OI_OFFSET = 24;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenInterestMessage() {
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
     * Session indicator used to
     *
     * @return the value, or null when the protocol declares none for {@link #dayIndicatorRaw()}
     */
    public DayIndicator dayIndicator() {
        return DayIndicator.get(dayIndicatorRaw());
    }

    /**
     * Session indicator used to
     *
     * @return the value as it was sent
     */
    public int dayIndicatorRaw() {
        return Codec.getShortLE(buffer, offset + DAY_INDICATOR_OFFSET) & 0xFFFF;
    }

    /**
     * Uniquely identifies a series
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ‘DecimalInPremium’
     *
     * @return the value
     */
    public int settlement() {
        return Codec.getIntLE(buffer, offset + SETTLEMENT_OFFSET);
    }

    /**
     * Deal Count of the current business
     *
     * @return the value
     */
    public long dealCount() {
        return Codec.getIntLE(buffer, offset + DEAL_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * If DayIndicator = 1,
     *
     * @return the value
     */
    public int grossOi() {
        return Codec.getIntLE(buffer, offset + GROSS_OI_OFFSET);
    }

    /**
     * If DayIndicator =1,
     *
     * @return the value
     */
    public int netOi() {
        return Codec.getIntLE(buffer, offset + NET_OI_OFFSET);
    }

    /**
     * Turnover of the current business day up to the close of the session
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long turnover() {
        return Codec.getLongLE(buffer, offset + TURNOVER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        DayIndicator dayIndicator = dayIndicator();
        if (dayIndicator == null) {
            builder.append("dayIndicator=").append(dayIndicatorRaw());
        }
        else {
            builder.append("dayIndicator=").append(dayIndicator.name());
        }
        builder.append(", orderbookId=").append(orderbookId());
        builder.append(", settlement=").append(settlement());
        builder.append(", dealCount=").append(dealCount());
        builder.append(", grossOi=").append(grossOi());
        builder.append(", netOi=").append(netOi());
        builder.append(", turnover=").append(Long.toUnsignedString(turnover()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
