package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.messages.application;

import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.enums.MassCancelScope;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.types.Codec;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.types.Message;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.types.TextView;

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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
