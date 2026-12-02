package omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.messages.application;

import omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.enums.TradingStatus;
import omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.types.Codec;
import omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.snapshot.amd.v1_3.types.Message;

/**
 * Represents the BookStatusMessage message from the Snapshot protocol.
 *
 * <p>
 * A Book Status message is published to report the trading and market status of each security and the number of open orders on the order book for the security at the time of the snapshot.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BookStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Book Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 4;

    /**
     * Where {@link #marketFlags()} starts, from the message's start.
     */
    public static final int MARKET_FLAGS_OFFSET = 5;

    /**
     * Where {@link #entries()} starts, from the message's start.
     */
    public static final int ENTRIES_OFFSET = 6;

    /**
     * Where {@link #closingBuyQty()} starts, from the message's start.
     */
    public static final int CLOSING_BUY_QTY_OFFSET = 8;

    /**
     * Where {@link #closingSellQty()} starts, from the message's start.
     */
    public static final int CLOSING_SELL_QTY_OFFSET = 16;

    /**
     * Where {@link #indicativePrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #indicativePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_PRICE_DECIMALS = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BookStatusMessage() {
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
     * Numeric identifier of relevant security
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * See Security Status message
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * See Security Status message
     *
     * @return the value as it was sent
     */
    public short tradingStatusRaw() {
        return (short) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Market status flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte marketFlags() {
        return buffer.getByte(offset + MARKET_FLAGS_OFFSET);
    }

    /**
     * 0 = Continuous Trading Closed, 1 = Continuous Trading Open
     *
     * @return bit 0 of {@link #marketFlags()}
     */
    public boolean marketFlagsTrading() {
        return (marketFlags() & 1L) != 0L;
    }

    /**
     * 0 = MaC is Closed, 1 = MaC is Open. Not Applicable to AsiaNext
     *
     * @return bit 1 of {@link #marketFlags()}
     */
    public boolean marketFlagsMacOpen() {
        return ((marketFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * 0 = MaC is not locked down, 1 = MaC is locked down. Not Applicable to AsiaNext
     *
     * @return bit 2 of {@link #marketFlags()}
     */
    public boolean marketFlagsMacRun() {
        return ((marketFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 3 through 7 of {@link #marketFlags()}
     */
    public int marketFlagsUnused() {
        return (int) ((marketFlags() >>> 3) & 0x1FL);
    }

    /**
     * Number of open orders in the book for this security
     *
     * @return the value
     */
    public int entries() {
        return Codec.getShortLE(buffer, offset + ENTRIES_OFFSET) & 0xFFFF;
    }

    /**
     * Total order quantity on the buy side during the closing market, otherwise set to 0. Not applicable to AsiaNext
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long closingBuyQty() {
        return Codec.getLongLE(buffer, offset + CLOSING_BUY_QTY_OFFSET);
    }

    /**
     * Total order quantity on the sell side during the closing market, otherwise set to 0. Not applicable to AsiaNext
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long closingSellQty() {
        return Codec.getLongLE(buffer, offset + CLOSING_SELL_QTY_OFFSET);
    }

    /**
     * Indicative auction price. Not applicable to AsiaNext
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_PRICE_DECIMALS
     */
    public long indicativePrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", marketFlags=").append(marketFlags());
        builder.append(", entries=").append(entries());
        builder.append(", closingBuyQty=").append(Long.toUnsignedString(closingBuyQty()));
        builder.append(", closingSellQty=").append(Long.toUnsignedString(closingSellQty()));
        builder.append(", indicativePrice=").append(Long.toUnsignedString(indicativePrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
