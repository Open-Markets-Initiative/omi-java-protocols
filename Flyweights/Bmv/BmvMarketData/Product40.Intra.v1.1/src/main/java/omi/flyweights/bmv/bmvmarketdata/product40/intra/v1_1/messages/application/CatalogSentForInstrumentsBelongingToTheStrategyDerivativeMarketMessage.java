package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.TypeOfStrategy;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.TextView;

/**
 * Represents the CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage message from the Product40 protocol.
 *
 * <p>
 * Catalog sent for instruments belonging to the strategy derivative market
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Catalog Sent For Instruments Belonging To The Strategy Derivative Market Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #valueType()} starts, from the message's start.
     */
    public static final int VALUE_TYPE_OFFSET = 4;

    /**
     * Where {@link #classValue()} starts, from the message's start.
     */
    public static final int CLASS_OFFSET = 6;

    /**
     * Where {@link #maturity()} starts, from the message's start.
     */
    public static final int MATURITY_OFFSET = 13;

    /**
     * Where {@link #typeOfStrategy()} starts, from the message's start.
     */
    public static final int TYPE_OF_STRATEGY_OFFSET = 19;

    /**
     * Where {@link #bid()} starts, from the message's start.
     */
    public static final int BID_OFFSET = 20;

    /**
     * The decimal places of {@link #bid()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_DECIMALS = 8;

    /**
     * Where {@link #lastDateOperation()} starts, from the message's start.
     */
    public static final int LAST_DATE_OPERATION_OFFSET = 28;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 36;

    /**
     * Where {@link #shortLegInstrumentIdentifier()} starts, from the message's start.
     */
    public static final int SHORT_LEG_INSTRUMENT_IDENTIFIER_OFFSET = 44;

    /**
     * Where {@link #longLegInstrumentsId()} starts, from the message's start.
     */
    public static final int LONG_LEG_INSTRUMENTS_ID_OFFSET = 48;

    /**
     * Where {@link #frequency()} starts, from the message's start.
     */
    public static final int FREQUENCY_OFFSET = 52;

    /**
     * Where {@link #numberOfMaturities()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MATURITIES_OFFSET = 53;

    private final TextView valueTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView classValueView = new TextView(7, (byte) ' ', false, true);

    private final TextView maturityView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CatalogSentForInstrumentsBelongingToTheStrategyDerivativeMarketMessage() {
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
     * Unique code during instruments life
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Value type code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView valueType() {
        return valueTypeView.wrap(buffer, offset + VALUE_TYPE_OFFSET);
    }

    /**
     * Value type code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long valueTypeRaw() {
        return (Codec.getShortBE(buffer, offset + VALUE_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Class name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView classValue() {
        return classValueView.wrap(buffer, offset + CLASS_OFFSET);
    }

    /**
     * Class name
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long classValueRaw() {
        return Codec.getUnsigned7BE(buffer, offset + CLASS_OFFSET);
    }

    /**
     * Maturity code. Blank space for swaps.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturity() {
        return maturityView.wrap(buffer, offset + MATURITY_OFFSET);
    }

    /**
     * Maturity code. Blank space for swaps.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long maturityRaw() {
        return Codec.getUnsigned6BE(buffer, offset + MATURITY_OFFSET);
    }

    /**
     * R-Rollover E-Engrapado(Chain of forwards) F-Forward(Foreign currency strategy)
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfStrategyRaw()}
     */
    public TypeOfStrategy typeOfStrategy() {
        return TypeOfStrategy.get(typeOfStrategyRaw());
    }

    /**
     * R-Rollover E-Engrapado(Chain of forwards) F-Forward(Foreign currency strategy)
     *
     * @return the value as it was sent
     */
    public char typeOfStrategyRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_STRATEGY_OFFSET) & 0xFF);
    }

    /**
     * Multiple bid price
     *
     * @return the raw integer, the value times ten to the power of BID_DECIMALS
     */
    public long bid() {
        return Codec.getLongBE(buffer, offset + BID_OFFSET);
    }

    /**
     * Last operation date
     *
     * @return the value
     */
    public long lastDateOperation() {
        return Codec.getLongBE(buffer, offset + LAST_DATE_OPERATION_OFFSET);
    }

    /**
     * Maturity date
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getLongBE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * Applicable only in rollovers and forwards
     *
     * @return the value
     */
    public int shortLegInstrumentIdentifier() {
        return Codec.getIntBE(buffer, offset + SHORT_LEG_INSTRUMENT_IDENTIFIER_OFFSET);
    }

    /**
     * Applicable only in rollovers and forwards
     *
     * @return the value
     */
    public int longLegInstrumentsId() {
        return Codec.getIntBE(buffer, offset + LONG_LEG_INSTRUMENTS_ID_OFFSET);
    }

    /**
     * Applicable only for forward chains
     *
     * @return the value
     */
    public byte frequency() {
        return buffer.getByte(offset + FREQUENCY_OFFSET);
    }

    /**
     * Applicable only for forward chains
     *
     * @return the value
     */
    public byte numberOfMaturities() {
        return buffer.getByte(offset + NUMBER_OF_MATURITIES_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", valueType=").append(valueType());
        builder.append(", classValue=").append(classValue());
        builder.append(", maturity=").append(maturity());
        TypeOfStrategy typeOfStrategy = typeOfStrategy();
        if (typeOfStrategy == null) {
            builder.append(", typeOfStrategy=").append(typeOfStrategyRaw());
        }
        else {
            builder.append(", typeOfStrategy=").append(typeOfStrategy.name());
        }
        builder.append(", bid=").append(bid());
        builder.append(", lastDateOperation=").append(lastDateOperation());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", shortLegInstrumentIdentifier=").append(shortLegInstrumentIdentifier());
        builder.append(", longLegInstrumentsId=").append(longLegInstrumentsId());
        builder.append(", frequency=").append(frequency());
        builder.append(", numberOfMaturities=").append(numberOfMaturities());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
