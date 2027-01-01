package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.MarketLevel;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Market Depth Short Level.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MarketDepthShortLevelEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #marketLevel()} starts, from the entry's start.
     */
    public static final int MARKET_LEVEL_OFFSET = 0;

    /**
     * Where {@link #marketLevelBitfield()} starts, from the entry's start.
     */
    public static final int MARKET_LEVEL_BITFIELD_OFFSET = 1;

    /**
     * Where {@link #bidPriceShort()} starts, from the entry's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 4;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidSizeShort()} starts, from the entry's start.
     */
    public static final int BID_SIZE_SHORT_OFFSET = 6;

    /**
     * Where {@link #numberOfBidOrdersShort()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_BID_ORDERS_SHORT_OFFSET = 8;

    /**
     * Where {@link #askPriceShort()} starts, from the entry's start.
     */
    public static final int ASK_PRICE_SHORT_OFFSET = 10;

    /**
     * The decimal places of {@link #askPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #askSizeShort()} starts, from the entry's start.
     */
    public static final int ASK_SIZE_SHORT_OFFSET = 12;

    /**
     * Where {@link #numberOfAskOrdersShort()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ASK_ORDERS_SHORT_OFFSET = 14;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MarketDepthShortLevelEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Market Depth Levels
     *
     * @return the value, or null when the protocol declares none for {@link #marketLevelRaw()}
     */
    public MarketLevel marketLevel() {
        return MarketLevel.get(marketLevelRaw());
    }

    /**
     * Market Depth Levels
     *
     * @return the value as it was sent
     */
    public short marketLevelRaw() {
        return (short) (buffer.getByte(offset + MARKET_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Market Level Bitfield, Bit 0 first
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte marketLevelBitfield() {
        return buffer.getByte(offset + MARKET_LEVEL_BITFIELD_OFFSET);
    }

    /**
     * 1: Bid Price has changed
     *
     * @return bit 0 of {@link #marketLevelBitfield()}
     */
    public boolean marketLevelBitfieldBidPriceChanged() {
        return (marketLevelBitfield() & 1L) != 0L;
    }

    /**
     * 1: Bid Size has changed
     *
     * @return bit 1 of {@link #marketLevelBitfield()}
     */
    public boolean marketLevelBitfieldBidSizeChanged() {
        return ((marketLevelBitfield() >>> 1) & 1L) != 0L;
    }

    /**
     * 1: Ask Price has changed
     *
     * @return bit 2 of {@link #marketLevelBitfield()}
     */
    public boolean marketLevelBitfieldAskPriceChanged() {
        return ((marketLevelBitfield() >>> 2) & 1L) != 0L;
    }

    /**
     * 1: Ask Size has changed
     *
     * @return bit 3 of {@link #marketLevelBitfield()}
     */
    public boolean marketLevelBitfieldAskSizeChanged() {
        return ((marketLevelBitfield() >>> 3) & 1L) != 0L;
    }

    /**
     * 1: PC Presence on Bid (Level 1)
     *
     * @return bit 4 of {@link #marketLevelBitfield()}
     */
    public boolean marketLevelBitfieldPcPresenceOnBid() {
        return ((marketLevelBitfield() >>> 4) & 1L) != 0L;
    }

    /**
     * 1: PC Presence on Ask (Level 1)
     *
     * @return bit 5 of {@link #marketLevelBitfield()}
     */
    public boolean marketLevelBitfieldPcPresenceOnAsk() {
        return ((marketLevelBitfield() >>> 5) & 1L) != 0L;
    }

    /**
     * 1: Implied present on Bid Side
     *
     * @return bit 6 of {@link #marketLevelBitfield()}
     */
    public boolean marketLevelBitfieldImpliedOnBidSide() {
        return ((marketLevelBitfield() >>> 6) & 1L) != 0L;
    }

    /**
     * 1: Implied present on Ask Side
     *
     * @return bit 7 of {@link #marketLevelBitfield()}
     */
    public boolean marketLevelBitfieldImpliedOnAskSide() {
        return ((marketLevelBitfield() >>> 7) & 1L) != 0L;
    }

    /**
     * Best Bid price for the option instrument (including Legging Price)
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public int bidPriceShort() {
        return Codec.getShortLE(buffer, offset + BID_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of contracts available at this Bid Price
     *
     * @return the value
     */
    public int bidSizeShort() {
        return Codec.getShortLE(buffer, offset + BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of Bid orders at this Bid Price
     *
     * @return the value
     */
    public int numberOfBidOrdersShort() {
        return Codec.getShortLE(buffer, offset + NUMBER_OF_BID_ORDERS_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Best Ask price for the option instrument (including Legging Price)
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_SHORT_DECIMALS
     */
    public int askPriceShort() {
        return Codec.getShortLE(buffer, offset + ASK_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size of contracts available at this Ask Price
     *
     * @return the value
     */
    public int askSizeShort() {
        return Codec.getShortLE(buffer, offset + ASK_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of Ask orders at this Ask Price
     *
     * @return the value
     */
    public int numberOfAskOrdersShort() {
        return Codec.getShortLE(buffer, offset + NUMBER_OF_ASK_ORDERS_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        MarketLevel marketLevel = marketLevel();
        if (marketLevel == null) {
            builder.append("marketLevel=").append(marketLevelRaw());
        }
        else {
            builder.append("marketLevel=").append(marketLevel.name());
        }
        builder.append(", marketLevelBitfield=").append(marketLevelBitfield());
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidSizeShort=").append(bidSizeShort());
        builder.append(", numberOfBidOrdersShort=").append(numberOfBidOrdersShort());
        builder.append(", askPriceShort=").append(askPriceShort());
        builder.append(", askSizeShort=").append(askSizeShort());
        builder.append(", numberOfAskOrdersShort=").append(numberOfAskOrdersShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
