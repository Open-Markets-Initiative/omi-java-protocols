package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums.Side;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Message;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.TextView;

/**
 * Represents the OrderMassCancelRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * OrderMassCancelRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #clOrdLinkId()} starts, from the message's start.
     */
    public static final int CL_ORD_LINK_ID_OFFSET = 8;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 12;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 16;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 17;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 18;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 25;

    private final TextView accountView = new TextView(7, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(25, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassCancelRequestMessage() {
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
     * ClOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * ClOrdLinkID
     *
     * @return the value
     */
    public int clOrdLinkId() {
        return Codec.getIntLE(buffer, offset + CL_ORD_LINK_ID_OFFSET);
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * SecurityTypeSet bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte securityType() {
        return buffer.getByte(offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * Future
     *
     * @return bit 0 of {@link #securityType()}
     */
    public boolean securityTypeFuture() {
        return (securityType() & 1L) != 0L;
    }

    /**
     * Option
     *
     * @return bit 1 of {@link #securityType()}
     */
    public boolean securityTypeOption() {
        return ((securityType() >>> 1) & 1L) != 0L;
    }

    /**
     * Multileg
     *
     * @return bit 2 of {@link #securityType()}
     */
    public boolean securityTypeMultilegSecurityType() {
        return ((securityType() >>> 2) & 1L) != 0L;
    }

    /**
     * 5 reserved bits
     *
     * @return bits 3 through 7 of {@link #securityType()}
     */
    public int securityTypeReserved4To() {
        return (int) ((securityType() >>> 3) & 0x1FL);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long accountRaw() {
        return Codec.getUnsigned7BE(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * SecurityGroup
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", clOrdLinkId=").append(clOrdLinkId());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityType=").append(securityType());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", account=").append(account());
        builder.append(", securityGroup=").append(securityGroup());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
