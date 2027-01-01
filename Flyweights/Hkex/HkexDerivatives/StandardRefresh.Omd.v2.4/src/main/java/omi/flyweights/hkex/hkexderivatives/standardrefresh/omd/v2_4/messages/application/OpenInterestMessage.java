package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.enums.DayIndicator;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Message;

/**
 * Represents the OpenInterestMessage message from the StandardRefresh protocol.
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
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #dayIndicator()} starts, from the message's start.
     */
    public static final int DAY_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 8;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 12;

    /**
     * Where {@link #grossOi()} starts, from the message's start.
     */
    public static final int GROSS_OI_OFFSET = 20;

    /**
     * Where {@link #netOi()} starts, from the message's start.
     */
    public static final int NET_OI_OFFSET = 24;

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
     * Session indicator used to distinguish between the previous and current business days for Settlement, GrossOI and NetOI
     *
     * @return the value, or null when the protocol declares none for {@link #dayIndicatorRaw()}
     */
    public DayIndicator dayIndicator() {
        return DayIndicator.get(dayIndicatorRaw());
    }

    /**
     * Session indicator used to distinguish between the previous and current business days for Settlement, GrossOI and NetOI
     *
     * @return the value as it was sent
     */
    public int dayIndicatorRaw() {
        return Codec.getShortLE(buffer, offset + DAY_INDICATOR_OFFSET) & 0xFFFF;
    }

    /**
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * If DayIndicator = 1, Settlement Price determined after the T session of the previous business day; if DayIndicator = 0, Settlement Price determined after the T session of the current business day
     *
     * @return the value
     */
    public long settlementPrice() {
        return Codec.getLongLE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * If DayIndicator = 1, Gross Open Interest right before the start of the current business day; if DayIndicator = 0, Gross Open Interest up to the close of the T session of the current business day
     *
     * @return the value
     */
    public int grossOi() {
        return Codec.getIntLE(buffer, offset + GROSS_OI_OFFSET);
    }

    /**
     * If DayIndicator = 1, Net Open Interest right before the start of the current business day; if DayIndicator = 0, Net Open Interest up to the close of the T session of the current business day
     *
     * @return the value
     */
    public int netOi() {
        return Codec.getIntLE(buffer, offset + NET_OI_OFFSET);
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
        builder.append(", settlementPrice=").append(settlementPrice());
        builder.append(", grossOi=").append(grossOi());
        builder.append(", netOi=").append(netOi());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
