package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.messages.application;

import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.enums.SecurityIdScope;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.enums.Side;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.types.Codec;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.types.Message;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.types.TextView;

/**
 * Represents the SingleSideLiquidityProtectionResetRequest message from the ExpressOrders protocol.
 *
 * <p>
 * Request to reset Single Side Liquidity Protection for the specific Option or Complex Strategy
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideLiquidityProtectionResetRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Liquidity Protection Reset Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #securityIdScope()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SCOPE_OFFSET = 8;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 9;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 13;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideLiquidityProtectionResetRequest() {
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
     * Defines type of security specified in Security ID field
     *
     * @return the value, or null when the protocol declares none for {@link #securityIdScopeRaw()}
     */
    public SecurityIdScope securityIdScope() {
        return SecurityIdScope.get(securityIdScopeRaw());
    }

    /**
     * Defines type of security specified in Security ID field
     *
     * @return the value as it was sent
     */
    public char securityIdScopeRaw() {
        return (char) (buffer.getByte(offset + SECURITY_ID_SCOPE_OFFSET) & 0xFF);
    }

    /**
     * Sapphire Option Product ID if Security ID Scope is P. Sapphire Complex Strategy ID if Security ID Scope is S. If set to zero, will apply reset for both sides of every option or every strategy for the MPID
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of complex binary order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of complex binary order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        SecurityIdScope securityIdScope = securityIdScope();
        if (securityIdScope == null) {
            builder.append(", securityIdScope=").append(securityIdScopeRaw());
        }
        else {
            builder.append(", securityIdScope=").append(securityIdScope.name());
        }
        builder.append(", securityId=").append(securityId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
