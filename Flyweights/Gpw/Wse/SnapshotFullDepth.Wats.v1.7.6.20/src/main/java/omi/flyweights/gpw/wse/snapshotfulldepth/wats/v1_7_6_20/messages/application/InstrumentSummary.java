package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.AdjustedClosingPriceReason;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ClosingPriceType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the InstrumentSummary message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Provides brief instrument summary
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentSummary extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Summary";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 95;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #lastTradedPrice()} starts, from the message's start.
     */
    public static final int LAST_TRADED_PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #lastTradedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADED_PRICE_DECIMALS = 8;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #closingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #closingPriceType()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_TYPE_OFFSET = 20;

    /**
     * Where {@link #adjustedClosingPrice()} starts, from the message's start.
     */
    public static final int ADJUSTED_CLOSING_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #adjustedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ADJUSTED_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #adjustedClosingPriceReason()} starts, from the message's start.
     */
    public static final int ADJUSTED_CLOSING_PRICE_REASON_OFFSET = 29;

    /**
     * Where {@link #pctChange()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_OFFSET = 30;

    /**
     * The decimal places of {@link #pctChange()}: its raw integer is the value times ten to this power.
     */
    public static final int PCT_CHANGE_DECIMALS = 8;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 38;

    /**
     * The decimal places of {@link #vwap()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_DECIMALS = 8;

    /**
     * Where {@link #noTrades()} starts, from the message's start.
     */
    public static final int NO_TRADES_OFFSET = 46;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 54;

    /**
     * Where {@link #totalValue()} starts, from the message's start.
     */
    public static final int TOTAL_VALUE_OFFSET = 62;

    /**
     * The decimal places of {@link #totalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VALUE_DECIMALS = 2;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 70;

    /**
     * The decimal places of {@link #openingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #maxPrice()} starts, from the message's start.
     */
    public static final int MAX_PRICE_OFFSET = 78;

    /**
     * The decimal places of {@link #maxPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_DECIMALS = 8;

    /**
     * Where {@link #minPrice()} starts, from the message's start.
     */
    public static final int MIN_PRICE_OFFSET = 86;

    /**
     * The decimal places of {@link #minPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_DECIMALS = 8;

    /**
     * Where {@link #isCorrection()} starts, from the message's start.
     */
    public static final int IS_CORRECTION_OFFSET = 94;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentSummary() {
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
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Traded Price (LTP)
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADED_PRICE_DECIMALS
     */
    public long lastTradedPrice() {
        return Codec.getLongLE(buffer, offset + LAST_TRADED_PRICE_OFFSET);
    }

    /**
     * Closing Price (CP)
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_DECIMALS
     */
    public long closingPrice() {
        return Codec.getLongLE(buffer, offset + CLOSING_PRICE_OFFSET);
    }

    /**
     * Closing Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #closingPriceTypeRaw()}
     */
    public ClosingPriceType closingPriceType() {
        return ClosingPriceType.get(closingPriceTypeRaw());
    }

    /**
     * Closing Price Type
     *
     * @return the value as it was sent
     */
    public short closingPriceTypeRaw() {
        return (short) (buffer.getByte(offset + CLOSING_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Adjusted Closing Price (ACP)
     *
     * @return the raw integer, the value times ten to the power of ADJUSTED_CLOSING_PRICE_DECIMALS
     */
    public long adjustedClosingPrice() {
        return Codec.getLongLE(buffer, offset + ADJUSTED_CLOSING_PRICE_OFFSET);
    }

    /**
     * Reason for adjusting the Closing Price
     *
     * @return the value, or null when the protocol declares none for {@link #adjustedClosingPriceReasonRaw()}
     */
    public AdjustedClosingPriceReason adjustedClosingPriceReason() {
        return AdjustedClosingPriceReason.get(adjustedClosingPriceReasonRaw());
    }

    /**
     * Reason for adjusting the Closing Price
     *
     * @return the value as it was sent
     */
    public short adjustedClosingPriceReasonRaw() {
        return (short) (buffer.getByte(offset + ADJUSTED_CLOSING_PRICE_REASON_OFFSET) & 0xFF);
    }

    /**
     * Percentage change
     *
     * @return the raw integer, the value times ten to the power of PCT_CHANGE_DECIMALS
     */
    public long pctChange() {
        return Codec.getLongLE(buffer, offset + PCT_CHANGE_OFFSET);
    }

    /**
     * Volume-weighted average price
     *
     * @return the raw integer, the value times ten to the power of VWAP_DECIMALS
     */
    public long vwap() {
        return Codec.getLongLE(buffer, offset + VWAP_OFFSET);
    }

    /**
     * Total number of transactions
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long noTrades() {
        return Codec.getLongLE(buffer, offset + NO_TRADES_OFFSET);
    }

    /**
     * Total transaction volume
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalVolume() {
        return Codec.getLongLE(buffer, offset + TOTAL_VOLUME_OFFSET);
    }

    /**
     * Total transaction value
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VALUE_DECIMALS
     */
    public long totalValue() {
        return Codec.getLongLE(buffer, offset + TOTAL_VALUE_OFFSET);
    }

    /**
     * The price of the first trade on the current trading day
     *
     * @return the raw integer, the value times ten to the power of OPENING_PRICE_DECIMALS
     */
    public long openingPrice() {
        return Codec.getLongLE(buffer, offset + OPENING_PRICE_OFFSET);
    }

    /**
     * Highest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_DECIMALS
     */
    public long maxPrice() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_OFFSET);
    }

    /**
     * Lowest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_DECIMALS
     */
    public long minPrice() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_OFFSET);
    }

    /**
     * Previous message correction flag
     *
     * @return the value
     */
    public short isCorrection() {
        return (short) (buffer.getByte(offset + IS_CORRECTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", lastTradedPrice=").append(lastTradedPrice());
        builder.append(", closingPrice=").append(closingPrice());
        ClosingPriceType closingPriceType = closingPriceType();
        if (closingPriceType == null) {
            builder.append(", closingPriceType=").append(closingPriceTypeRaw());
        }
        else {
            builder.append(", closingPriceType=").append(closingPriceType.name());
        }
        builder.append(", adjustedClosingPrice=").append(adjustedClosingPrice());
        AdjustedClosingPriceReason adjustedClosingPriceReason = adjustedClosingPriceReason();
        if (adjustedClosingPriceReason == null) {
            builder.append(", adjustedClosingPriceReason=").append(adjustedClosingPriceReasonRaw());
        }
        else {
            builder.append(", adjustedClosingPriceReason=").append(adjustedClosingPriceReason.name());
        }
        builder.append(", pctChange=").append(pctChange());
        builder.append(", vwap=").append(vwap());
        builder.append(", noTrades=").append(Long.toUnsignedString(noTrades()));
        builder.append(", totalVolume=").append(Long.toUnsignedString(totalVolume()));
        builder.append(", totalValue=").append(totalValue());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", maxPrice=").append(maxPrice());
        builder.append(", minPrice=").append(minPrice());
        builder.append(", isCorrection=").append(isCorrection());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
