package omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.messages.application;

import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.enums.IsTestSymbol;
import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.types.Message;
import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.types.TextView;

/**
 * Represents the InstrumentDirectoryMessage message from the MemoirDepthSequenced protocol.
 *
 * <p>
 * Maps a tradable security to the Security ID used in place of its ticker on every later message of the session; sent for all tradable securities at the start of the trading day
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
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 10;

    /**
     * Where {@link #symbolSfx()} starts, from the message's start.
     */
    public static final int SYMBOL_SFX_OFFSET = 16;

    /**
     * Where {@link #roundLot()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFSET = 22;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 26;

    /**
     * Where {@link #isTestSymbol()} starts, from the message's start.
     */
    public static final int IS_TEST_SYMBOL_OFFSET = 27;

    /**
     * Where {@link #mpv()} starts, from the message's start.
     */
    public static final int MPV_OFFSET = 28;

    /**
     * The decimal places of {@link #mpv()}: its raw integer is the value times ten to this power.
     */
    public static final int MPV_DECIMALS = 6;

    private final TextView symbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView symbolSfxView = new TextView(6, (byte) '\u0000', false, true);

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
     * The timestamp when the event occurred, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * An instrument code uniquely identifying the security from the Instrument Directory
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * The Cms root for the tradable instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The Cms root for the tradable instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The Cms suffix for the tradable instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolSfx() {
        return symbolSfxView.wrap(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * The Cms suffix for the tradable instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolSfxRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * The number of shares in a round lot for the instrument
     *
     * @return the value
     */
    public long roundLot() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reserved for future use
     *
     * @return the value
     */
    public short reserved() {
        return (short) (buffer.getByte(offset + RESERVED_OFFSET) & 0xFF);
    }

    /**
     * Determines if this security is a test instrument
     *
     * @return the value, or null when the protocol declares none for {@link #isTestSymbolRaw()}
     */
    public IsTestSymbol isTestSymbol() {
        return IsTestSymbol.get(isTestSymbolRaw());
    }

    /**
     * Determines if this security is a test instrument
     *
     * @return the value as it was sent
     */
    public short isTestSymbolRaw() {
        return (short) (buffer.getByte(offset + IS_TEST_SYMBOL_OFFSET) & 0xFF);
    }

    /**
     * The minimum price variation for an instrument, the smallest price increment of the stock
     *
     * @return the raw integer, the value times ten to the power of MPV_DECIMALS
     */
    public long mpv() {
        return Codec.getLongBE(buffer, offset + MPV_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        builder.append(", symbol=").append(symbol());
        builder.append(", symbolSfx=").append(symbolSfx());
        builder.append(", roundLot=").append(roundLot());
        builder.append(", reserved=").append(reserved());
        IsTestSymbol isTestSymbol = isTestSymbol();
        if (isTestSymbol == null) {
            builder.append(", isTestSymbol=").append(isTestSymbolRaw());
        }
        else {
            builder.append(", isTestSymbol=").append(isTestSymbol.name());
        }
        builder.append(", mpv=").append(mpv());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
