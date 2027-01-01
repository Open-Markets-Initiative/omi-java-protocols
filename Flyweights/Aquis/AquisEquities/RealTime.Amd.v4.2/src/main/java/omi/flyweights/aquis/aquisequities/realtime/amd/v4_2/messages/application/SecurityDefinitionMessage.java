package omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.messages.application;

import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Codec;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Flyweight;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Message;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.TextView;

/**
 * Represents the SecurityDefinitionMessage message from the RealTime protocol.
 *
 * <p>
 * A series of Security Definition messages are published pre-market to identify the securities traded on Aquis (those relevant to the particular feed e.g. Euronext securities).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 69;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #umtf()} starts, from the message's start.
     */
    public static final int UMTF_OFFSET = 2;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 8;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 20;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 23;

    /**
     * Where {@link #tickTableId()} starts, from the message's start.
     */
    public static final int TICK_TABLE_ID_OFFSET = 27;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 28;

    /**
     * Where {@link #exchangeSymbol()} starts, from the message's start.
     */
    public static final int EXCHANGE_SYMBOL_OFFSET = 30;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 50;

    /**
     * Where {@link #lotSizeDecimal()} starts, from the message's start.
     */
    public static final int LOT_SIZE_DECIMAL_OFFSET = 58;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 59;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 67;

    private final TextView umtfView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView isinView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView micView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView exchangeSymbolView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionMessage() {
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
    public int securityId() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Uniform UMTF code for the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView umtf() {
        return umtfView.wrap(buffer, offset + UMTF_OFFSET);
    }

    /**
     * Uniform UMTF code for the security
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
     * ISIN for the security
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
     * Security flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short flags() {
        return Codec.getShortLE(buffer, offset + FLAGS_OFFSET);
    }

    /**
     * Security is enabled for the MaC
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsMacEnabled() {
        return (flags() & 1L) != 0L;
    }

    /**
     * Security is a test stock
     *
     * @return bit 1 of {@link #flags()}
     */
    public boolean flagsTestStock() {
        return ((flags() >>> 1) & 1L) != 0L;
    }

    /**
     * Security is illiquid
     *
     * @return bit 2 of {@link #flags()}
     */
    public boolean flagsIlliquid() {
        return ((flags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 3 of {@link #flags()}
     */
    public boolean flagsUnused1() {
        return ((flags() >>> 3) & 1L) != 0L;
    }

    /**
     * Security is enabled for the AoD
     *
     * @return bit 4 of {@link #flags()}
     */
    public boolean flagsAodEnabled() {
        return ((flags() >>> 4) & 1L) != 0L;
    }

    /**
     * Spare
     *
     * @return bits 5 through 6 of {@link #flags()}
     */
    public int flagsUnused2() {
        return (int) ((flags() >>> 5) & 0x3L);
    }

    /**
     * Security is enabled for AVM
     *
     * @return bit 7 of {@link #flags()}
     */
    public boolean flagsAvxEnabled() {
        return ((flags() >>> 7) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 8 through 15 of {@link #flags()}
     */
    public int flagsUnused8() {
        return (int) ((flags() >>> 8) & 0xFFL);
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
     * Lot size for the security. This will always be set to 1,000,000,000 to represent a lot size of 1
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotSize() {
        return Codec.getLongLE(buffer, offset + LOT_SIZE_OFFSET);
    }

    /**
     * Number of decimals implied in lotSize Will always be set to 9
     *
     * @return the value
     */
    public short lotSizeDecimal() {
        return (short) (buffer.getByte(offset + LOT_SIZE_DECIMAL_OFFSET) & 0xFF);
    }

    /**
     * Timestamp of this market data event
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Numerical market identifier for the security
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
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
        builder.append(", flags=").append(flags());
        builder.append(", exchangeSymbol=").append(exchangeSymbol());
        builder.append(", lotSize=").append(Long.toUnsignedString(lotSize()));
        builder.append(", lotSizeDecimal=").append(lotSizeDecimal());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", marketId=").append(marketId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
