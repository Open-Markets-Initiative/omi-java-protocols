package omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.messages.application;

import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.TradeSummarySide;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Codec;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Flyweight;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Message;

/**
 * Represents the TradeSummaryMessage message from the Level2IncrementalReplay protocol.
 *
 * <p>
 * Trade Summary message is used to disseminate results of multi- and single-fill trade events.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 91;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 8;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 16;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 18;

    /**
     * Where {@link #farPrice()} starts, from the message's start.
     */
    public static final int FAR_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #farPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FAR_PRICE_DECIMALS = 8;

    /**
     * Where {@link #totalExecutedQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_EXECUTED_QUANTITY_OFFSET = 34;

    /**
     * The decimal places of {@link #totalExecutedQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_EXECUTED_QUANTITY_DECIMALS = 8;

    /**
     * Where {@link #totalHiddenExecutedQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_HIDDEN_EXECUTED_QUANTITY_OFFSET = 42;

    /**
     * The decimal places of {@link #totalHiddenExecutedQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_HIDDEN_EXECUTED_QUANTITY_DECIMALS = 8;

    /**
     * Where {@link #deletedOrderQuantity()} starts, from the message's start.
     */
    public static final int DELETED_ORDER_QUANTITY_OFFSET = 50;

    /**
     * The decimal places of {@link #deletedOrderQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int DELETED_ORDER_QUANTITY_DECIMALS = 8;

    /**
     * Where {@link #tradeSummarySide()} starts, from the message's start.
     */
    public static final int TRADE_SUMMARY_SIDE_OFFSET = 58;

    /**
     * Where {@link #bestBidSize()} starts, from the message's start.
     */
    public static final int BEST_BID_SIZE_OFFSET = 59;

    /**
     * The decimal places of {@link #bestBidSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_SIZE_DECIMALS = 8;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 67;

    /**
     * The decimal places of {@link #bestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bestOfferSize()} starts, from the message's start.
     */
    public static final int BEST_OFFER_SIZE_OFFSET = 75;

    /**
     * The decimal places of {@link #bestOfferSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_OFFER_SIZE_DECIMALS = 8;

    /**
     * Where {@link #bestOfferPrice()} starts, from the message's start.
     */
    public static final int BEST_OFFER_PRICE_OFFSET = 83;

    /**
     * The decimal places of {@link #bestOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_OFFER_PRICE_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeSummaryMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * GTP Instrument identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * Transaction execution timestamp as reported by the upstream system.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Far price is the highest price at which volume is depleted as part of the Matching Engine event in case of an aggressing buy order, or the lowest price at which volume is depleted in case of an aggressing sell order. Determined by considering all trades in one Matching Engine event.
     *
     * @return the raw integer, the value times ten to the power of FAR_PRICE_DECIMALS
     */
    public long farPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + FAR_PRICE_OFFSET, 8);
    }

    /**
     * Total quantity executed (visible &amp; hidden quantity).
     *
     * @return the raw integer, the value times ten to the power of TOTAL_EXECUTED_QUANTITY_DECIMALS
     */
    public long totalExecutedQuantity() {
        return Codec.getLongLE(buffer, offset + TOTAL_EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * Total hidden order quantity executed (hidden quantity).
     *
     * @return the raw integer, the value times ten to the power of TOTAL_HIDDEN_EXECUTED_QUANTITY_DECIMALS
     */
    public long totalHiddenExecutedQuantity() {
        return Codec.getLongLE(buffer, offset + TOTAL_HIDDEN_EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * Order Quantity deleted due to Self Execution Prevention (SEP) during an execution.
     *
     * @return the raw integer, the value times ten to the power of DELETED_ORDER_QUANTITY_DECIMALS
     */
    public long deletedOrderQuantity() {
        return Codec.getLongLE(buffer, offset + DELETED_ORDER_QUANTITY_OFFSET);
    }

    /**
     * The side of the visible passive order(s) that triggered the trade summary.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeSummarySideRaw()}
     */
    public TradeSummarySide tradeSummarySide() {
        return TradeSummarySide.get(tradeSummarySideRaw());
    }

    /**
     * The side of the visible passive order(s) that triggered the trade summary.
     *
     * @return the value as it was sent
     */
    public char tradeSummarySideRaw() {
        return (char) (buffer.getByte(offset + TRADE_SUMMARY_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Aggregated size of all orders at the best buy price available on the book at execution completion. Value will be set to -1 if top of the book is not disclosed.
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_SIZE_DECIMALS
     */
    public long bestBidSize() {
        return Codec.getSignMagnitudeLE(buffer, offset + BEST_BID_SIZE_OFFSET, 8);
    }

    /**
     * Price of best visible bid available on the book at execution completion. Value will be set to -1 if top of the book is not disclosed. Value will be set to 0 in case of market order is on top of the book.
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_PRICE_DECIMALS
     */
    public long bestBidPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + BEST_BID_PRICE_OFFSET, 8);
    }

    /**
     * Aggregated size of all orders at the best sell price available on the book at execution completion. Value will be set to -1 if top of the book is not disclosed.
     *
     * @return the raw integer, the value times ten to the power of BEST_OFFER_SIZE_DECIMALS
     */
    public long bestOfferSize() {
        return Codec.getSignMagnitudeLE(buffer, offset + BEST_OFFER_SIZE_OFFSET, 8);
    }

    /**
     * Price of best visible offer available on the book at execution completion. Value will be set to -1 if top of the book is not disclosed. Value will be set to 0 in case of market order is on top of the book.
     *
     * @return the raw integer, the value times ten to the power of BEST_OFFER_PRICE_DECIMALS
     */
    public long bestOfferPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + BEST_OFFER_PRICE_OFFSET, 8);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", farPrice=").append(farPrice());
        builder.append(", totalExecutedQuantity=").append(Long.toUnsignedString(totalExecutedQuantity()));
        builder.append(", totalHiddenExecutedQuantity=").append(Long.toUnsignedString(totalHiddenExecutedQuantity()));
        builder.append(", deletedOrderQuantity=").append(Long.toUnsignedString(deletedOrderQuantity()));
        TradeSummarySide tradeSummarySide = tradeSummarySide();
        if (tradeSummarySide == null) {
            builder.append(", tradeSummarySide=").append(tradeSummarySideRaw());
        }
        else {
            builder.append(", tradeSummarySide=").append(tradeSummarySide.name());
        }
        builder.append(", bestBidSize=").append(bestBidSize());
        builder.append(", bestBidPrice=").append(bestBidPrice());
        builder.append(", bestOfferSize=").append(bestOfferSize());
        builder.append(", bestOfferPrice=").append(bestOfferPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
