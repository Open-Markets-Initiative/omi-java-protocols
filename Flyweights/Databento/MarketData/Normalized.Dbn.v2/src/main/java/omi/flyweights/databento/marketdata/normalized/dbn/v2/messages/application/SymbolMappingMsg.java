package omi.flyweights.databento.marketdata.normalized.dbn.v2.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v2.enums.StypeIn;
import omi.flyweights.databento.marketdata.normalized.dbn.v2.enums.StypeOut;
import omi.flyweights.databento.marketdata.normalized.dbn.v2.types.Codec;
import omi.flyweights.databento.marketdata.normalized.dbn.v2.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v2.types.Message;
import omi.flyweights.databento.marketdata.normalized.dbn.v2.types.TextView;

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
    public static final int BYTE_LENGTH = 160;

    /**
     * Where {@link #stypeIn()} starts, from the message's start.
     */
    public static final int STYPE_IN_OFFSET = 0;

    /**
     * Where {@link #stypeInSymbol()} starts, from the message's start.
     */
    public static final int STYPE_IN_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #stypeOut()} starts, from the message's start.
     */
    public static final int STYPE_OUT_OFFSET = 72;

    /**
     * Where {@link #stypeOutSymbol()} starts, from the message's start.
     */
    public static final int STYPE_OUT_SYMBOL_OFFSET = 73;

    /**
     * Where {@link #startTs()} starts, from the message's start.
     */
    public static final int START_TS_OFFSET = 144;

    /**
     * Where {@link #endTs()} starts, from the message's start.
     */
    public static final int END_TS_OFFSET = 152;

    private final TextView stypeInSymbolView = new TextView(71, (byte) '\u0000', false, true);

    private final TextView stypeOutSymbolView = new TextView(71, (byte) '\u0000', false, true);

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
     * The input symbology type
     *
     * @return the value, or null when the protocol declares none for {@link #stypeInRaw()}
     */
    public StypeIn stypeIn() {
        return StypeIn.get(stypeInRaw());
    }

    /**
     * The input symbology type
     *
     * @return the value as it was sent
     */
    public short stypeInRaw() {
        return (short) (buffer.getByte(offset + STYPE_IN_OFFSET) & 0xFF);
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
     * The output symbology type
     *
     * @return the value, or null when the protocol declares none for {@link #stypeOutRaw()}
     */
    public StypeOut stypeOut() {
        return StypeOut.get(stypeOutRaw());
    }

    /**
     * The output symbology type
     *
     * @return the value as it was sent
     */
    public short stypeOutRaw() {
        return (short) (buffer.getByte(offset + STYPE_OUT_OFFSET) & 0xFF);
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
        StypeIn stypeIn = stypeIn();
        if (stypeIn == null) {
            builder.append("stypeIn=").append(stypeInRaw());
        }
        else {
            builder.append("stypeIn=").append(stypeIn.name());
        }
        builder.append(", stypeInSymbol=").append(stypeInSymbol());
        StypeOut stypeOut = stypeOut();
        if (stypeOut == null) {
            builder.append(", stypeOut=").append(stypeOutRaw());
        }
        else {
            builder.append(", stypeOut=").append(stypeOut.name());
        }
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
