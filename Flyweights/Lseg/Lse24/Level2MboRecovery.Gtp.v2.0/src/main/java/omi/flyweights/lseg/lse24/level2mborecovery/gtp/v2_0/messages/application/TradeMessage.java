package omi.flyweights.lseg.lse24.level2mborecovery.gtp.v2_0.messages.application;

import omi.flyweights.lseg.lse24.level2mborecovery.gtp.v2_0.enums.AuctionType;
import omi.flyweights.lseg.lse24.level2mborecovery.gtp.v2_0.enums.HiddenExecutionIndicator;
import omi.flyweights.lseg.lse24.level2mborecovery.gtp.v2_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.level2mborecovery.gtp.v2_0.enums.TradeQualifier;
import omi.flyweights.lseg.lse24.level2mborecovery.gtp.v2_0.enums.TradeType;
import omi.flyweights.lseg.lse24.level2mborecovery.gtp.v2_0.enums.VenueOfExecution;
import omi.flyweights.lseg.lse24.level2mborecovery.gtp.v2_0.types.Codec;
import omi.flyweights.lseg.lse24.level2mborecovery.gtp.v2_0.types.Flyweight;
import omi.flyweights.lseg.lse24.level2mborecovery.gtp.v2_0.types.Message;

/**
 * Represents the TradeMessage message from the Level2MboRecovery protocol.
 *
 * <p>
 * Sent to indicate trades executed on supported markets.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 8;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 16;

    /**
     * Where {@link #executedSize()} starts, from the message's start.
     */
    public static final int EXECUTED_SIZE_OFFSET = 18;

    /**
     * The decimal places of {@link #executedSize()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTED_SIZE_DECIMALS = 8;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 26;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #venueOfExecution()} starts, from the message's start.
     */
    public static final int VENUE_OF_EXECUTION_OFFSET = 42;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 50;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 58;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 59;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 60;

    /**
     * Where {@link #hiddenExecutionIndicator()} starts, from the message's start.
     */
    public static final int HIDDEN_EXECUTION_INDICATOR_OFFSET = 61;

    /**
     * Where {@link #tradeQualifier()} starts, from the message's start.
     */
    public static final int TRADE_QUALIFIER_OFFSET = 62;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Execution timestamp as reported by the supported market. If a trade is cancelled or amended, this field will contain the transaction time of the original trade.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * Total executed quantity.
     *
     * @return the raw integer, the value times ten to the power of EXECUTED_SIZE_DECIMALS
     */
    public long executedSize() {
        return Codec.getLongLE(buffer, offset + EXECUTED_SIZE_OFFSET);
    }

    /**
     * GTP Instrument identifier if Request Level is 0. Blank if not.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getSignMagnitudeLE(buffer, offset + PRICE_OFFSET, 8);
    }

    /**
     * Market Identification Code (MIC) of the venue where the transaction was executed
     *
     * @return the value, or null when the protocol declares none for {@link #venueOfExecutionRaw()}
     */
    public VenueOfExecution venueOfExecution() {
        return VenueOfExecution.get(venueOfExecutionRaw());
    }

    /**
     * Market Identification Code (MIC) of the venue where the transaction was executed
     *
     * @return the value as it was sent
     */
    public short venueOfExecutionRaw() {
        return (short) (buffer.getByte(offset + VENUE_OF_EXECUTION_OFFSET) & 0xFF);
    }

    /**
     * Unique identifier of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Type of the trade.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Type of the trade.
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The value in this field is only relevant when Trade Type is 1.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * The value in this field is only relevant when Trade Type is 1.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeFlags() {
        return buffer.getByte(offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * Trade Cancellation
     *
     * @return bit 0 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsTradeCancellation() {
        return (tradeFlags() & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bit 1 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsReservedBit() {
        return ((tradeFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 2 through 7 of {@link #tradeFlags()}
     */
    public int tradeFlagsUnused() {
        return (int) ((tradeFlags() >>> 2) & 0x3FL);
    }

    /**
     * For London Stock Exchange, during continuous trading and CPX session, 1[2] will be sent for execution of visible[hidden] quantities. For London Stock Exchange Auction Trades, 0 will be sent indicating 'Not Applicable' (N/A).
     *
     * @return the value, or null when the protocol declares none for {@link #hiddenExecutionIndicatorRaw()}
     */
    public HiddenExecutionIndicator hiddenExecutionIndicator() {
        return HiddenExecutionIndicator.get(hiddenExecutionIndicatorRaw());
    }

    /**
     * For London Stock Exchange, during continuous trading and CPX session, 1[2] will be sent for execution of visible[hidden] quantities. For London Stock Exchange Auction Trades, 0 will be sent indicating 'Not Applicable' (N/A).
     *
     * @return the value as it was sent
     */
    public short hiddenExecutionIndicatorRaw() {
        return (short) (buffer.getByte(offset + HIDDEN_EXECUTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Qualifier of the trade.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeQualifierRaw()}
     */
    public TradeQualifier tradeQualifier() {
        return TradeQualifier.get(tradeQualifierRaw());
    }

    /**
     * Qualifier of the trade.
     *
     * @return the value as it was sent
     */
    public char tradeQualifierRaw() {
        return (char) (buffer.getByte(offset + TRADE_QUALIFIER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", transactionTime=").append(transactionTime());
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", executedSize=").append(Long.toUnsignedString(executedSize()));
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        builder.append(", price=").append(price());
        VenueOfExecution venueOfExecution = venueOfExecution();
        if (venueOfExecution == null) {
            builder.append(", venueOfExecution=").append(venueOfExecutionRaw());
        }
        else {
            builder.append(", venueOfExecution=").append(venueOfExecution.name());
        }
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", tradeFlags=").append(tradeFlags());
        HiddenExecutionIndicator hiddenExecutionIndicator = hiddenExecutionIndicator();
        if (hiddenExecutionIndicator == null) {
            builder.append(", hiddenExecutionIndicator=").append(hiddenExecutionIndicatorRaw());
        }
        else {
            builder.append(", hiddenExecutionIndicator=").append(hiddenExecutionIndicator.name());
        }
        TradeQualifier tradeQualifier = tradeQualifier();
        if (tradeQualifier == null) {
            builder.append(", tradeQualifier=").append(tradeQualifierRaw());
        }
        else {
            builder.append(", tradeQualifier=").append(tradeQualifier.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
