package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application;

import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.InstrumentTradingStatus;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.InstrumentType;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.InstrumentUpdateAction;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.StrategyType;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.groups.LegsGroupEntry;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.groups.LegsGroupList;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Codec;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.DecodeException;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Flyweight;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Message;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.TextView;

/**
 * Represents the MultilegDefinitionIncrementalV2Message message from the OrderBookFeed protocol.
 *
 * <p>
 * Sent on added/updated/deleted multi-leg instrument on the market. Multi-leg instruments with up to 4 legs and ratio from 1 to 5 are supported
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MultilegDefinitionIncrementalV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Multileg Definition Incremental V 2 Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 304;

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
     * Where {@link #instrumentUpdateAction()} starts, from the message's start.
     */
    public static final int INSTRUMENT_UPDATE_ACTION_OFFSET = 25;

    /**
     * Where {@link #spreadSymbol()} starts, from the message's start.
     */
    public static final int SPREAD_SYMBOL_OFFSET = 26;

    /**
     * Where {@link #description()} starts, from the message's start.
     */
    public static final int DESCRIPTION_OFFSET = 146;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 266;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 267;

    /**
     * Where {@link #firstTradingSessionDate()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_SESSION_DATE_OFFSET = 269;

    /**
     * Where {@link #lastTradingSessionDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_SESSION_DATE_OFFSET = 271;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 273;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 275;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 281;

    /**
     * Where {@link #priceIncrement()} starts, from the message's start.
     */
    public static final int PRICE_INCREMENT_OFFSET = 284;

    /**
     * The decimal places of {@link #priceIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_INCREMENT_DECIMALS = 7;

    /**
     * Where {@link #priceMultiplier()} starts, from the message's start.
     */
    public static final int PRICE_MULTIPLIER_OFFSET = 292;

    /**
     * The decimal places of {@link #priceMultiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_MULTIPLIER_DECIMALS = 7;

    /**
     * Where {@link #strategyType()} starts, from the message's start.
     */
    public static final int STRATEGY_TYPE_OFFSET = 300;

    /**
     * Where {@link #legsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int LEGS_GROUPS_BLOCK_LENGTH_OFFSET = 301;

    /**
     * Where {@link #legsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int LEGS_GROUPS_NUM_IN_GROUP_OFFSET = 303;

    /**
     * Where {@link #legsGroup()} starts, from the message's start.
     */
    public static final int LEGS_GROUP_OFFSET = 304;

    private final TextView spreadSymbolView = new TextView(120, (byte) '\u0000', false, true);

    private final TextView descriptionView = new TextView(120, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final LegsGroupList legsGroupList = new LegsGroupList();

    private int legsGroupStart;

    private int legsGroupCount;

    private int legsGroupStride;

    private int legsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MultilegDefinitionIncrementalV2Message() {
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

        at = LEGS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = legsGroupsNumInGroup();
        stride = legsGroupsBlockLength();
        if (stride < LegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Multileg Definition Incremental V 2 Message states its Legs Group entries are " + stride + " bytes, fewer than the " + LegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        legsGroupStart = (int) at;
        legsGroupCount = (int) count;
        legsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        legsGroupEnd = (int) at;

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
     * Type of instrument update action
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentUpdateActionRaw()}
     */
    public InstrumentUpdateAction instrumentUpdateAction() {
        return InstrumentUpdateAction.get(instrumentUpdateActionRaw());
    }

    /**
     * Type of instrument update action
     *
     * @return the value as it was sent
     */
    public char instrumentUpdateActionRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Multi-leg instrument symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView spreadSymbol() {
        return spreadSymbolView.wrap(buffer, offset + SPREAD_SYMBOL_OFFSET);
    }

    /**
     * Instrument text description
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView description() {
        return descriptionView.wrap(buffer, offset + DESCRIPTION_OFFSET);
    }

    /**
     * Instrument type
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Instrument type
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument maturity date. For multi-leg instruments is usually defined as the nearest maturity date from all legs
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getShortLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Instrument first trading business day
     *
     * @return the value
     */
    public int firstTradingSessionDate() {
        return Codec.getShortLE(buffer, offset + FIRST_TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Instrument last trading business day
     *
     * @return the value
     */
    public int lastTradingSessionDate() {
        return Codec.getShortLE(buffer, offset + LAST_TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Day of instrument final expiration settlement price calculation. For multi-leg instruments is usually defined as the nearest expiration date from all legs
     *
     * @return the value
     */
    public int expirationDate() {
        return Codec.getShortLE(buffer, offset + EXPIRATION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * ISO 10962 instrument 6-character classification code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * ISO 10962 instrument 6-character classification code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * ISO 4217 instrument currency code. For instance "USD"
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * ISO 4217 instrument currency code. For instance "USD"
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Instrument price increment. Positive number; price increment of 0.01 is represented as 100000 field value. All prices for the instrument order and trade messages are a multiple of the price increment
     *
     * @return the raw integer, the value times ten to the power of PRICE_INCREMENT_DECIMALS
     */
    public long priceIncrement() {
        return Codec.getLongLE(buffer, offset + PRICE_INCREMENT_OFFSET);
    }

    /**
     * Ratio between contract price and its value expressed in instrument's currency amount
     *
     * @return the raw integer, the value times ten to the power of PRICE_MULTIPLIER_DECIMALS
     */
    public long priceMultiplier() {
        return Codec.getLongLE(buffer, offset + PRICE_MULTIPLIER_OFFSET);
    }

    /**
     * Type of multi-leg strategy
     *
     * @return the value, or null when the protocol declares none for {@link #strategyTypeRaw()}
     */
    public StrategyType strategyType() {
        return StrategyType.get(strategyTypeRaw());
    }

    /**
     * Type of multi-leg strategy
     *
     * @return the value as it was sent
     */
    public short strategyTypeRaw() {
        return (short) (buffer.getByte(offset + STRATEGY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int legsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + LEGS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short legsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + LEGS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * NoLegs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legsGroupsNumInGroup()} counts
     */
    public LegsGroupList legsGroup() {
        return legsGroupList.wrap(buffer, offset + legsGroupStart, legsGroupCount, legsGroupStride);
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
        InstrumentUpdateAction instrumentUpdateAction = instrumentUpdateAction();
        if (instrumentUpdateAction == null) {
            builder.append(", instrumentUpdateAction=").append(instrumentUpdateActionRaw());
        }
        else {
            builder.append(", instrumentUpdateAction=").append(instrumentUpdateAction.name());
        }
        builder.append(", spreadSymbol=").append(spreadSymbol());
        builder.append(", description=").append(description());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", firstTradingSessionDate=").append(firstTradingSessionDate());
        builder.append(", lastTradingSessionDate=").append(lastTradingSessionDate());
        builder.append(", expirationDate=").append(expirationDate());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", currency=").append(currency());
        builder.append(", priceIncrement=").append(priceIncrement());
        builder.append(", priceMultiplier=").append(priceMultiplier());
        StrategyType strategyType = strategyType();
        if (strategyType == null) {
            builder.append(", strategyType=").append(strategyTypeRaw());
        }
        else {
            builder.append(", strategyType=").append(strategyType.name());
        }
        builder.append(", legsGroupsBlockLength=").append(legsGroupsBlockLength());
        builder.append(", legsGroupsNumInGroup=").append(legsGroupsNumInGroup());
        builder.append(", legsGroup=[");
        LegsGroupList entries = legsGroup();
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
