package omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application;

import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.enums.ExerciseStyle;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.enums.OptionType;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.enums.SettlementType;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Codec;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Message;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.TextView;

/**
 * Represents the SecurityDefinitionOptionsMessage message from the RealTime protocol.
 *
 * <p>
 * Security Definition messages are published to identify the Option securities traded on AsiaNext.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionOptionsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Options Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 109;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #umtf()} starts, from the message's start.
     */
    public static final int UMTF_OFFSET = 4;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 10;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 22;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 25;

    /**
     * Where {@link #tickTableId()} starts, from the message's start.
     */
    public static final int TICK_TABLE_ID_OFFSET = 29;

    /**
     * Where {@link #optionsFlags()} starts, from the message's start.
     */
    public static final int OPTIONS_FLAGS_OFFSET = 30;

    /**
     * Where {@link #exchangeSymbol()} starts, from the message's start.
     */
    public static final int EXCHANGE_SYMBOL_OFFSET = 32;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 52;

    /**
     * Where {@link #lotSizeDecimal()} starts, from the message's start.
     */
    public static final int LOT_SIZE_DECIMAL_OFFSET = 60;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 61;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 69;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 70;

    /**
     * Where {@link #contractSizeDecimals()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_DECIMALS_OFFSET = 78;

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 79;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 99;

    /**
     * Where {@link #exerciseStyle()} starts, from the message's start.
     */
    public static final int EXERCISE_STYLE_OFFSET = 100;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 101;

    private final TextView umtfView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView isinView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView micView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView exchangeSymbolView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView underlyingView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionOptionsMessage() {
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
     * Numeric identifier of the relevant security
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This is used to represent the exchange Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView umtf() {
        return umtfView.wrap(buffer, offset + UMTF_OFFSET);
    }

    /**
     * This is used to represent the exchange Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long umtfRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UMTF_OFFSET);
    }

    /**
     * ISIN for the security. This is not applicable to AsiaNext
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Trading currency for the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Trading currency for the security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * MIC for the security's market of listing
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * MIC for the security's market of listing
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Numeric identifier for this tick table or static tick
     *
     * @return the value
     */
    public short tickTableId() {
        return (short) (buffer.getByte(offset + TICK_TABLE_ID_OFFSET) & 0xFF);
    }

    /**
     * Options security flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short optionsFlags() {
        return Codec.getShortLE(buffer, offset + OPTIONS_FLAGS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bit 0 of {@link #optionsFlags()}
     */
    public boolean optionsFlagsUnused1() {
        return (optionsFlags() & 1L) != 0L;
    }

    /**
     * 0 = Security is not a test stock, 1 = Security is a test stock
     *
     * @return bit 1 of {@link #optionsFlags()}
     */
    public boolean optionsFlagsTestStock() {
        return ((optionsFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * 0 = Security is liquid, 1 = Security is illiquid
     *
     * @return bit 2 of {@link #optionsFlags()}
     */
    public boolean optionsFlagsIlliquid() {
        return ((optionsFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * 0 = Security is not live, 1 = Security is live
     *
     * @return bit 3 of {@link #optionsFlags()}
     */
    public boolean optionsFlagsLive() {
        return ((optionsFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 4 of {@link #optionsFlags()}
     */
    public boolean optionsFlagsSecondUnused() {
        return ((optionsFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * 0 = Security is not an underlying, 1 = Security is an underlying
     *
     * @return bit 5 of {@link #optionsFlags()}
     */
    public boolean optionsFlagsUnderlyingFlag() {
        return ((optionsFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * 0 = Security is not RFQ only, 1 = Security is available for RFQ trading only
     *
     * @return bit 6 of {@link #optionsFlags()}
     */
    public boolean optionsFlagsRfqOnly() {
        return ((optionsFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 7 through 15 of {@link #optionsFlags()}
     */
    public int optionsFlagsUnused9() {
        return (int) ((optionsFlags() >>> 7) & 0x1FFL);
    }

    /**
     * Exchange symbol for the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeSymbol() {
        return exchangeSymbolView.wrap(buffer, offset + EXCHANGE_SYMBOL_OFFSET);
    }

    /**
     * Lot Size for the security
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotSize() {
        return Codec.getLongLE(buffer, offset + LOT_SIZE_OFFSET);
    }

    /**
     * Number of decimals implied in lotSize
     *
     * @return the value
     */
    public short lotSizeDecimal() {
        return (short) (buffer.getByte(offset + LOT_SIZE_DECIMAL_OFFSET) & 0xFF);
    }

    /**
     * The date and time a futures instrument will expire. Maturity date is not applicable for perpetual futures. The value is defaulted to 7956835200000000000 in Timestamp format, ie, 2222-02-22T00:00:00.0000000Z
     *
     * @return nanoseconds since the Unix epoch
     */
    public long maturityDate() {
        return Codec.getLongLE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * Settlement type of the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Settlement type of the instrument
     *
     * @return the value as it was sent
     */
    public short settlementTypeRaw() {
        return (short) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The contract size by which a price must be adjusted to determine the nominal value of a futures contract
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long contractSize() {
        return Codec.getLongLE(buffer, offset + CONTRACT_SIZE_OFFSET);
    }

    /**
     * Number of decimal places implied in contractSize
     *
     * @return the value
     */
    public short contractSizeDecimals() {
        return (short) (buffer.getByte(offset + CONTRACT_SIZE_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * The asset or security on which the contract is based
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlying() {
        return underlyingView.wrap(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * The option type of the contract
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * The option type of the contract
     *
     * @return the value as it was sent
     */
    public short optionTypeRaw() {
        return (short) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The exercise style of the contract
     *
     * @return the value, or null when the protocol declares none for {@link #exerciseStyleRaw()}
     */
    public ExerciseStyle exerciseStyle() {
        return ExerciseStyle.get(exerciseStyleRaw());
    }

    /**
     * The exercise style of the contract
     *
     * @return the value as it was sent
     */
    public short exerciseStyleRaw() {
        return (short) (buffer.getByte(offset + EXERCISE_STYLE_OFFSET) & 0xFF);
    }

    /**
     * The strike price of the contract
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", umtf=").append(umtf());
        builder.append(", isin=").append(isin());
        builder.append(", currency=").append(currency());
        builder.append(", mic=").append(mic());
        builder.append(", tickTableId=").append(tickTableId());
        builder.append(", optionsFlags=").append(optionsFlags());
        builder.append(", exchangeSymbol=").append(exchangeSymbol());
        builder.append(", lotSize=").append(Long.toUnsignedString(lotSize()));
        builder.append(", lotSizeDecimal=").append(lotSizeDecimal());
        builder.append(", maturityDate=").append(maturityDate());
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        builder.append(", contractSize=").append(Long.toUnsignedString(contractSize()));
        builder.append(", contractSizeDecimals=").append(contractSizeDecimals());
        builder.append(", underlying=").append(underlying());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        ExerciseStyle exerciseStyle = exerciseStyle();
        if (exerciseStyle == null) {
            builder.append(", exerciseStyle=").append(exerciseStyleRaw());
        }
        else {
            builder.append(", exerciseStyle=").append(exerciseStyle.name());
        }
        builder.append(", strikePrice=").append(Long.toUnsignedString(strikePrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
