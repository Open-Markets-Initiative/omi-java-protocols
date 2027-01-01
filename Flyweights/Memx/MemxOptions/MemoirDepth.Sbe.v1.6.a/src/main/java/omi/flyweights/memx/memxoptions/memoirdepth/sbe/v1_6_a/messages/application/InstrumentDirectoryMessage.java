package omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application;

import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums.ClosingOnly;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums.IsTestSymbol;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums.OptionsProductType;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums.StrikePutOrCall;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.Codec;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.Message;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.TextView;

/**
 * Represents the InstrumentDirectoryMessage message from the MemoirDepth protocol.
 *
 * <p>
 * InstrumentDirectoryMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #optionsProductType()} starts, from the message's start.
     */
    public static final int OPTIONS_PRODUCT_TYPE_OFFSET = 16;

    /**
     * Where {@link #underlier()} starts, from the message's start.
     */
    public static final int UNDERLIER_OFFSET = 17;

    /**
     * Where {@link #osiRoot()} starts, from the message's start.
     */
    public static final int OSI_ROOT_OFFSET = 23;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 29;

    /**
     * Where {@link #strikePutOrCall()} starts, from the message's start.
     */
    public static final int STRIKE_PUT_OR_CALL_OFFSET = 37;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #closingOnly()} starts, from the message's start.
     */
    public static final int CLOSING_ONLY_OFFSET = 46;

    /**
     * Where {@link #closingTime()} starts, from the message's start.
     */
    public static final int CLOSING_TIME_OFFSET = 47;

    /**
     * Where {@link #isTestSymbol()} starts, from the message's start.
     */
    public static final int IS_TEST_SYMBOL_OFFSET = 55;

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView underlierView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView osiRootView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView maturityDateView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentDirectoryMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * OptionsProductType
     *
     * @return the value, or null when the protocol declares none for {@link #optionsProductTypeRaw()}
     */
    public OptionsProductType optionsProductType() {
        return OptionsProductType.get(optionsProductTypeRaw());
    }

    /**
     * OptionsProductType
     *
     * @return the value as it was sent
     */
    public short optionsProductTypeRaw() {
        return (short) (buffer.getByte(offset + OPTIONS_PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Underlier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlier() {
        return underlierView.wrap(buffer, offset + UNDERLIER_OFFSET);
    }

    /**
     * Underlier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlierRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLIER_OFFSET);
    }

    /**
     * OSIRoot
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView osiRoot() {
        return osiRootView.wrap(buffer, offset + OSI_ROOT_OFFSET);
    }

    /**
     * OSIRoot
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long osiRootRaw() {
        return Codec.getUnsigned6BE(buffer, offset + OSI_ROOT_OFFSET);
    }

    /**
     * MaturityDate
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturityDate() {
        return maturityDateView.wrap(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * MaturityDate
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long maturityDateRaw() {
        return Codec.getLongBE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * StrikePutOrCall
     *
     * @return the value, or null when the protocol declares none for {@link #strikePutOrCallRaw()}
     */
    public StrikePutOrCall strikePutOrCall() {
        return StrikePutOrCall.get(strikePutOrCallRaw());
    }

    /**
     * StrikePutOrCall
     *
     * @return the value as it was sent
     */
    public short strikePutOrCallRaw() {
        return (short) (buffer.getByte(offset + STRIKE_PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * StrikePrice
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * ClosingOnly
     *
     * @return the value, or null when the protocol declares none for {@link #closingOnlyRaw()}
     */
    public ClosingOnly closingOnly() {
        return ClosingOnly.get(closingOnlyRaw());
    }

    /**
     * ClosingOnly
     *
     * @return the value as it was sent
     */
    public short closingOnlyRaw() {
        return (short) (buffer.getByte(offset + CLOSING_ONLY_OFFSET) & 0xFF);
    }

    /**
     * ClosingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long closingTime() {
        return Codec.getLongBE(buffer, offset + CLOSING_TIME_OFFSET);
    }

    /**
     * IsTestSymbol
     *
     * @return the value, or null when the protocol declares none for {@link #isTestSymbolRaw()}
     */
    public IsTestSymbol isTestSymbol() {
        return IsTestSymbol.get(isTestSymbolRaw());
    }

    /**
     * IsTestSymbol
     *
     * @return the value as it was sent
     */
    public short isTestSymbolRaw() {
        return (short) (buffer.getByte(offset + IS_TEST_SYMBOL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        OptionsProductType optionsProductType = optionsProductType();
        if (optionsProductType == null) {
            builder.append(", optionsProductType=").append(optionsProductTypeRaw());
        }
        else {
            builder.append(", optionsProductType=").append(optionsProductType.name());
        }
        builder.append(", underlier=").append(underlier());
        builder.append(", osiRoot=").append(osiRoot());
        builder.append(", maturityDate=").append(maturityDate());
        StrikePutOrCall strikePutOrCall = strikePutOrCall();
        if (strikePutOrCall == null) {
            builder.append(", strikePutOrCall=").append(strikePutOrCallRaw());
        }
        else {
            builder.append(", strikePutOrCall=").append(strikePutOrCall.name());
        }
        builder.append(", strikePrice=").append(Long.toUnsignedString(strikePrice()));
        ClosingOnly closingOnly = closingOnly();
        if (closingOnly == null) {
            builder.append(", closingOnly=").append(closingOnlyRaw());
        }
        else {
            builder.append(", closingOnly=").append(closingOnly.name());
        }
        builder.append(", closingTime=").append(closingTime());
        IsTestSymbol isTestSymbol = isTestSymbol();
        if (isTestSymbol == null) {
            builder.append(", isTestSymbol=").append(isTestSymbolRaw());
        }
        else {
            builder.append(", isTestSymbol=").append(isTestSymbol.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
