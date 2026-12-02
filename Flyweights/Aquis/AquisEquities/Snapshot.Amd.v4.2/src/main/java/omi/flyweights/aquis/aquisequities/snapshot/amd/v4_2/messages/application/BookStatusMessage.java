package omi.flyweights.aquis.aquisequities.snapshot.amd.v4_2.messages.application;

import omi.flyweights.aquis.aquisequities.snapshot.amd.v4_2.enums.TradingStatus;
import omi.flyweights.aquis.aquisequities.snapshot.amd.v4_2.types.Codec;
import omi.flyweights.aquis.aquisequities.snapshot.amd.v4_2.types.Flyweight;
import omi.flyweights.aquis.aquisequities.snapshot.amd.v4_2.types.Message;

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
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 2;

    /**
     * Where {@link #marketFlags()} starts, from the message's start.
     */
    public static final int MARKET_FLAGS_OFFSET = 3;

    /**
     * Where {@link #entries()} starts, from the message's start.
     */
    public static final int ENTRIES_OFFSET = 4;

    /**
     * Where {@link #closingBuyQty()} starts, from the message's start.
     */
    public static final int CLOSING_BUY_QTY_OFFSET = 6;

    /**
     * Where {@link #closingSellQty()} starts, from the message's start.
     */
    public static final int CLOSING_SELL_QTY_OFFSET = 10;

    /**
     * Where {@link #indicativePrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_OFFSET = 14;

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
     * Numeric identifier of the relevant security
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Trading status of the security
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Trading status of the security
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
     * Continuous trading open or closed
     *
     * @return bit 0 of {@link #marketFlags()}
     */
    public boolean marketFlagsTrading() {
        return (marketFlags() & 1L) != 0L;
    }

    /**
     * MaC open or closed
     *
     * @return bit 1 of {@link #marketFlags()}
     */
    public boolean marketFlagsMacOpen() {
        return ((marketFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * MaC locked down or not
     *
     * @return bit 2 of {@link #marketFlags()}
     */
    public boolean marketFlagsMacRun() {
        return ((marketFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 3 through 4 of {@link #marketFlags()}
     */
    public int marketFlagsUnused2() {
        return (int) ((marketFlags() >>> 3) & 0x3L);
    }

    /**
     * MaC+ open or closed
     *
     * @return bit 5 of {@link #marketFlags()}
     */
    public boolean marketFlagsMacplusOpen() {
        return ((marketFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * MaC+ locked down or not
     *
     * @return bit 6 of {@link #marketFlags()}
     */
    public boolean marketFlagsMacplusRun() {
        return ((marketFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 7 of {@link #marketFlags()}
     */
    public boolean marketFlagsUnused1() {
        return ((marketFlags() >>> 7) & 1L) != 0L;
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
     * Total order quantity on the buy side during the closing market
     *
     * @return the value
     */
    public long closingBuyQty() {
        return Codec.getIntLE(buffer, offset + CLOSING_BUY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total order quantity on the sell side during the closing market
     *
     * @return the value
     */
    public long closingSellQty() {
        return Codec.getIntLE(buffer, offset + CLOSING_SELL_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicative auction price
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
        builder.append(", closingBuyQty=").append(closingBuyQty());
        builder.append(", closingSellQty=").append(closingSellQty());
        builder.append(", indicativePrice=").append(Long.toUnsignedString(indicativePrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
