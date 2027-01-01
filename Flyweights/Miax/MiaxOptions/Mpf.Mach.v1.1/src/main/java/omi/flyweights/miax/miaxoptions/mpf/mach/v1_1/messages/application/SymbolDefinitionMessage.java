package omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.messages.application;

import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.enums.SymbolStatus;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.Codec;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.Flyweight;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.Message;
import omi.flyweights.miax.miaxoptions.mpf.mach.v1_1.types.TextView;

/**
 * Represents the SymbolDefinitionMessage message from the Mpf protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate all Synthetic Future symbol definitions for the current session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #syntheticFutureSymbol()} starts, from the message's start.
     */
    public static final int SYNTHETIC_FUTURE_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 12;

    /**
     * Where {@link #symbolStatus()} starts, from the message's start.
     */
    public static final int SYMBOL_STATUS_OFFSET = 20;

    private final TextView syntheticFutureSymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolDefinitionMessage() {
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
     * Time at which this product is added/updated on MIAX system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Synthetic Future Symbol: The first 3 characters are the base symbol, followed by a single character expiration month code and a single digit expiration year code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView syntheticFutureSymbol() {
        return syntheticFutureSymbolView.wrap(buffer, offset + SYNTHETIC_FUTURE_SYMBOL_OFFSET);
    }

    /**
     * Synthetic Future Symbol: The first 3 characters are the base symbol, followed by a single character expiration month code and a single digit expiration year code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long syntheticFutureSymbolRaw() {
        return Codec.getLongBE(buffer, offset + SYNTHETIC_FUTURE_SYMBOL_OFFSET);
    }

    /**
     * Settlement date of the Option associated with the Synthetic Future in YYYYMMDD format
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long settlementDate() {
        return Codec.getClock(buffer, offset + SETTLEMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Indicates if this Synthetic Future symbol is going to get price updates on MIAX in the current session
     *
     * @return the value, or null when the protocol declares none for {@link #symbolStatusRaw()}
     */
    public SymbolStatus symbolStatus() {
        return SymbolStatus.get(symbolStatusRaw());
    }

    /**
     * Indicates if this Synthetic Future symbol is going to get price updates on MIAX in the current session
     *
     * @return the value as it was sent
     */
    public char symbolStatusRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", syntheticFutureSymbol=").append(syntheticFutureSymbol());
        builder.append(", settlementDate=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_DATE_OFFSET, 8);
        SymbolStatus symbolStatus = symbolStatus();
        if (symbolStatus == null) {
            builder.append(", symbolStatus=").append(symbolStatusRaw());
        }
        else {
            builder.append(", symbolStatus=").append(symbolStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
