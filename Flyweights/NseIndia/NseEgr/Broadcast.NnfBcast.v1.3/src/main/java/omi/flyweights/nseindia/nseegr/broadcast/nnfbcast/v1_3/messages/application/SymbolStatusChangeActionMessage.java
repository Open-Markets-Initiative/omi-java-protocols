package omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application;

import omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.enums.ActionCodeShort;
import omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.enums.MarketType;
import omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Codec;
import omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Flyweight;
import omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Message;
import omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.TextView;

/**
 * Represents the SymbolStatusChangeActionMessage message from the Broadcast protocol.
 *
 * <p>
 * Carries a security level trading or market status change
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolStatusChangeActionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Status Change Action Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 10;

    /**
     * Where {@link #marketType()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_OFFSET = 12;

    /**
     * Where {@link #actionCodeShort()} starts, from the message's start.
     */
    public static final int ACTION_CODE_SHORT_OFFSET = 16;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolStatusChangeActionMessage() {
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
     * Symbol of the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Series of the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series of the security.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return (Codec.getShortBE(buffer, offset + SERIES_OFFSET) & 0xFFFFL);
    }

    /**
     * Type of market.
     *
     * @return the value, or null when the protocol declares none for {@link #marketTypeRaw()}
     */
    public MarketType marketType() {
        return MarketType.get(marketTypeRaw());
    }

    /**
     * Type of market.
     *
     * @return the value as it was sent
     */
    public short marketTypeRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_TYPE_OFFSET);
    }

    /**
     * Action code indicating the status the security moved to.
     *
     * @return the value, or null when the protocol declares none for {@link #actionCodeShortRaw()}
     */
    public ActionCodeShort actionCodeShort() {
        return ActionCodeShort.get(actionCodeShortRaw());
    }

    /**
     * Action code indicating the status the security moved to.
     *
     * @return the value as it was sent
     */
    public short actionCodeShortRaw() {
        return Codec.getShortBE(buffer, offset + ACTION_CODE_SHORT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", series=").append(series());
        MarketType marketType = marketType();
        if (marketType == null) {
            builder.append(", marketType=").append(marketTypeRaw());
        }
        else {
            builder.append(", marketType=").append(marketType.name());
        }
        ActionCodeShort actionCodeShort = actionCodeShort();
        if (actionCodeShort == null) {
            builder.append(", actionCodeShort=").append(actionCodeShortRaw());
        }
        else {
            builder.append(", actionCodeShort=").append(actionCodeShort.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
