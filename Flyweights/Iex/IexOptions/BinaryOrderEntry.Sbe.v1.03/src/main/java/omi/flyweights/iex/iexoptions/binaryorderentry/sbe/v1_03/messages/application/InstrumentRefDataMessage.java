package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ClosingOnly;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.OptionType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.OrpEnabled;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the InstrumentRefDataMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * InstrumentRefDataMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentRefDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Ref Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 59;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #underlyingId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OFFSET = 12;

    /**
     * Where {@link #osiSymbol()} starts, from the message's start.
     */
    public static final int OSI_SYMBOL_OFFSET = 16;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 37;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 45;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 46;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #closingOnly()} starts, from the message's start.
     */
    public static final int CLOSING_ONLY_OFFSET = 54;

    /**
     * Where {@link #orpEnabled()} starts, from the message's start.
     */
    public static final int ORP_ENABLED_OFFSET = 55;

    /**
     * Where {@link #tradingRing()} starts, from the message's start.
     */
    public static final int TRADING_RING_OFFSET = 56;

    /**
     * Where {@link #matchingUnit()} starts, from the message's start.
     */
    public static final int MATCHING_UNIT_OFFSET = 57;

    private final TextView osiSymbolView = new TextView(21, (byte) '\u0000', false, true);

    private final TextView maturityDateView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentRefDataMessage() {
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
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * underlyingId
     *
     * @return the value
     */
    public long underlyingId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * osiSymbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView osiSymbol() {
        return osiSymbolView.wrap(buffer, offset + OSI_SYMBOL_OFFSET);
    }

    /**
     * maturityDate
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturityDate() {
        return maturityDateView.wrap(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * optionType
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * optionType
     *
     * @return the value as it was sent
     */
    public byte optionTypeRaw() {
        return buffer.getByte(offset + OPTION_TYPE_OFFSET);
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
     * closingOnly
     *
     * @return the value, or null when the protocol declares none for {@link #closingOnlyRaw()}
     */
    public ClosingOnly closingOnly() {
        return ClosingOnly.get(closingOnlyRaw());
    }

    /**
     * closingOnly
     *
     * @return the value as it was sent
     */
    public short closingOnlyRaw() {
        return (short) (buffer.getByte(offset + CLOSING_ONLY_OFFSET) & 0xFF);
    }

    /**
     * ORPEnabled
     *
     * @return the value, or null when the protocol declares none for {@link #orpEnabledRaw()}
     */
    public OrpEnabled orpEnabled() {
        return OrpEnabled.get(orpEnabledRaw());
    }

    /**
     * ORPEnabled
     *
     * @return the value as it was sent
     */
    public short orpEnabledRaw() {
        return (short) (buffer.getByte(offset + ORP_ENABLED_OFFSET) & 0xFF);
    }

    /**
     * tradingRing
     *
     * @return the value
     */
    public byte tradingRing() {
        return buffer.getByte(offset + TRADING_RING_OFFSET);
    }

    /**
     * matchingUnit
     *
     * @return the value
     */
    public short matchingUnit() {
        return Codec.getShortLE(buffer, offset + MATCHING_UNIT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", underlyingId=").append(underlyingId());
        builder.append(", osiSymbol=").append(osiSymbol());
        builder.append(", maturityDate=").append(maturityDate());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        ClosingOnly closingOnly = closingOnly();
        if (closingOnly == null) {
            builder.append(", closingOnly=").append(closingOnlyRaw());
        }
        else {
            builder.append(", closingOnly=").append(closingOnly.name());
        }
        OrpEnabled orpEnabled = orpEnabled();
        if (orpEnabled == null) {
            builder.append(", orpEnabled=").append(orpEnabledRaw());
        }
        else {
            builder.append(", orpEnabled=").append(orpEnabled.name());
        }
        builder.append(", tradingRing=").append(tradingRing());
        builder.append(", matchingUnit=").append(matchingUnit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
