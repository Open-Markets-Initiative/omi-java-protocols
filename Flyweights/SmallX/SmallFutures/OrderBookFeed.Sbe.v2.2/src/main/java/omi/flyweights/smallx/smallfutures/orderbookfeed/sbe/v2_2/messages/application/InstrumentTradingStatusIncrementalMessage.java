package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application;

import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.InstrumentTradingStatus;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Codec;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Flyweight;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Message;

/**
 * Represents the InstrumentTradingStatusIncrementalMessage message from the OrderBookFeed protocol.
 *
 * <p>
 * Sent on updated instrument trading session status individually for every instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentTradingStatusIncrementalMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Trading Status Incremental Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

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
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentTradingStatusIncrementalMessage() {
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
