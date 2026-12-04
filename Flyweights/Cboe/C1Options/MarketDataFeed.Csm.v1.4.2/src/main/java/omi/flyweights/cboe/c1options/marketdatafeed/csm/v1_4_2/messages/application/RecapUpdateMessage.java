package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.RecapUpdateMdEntryEntry;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.RecapUpdateMdEntryList;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Codec;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Flyweight;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;

/**
 * Represents the RecapUpdateMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * The Recap Update message contains the latest Last Sale price, Last Sale size, Total Volume, Open price, High price, Low price, and Previous close price. It is sent as a result of a trade or cancel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RecapUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Recap Update Message";

    /**
     * The least length of the message in bytes, with no Recap Update Md Entry entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 19;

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
     * Where {@link #prevClosePxExponent()} starts, from the message's start.
     */
    public static final int PREV_CLOSE_PX_EXPONENT_OFFSET = 9;

    /**
     * Where {@link #prevClosePxMantissa()} starts, from the message's start.
     */
    public static final int PREV_CLOSE_PX_MANTISSA_OFFSET = 10;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 14;

    /**
     * Where {@link #noEntries()} starts, from the message's start.
     */
    public static final int NO_ENTRIES_OFFSET = 18;

    /**
     * Where {@link #recapUpdateMdEntry()} starts, from the message's start.
     */
    public static final int RECAP_UPDATE_MD_ENTRY_OFFSET = 19;

    private final RecapUpdateMdEntryList recapUpdateMdEntryList = new RecapUpdateMdEntryList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RecapUpdateMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Recap Update Md Entry entries as {@link #noEntries()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = RECAP_UPDATE_MD_ENTRY_OFFSET + (long) noEntries() * RecapUpdateMdEntryEntry.BYTE_LENGTH;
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
     * MDEntry indicating market data
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEntries()} counts
     */
    public RecapUpdateMdEntryList recapUpdateMdEntry() {
        return recapUpdateMdEntryList.wrap(buffer, offset + RECAP_UPDATE_MD_ENTRY_OFFSET, (int) noEntries());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("classKey=").append(classKey());
        builder.append(", securityId=").append(securityId());
        builder.append(", priceType=").append(priceType());
        builder.append(", prevClosePxExponent=").append(prevClosePxExponent());
        builder.append(", prevClosePxMantissa=").append(prevClosePxMantissa());
        builder.append(", tradeVolume=").append(tradeVolume());
        builder.append(", noEntries=").append(noEntries());
        builder.append(", recapUpdateMdEntry=[");
        RecapUpdateMdEntryList entries = recapUpdateMdEntry();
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
