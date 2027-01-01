package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application;

import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.InstrumentTradingStatus;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.groups.IncrementalTradeGroupEntry;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.groups.IncrementalTradeGroupList;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Codec;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.DecodeException;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Flyweight;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Message;

/**
 * Represents the TradesIncrementalMessage message from the OrderBookFeed protocol.
 *
 * <p>
 * Represents a set of trades for a single instrument resulting from a business event processing
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradesIncrementalMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trades Incremental Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 60;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentMessageNo()} starts, from the message's start.
     */
    public static final int INSTRUMENT_MESSAGE_NO_OFFSET = 4;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 12;

    /**
     * Where {@link #tradingSessionDate()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_DATE_OFFSET = 20;

    /**
     * Where {@link #instrumentTradingStatus()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TRADING_STATUS_OFFSET = 22;

    /**
     * Where {@link #incrementalMessageInstructions()} starts, from the message's start.
     */
    public static final int INCREMENTAL_MESSAGE_INSTRUCTIONS_OFFSET = 23;

    /**
     * Where {@link #lastTradePrice()} starts, from the message's start.
     */
    public static final int LAST_TRADE_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #lastTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_PRICE_DECIMALS = 7;

    /**
     * Where {@link #lastTradeSize()} starts, from the message's start.
     */
    public static final int LAST_TRADE_SIZE_OFFSET = 33;

    /**
     * The decimal places of {@link #lastTradeSize()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_SIZE_DECIMALS = 0;

    /**
     * Where {@link #lastTradeTimeOptional()} starts, from the message's start.
     */
    public static final int LAST_TRADE_TIME_OPTIONAL_OFFSET = 41;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 49;

    /**
     * The decimal places of {@link #totalVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_DECIMALS = 0;

    /**
     * Where {@link #incrementalTradeGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INCREMENTAL_TRADE_GROUPS_BLOCK_LENGTH_OFFSET = 57;

    /**
     * Where {@link #incrementalTradeGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_TRADE_GROUPS_NUM_IN_GROUP_OFFSET = 59;

    /**
     * Where {@link #incrementalTradeGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_TRADE_GROUP_OFFSET = 60;

    private final IncrementalTradeGroupList incrementalTradeGroupList = new IncrementalTradeGroupList();

    private int incrementalTradeGroupStart;

    private int incrementalTradeGroupCount;

    private int incrementalTradeGroupStride;

    private int incrementalTradeGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradesIncrementalMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = INCREMENTAL_TRADE_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalTradeGroupsNumInGroup();
        stride = incrementalTradeGroupsBlockLength();
        if (stride < IncrementalTradeGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Trades Incremental Message states its Incremental Trade Group entries are " + stride + " bytes, fewer than the " + IncrementalTradeGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalTradeGroupStart = (int) at;
        incrementalTradeGroupCount = (int) count;
        incrementalTradeGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalTradeGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Unique numeric identifier of the instrument, or of the index in the Index Snapshot Message
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Number of incremental message for the instrument. Starts with 1 on instrument creation and monotonically increases with each message sent for the instrument. In snapshot messages, the number of the instrument incremental message the snapshot reflects the instrument data for
     *
     * @return the value
     */
    public long instrumentMessageNo() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_MESSAGE_NO_OFFSET);
    }

    /**
     * Message event timestamp; in snapshot messages, the last instrument incremental message event timestamp; in the Index Snapshot Message, the index value calculation time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Trading session business date
     *
     * @return the value
     */
    public int tradingSessionDate() {
        return Codec.getShortLE(buffer, offset + TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Trading session status of the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTradingStatusRaw()}
     */
    public InstrumentTradingStatus instrumentTradingStatus() {
        return InstrumentTradingStatus.get(instrumentTradingStatusRaw());
    }

    /**
     * Trading session status of the instrument
     *
     * @return the value as it was sent
     */
    public char instrumentTradingStatusRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Incremental message handling instructions flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short incrementalMessageInstructions() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_MESSAGE_INSTRUCTIONS_OFFSET);
    }

    /**
     * Set in the first message resulting a single business event processing
     *
     * @return bit 0 of {@link #incrementalMessageInstructions()}
     */
    public boolean incrementalMessageInstructionsTransactionBegin() {
        return (incrementalMessageInstructions() & 1L) != 0L;
    }

    /**
     * Set in the last message resulting a single business event processing
     *
     * @return bit 1 of {@link #incrementalMessageInstructions()}
     */
    public boolean incrementalMessageInstructionsTransactionEnd() {
        return ((incrementalMessageInstructions() >>> 1) & 1L) != 0L;
    }

    /**
     * Set in the first message of an instrument within a single transaction or snapshot replay
     *
     * @return bit 2 of {@link #incrementalMessageInstructions()}
     */
    public boolean incrementalMessageInstructionsInstrumentBegin() {
        return ((incrementalMessageInstructions() >>> 2) & 1L) != 0L;
    }

    /**
     * Set in the last message of an instrument within a single transaction or snapshot replay
     *
     * @return bit 3 of {@link #incrementalMessageInstructions()}
     */
    public boolean incrementalMessageInstructionsInstrumentEnd() {
        return ((incrementalMessageInstructions() >>> 3) & 1L) != 0L;
    }

    /**
     * Set in the first Order Book Incremental or Order Book Snapshot message of an instrument
     *
     * @return bit 4 of {@link #incrementalMessageInstructions()}
     */
    public boolean incrementalMessageInstructionsBookBegin() {
        return ((incrementalMessageInstructions() >>> 4) & 1L) != 0L;
    }

    /**
     * Set in the last Order Book Incremental or Order Book Snapshot message of an instrument
     *
     * @return bit 5 of {@link #incrementalMessageInstructions()}
     */
    public boolean incrementalMessageInstructionsBookEnd() {
        return ((incrementalMessageInstructions() >>> 5) & 1L) != 0L;
    }

    /**
     * Marks an instrument order book as empty; the next order book message should be applied to the empty book
     *
     * @return bit 6 of {@link #incrementalMessageInstructions()}
     */
    public boolean incrementalMessageInstructionsBookReset() {
        return ((incrementalMessageInstructions() >>> 6) & 1L) != 0L;
    }

    /**
     * 9 reserved bits
     *
     * @return bits 7 through 15 of {@link #incrementalMessageInstructions()}
     */
    public int incrementalMessageInstructionsReserved8To() {
        return (int) ((incrementalMessageInstructions() >>> 7) & 0x1FFL);
    }

    /**
     * Last traded price for the instrument
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_PRICE_DECIMALS
     */
    public long lastTradePrice() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_PRICE_OFFSET);
    }

    /**
     * Size of the last trade
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_SIZE_DECIMALS
     */
    public long lastTradeSize() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_SIZE_OFFSET);
    }

    /**
     * Timestamp of the last trade for the day
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastTradeTimeOptional() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_TIME_OPTIONAL_OFFSET);
    }

    /**
     * Total day traded volume for the instrument
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_DECIMALS
     */
    public long totalVolume() {
        return Codec.getLongLE(buffer, offset + TOTAL_VOLUME_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int incrementalTradeGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_TRADE_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short incrementalTradeGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + INCREMENTAL_TRADE_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * NoTrades
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalTradeGroupsNumInGroup()} counts
     */
    public IncrementalTradeGroupList incrementalTradeGroup() {
        return incrementalTradeGroupList.wrap(buffer, offset + incrementalTradeGroupStart, incrementalTradeGroupCount, incrementalTradeGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", instrumentMessageNo=").append(instrumentMessageNo());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", tradingSessionDate=").append(tradingSessionDate());
        InstrumentTradingStatus instrumentTradingStatus = instrumentTradingStatus();
        if (instrumentTradingStatus == null) {
            builder.append(", instrumentTradingStatus=").append(instrumentTradingStatusRaw());
        }
        else {
            builder.append(", instrumentTradingStatus=").append(instrumentTradingStatus.name());
        }
        builder.append(", incrementalMessageInstructions=").append(incrementalMessageInstructions());
        builder.append(", lastTradePrice=").append(lastTradePrice());
        builder.append(", lastTradeSize=").append(lastTradeSize());
        builder.append(", lastTradeTimeOptional=").append(lastTradeTimeOptional());
        builder.append(", totalVolume=").append(totalVolume());
        builder.append(", incrementalTradeGroupsBlockLength=").append(incrementalTradeGroupsBlockLength());
        builder.append(", incrementalTradeGroupsNumInGroup=").append(incrementalTradeGroupsNumInGroup());
        builder.append(", incrementalTradeGroup=[");
        IncrementalTradeGroupList entries = incrementalTradeGroup();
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
