package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums.ClosingOnlySeries;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums.OptionType;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums.OrpEnablement;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.TextView;

/**
 * Represents the SymbolMappingMessage message from the MarketData protocol.
 *
 * <p>
 * SymbolMappingMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #osiSymbol()} starts, from the message's start.
     */
    public static final int OSI_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #tradingRing()} starts, from the message's start.
     */
    public static final int TRADING_RING_OFFSET = 44;

    /**
     * Where {@link #closingOnlySeries()} starts, from the message's start.
     */
    public static final int CLOSING_ONLY_SERIES_OFFSET = 45;

    /**
     * Where {@link #underlyingId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OFFSET = 46;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 50;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 58;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 59;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #orpEnablement()} starts, from the message's start.
     */
    public static final int ORP_ENABLEMENT_OFFSET = 67;

    private final TextView osiSymbolView = new TextView(32, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolMappingMessage() {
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
     * time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long time() {
        return Codec.getLongLE(buffer, offset + TIME_OFFSET);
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
     * tradingRing
     *
     * @return the value
     */
    public byte tradingRing() {
        return buffer.getByte(offset + TRADING_RING_OFFSET);
    }

    /**
     * closingOnlySeries
     *
     * @return the value, or null when the protocol declares none for {@link #closingOnlySeriesRaw()}
     */
    public ClosingOnlySeries closingOnlySeries() {
        return ClosingOnlySeries.get(closingOnlySeriesRaw());
    }

    /**
     * closingOnlySeries
     *
     * @return the value as it was sent
     */
    public short closingOnlySeriesRaw() {
        return (short) (buffer.getByte(offset + CLOSING_ONLY_SERIES_OFFSET) & 0xFF);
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
     * maturityDate
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long maturityDate() {
        return Codec.getClock(buffer, offset + MATURITY_DATE_OFFSET, 8, "yyyyoodd");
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
     * orpEnablement
     *
     * @return the value, or null when the protocol declares none for {@link #orpEnablementRaw()}
     */
    public OrpEnablement orpEnablement() {
        return OrpEnablement.get(orpEnablementRaw());
    }

    /**
     * orpEnablement
     *
     * @return the value as it was sent
     */
    public byte orpEnablementRaw() {
        return buffer.getByte(offset + ORP_ENABLEMENT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", osiSymbol=").append(osiSymbol());
        builder.append(", tradingRing=").append(tradingRing());
        ClosingOnlySeries closingOnlySeries = closingOnlySeries();
        if (closingOnlySeries == null) {
            builder.append(", closingOnlySeries=").append(closingOnlySeriesRaw());
        }
        else {
            builder.append(", closingOnlySeries=").append(closingOnlySeries.name());
        }
        builder.append(", underlyingId=").append(underlyingId());
        builder.append(", maturityDate=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OFFSET, 8);
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        OrpEnablement orpEnablement = orpEnablement();
        if (orpEnablement == null) {
            builder.append(", orpEnablement=").append(orpEnablementRaw());
        }
        else {
            builder.append(", orpEnablement=").append(orpEnablement.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
