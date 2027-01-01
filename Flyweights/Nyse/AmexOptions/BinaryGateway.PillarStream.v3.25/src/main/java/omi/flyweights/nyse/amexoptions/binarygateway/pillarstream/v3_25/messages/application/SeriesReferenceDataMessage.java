package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums.ClosingOnlyIndicator;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums.PutOrCall;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums.SeriesType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.TextView;

/**
 * Represents the SeriesReferenceDataMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Publishes reference data for each options series, including series index and symbology required for order entry
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesReferenceDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Reference Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #transactTimeU()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_U_OFFSET = 0;

    /**
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 8;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 12;

    /**
     * Where {@link #occSymbolRoot()} starts, from the message's start.
     */
    public static final int OCC_SYMBOL_ROOT_OFFSET = 16;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 40;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 49;

    /**
     * Where {@link #contractMultiplier()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_OFFSET = 57;

    /**
     * Where {@link #seriesType()} starts, from the message's start.
     */
    public static final int SERIES_TYPE_OFFSET = 61;

    /**
     * Where {@link #closingOnlyIndicator()} starts, from the message's start.
     */
    public static final int CLOSING_ONLY_INDICATOR_OFFSET = 62;

    private final TextView occSymbolRootView = new TextView(24, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesReferenceDataMessage() {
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
     * Exchange application time
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long transactTimeU() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_U_OFFSET);
    }

    /**
     * Options series index used for order entry
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * OCC root symbol for the option series
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView occSymbolRoot() {
        return occSymbolRootView.wrap(buffer, offset + OCC_SYMBOL_ROOT_OFFSET);
    }

    /**
     * Indicates whether the option is a put or a call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Indicates whether the option is a put or a call
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Strike price of the option series
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Maturity date of the option in YYYYMMDD format
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long maturityDate() {
        return Codec.getClock(buffer, offset + MATURITY_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Number of underlying shares per option contract
     *
     * @return the value
     */
    public long contractMultiplier() {
        return Codec.getIntLE(buffer, offset + CONTRACT_MULTIPLIER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates whether the series is standard or another type
     *
     * @return the value, or null when the protocol declares none for {@link #seriesTypeRaw()}
     */
    public SeriesType seriesType() {
        return SeriesType.get(seriesTypeRaw());
    }

    /**
     * Indicates whether the series is standard or another type
     *
     * @return the value as it was sent
     */
    public short seriesTypeRaw() {
        return (short) (buffer.getByte(offset + SERIES_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the series is closing-only
     *
     * @return the value, or null when the protocol declares none for {@link #closingOnlyIndicatorRaw()}
     */
    public ClosingOnlyIndicator closingOnlyIndicator() {
        return ClosingOnlyIndicator.get(closingOnlyIndicatorRaw());
    }

    /**
     * Indicates whether the series is closing-only
     *
     * @return the value as it was sent
     */
    public short closingOnlyIndicatorRaw() {
        return (short) (buffer.getByte(offset + CLOSING_ONLY_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTimeU=").append(Long.toUnsignedString(transactTimeU()));
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", occSymbolRoot=").append(occSymbolRoot());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", strikePrice=").append(Long.toUnsignedString(strikePrice()));
        builder.append(", maturityDate=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OFFSET, 8);
        builder.append(", contractMultiplier=").append(contractMultiplier());
        SeriesType seriesType = seriesType();
        if (seriesType == null) {
            builder.append(", seriesType=").append(seriesTypeRaw());
        }
        else {
            builder.append(", seriesType=").append(seriesType.name());
        }
        ClosingOnlyIndicator closingOnlyIndicator = closingOnlyIndicator();
        if (closingOnlyIndicator == null) {
            builder.append(", closingOnlyIndicator=").append(closingOnlyIndicatorRaw());
        }
        else {
            builder.append(", closingOnlyIndicator=").append(closingOnlyIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
