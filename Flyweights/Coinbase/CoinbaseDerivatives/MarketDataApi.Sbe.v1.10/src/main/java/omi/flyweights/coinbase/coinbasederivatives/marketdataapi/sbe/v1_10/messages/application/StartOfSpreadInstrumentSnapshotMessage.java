package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.HaltReason;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.ProductGroup;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.SpreadBuyConvention;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.TradingStatus;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Message;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.TextView;

/**
 * Represents the StartOfSpreadInstrumentSnapshotMessage message from the MarketDataApi protocol.
 *
 * <p>
 * StartOfSpreadInstrumentSnapshotMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StartOfSpreadInstrumentSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Start Of Spread Instrument Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 132;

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
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 70;

    /**
     * The decimal places of {@link #tickSize()}: its raw integer is the value times ten to this power.
     */
    public static final int TICK_SIZE_DECIMALS = 9;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 78;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 86;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 94;

    /**
     * Where {@link #oldContractSize()} starts, from the message's start.
     */
    public static final int OLD_CONTRACT_SIZE_OFFSET = 98;

    /**
     * Where {@link #orderCount()} starts, from the message's start.
     */
    public static final int ORDER_COUNT_OFFSET = 102;

    /**
     * Where {@link #firstTradingSessionDate()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_SESSION_DATE_OFFSET = 106;

    /**
     * Where {@link #lastTradingSessionDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_SESSION_DATE_OFFSET = 108;

    /**
     * Where {@link #tradingSessionDate()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_DATE_OFFSET = 110;

    /**
     * Where {@link #productGroup()} starts, from the message's start.
     */
    public static final int PRODUCT_GROUP_OFFSET = 112;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 113;

    /**
     * Where {@link #leg1InstrumentId()} starts, from the message's start.
     */
    public static final int LEG_1_INSTRUMENT_ID_OFFSET = 114;

    /**
     * Where {@link #leg2InstrumentId()} starts, from the message's start.
     */
    public static final int LEG_2_INSTRUMENT_ID_OFFSET = 118;

    /**
     * Where {@link #spreadBuyConvention()} starts, from the message's start.
     */
    public static final int SPREAD_BUY_CONVENTION_OFFSET = 122;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 123;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 125;

    /**
     * Where {@link #weekOfMonth()} starts, from the message's start.
     */
    public static final int WEEK_OF_MONTH_OFFSET = 127;

    /**
     * Where {@link #dayOfMonth()} starts, from the message's start.
     */
    public static final int DAY_OF_MONTH_OFFSET = 129;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 131;

    private final TextView symbolView = new TextView(24, (byte) '\u0000', false, true);

    private final TextView productCodeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView descriptionView = new TextView(32, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StartOfSpreadInstrumentSnapshotMessage() {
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
     * tickSize
     *
     * @return the raw integer, the value times ten to the power of TICK_SIZE_DECIMALS
     */
    public long tickSize() {
        return Codec.getLongLE(buffer, offset + TICK_SIZE_OFFSET);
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
     * Currency used for price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency used for price
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getLongBE(buffer, offset + CURRENCY_OFFSET);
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
     * oldContractSize
     *
     * @return the value
     */
    public int oldContractSize() {
        return Codec.getIntLE(buffer, offset + OLD_CONTRACT_SIZE_OFFSET);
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
     * leg1InstrumentId
     *
     * @return the value
     */
    public int leg1InstrumentId() {
        return Codec.getIntLE(buffer, offset + LEG_1_INSTRUMENT_ID_OFFSET);
    }

    /**
     * leg2InstrumentId
     *
     * @return the value
     */
    public int leg2InstrumentId() {
        return Codec.getIntLE(buffer, offset + LEG_2_INSTRUMENT_ID_OFFSET);
    }

    /**
     * spreadBuyConvention
     *
     * @return the value, or null when the protocol declares none for {@link #spreadBuyConventionRaw()}
     */
    public SpreadBuyConvention spreadBuyConvention() {
        return SpreadBuyConvention.get(spreadBuyConventionRaw());
    }

    /**
     * spreadBuyConvention
     *
     * @return the value as it was sent
     */
    public byte spreadBuyConventionRaw() {
        return buffer.getByte(offset + SPREAD_BUY_CONVENTION_OFFSET);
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
        builder.append(", tickSize=").append(tickSize());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", currency=").append(currency());
        builder.append(", productId=").append(productId());
        builder.append(", oldContractSize=").append(oldContractSize());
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
        builder.append(", leg1InstrumentId=").append(leg1InstrumentId());
        builder.append(", leg2InstrumentId=").append(leg2InstrumentId());
        SpreadBuyConvention spreadBuyConvention = spreadBuyConvention();
        if (spreadBuyConvention == null) {
            builder.append(", spreadBuyConvention=").append(spreadBuyConventionRaw());
        }
        else {
            builder.append(", spreadBuyConvention=").append(spreadBuyConvention.name());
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
