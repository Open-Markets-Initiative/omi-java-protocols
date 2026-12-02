package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.messages.application;

import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.enums.HaltReason;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.enums.OrderBookType;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.enums.TradingStatus;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.enums.TradingSubStatus;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.types.Codec;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.types.Flyweight;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.types.Message;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.types.TextView;

/**
 * Represents the TradingStatusMessage message from the MulticastMarketByPrice protocol.
 *
 * <p>
 * Indicates the current trading status of a security on the Cboe Canada NEO system. Sequenced Trading Status messages are sent upon system startup for all active securities with Trading Status = S (suspended).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 9;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 23;

    /**
     * Where {@link #tradingSubStatus()} starts, from the message's start.
     */
    public static final int TRADING_SUB_STATUS_OFFSET = 24;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 25;

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Order book to which the trading status applies.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Order book to which the trading status applies.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Symbol (right padded with spaces).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Current trading status code.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Current trading status code.
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Current trading sub-status code.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSubStatusRaw()}
     */
    public TradingSubStatus tradingSubStatus() {
        return TradingSubStatus.get(tradingSubStatusRaw());
    }

    /**
     * Current trading sub-status code.
     *
     * @return the value as it was sent
     */
    public char tradingSubStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_SUB_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reason code for a halt condition.
     *
     * @return the value, or null when the protocol declares none for {@link #haltReasonRaw()}
     */
    public HaltReason haltReason() {
        return HaltReason.get(haltReasonRaw());
    }

    /**
     * Reason code for a halt condition.
     *
     * @return the value as it was sent
     */
    public char haltReasonRaw() {
        return (char) (buffer.getByte(offset + HALT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        builder.append(", symbol=").append(symbol());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        TradingSubStatus tradingSubStatus = tradingSubStatus();
        if (tradingSubStatus == null) {
            builder.append(", tradingSubStatus=").append(tradingSubStatusRaw());
        }
        else {
            builder.append(", tradingSubStatus=").append(tradingSubStatus.name());
        }
        HaltReason haltReason = haltReason();
        if (haltReason == null) {
            builder.append(", haltReason=").append(haltReasonRaw());
        }
        else {
            builder.append(", haltReason=").append(haltReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
