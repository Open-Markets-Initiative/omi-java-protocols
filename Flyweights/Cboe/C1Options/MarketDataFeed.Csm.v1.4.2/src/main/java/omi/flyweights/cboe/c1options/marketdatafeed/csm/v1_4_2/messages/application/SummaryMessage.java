package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.SummaryMdEntryEntry;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.SummaryMdEntryList;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Codec;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Flyweight;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;

/**
 * Represents the SummaryMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * Summary messages contain the end of session market data for each product.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Summary Message";

    /**
     * The least length of the message in bytes, with no Summary Md Entry entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 28;

    /**
     * Where {@link #classKey()} starts, from the message's start.
     */
    public static final int CLASS_KEY_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 4;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 8;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 9;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 13;

    /**
     * Where {@link #netChgPrevDayExponent()} starts, from the message's start.
     */
    public static final int NET_CHG_PREV_DAY_EXPONENT_OFFSET = 17;

    /**
     * Where {@link #netChgPrevDayMantissa()} starts, from the message's start.
     */
    public static final int NET_CHG_PREV_DAY_MANTISSA_OFFSET = 18;

    /**
     * Where {@link #underlyingPxExponent()} starts, from the message's start.
     */
    public static final int UNDERLYING_PX_EXPONENT_OFFSET = 22;

    /**
     * Where {@link #underlyingPxMantissa()} starts, from the message's start.
     */
    public static final int UNDERLYING_PX_MANTISSA_OFFSET = 23;

    /**
     * Where {@link #noEntries()} starts, from the message's start.
     */
    public static final int NO_ENTRIES_OFFSET = 27;

    /**
     * Where {@link #summaryMdEntry()} starts, from the message's start.
     */
    public static final int SUMMARY_MD_ENTRY_OFFSET = 28;

    private final SummaryMdEntryList summaryMdEntryList = new SummaryMdEntryList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SummaryMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Summary Md Entry entries as {@link #noEntries()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SUMMARY_MD_ENTRY_OFFSET + (long) noEntries() * SummaryMdEntryEntry.BYTE_LENGTH;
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
     * Specifies how to interpret the value in the StrikePrice field.
     *
     * @return the value
     */
    public short priceType() {
        return (short) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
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
     * Open Interest
     *
     * @return the value
     */
    public long openInterest() {
        return Codec.getIntBE(buffer, offset + OPEN_INTEREST_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Net change of last sale price relative to previous close price. Sign of this value implies direction of change.
     *
     * @return the value
     */
    public byte netChgPrevDayExponent() {
        return buffer.getByte(offset + NET_CHG_PREV_DAY_EXPONENT_OFFSET);
    }

    /**
     * Net change of last sale price relative to previous close price. Sign of this value implies direction of change.
     *
     * @return the value
     */
    public int netChgPrevDayMantissa() {
        return Codec.getIntBE(buffer, offset + NET_CHG_PREV_DAY_MANTISSA_OFFSET);
    }

    /**
     * Price of underlying security
     *
     * @return the value
     */
    public byte underlyingPxExponent() {
        return buffer.getByte(offset + UNDERLYING_PX_EXPONENT_OFFSET);
    }

    /**
     * Price of underlying security
     *
     * @return the value
     */
    public int underlyingPxMantissa() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_PX_MANTISSA_OFFSET);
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
     * Summary market data
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEntries()} counts
     */
    public SummaryMdEntryList summaryMdEntry() {
        return summaryMdEntryList.wrap(buffer, offset + SUMMARY_MD_ENTRY_OFFSET, (int) noEntries());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("classKey=").append(classKey());
        builder.append(", securityId=").append(securityId());
        builder.append(", priceType=").append(priceType());
        builder.append(", tradeVolume=").append(tradeVolume());
        builder.append(", openInterest=").append(openInterest());
        builder.append(", netChgPrevDayExponent=").append(netChgPrevDayExponent());
        builder.append(", netChgPrevDayMantissa=").append(netChgPrevDayMantissa());
        builder.append(", underlyingPxExponent=").append(underlyingPxExponent());
        builder.append(", underlyingPxMantissa=").append(underlyingPxMantissa());
        builder.append(", noEntries=").append(noEntries());
        builder.append(", summaryMdEntry=[");
        SummaryMdEntryList entries = summaryMdEntry();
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
