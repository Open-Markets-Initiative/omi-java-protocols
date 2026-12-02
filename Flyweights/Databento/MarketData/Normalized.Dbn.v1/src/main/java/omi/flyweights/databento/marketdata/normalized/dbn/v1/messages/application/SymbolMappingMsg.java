package omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.Codec;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.Message;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.TextView;

/**
 * Represents the SymbolMappingMsg message from the Normalized protocol.
 *
 * <p>
 * A symbol mapping message, which maps a symbol of one SType to another
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolMappingMsg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Mapping Msg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #stypeInSymbol()} starts, from the message's start.
     */
    public static final int STYPE_IN_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #stypeOutSymbol()} starts, from the message's start.
     */
    public static final int STYPE_OUT_SYMBOL_OFFSET = 22;

    /**
     * Where {@link #startTs()} starts, from the message's start.
     */
    public static final int START_TS_OFFSET = 48;

    /**
     * Where {@link #endTs()} starts, from the message's start.
     */
    public static final int END_TS_OFFSET = 56;

    private final TextView stypeInSymbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView stypeOutSymbolView = new TextView(22, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolMappingMsg() {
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
     * The input symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stypeInSymbol() {
        return stypeInSymbolView.wrap(buffer, offset + STYPE_IN_SYMBOL_OFFSET);
    }

    /**
     * The output symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stypeOutSymbol() {
        return stypeOutSymbolView.wrap(buffer, offset + STYPE_OUT_SYMBOL_OFFSET);
    }

    /**
     * The start of the mapping interval expressed as the number of nanoseconds since the UNIX epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long startTs() {
        return Codec.getLongLE(buffer, offset + START_TS_OFFSET);
    }

    /**
     * The end of the mapping interval expressed as the number of nanoseconds since the UNIX epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long endTs() {
        return Codec.getLongLE(buffer, offset + END_TS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stypeInSymbol=").append(stypeInSymbol());
        builder.append(", stypeOutSymbol=").append(stypeOutSymbol());
        builder.append(", startTs=").append(startTs());
        builder.append(", endTs=").append(endTs());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
