package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.messages.application;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.ClosingOnly;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.ClosingType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.Mpv;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.OptionType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums.Tradable;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.Message;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.types.TextView;

/**
 * Represents the SimpleInstrumentDirectoryMessage message from the Otto protocol.
 *
 * <p>
 * At the start of each trading day and during intra-day market state changes, the system disseminates directory messages for all symbols trading on the system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleInstrumentDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Instrument Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 8;

    /**
     * Where {@link #productName()} starts, from the message's start.
     */
    public static final int PRODUCT_NAME_OFFSET = 10;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 23;

    /**
     * Where {@link #expirYear()} starts, from the message's start.
     */
    public static final int EXPIR_YEAR_OFFSET = 27;

    /**
     * Where {@link #expirMon()} starts, from the message's start.
     */
    public static final int EXPIR_MON_OFFSET = 28;

    /**
     * Where {@link #expirDay()} starts, from the message's start.
     */
    public static final int EXPIR_DAY_OFFSET = 29;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 38;

    /**
     * Where {@link #closingType()} starts, from the message's start.
     */
    public static final int CLOSING_TYPE_OFFSET = 39;

    /**
     * Where {@link #tradable()} starts, from the message's start.
     */
    public static final int TRADABLE_OFFSET = 40;

    /**
     * Where {@link #closingOnly()} starts, from the message's start.
     */
    public static final int CLOSING_ONLY_OFFSET = 41;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 42;

    /**
     * Where {@link #mpv()} starts, from the message's start.
     */
    public static final int MPV_OFFSET = 44;

    /**
     * Where {@link #systemPartition()} starts, from the message's start.
     */
    public static final int SYSTEM_PARTITION_OFFSET = 45;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 46;

    private final TextView productNameView = new TextView(13, (byte) ' ', false, true);

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleInstrumentDirectoryMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Product (Underlying) ID, as specified by Option Directory notifications. Must be populated if Scope=P and UnderlyingSymbol not populated.
     *
     * @return the value
     */
    public int productId() {
        return Codec.getShortBE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Product (Underlying) name; must be provided if ProductID = 0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productName() {
        return productNameView.wrap(buffer, offset + PRODUCT_NAME_OFFSET);
    }

    /**
     * Instrument ID, as specified by Option Directory notifications
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Expiration Year (less 2000)
     *
     * @return the value
     */
    public short expirYear() {
        return (short) (buffer.getByte(offset + EXPIR_YEAR_OFFSET) & 0xFF);
    }

    /**
     * Expiration Month (1-12)
     *
     * @return the value
     */
    public short expirMon() {
        return (short) (buffer.getByte(offset + EXPIR_MON_OFFSET) & 0xFF);
    }

    /**
     * Expiration Day (1-31)
     *
     * @return the value
     */
    public short expirDay() {
        return (short) (buffer.getByte(offset + EXPIR_DAY_OFFSET) & 0xFF);
    }

    /**
     * Strike Price
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * C=Call, P=Put
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * C=Call, P=Put
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * N=Normal Hours, L=Late Hours, W=WCO Early Closing at 12:00 Noon
     *
     * @return the value, or null when the protocol declares none for {@link #closingTypeRaw()}
     */
    public ClosingType closingType() {
        return ClosingType.get(closingTypeRaw());
    }

    /**
     * N=Normal Hours, L=Late Hours, W=WCO Early Closing at 12:00 Noon
     *
     * @return the value as it was sent
     */
    public char closingTypeRaw() {
        return (char) (buffer.getByte(offset + CLOSING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Y=Tradable, N=Not Tradable
     *
     * @return the value, or null when the protocol declares none for {@link #tradableRaw()}
     */
    public Tradable tradable() {
        return Tradable.get(tradableRaw());
    }

    /**
     * Y=Tradable, N=Not Tradable
     *
     * @return the value as it was sent
     */
    public char tradableRaw() {
        return (char) (buffer.getByte(offset + TRADABLE_OFFSET) & 0xFF);
    }

    /**
     * orders can have open position in the series
     *
     * @return the value, or null when the protocol declares none for {@link #closingOnlyRaw()}
     */
    public ClosingOnly closingOnly() {
        return ClosingOnly.get(closingOnlyRaw());
    }

    /**
     * orders can have open position in the series
     *
     * @return the value as it was sent
     */
    public char closingOnlyRaw() {
        return (char) (buffer.getByte(offset + CLOSING_ONLY_OFFSET) & 0xFF);
    }

    /**
     * Underlying Deliverable size
     *
     * @return the value
     */
    public int contractSize() {
        return Codec.getShortBE(buffer, offset + CONTRACT_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * E=Penny Everywhere, S=Scaled, P=Penny Pilot
     *
     * @return the value, or null when the protocol declares none for {@link #mpvRaw()}
     */
    public Mpv mpv() {
        return Mpv.get(mpvRaw());
    }

    /**
     * E=Penny Everywhere, S=Scaled, P=Penny Pilot
     *
     * @return the value as it was sent
     */
    public char mpvRaw() {
        return (char) (buffer.getByte(offset + MPV_OFFSET) & 0xFF);
    }

    /**
     * For future use
     *
     * @return the value
     */
    public short systemPartition() {
        return (short) (buffer.getByte(offset + SYSTEM_PARTITION_OFFSET) & 0xFF);
    }

    /**
     * Industry assigned security symbol for the option
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Industry assigned security symbol for the option
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", productId=").append(productId());
        builder.append(", productName=").append(productName());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", expirYear=").append(expirYear());
        builder.append(", expirMon=").append(expirMon());
        builder.append(", expirDay=").append(expirDay());
        builder.append(", strikePrice=").append(strikePrice());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        ClosingType closingType = closingType();
        if (closingType == null) {
            builder.append(", closingType=").append(closingTypeRaw());
        }
        else {
            builder.append(", closingType=").append(closingType.name());
        }
        Tradable tradable = tradable();
        if (tradable == null) {
            builder.append(", tradable=").append(tradableRaw());
        }
        else {
            builder.append(", tradable=").append(tradable.name());
        }
        ClosingOnly closingOnly = closingOnly();
        if (closingOnly == null) {
            builder.append(", closingOnly=").append(closingOnlyRaw());
        }
        else {
            builder.append(", closingOnly=").append(closingOnly.name());
        }
        builder.append(", contractSize=").append(contractSize());
        Mpv mpv = mpv();
        if (mpv == null) {
            builder.append(", mpv=").append(mpvRaw());
        }
        else {
            builder.append(", mpv=").append(mpv.name());
        }
        builder.append(", systemPartition=").append(systemPartition());
        builder.append(", securitySymbol=").append(securitySymbol());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
