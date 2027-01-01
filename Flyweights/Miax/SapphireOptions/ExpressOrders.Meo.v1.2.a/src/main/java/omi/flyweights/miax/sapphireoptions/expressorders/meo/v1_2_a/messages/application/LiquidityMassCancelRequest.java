package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.messages.application;

import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.enums.MassCancelScope;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.types.Message;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.types.TextView;

/**
 * Represents the LiquidityMassCancelRequest message from the ExpressOrders protocol.
 *
 * <p>
 * Firms can use this message format to request the cancelation of all Simple orders for an MPID for all series for an underlying
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LiquidityMassCancelRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Liquidity Mass Cancel Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #clientSendTime()} starts, from the message's start.
     */
    public static final int CLIENT_SEND_TIME_OFFSET = 8;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 16;

    /**
     * Where {@link #massCancelScope()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_SCOPE_OFFSET = 27;

    /**
     * Where {@link #slapCodes()} starts, from the message's start.
     */
    public static final int SLAP_CODES_OFFSET = 28;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LiquidityMassCancelRequest() {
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
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sapphire assigned ID of the Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Sapphire assigned ID of the Member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Firm's send time for the Liquidities. Nanoseconds since Epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long clientSendTime() {
        return Codec.getLongLE(buffer, offset + CLIENT_SEND_TIME_OFFSET);
    }

    /**
     * Stock Symbol for the option
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Mass cancel scope
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelScopeRaw()}
     */
    public MassCancelScope massCancelScope() {
        return MassCancelScope.get(massCancelScopeRaw());
    }

    /**
     * Mass cancel scope
     *
     * @return the value as it was sent
     */
    public char massCancelScopeRaw() {
        return (char) (buffer.getByte(offset + MASS_CANCEL_SCOPE_OFFSET) & 0xFF);
    }

    /**
     * SLAP codes, one bit per code; bit 0 is the least significant bit
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte slapCodes() {
        return buffer.getByte(offset + SLAP_CODES_OFFSET);
    }

    /**
     * Bit 0: SLAP Code 1
     *
     * @return bit 0 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode1() {
        return (slapCodes() & 1L) != 0L;
    }

    /**
     * Bit 1: SLAP Code 2
     *
     * @return bit 1 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode2() {
        return ((slapCodes() >>> 1) & 1L) != 0L;
    }

    /**
     * Bit 2: SLAP Code 3
     *
     * @return bit 2 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode3() {
        return ((slapCodes() >>> 2) & 1L) != 0L;
    }

    /**
     * Bit 3: SLAP Code 4
     *
     * @return bit 3 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode4() {
        return ((slapCodes() >>> 3) & 1L) != 0L;
    }

    /**
     * Bit 4: SLAP Code 5
     *
     * @return bit 4 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode5() {
        return ((slapCodes() >>> 4) & 1L) != 0L;
    }

    /**
     * Bit 5: SLAP Code 6
     *
     * @return bit 5 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode6() {
        return ((slapCodes() >>> 5) & 1L) != 0L;
    }

    /**
     * Bit 6: SLAP Code 7
     *
     * @return bit 6 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode7() {
        return ((slapCodes() >>> 6) & 1L) != 0L;
    }

    /**
     * Bit 7: SLAP Code 8
     *
     * @return bit 7 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode8() {
        return ((slapCodes() >>> 7) & 1L) != 0L;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        builder.append(", clientSendTime=").append(clientSendTime());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        MassCancelScope massCancelScope = massCancelScope();
        if (massCancelScope == null) {
            builder.append(", massCancelScope=").append(massCancelScopeRaw());
        }
        else {
            builder.append(", massCancelScope=").append(massCancelScope.name());
        }
        builder.append(", slapCodes=").append(slapCodes());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
