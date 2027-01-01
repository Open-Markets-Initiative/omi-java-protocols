package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.HaltReason;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.OptionExpiryType;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.ProductGroup;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.TradingStatus;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Message;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.TextView;

/**
 * Represents the StartOfOptionInstrumentSnapshotMessage message from the MarketDataApi protocol.
 *
 * <p>
 * StartOfOptionInstrumentSnapshotMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StartOfOptionInstrumentSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Start Of Option Instrument Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 142;

    /**
     * Where {@link #snapshotSeqNum()} starts, from the message's start.
     */
    public static final int SNAPSHOT_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #lastInstrSeqNum()} starts, from the message's start.
     */
    public static final int LAST_INSTR_SEQ_NUM_OFFSET = 2;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 6;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 30;

    /**
     * Where {@link #description()} starts, from the message's start.
     */
    public static final int DESCRIPTION_OFFSET = 38;

    /**
     * Where {@link #smallTick()} starts, from the message's start.
     */
    public static final int SMALL_TICK_OFFSET = 70;

    /**
     * The decimal places of {@link #smallTick()}: its raw integer is the value times ten to this power.
     */
    public static final int SMALL_TICK_DECIMALS = 9;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 78;

    /**
     * Where {@link #largeTick()} starts, from the message's start.
     */
    public static final int LARGE_TICK_OFFSET = 86;

    /**
     * The decimal places of {@link #largeTick()}: its raw integer is the value times ten to this power.
     */
    public static final int LARGE_TICK_DECIMALS = 9;

    /**
     * Where {@link #largeTickThreshold()} starts, from the message's start.
     */
    public static final int LARGE_TICK_THRESHOLD_OFFSET = 94;

    /**
     * The decimal places of {@link #largeTickThreshold()}: its raw integer is the value times ten to this power.
     */
    public static final int LARGE_TICK_THRESHOLD_DECIMALS = 9;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 102;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 110;

    /**
     * Where {@link #underlyingInstrumentId()} starts, from the message's start.
     */
    public static final int UNDERLYING_INSTRUMENT_ID_OFFSET = 114;

    /**
     * Where {@link #orderCount()} starts, from the message's start.
     */
    public static final int ORDER_COUNT_OFFSET = 118;

    /**
     * Where {@link #firstTradingSessionDate()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_SESSION_DATE_OFFSET = 122;

    /**
     * Where {@link #lastTradingSessionDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_SESSION_DATE_OFFSET = 124;

    /**
     * Where {@link #tradingSessionDate()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_DATE_OFFSET = 126;

    /**
     * Where {@link #productGroup()} starts, from the message's start.
     */
    public static final int PRODUCT_GROUP_OFFSET = 128;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 129;

    /**
     * Where {@link #definitionFlags()} starts, from the message's start.
     */
    public static final int DEFINITION_FLAGS_OFFSET = 130;

    /**
     * Where {@link #optionExpiryType()} starts, from the message's start.
     */
    public static final int OPTION_EXPIRY_TYPE_OFFSET = 132;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 133;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 135;

    /**
     * Where {@link #weekOfMonth()} starts, from the message's start.
     */
    public static final int WEEK_OF_MONTH_OFFSET = 137;

    /**
     * Where {@link #dayOfMonth()} starts, from the message's start.
     */
    public static final int DAY_OF_MONTH_OFFSET = 139;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 141;

    private final TextView symbolView = new TextView(24, (byte) '\u0000', false, true);

    private final TextView productCodeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView descriptionView = new TextView(32, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StartOfOptionInstrumentSnapshotMessage() {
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
     * snapshotSeqNum
     *
     * @return the value
     */
    public int snapshotSeqNum() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_SEQ_NUM_OFFSET) & 0xFFFF;
    }

    /**
     * lastInstrSeqNum
     *
     * @return the value
     */
    public long lastInstrSeqNum() {
        return Codec.getIntLE(buffer, offset + LAST_INSTR_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument name or symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * productCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * productCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productCodeRaw() {
        return Codec.getLongBE(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * Instrument name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView description() {
        return descriptionView.wrap(buffer, offset + DESCRIPTION_OFFSET);
    }

    /**
     * smallTick
     *
     * @return the raw integer, the value times ten to the power of SMALL_TICK_DECIMALS
     */
    public long smallTick() {
        return Codec.getLongLE(buffer, offset + SMALL_TICK_OFFSET);
    }

    /**
     * cfiCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * cfiCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return Codec.getLongBE(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * largeTick
     *
     * @return the raw integer, the value times ten to the power of LARGE_TICK_DECIMALS
     */
    public long largeTick() {
        return Codec.getLongLE(buffer, offset + LARGE_TICK_OFFSET);
    }

    /**
     * largeTickThreshold
     *
     * @return the raw integer, the value times ten to the power of LARGE_TICK_THRESHOLD_DECIMALS
     */
    public long largeTickThreshold() {
        return Codec.getLongLE(buffer, offset + LARGE_TICK_THRESHOLD_OFFSET);
    }

    /**
     * strikePrice
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * productId
     *
     * @return the value
     */
    public int productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET);
    }

    /**
     * underlyingInstrumentId
     *
     * @return the value
     */
    public int underlyingInstrumentId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_INSTRUMENT_ID_OFFSET);
    }

    /**
     * orderCount
     *
     * @return the value
     */
    public int orderCount() {
        return Codec.getIntLE(buffer, offset + ORDER_COUNT_OFFSET);
    }

    /**
     * firstTradingSessionDate
     *
     * @return the value
     */
    public int firstTradingSessionDate() {
        return Codec.getShortLE(buffer, offset + FIRST_TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * lastTradingSessionDate
     *
     * @return the value
     */
    public int lastTradingSessionDate() {
        return Codec.getShortLE(buffer, offset + LAST_TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * tradingSessionDate
     *
     * @return the value
     */
    public int tradingSessionDate() {
        return Codec.getShortLE(buffer, offset + TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * productGroup
     *
     * @return the value, or null when the protocol declares none for {@link #productGroupRaw()}
     */
    public ProductGroup productGroup() {
        return ProductGroup.get(productGroupRaw());
    }

    /**
     * productGroup
     *
     * @return the value as it was sent
     */
    public byte productGroupRaw() {
        return buffer.getByte(offset + PRODUCT_GROUP_OFFSET);
    }

    /**
     * tradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * tradingStatus
     *
     * @return the value as it was sent
     */
    public byte tradingStatusRaw() {
        return buffer.getByte(offset + TRADING_STATUS_OFFSET);
    }

    /**
     * InstrumentDefinitionFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short definitionFlags() {
        return Codec.getShortLE(buffer, offset + DEFINITION_FLAGS_OFFSET);
    }

    /**
     * isPriorSettlementTheoretical
     *
     * @return bit 0 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsPriorSettlementTheoretical() {
        return (definitionFlags() & 1L) != 0L;
    }

    /**
     * isAnnounced
     *
     * @return bit 1 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsAnnounced() {
        return ((definitionFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * isCall
     *
     * @return bit 2 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsCall() {
        return ((definitionFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * isStrikeDelisted
     *
     * @return bit 3 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsStrikeDelisted() {
        return ((definitionFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * fundingRateApplicable
     *
     * @return bit 4 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsFundingRateApplicable() {
        return ((definitionFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * 11 reserved bits
     *
     * @return bits 5 through 15 of {@link #definitionFlags()}
     */
    public int definitionFlagsReserved6To() {
        return (int) ((definitionFlags() >>> 5) & 0x7FFL);
    }

    /**
     * optionExpiryType
     *
     * @return the value, or null when the protocol declares none for {@link #optionExpiryTypeRaw()}
     */
    public OptionExpiryType optionExpiryType() {
        return OptionExpiryType.get(optionExpiryTypeRaw());
    }

    /**
     * optionExpiryType
     *
     * @return the value as it was sent
     */
    public byte optionExpiryTypeRaw() {
        return buffer.getByte(offset + OPTION_EXPIRY_TYPE_OFFSET);
    }

    /**
     * year
     *
     * @return the value
     */
    public short year() {
        return Codec.getShortLE(buffer, offset + YEAR_OFFSET);
    }

    /**
     * month
     *
     * @return the value
     */
    public short month() {
        return Codec.getShortLE(buffer, offset + MONTH_OFFSET);
    }

    /**
     * weekOfMonth
     *
     * @return the value
     */
    public short weekOfMonth() {
        return Codec.getShortLE(buffer, offset + WEEK_OF_MONTH_OFFSET);
    }

    /**
     * dayOfMonth
     *
     * @return the value
     */
    public short dayOfMonth() {
        return Codec.getShortLE(buffer, offset + DAY_OF_MONTH_OFFSET);
    }

    /**
     * haltReason
     *
     * @return the value, or null when the protocol declares none for {@link #haltReasonRaw()}
     */
    public HaltReason haltReason() {
        return HaltReason.get(haltReasonRaw());
    }

    /**
     * haltReason
     *
     * @return the value as it was sent
     */
    public short haltReasonRaw() {
        return (short) (buffer.getByte(offset + HALT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("snapshotSeqNum=").append(snapshotSeqNum());
        builder.append(", lastInstrSeqNum=").append(lastInstrSeqNum());
        builder.append(", symbol=").append(symbol());
        builder.append(", productCode=").append(productCode());
        builder.append(", description=").append(description());
        builder.append(", smallTick=").append(smallTick());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", largeTick=").append(largeTick());
        builder.append(", largeTickThreshold=").append(largeTickThreshold());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", productId=").append(productId());
        builder.append(", underlyingInstrumentId=").append(underlyingInstrumentId());
        builder.append(", orderCount=").append(orderCount());
        builder.append(", firstTradingSessionDate=").append(firstTradingSessionDate());
        builder.append(", lastTradingSessionDate=").append(lastTradingSessionDate());
        builder.append(", tradingSessionDate=").append(tradingSessionDate());
        ProductGroup productGroup = productGroup();
        if (productGroup == null) {
            builder.append(", productGroup=").append(productGroupRaw());
        }
        else {
            builder.append(", productGroup=").append(productGroup.name());
        }
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", definitionFlags=").append(definitionFlags());
        OptionExpiryType optionExpiryType = optionExpiryType();
        if (optionExpiryType == null) {
            builder.append(", optionExpiryType=").append(optionExpiryTypeRaw());
        }
        else {
            builder.append(", optionExpiryType=").append(optionExpiryType.name());
        }
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", weekOfMonth=").append(weekOfMonth());
        builder.append(", dayOfMonth=").append(dayOfMonth());
        HaltReason haltReason = haltReason();
        if (haltReason == null) {
            builder.append(", haltReason=").append(haltReasonRaw());
        }
        else {
            builder.append(", haltReason=").append(haltReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
