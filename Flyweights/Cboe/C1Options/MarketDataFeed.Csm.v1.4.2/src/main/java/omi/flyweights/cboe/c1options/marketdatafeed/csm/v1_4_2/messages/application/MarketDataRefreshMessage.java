package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums.SecurityTradingStatus;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.MdEntryEntry;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.MdEntryList;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Codec;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Flyweight;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;

/**
 * Represents the MarketDataRefreshMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * The Market Data Refresh message contains a snapshot / refresh of the Current Market and Recap information (Last Sale, Last Sale Size, Open, High, Low, Previous Close Price) for one product.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataRefreshMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Refresh Message";

    /**
     * The least length of the message in bytes, with no Md Entry entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 24;

    /**
     * Where {@link #classKey()} starts, from the message's start.
     */
    public static final int CLASS_KEY_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 4;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 8;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 9;

    /**
     * Where {@link #applSeqNum()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #prevClosePxExponent()} starts, from the message's start.
     */
    public static final int PREV_CLOSE_PX_EXPONENT_OFFSET = 14;

    /**
     * Where {@link #prevClosePxMantissa()} starts, from the message's start.
     */
    public static final int PREV_CLOSE_PX_MANTISSA_OFFSET = 15;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 19;

    /**
     * Where {@link #noEntries()} starts, from the message's start.
     */
    public static final int NO_ENTRIES_OFFSET = 23;

    /**
     * Where {@link #mdEntry()} starts, from the message's start.
     */
    public static final int MD_ENTRY_OFFSET = 24;

    private final MdEntryList mdEntryList = new MdEntryList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataRefreshMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Md Entry entries as {@link #noEntries()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = MD_ENTRY_OFFSET + (long) noEntries() * MdEntryEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Class key
     *
     * @return the value
     */
    public long classKey() {
        return Codec.getIntBE(buffer, offset + CLASS_KEY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Product key
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security Trading Status
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * Security Trading Status
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Specifies how to interpret the value in the StrikePrice field.
     *
     * @return the value
     */
    public short priceType() {
        return (short) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Sequence number for Refresh message, will be set per line and reset to 1 (one) when refresh is completed
     *
     * @return the value
     */
    public long applSeqNum() {
        return Codec.getIntBE(buffer, offset + APPL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Previous day’s close price for security.
     *
     * @return the value
     */
    public byte prevClosePxExponent() {
        return buffer.getByte(offset + PREV_CLOSE_PX_EXPONENT_OFFSET);
    }

    /**
     * Previous day’s close price for security.
     *
     * @return the value
     */
    public int prevClosePxMantissa() {
        return Codec.getIntBE(buffer, offset + PREV_CLOSE_PX_MANTISSA_OFFSET);
    }

    /**
     * Total trade volume for security
     *
     * @return the value
     */
    public long tradeVolume() {
        return Codec.getIntBE(buffer, offset + TRADE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of MDEntries in this message. Will not exceed 255
     *
     * @return the value
     */
    public short noEntries() {
        return (short) (buffer.getByte(offset + NO_ENTRIES_OFFSET) & 0xFF);
    }

    /**
     * MDEntry
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEntries()} counts
     */
    public MdEntryList mdEntry() {
        return mdEntryList.wrap(buffer, offset + MD_ENTRY_OFFSET, (int) noEntries());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("classKey=").append(classKey());
        builder.append(", securityId=").append(securityId());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        builder.append(", priceType=").append(priceType());
        builder.append(", applSeqNum=").append(applSeqNum());
        builder.append(", prevClosePxExponent=").append(prevClosePxExponent());
        builder.append(", prevClosePxMantissa=").append(prevClosePxMantissa());
        builder.append(", tradeVolume=").append(tradeVolume());
        builder.append(", noEntries=").append(noEntries());
        builder.append(", mdEntry=[");
        MdEntryList entries = mdEntry();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
