package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums.ComplianceId;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums.Side;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums.TimeInForce;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Message;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.TextView;

/**
 * Represents the NewOrderIcebergXMessage message from the OrderEntry protocol.
 *
 * <p>
 * NewOrderIcebergXMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderIcebergXMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Iceberg X Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #clOrdLinkId()} starts, from the message's start.
     */
    public static final int CL_ORD_LINK_ID_OFFSET = 28;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 32;

    /**
     * Where {@link #displayVarianceQty()} starts, from the message's start.
     */
    public static final int DISPLAY_VARIANCE_QTY_OFFSET = 36;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 40;

    /**
     * Where {@link #complianceId()} starts, from the message's start.
     */
    public static final int COMPLIANCE_ID_OFFSET = 44;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 45;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 46;

    /**
     * Where {@link #clientFlags()} starts, from the message's start.
     */
    public static final int CLIENT_FLAGS_OFFSET = 47;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 48;

    private final TextView accountView = new TextView(7, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderIcebergXMessage() {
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
     * ExpireDate
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireDate() {
        return Codec.getLongLE(buffer, offset + EXPIRE_DATE_OFFSET);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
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
     * ClOrdLinkID
     *
     * @return the value
     */
    public int clOrdLinkId() {
        return Codec.getIntLE(buffer, offset + CL_ORD_LINK_ID_OFFSET);
    }

    /**
     * DisplayQty
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * DisplayVarianceQty
     *
     * @return the value
     */
    public long displayVarianceQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_VARIANCE_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * OrderQty
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ComplianceID
     *
     * @return the value, or null when the protocol declares none for {@link #complianceIdRaw()}
     */
    public ComplianceId complianceId() {
        return ComplianceId.get(complianceIdRaw());
    }

    /**
     * ComplianceID
     *
     * @return the value as it was sent
     */
    public char complianceIdRaw() {
        return (char) (buffer.getByte(offset + COMPLIANCE_ID_OFFSET) & 0xFF);
    }

    /**
     * TimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * TimeInForce
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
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
     * ClientFlagsSet bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte clientFlags() {
        return buffer.getByte(offset + CLIENT_FLAGS_OFFSET);
    }

    /**
     * DontCheckLimits
     *
     * @return bit 0 of {@link #clientFlags()}
     */
    public boolean clientFlagsDontCheckLimitsClientFlags() {
        return (clientFlags() & 1L) != 0L;
    }

    /**
     * NCCRequest
     *
     * @return bit 1 of {@link #clientFlags()}
     */
    public boolean clientFlagsNccRequestClientFlags() {
        return ((clientFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #clientFlags()}
     */
    public int clientFlagsReserved3To() {
        return (int) ((clientFlags() >>> 2) & 0x3FL);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", expireDate=").append(expireDate());
        builder.append(", price=").append(price());
        builder.append(", securityId=").append(securityId());
        builder.append(", clOrdLinkId=").append(clOrdLinkId());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", displayVarianceQty=").append(displayVarianceQty());
        builder.append(", orderQty=").append(orderQty());
        ComplianceId complianceId = complianceId();
        if (complianceId == null) {
            builder.append(", complianceId=").append(complianceIdRaw());
        }
        else {
            builder.append(", complianceId=").append(complianceId.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", clientFlags=").append(clientFlags());
        builder.append(", account=").append(account());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
