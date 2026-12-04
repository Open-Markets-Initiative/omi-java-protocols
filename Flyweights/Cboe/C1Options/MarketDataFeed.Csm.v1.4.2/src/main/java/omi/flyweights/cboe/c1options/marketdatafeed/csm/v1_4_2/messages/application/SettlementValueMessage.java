package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.SettlementValueMdEntryEntry;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups.SettlementValueMdEntryList;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Codec;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Flyweight;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;

/**
 * Represents the SettlementValueMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * Index value messages contain the values associated with a calculated index. They are transmitted when an index is calculated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SettlementValueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Settlement Value Message";

    /**
     * The least length of the message in bytes, with no Settlement Value Md Entry entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 10;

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
     * Where {@link #noEntries()} starts, from the message's start.
     */
    public static final int NO_ENTRIES_OFFSET = 9;

    /**
     * Where {@link #settlementValueMdEntry()} starts, from the message's start.
     */
    public static final int SETTLEMENT_VALUE_MD_ENTRY_OFFSET = 10;

    private final SettlementValueMdEntryList settlementValueMdEntryList = new SettlementValueMdEntryList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SettlementValueMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Settlement Value Md Entry entries as {@link #noEntries()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SETTLEMENT_VALUE_MD_ENTRY_OFFSET + (long) noEntries() * SettlementValueMdEntryEntry.BYTE_LENGTH;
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
     * Number of MDEntries in this message. Will not exceed 255
     *
     * @return the value
     */
    public short noEntries() {
        return (short) (buffer.getByte(offset + NO_ENTRIES_OFFSET) & 0xFF);
    }

    /**
     * The settlement price
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEntries()} counts
     */
    public SettlementValueMdEntryList settlementValueMdEntry() {
        return settlementValueMdEntryList.wrap(buffer, offset + SETTLEMENT_VALUE_MD_ENTRY_OFFSET, (int) noEntries());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("classKey=").append(classKey());
        builder.append(", securityId=").append(securityId());
        builder.append(", priceType=").append(priceType());
        builder.append(", noEntries=").append(noEntries());
        builder.append(", settlementValueMdEntry=[");
        SettlementValueMdEntryList entries = settlementValueMdEntry();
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
